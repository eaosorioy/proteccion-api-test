DROP TYPE IF EXISTS status_type CASCADE;
CREATE TYPE status_type as ENUM ('TODO', 'IN_PROGRESS', 'DONE');

DROP TABLE IF EXISTS tasks CASCADE;
CREATE TABLE tasks (
    id          uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    title       VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    status      status_type NOT NULL DEFAULT 'TODO',
    owner       uuid REFERENCES users(id) ON DELETE CASCADE,
    assigned_to uuid REFERENCES users(id) ON DELETE CASCADE
);

DROP INDEX IF EXISTS owner_idx;
CREATE INDEX owner_idx ON tasks (owner);
