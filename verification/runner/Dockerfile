FROM python:3.13-slim
WORKDIR /lab
COPY verification/runner/requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY examples /lab/examples
COPY verification/database /lab/verification/database
COPY config/catalog.json /lab/config/catalog.json
COPY verification/runner/run.py /lab/run.py
USER 10001:10001
ENV PYTHONDONTWRITEBYTECODE=1 PYTHONUNBUFFERED=1
ENTRYPOINT ["python", "/lab/run.py"]
