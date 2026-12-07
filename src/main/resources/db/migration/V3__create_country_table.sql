CREATE TABLE countries (
                        id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name        TEXT UNIQUE NOT NULL,
                        iso_code    VARCHAR(4) UNIQUE CHECK (iso_code ~ '^([A-Z]{2}|[A-Z]{4})$')
);

CREATE TABLE author_countries (
                        author_id       BIGINT REFERENCES authors(id),
                        country_id      BIGINT REFERENCES countries(id),
                        relationship    TEXT,       -- 'birth', 'citizenship', 'residence', 'primary_identity'
                        is_primary      BOOLEAN,
                        PRIMARY KEY (author_id, country_id, relationship)
);

CREATE TABLE work_countries (
                        work_id      BIGINT REFERENCES works(id),
                        country_id   BIGINT REFERENCES countries(id),
                        relationship TEXT,        -- 'setting', 'first_published'
                        PRIMARY KEY (work_id, country_id, relationship)
);