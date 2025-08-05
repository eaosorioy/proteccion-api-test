DROP TABLE IF EXISTS users CASCADE;
CREATE TABLE users (
    id       uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    username VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    deleted  BOOLEAN NOT NULL DEFAULT false
);

DROP INDEX IF EXISTS username_idx;
CREATE INDEX username_idx ON users (username);

-- Many-to-Many: User <-> Role
CREATE TABLE user_roles (
    user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role_id uuid NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, role_id)
);
