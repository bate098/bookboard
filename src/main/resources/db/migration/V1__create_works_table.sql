CREATE TABLE geo_types (
                        name    VARCHAR(20) PRIMARY KEY
);

CREATE TABLE work_categories (
                        name    VARCHAR(20) PRIMARY KEY
);

CREATE TABLE work_types (
                        name        VARCHAR(30) PRIMARY KEY,
                        base_points NUMERIC(12, 2) NOT NULL CHECK (base_points >= 0),
                        category    VARCHAR(20) NOT NULL REFERENCES work_categories(name) ON UPDATE CASCADE
);

CREATE TABLE difficulties (
                        name       VARCHAR(10) PRIMARY KEY
);

CREATE TABLE languages (
                        name    VARCHAR(20) PRIMARY KEY
);

CREATE TABLE authors (
                        id    BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name  TEXT NOT NULL,
                        CONSTRAINT uq_authors_name UNIQUE (name)
);

CREATE SEQUENCE works_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE works (
                        id              BIGINT PRIMARY KEY DEFAULT nextval('works_seq'),
                        title           TEXT NOT NULL,
                        geo_type        VARCHAR(20) NOT NULL REFERENCES geo_types(name) ON UPDATE CASCADE,
                        work_type       VARCHAR(30) NOT NULL REFERENCES work_types(name) ON UPDATE CASCADE,
                        difficulty      VARCHAR(10) NOT NULL REFERENCES difficulties(name) ON UPDATE CASCADE,
                        pub_language    VARCHAR(20) NOT NULL REFERENCES languages(name) ON UPDATE CASCADE
);

ALTER SEQUENCE works_seq OWNED BY works.id;

CREATE TABLE work_authors (
                        work_id         BIGINT NOT NULL REFERENCES works(id) ON DELETE CASCADE,
                        author_id       BIGINT NOT NULL REFERENCES authors(id) ON DELETE RESTRICT,
                        author_order    INTEGER NOT NULL CHECK (author_order >= 0),
                        PRIMARY KEY (work_id, author_id),
                        CONSTRAINT uq_work_authors_order UNIQUE (work_id, author_order) DEFERRABLE INITIALLY DEFERRED
);

CREATE INDEX idx_work_authors_author_id ON work_authors(author_id);