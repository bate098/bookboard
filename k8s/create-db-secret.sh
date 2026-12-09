#!/usr/bin/env bash
# Creates (or updates) the db-credentials Secret in the bookboard namespace,
# reading the password from the project's gitignored .env file.
# Usage, from anywhere in the project:  bash k8s/create-db-secret.sh
set -euo pipefail
cd "$(dirname "$0")/.."

if [[ ! -f .env ]]; then
  echo "No .env file found: copy .env.example to .env and set DB_PASSWORD" >&2
  exit 1
fi

DB_PASSWORD=$(grep -E '^DB_PASSWORD=' .env | head -n 1 | cut -d= -f2-)
if [[ -z "$DB_PASSWORD" ]]; then
  echo "DB_PASSWORD is missing or empty in .env" >&2
  exit 1
fi

kubectl apply -f k8s/00-namespace.yaml

# --dry-run + apply makes this safe to re-run: it updates the Secret if it already exists
kubectl -n bookboard create secret generic db-credentials \
  --from-literal=username=bookboard \
  --from-literal=password="$DB_PASSWORD" \
  --dry-run=client -o yaml | kubectl apply -f -
