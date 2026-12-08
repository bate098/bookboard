-- Links the seed authors (V6) to countries (V4).
--
-- Conventions used:
--   * Every author has exactly one row with is_primary = true.
--   * If the author is primarily identified with their birth country, the
--     'birth' row is the primary one.
--   * If not, the 'birth' row is false and a separate 'primary_identity' row
--     is the primary one (e.g. Thackeray: born India, identified with England).
--   * 'residence' = a long or significant period living there.
--   * 'citizenship' = an adopted citizenship (birth citizenship isn't repeated).
--   * British authors use England / Scotland / Wales / Ireland, not United Kingdom,
--     except where the UK as a state matters (adopted citizenship).
--
-- Rows marked REVIEW are judgement calls. Authors with a country that's missing
-- from V4 have a TODO comment instead of a row.

CREATE TEMP TABLE seed_author_countries (
    author        TEXT    NOT NULL,
    country       TEXT    NOT NULL,
    relationship  TEXT    NOT NULL,
    is_primary    BOOLEAN NOT NULL
);

INSERT INTO seed_author_countries (author, country, relationship, is_primary) VALUES
    -- american
    ('Ambrose Bierce',          'United States',  'birth',            true),
    ('Donna Tartt',             'United States',  'birth',            true),
    ('John Williams',           'United States',  'birth',            true),
    ('Don DeLillo',             'United States',  'birth',            true),
    ('William Gardner Smith',   'United States',  'birth',            true),
    ('William Gardner Smith',   'France',         'residence',        false),
    ('William Gardner Smith',   'Ghana',          'residence',        false),
    ('James Baldwin',           'United States',  'birth',            true),
    ('James Baldwin',           'France',         'residence',        false),
    ('Ernest Hemingway',        'United States',  'birth',            true),
    ('Ernest Hemingway',        'France',         'residence',        false),
    ('Ernest Hemingway',        'Cuba',           'residence',        false),
    ('Phillis Wheatley',        'Senegal',        'birth',            false),
    ('Phillis Wheatley',        'United States',  'primary_identity', true),
    ('Edith Wharton',           'United States',  'birth',            true),
    ('Edith Wharton',           'France',         'residence',        false),
    ('Lynn Nottage',            'United States',  'birth',            true),
    ('August Wilson',           'United States',  'birth',            true),
    ('Sylvia Plath',            'United States',  'birth',            true),
    ('Sylvia Plath',            'England',        'residence',        false),
    ('Lorraine Hansberry',      'United States',  'birth',            true),
    ('Michel Houellebecq',      'France',         'birth',            true),
    ('Michel Houellebecq',      'Ireland',        'residence',        false),
    ('H.P. Lovecraft',          'United States',  'birth',            true),
    ('Langston Hughes',         'United States',  'birth',            true),
    ('Herman Melville',         'United States',  'birth',            true),
    ('Arthur Miller',           'United States',  'birth',            true),
    ('Tennessee Williams',      'United States',  'birth',            true),
    ('Edgar Allan Poe',         'United States',  'birth',            true),
    ('Clifford Odets',          'United States',  'birth',            true),
    ('Percival Everett',        'United States',  'birth',            true),
    ('Mark Twain',              'United States',  'birth',            true),
    ('Toni Morrison',           'United States',  'birth',            true),
    ('Eliot Weinberger',        'United States',  'birth',            true),

    -- british
    ('Wilfred Owen',            'England',        'birth',            true),
    ('Thomas Wyatt',            'England',        'birth',            true),
    ('Patience Agbabi',         'England',        'birth',            true),
    ('Patience Agbabi',         'Wales',          'residence',        false),
    ('Jean "Binta" Breeze',     'Jamaica',        'birth',            true),
    ('Jean "Binta" Breeze',     'England',        'residence',        false),
    ('Zadie Smith',             'England',        'birth',            true),
    ('Zadie Smith',             'United States',  'residence',        false),
    ('Geoffrey Chaucer',        'England',        'birth',            true),
    ('William Blake',           'England',        'birth',            true),
    ('George Etheredge',        'England',        'birth',            true),
    ('William Wycherley',       'England',        'birth',            true),
    ('William Congreve',        'England',        'birth',            true),
    ('William Congreve',        'Ireland',        'residence',        false),
    ('Aphra Behn',              'England',        'birth',            true),
    ('Sandra Gilbert',          'United States',  'birth',            true),
    ('Susan Gubar',             'United States',  'birth',            true),
    ('Charlotte Bronte',        'England',        'birth',            true),
    -- 'Anonymous' intentionally has no country
    ('R. S. Thomas',            'Wales',          'birth',            true),
    ('Dylan Thomas',            'Wales',          'birth',            true),
    ('Jonathan Swift',          'Ireland',        'birth',            true),
    ('Jonathan Swift',          'England',        'residence',        false),
    ('Percy Shelley',           'England',        'birth',            true),
    ('Percy Shelley',           'Italy',          'residence',        false),
    ('Robert Browning',         'England',        'birth',            true),
    ('Robert Browning',         'Italy',          'residence',        false),
    ('Alexander Pope',          'England',        'birth',            true),
    ('Ian McEwan',              'England',        'birth',            true),
    ('J. B. Priestley',         'England',        'birth',            true),
    ('Thomas Hardy',            'England',        'birth',            true),
    ('Ben Jonson',              'England',        'birth',            true),
    ('Angela Carter',           'England',        'birth',            true),
    ('Angela Carter',           'Japan',          'residence',        false),
    ('Agatha Christie',         'England',        'birth',            true),
    ('William Shakespeare',     'England',        'birth',            true),
    ('William Makepeace Thackeray', 'India',      'birth',            false),
    ('William Makepeace Thackeray', 'England',    'primary_identity', true),
    ('Oscar Wilde',             'Ireland',        'birth',            true),
    ('Oscar Wilde',             'England',        'residence',        false),
    ('Oscar Wilde',             'France',         'residence',        false),

    -- european
    ('Klaus Mann',              'Germany',        'birth',            true),
    ('Klaus Mann',              'United States',  'citizenship',      false),
    ('Erika Mann',              'Germany',        'birth',            true),
    ('Erika Mann',              'United Kingdom', 'citizenship',      false),  -- via marriage to W. H. Auden
    ('Erika Mann',              'Switzerland',    'residence',        false),
    ('Thomas Mann',             'Germany',        'birth',            true),
    ('Thomas Mann',             'United States',  'citizenship',      false),
    ('Thomas Mann',             'Switzerland',    'residence',        false),
    ('Bertolt Brecht',          'Germany',        'birth',            true),
    ('Bertolt Brecht',          'United States',  'residence',        false),
    ('Bertolt Brecht',          'Austria',        'citizenship',      false),
    ('Henryk Sienkiewicz',      'Poland',         'birth',            true),
    ('Wislawa Szymborska',      'Poland',         'birth',            true),
    ('Czeslaw Milosz',          'Lithuania',      'birth',            true),
    ('Czeslaw Milosz',          'Poland',         'primary_identity', true),
    ('Czeslaw Milosz',          'United States',  'citizenship',      false),
    ('Gaspara Stampa',          'Italy',          'birth',            true),
    ('Petrarch',                'Italy',          'birth',            true),
    ('Petrarch',                'France',         'residence',        false),
    ('Herge',                   'Belgium',        'birth',            true),
    ('Arthur Rimbaud',          'France',         'birth',            true),
    ('Arthur Rimbaud',          'Ethiopia',       'residence',        false),
    ('Arthur Rimbaud',          'Yemen',          'residence',        false),
    ('Henrik Pontoppidan',      'Denmark',        'birth',            true),
    ('Isak Dinesen',            'Denmark',        'birth',            true),
    ('Isak Dinesen',            'Kenya',          'residence',        false),
    ('Friedrich Schiller',      'Germany',        'birth',            true),
    ('Jose Saramago',           'Portugal',       'birth',            true),
    ('Jose Saramago',           'Spain',          'residence',        false),
    ('Elena Ferrante',          'Italy',          'birth',            true),   -- pseudonymous; presumed
    ('Henrik Ibsen',            'Norway',         'birth',            true),
    ('Henrik Ibsen',            'Italy',          'residence',        false),
    ('Henrik Ibsen',            'Germany',        'residence',        false),
    ('Andre Gide',              'France',         'birth',            true),
    ('Albert Camus',            'Algeria',        'birth',            false),
    ('Albert Camus',            'France',         'primary_identity', true),
    ('Michel de Montaigne',     'France',         'birth',            true),
    ('Nikolai Gogol',           'Ukraine',        'birth',            false),
    ('Nikolai Gogol',           'Russia',         'primary_identity', true),
    ('Nikolai Gogol',           'Italy',          'residence',        false),
    ('Marina Tsvetaeva',        'Russia',         'birth',            true),
    ('Marina Tsvetaeva',        'Czechia',        'residence',        false),
    ('Marina Tsvetaeva',        'France',         'residence',        false),
    ('Anna Akhmatova',          'Ukraine',        'birth',            false),
    ('Anna Akhmatova',          'Russia',         'primary_identity', true),
    ('Alexander Pushkin',       'Russia',         'birth',            true),
    ('Ivan Turgenev',           'Russia',         'birth',            true),
    ('Ivan Turgenev',           'France',         'residence',        false),
    ('Ivan Turgenev',           'Germany',        'residence',        false),

    -- world
    ('Salman Rushdie',          'India',          'birth',            true),
    ('Salman Rushdie',          'United Kingdom', 'citizenship',      false),
    ('Salman Rushdie',          'United States',  'citizenship',      false),
    ('Chinua Achebe',           'Nigeria',        'birth',            true),
    ('Chinua Achebe',           'United States',  'residence',        false),
    ('Wang Wei',                'China',          'birth',            true),
    ('Octavio Paz',             'Mexico',         'birth',            true),
    ('Octavio Paz',             'India',          'residence',        false),
    ('Horace',                  'Rome',           'birth',            true),
    ('Wole Soyinka',            'Nigeria',        'birth',            true),
    ('Ngugi wa Thiong''o',      'Kenya',          'birth',            true),
    ('Ngugi wa Thiong''o',      'United States',  'residence',        false),
    ('Ngugi wa Mirii',          'Kenya',          'birth',            true),
    ('Ngugi wa Mirii',          'Zimbabwe',       'residence',        false),
    ('Jorge Luis Borges',       'Argentina',      'birth',            true),
    ('Jorge Luis Borges',       'Switzerland',    'residence',        false),
    ('Thomas Keneally',         'Australia',      'birth',            true),
    ('Peter Carey',             'Australia',      'birth',            true),
    ('Peter Carey',             'United States',  'residence',        false),
    ('Yann Martel',             'Spain',          'birth',            false),
    ('Yann Martel',             'Canada',         'primary_identity', true),
    ('Nawal El Saadawi',        'Egypt',          'birth',            true),
    ('Naguib Mahfouz',          'Egypt',          'birth',            true),
    ('Luo Binwang',             'China',          'birth',            true),
    ('Wang Zhihuan',            'China',          'birth',            true),
    ('Li Bai',                  'Kyrgyzstan',     'birth',            false),
    ('Li Bai',                  'China',          'primary_identity', true),
    ('Yasunari Kawabata',       'Japan',          'birth',            true),
    ('Ryunosuke Akutagawa',     'Japan',          'birth',            true),
    ('Kalidasa',                'India',          'birth',            true),
    ('Orhan Pamuk',             'Turkey',         'birth',            true),
    ('Gabriel Garcia Marquez',  'Colombia',       'birth',            true),
    ('Gabriel Garcia Marquez',  'Mexico',         'residence',        false),
    ('Aristophanes',            'Ancient Greece', 'birth',            true),
    ('Lady Murasaki',           'Japan',          'birth',            true);

-- Fail loudly on any author or country name that doesn't match exactly
CREATE TEMP TABLE resolved AS
SELECT s.*, a.id AS author_id, c.id AS country_id
FROM seed_author_countries s
         LEFT JOIN authors   a ON a.name = s.author
         LEFT JOIN countries c ON c.name = s.country;

DO $$
    DECLARE missing TEXT;
    BEGIN
        SELECT string_agg(format('%s -> %s', author, country), ', ')
        INTO missing
        FROM resolved
        WHERE author_id IS NULL OR country_id IS NULL;

        IF missing IS NOT NULL THEN
            RAISE EXCEPTION 'Unmatched author/country rows: %', missing;
        END IF;
    END $$;

INSERT INTO author_countries (author_id, country_id, relationship, is_primary)
SELECT author_id, country_id, relationship, is_primary
FROM resolved;

DROP TABLE resolved;
DROP TABLE seed_author_countries;
