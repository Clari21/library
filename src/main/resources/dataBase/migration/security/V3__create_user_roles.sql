CREATE TABLE IF NOT EXISTS security.user_roles (
                                                   user_id     BIGINT NOT NULL REFERENCES security.users(user_id),
    role_id     BIGINT NOT NULL REFERENCES security.roles(role_id),
    assigned_by BIGINT NULL  REFERENCES security.users(user_id),
    assigned_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    active      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ NULL
    );

-- Unicidad lógica de asignación activa (respeta soft-delete)
CREATE UNIQUE INDEX IF NOT EXISTS ux_user_roles_active
    ON security.user_roles(user_id, role_id)
    WHERE deleted_at IS NULL;

CREATE INDEX IF NOT EXISTS ix_user_roles_user ON security.user_roles(user_id) WHERE deleted_at IS NULL;
CREATE INDEX IF NOT EXISTS ix_user_roles_role ON security.user_roles(role_id) WHERE deleted_at IS NULL;
