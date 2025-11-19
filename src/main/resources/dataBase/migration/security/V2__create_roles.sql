CREATE TABLE IF NOT EXISTS security.roles (
                                              role_id     BIGSERIAL PRIMARY KEY,
                                              name        TEXT NOT NULL,
                                              description TEXT,
                                              status      TEXT NOT NULL DEFAULT 'active',
                                              created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ NULL
    );

-- Unicidad lógica: solo entre roles activos (no soft-deleted)
CREATE UNIQUE INDEX IF NOT EXISTS ux_roles_name_active
    ON security.roles(name)
    WHERE deleted_at IS NULL;

CREATE INDEX IF NOT EXISTS ix_roles_status ON security.roles(status);

-- Semillas opcionales:
-- INSERT INTO security.roles(name, description) VALUES
--   ('ADMINISTRADORA','Administración'),
--   ('ESPECIALISTA_PROCESO','Especialista Proceso'),
--   ('ESPECIALISTA_SERVICIO','Especialista Servicio')
-- ON CONFLICT DO NOTHING;
