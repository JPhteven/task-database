CREATE TABLE task
(
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    projekt      TEXT        NOT NULL,
    kennung      TEXT        NOT NULL,
    titel        VARCHAR(120),
    beschreibung TEXT        NOT NULL,
    prioritaet   SMALLINT    NOT NULL DEFAULT 2,
    status       TEXT        NOT NULL DEFAULT 'GEMELDET',
    erstellt_am  TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT ck_task_projekt_valid CHECK (projekt <> ''),
    CONSTRAINT ck_task_kennung_valid CHECK (kennung <> ''),
    CONSTRAINT ck_task_titel_valid CHECK (titel <> ''),
    CONSTRAINT ck_task_beschreibung_valid CHECK (beschreibung <> ''),
    CONSTRAINT ck_task_prioritaet_valid CHECK (prioritaet BETWEEN 1 AND 5),
    CONSTRAINT ck_task_status_valid CHECK (status IN
                                           ('GEMELDET', 'OFFENE_NACHFRAGEN', 'ANALYSIERT', 'ANALYSE_FEHLER',
                                            'UMGESETZT', 'GETESTET', 'GESTRICHEN')),

    CONSTRAINT uq_task_projekt_kennung UNIQUE (projekt, kennung)
);