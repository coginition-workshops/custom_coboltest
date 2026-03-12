-- Rural Floor Factor table
-- Maps to RUFL-ADJ-TABLE / RUFL-TAB in RUFL200 (lines 467-476)
-- RUFL-CBSA PIC X(05), RUFL-EFF-DATE PIC X(08), RUFL-WI3 PIC 9(02)V9(04)

CREATE TABLE rural_floor (
    id              BIGSERIAL PRIMARY KEY,
    cbsa_code       VARCHAR(5)     NOT NULL,
    effective_date  DATE           NOT NULL,
    floor_factor    NUMERIC(6,4)   NOT NULL,   -- PIC 9(02)V9(04)

    CONSTRAINT uq_rural_floor_cbsa_date UNIQUE (cbsa_code, effective_date)
);

CREATE INDEX idx_rural_floor_cbsa ON rural_floor (cbsa_code);
