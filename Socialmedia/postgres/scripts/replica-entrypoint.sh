#!/bin/bash
set -e
PGDATA=/var/lib/postgresql/data

if [ ! -s "$PGDATA/PG_VERSION" ]; then
  mkdir -p "$PGDATA"
  chown postgres:postgres "$PGDATA"
  chmod 700 "$PGDATA"

  until gosu postgres pg_basebackup \
      -d "host=pg-primary port=5432 user=replicator password=${REPL_PASSWORD}" \
      -D "$PGDATA" -R -X stream -c fast -S "${REPL_SLOT}"
  do
    rm -rf "${PGDATA:?}"/*
    sleep 2
  done
fi

exec docker-entrypoint.sh postgres -c config_file=/etc/postgresql/postgresql.conf