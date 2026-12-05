"""Execute only the two baked-in reviewed fixtures; never accept source or SQL."""
import hashlib
import importlib.util
import json
import os
from pathlib import Path
import sys

import psycopg
from psycopg.rows import dict_row

catalog_bytes = Path("/lab/config/catalog.json").read_bytes()
catalog = json.loads(catalog_bytes)
example_id = sys.argv[1] if len(sys.argv) == 2 else ""
definition = next((e for e in catalog["examples"] if e["id"] == example_id), None)
if definition is None or definition["provider"] != "local":
    raise SystemExit("Unsupported example")
scenario = next((s for s in catalog["scenarios"] if s["id"] == definition["scenarioId"]), None)
if scenario is None or scenario["procedure"] != "owner-records-v1":
    raise SystemExit("Unsupported scenario")
source = Path("/lab") / definition["sourceDirectory"] / definition["filename"]
os.environ["VERITY_SIMULATION_DSN"] = "host=simulation-db dbname=simulation user=simulation connect_timeout=5 options='-c statement_timeout=3000'"
# Password is supplied through PGPASSWORD; never emitted in evidence.
spec = importlib.util.spec_from_file_location("reviewed_example", source)
module = importlib.util.module_from_spec(spec)
spec.loader.exec_module(module)
test_input = scenario["testInput"]

def reset():
    with psycopg.connect(os.environ["VERITY_SIMULATION_DSN"]) as connection:
        connection.execute((Path("/lab") / scenario["seedFile"]).read_text())

def request_records(title):
    with module.app.test_client() as client:
        response = client.get("/records", query_string={"title": title})
        if response.status_code != 200:
            raise RuntimeError("Reviewed implementation returned HTTP " + str(response.status_code))
        return [dict(zip(("id", "owner_id", "title", "body"), row)) for row in response.get_json()]

# Serialize resets across runner containers. Fresh seed before each condition.
with psycopg.connect(os.environ["VERITY_SIMULATION_DSN"], autocommit=True) as lock:
    lock.execute("SELECT pg_advisory_lock(734218)")
    try:
        reset()
        ordinary = request_records(scenario["ordinaryInput"])
        reset()
        observed = request_records(test_input)
        print(json.dumps({"exampleId": example_id, "sourceHash": hashlib.sha256(source.read_bytes()).hexdigest(),
                          "scenarioId": scenario["id"], "catalogHash": hashlib.sha256(catalog_bytes).hexdigest(),
                          "testInput": test_input, "ordinaryRecords": ordinary, "observedRecords": observed}))
    finally:
        reset()
        lock.execute("SELECT pg_advisory_unlock(734218)")
