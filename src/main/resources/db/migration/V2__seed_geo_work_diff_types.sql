INSERT INTO geo_types (name) VALUES
    ('American'),
    ('British'),
    ('European'),
    ('World')
ON CONFLICT (name) DO NOTHING;

INSERT INTO work_categories (name) VALUES
    ('Long Fiction'),
    ('Short Fiction'),
    ('Drama'),
    ('Poetry'),
    ('Nonfiction'),
    ('Misc')
ON CONFLICT (name) DO NOTHING;

INSERT INTO work_types (name, base_points, category) VALUES
    ('Novel', 20, 'Long Fiction'),
    ('Short Story', 10, 'Short Fiction'),
    ('Short Story Collection', 20, 'Short Fiction'),
    ('Play', 10, 'Drama'),
    ('Poem', 5, 'Poetry'),
    ('Poetry Collection', 10, 'Poetry'),
    ('Epic Poem', 20, 'Poetry'),
    ('Essay', 10, 'Nonfiction'),
    ('Essay Collection', 20, 'Nonfiction'),
    ('Graphic Novel', 10, 'Misc')
ON CONFLICT (name) DO NOTHING;

INSERT INTO difficulties (level) VALUES
    ('Novice'),
    ('Medium'),
    ('Regionals'),
    ('Nationals')
ON CONFLICT (level) DO NOTHING;

