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
                        difficulty_level       VARCHAR(10) PRIMARY KEY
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
                        author_id       BIGINT NOT NULL REFERENCES authors(id) ON DELETE RESTRICT,
                        geo_type        VARCHAR(20) NOT NULL REFERENCES geo_types(name) ON UPDATE CASCADE,
                        work_type       VARCHAR(30) NOT NULL REFERENCES work_types(name) ON UPDATE CASCADE,
                        difficulty      VARCHAR(10) NOT NULL REFERENCES difficulties(difficulty_level) ON UPDATE CASCADE,
                        pub_language    VARCHAR(20) NOT NULL REFERENCES languages(name) ON UPDATE CASCADE
);

ALTER SEQUENCE works_seq OWNED BY works.id;

CREATE INDEX idx_works_author_id ON works(author_id);