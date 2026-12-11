#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
  CREATE ROLE replicator WITH REPLICATION LOGIN PASSWORD '${REPL_PASSWORD}';
  SELECT pg_create_physical_replication_slot('replication_slot_1');
  SELECT pg_create_physical_replication_slot('replication_slot_2');
EOSQL