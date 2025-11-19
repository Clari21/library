-- db/migration/V1__create_security_schema_and_users.sql
CREATE SCHEMA IF NOT EXISTS security;

CREATE TABLE IF NOT EXISTS security.users (
                                              user_id     BIGSERIAL PRIMARY KEY,
                                              ldap_uid    TEXT NOT NULL,
                                              first_name  TEXT,
                                              last_name   TEXT,
                                              email       TEXT,
                                              status      TEXT NOT NULL DEFAULT 'active',           -- ('active','inactive'...) libre por ahora
                                              created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ NULL
    );

-- Único lógico entre activos (no soft-deleted)
CREATE UNIQUE INDEX IF NOT EXISTS ux_users_ldap_uid_active
    ON security.users(ldap_uid)
    WHERE deleted_at IS NULL;

-- Índices auxiliares útiles
CREATE INDEX IF NOT EXISTS ix_users_status ON security.users(status);
CREATE INDEX IF NOT EXISTS ix_users_email  ON security.users(email);

-- (Opcional) Semilla de un usuario de ejemplo para validar el flujo (se puede borrar)
-- INSERT INTO security.users(ldap_uid, first_name, last_name, email)
-- VALUES ('jdoe', 'John', 'Doe', 'jdoe@uni.edu')
-- ON CONFLICT DO NOTHING;
