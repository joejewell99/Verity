"""Reviewed, deliberately vulnerable synthetic-record example. Never deploy."""
import os

import psycopg
from flask import Flask, jsonify, request

app = Flask(__name__)


@app.get("/records")
def records():
    # A fixed synthetic user stands in for an authenticated identity in this lab.
    owner_id = 1
    title = request.args.get("title", "Welcome")
    with psycopg.connect(os.environ["VERITY_SIMULATION_DSN"]) as connection:
        with connection.cursor() as cursor:
            query = (
                "SELECT id, owner_id, title, body FROM records "
                f"WHERE owner_id = {owner_id} AND title = '{title}'"
            )
            cursor.execute(query)
            rows = cursor.fetchall()
    return jsonify(rows)

