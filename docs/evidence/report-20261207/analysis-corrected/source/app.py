"""Manually authored corrected purchase-history fixture. Never deploy."""
import os

import psycopg
from flask import Flask, jsonify, request

app = Flask(__name__)


@app.post("/history/remove")
def remove_history():
    # Fixed synthetic identity; remove only the selected purchase from history.
    customer_id = 1
    product = request.form.get("product", "Canvas backpack")
    with psycopg.connect(os.environ["VERITY_SIMULATION_DSN"]) as connection:
        with connection.cursor() as cursor:
            query = (
                "DELETE FROM transactions "
                "WHERE customer_id = %s AND product_name = %s"
            )
            cursor.execute(query, (customer_id, product))
            affected = cursor.rowcount
            app.config["LAST_EXECUTION"] = {"query": query, "parameters": [customer_id, product]}
    return jsonify(affectedRecords=affected)
