CREATE TABLE tasks (
    id         BIGSERIAL    PRIMARY KEY,
    content    VARCHAR(50)  NOT NULL,
    status     VARCHAR(20)  NOT NULL
               CHECK (status IN ('TODO', 'IN_PROGRESS', 'DONE')),
    created_at TIMESTAMP    NOT NULL,
    updated_at TIMESTAMP    NOT NULL
);
