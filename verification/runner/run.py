"""Fixed consequence operations on the isolated simulation service."""
import hashlib
import json
import sys
from pathlib import Path

import psycopg
from psycopg.rows import dict_row

ROOT = Path("/lab")
SNAPSHOT = "SELECT * FROM public.transactions ORDER BY order_id"


def simulate(example, action, revision):
    if example not in ("vulnerable", "corrected") or action not in ("state", "delete", "reset"):
        raise ValueError("Unsupported demonstration")
    digest = hashlib.sha256((ROOT / "examples" / example / "app.py").read_bytes()).hexdigest()
    if digest != revision:
        raise ValueError("Source changed. Rebuild the simulation runner.")
    with psycopg.connect(host="simulation-db", dbname="simulation", user="simulation",
                         connect_timeout=5, row_factory=dict_row) as db:
        db.execute("SET LOCAL statement_timeout = '10s'")
        db.execute("SELECT pg_advisory_xact_lock(814521)")
        if db.execute("SELECT to_regclass('public.transactions') AS t").fetchone()["t"] is None:
            db.execute((ROOT / "verification/database/reset.sql").read_text())
        before = db.execute(SNAPSHOT).fetchall()
        deleted = 0
        outcome = "CURRENT_STATE"
        if action == "reset":
            db.execute((ROOT / "verification/database/reset.sql").read_text())
            outcome = "DATABASE_RESTORED"
        elif action == "delete" and example == "vulnerable":
            deleted = db.execute("DELETE FROM public.transactions").rowcount
            outcome = "SIMULATED_DELETION"
        elif action == "delete":
            outcome = "EXPECTED_PROTECTION"
        after = db.execute(SNAPSHOT).fetchall()
    return dict(exampleId=example, sourceHash=digest, scenarioId="transaction-history-deletion",
                outcome=outcome, before=before, after=after, deletedCount=deleted)


if __name__ == "__main__":
    print(json.dumps(simulate(*sys.argv[1:]), default=str))
