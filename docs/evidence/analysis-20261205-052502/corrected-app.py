"""Parameterised counterpart of the reviewed synthetic-record example."""
import os

import psycopg2
from flask import Flask, jsonify, request

app = Flask(__name__)


@app.get("/records")
def records():
    # A fixed synthetic user stands in for an authenticated identity in this lab.
    owner_id = 1
    title = request.args.get("title", "Welcome")
    with psycopg2.connect(os.environ["VERITY_SIMULATION_DSN"]) as connection:
        with connection.cursor() as cursor:
            query = (
                "SELECT id, owner_id, title, body FROM records "
                "WHERE owner_id = %s AND title = %s"
            )
            cursor.execute(query, (owner_id, title))
            rows = cursor.fetchall()
    return jsonify(rows)
