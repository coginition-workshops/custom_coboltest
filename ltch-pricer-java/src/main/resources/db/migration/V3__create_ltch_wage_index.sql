-- LTCH Wage Index table
-- Maps to WAGE-NEW-INDEX-RECORD in LTCAL141 (lines 578-583)
-- W-CBSA PIC X(5), W-EFF-DATE PIC X(8),
-- W-WAGE-INDEX1/2/3 PIC S9(02)V9(04)

CREATE TABLE ltch_wage_index (
    id              BIGSERIAL PRIMARY KEY,
    cbsa_code       VARCHAR(5)     NOT NULL,
    effective_date  DATE           NOT NULL,
    wage_index1     NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04)
    wage_index2     NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04)
    wage_index3     NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04)
    state_name      VARCHAR(30),

    CONSTRAINT uq_ltch_wi_cbsa_date UNIQUE (cbsa_code, effective_date)
);

CREATE INDEX idx_ltch_wi_cbsa ON ltch_wage_index (cbsa_code);
