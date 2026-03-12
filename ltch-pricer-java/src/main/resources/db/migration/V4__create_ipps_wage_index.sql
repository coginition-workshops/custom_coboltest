-- IPPS Wage Index table
-- Maps to WAGE-NEW-IPPS-INDEX-RECORD in LTCAL141 (lines 590-601)
-- W-CBSA-IPPS PIC X(5), W-CBSA-IPPS-SIZE PIC X,
-- W-CBSA-IPPS-EFF-DATE PIC X(8),
-- W-IPPS-WAGE-INDEX PIC S9(02)V9(04),
-- W-IPPS-PR-WAGE-INDEX PIC S9(02)V9(04)

CREATE TABLE ipps_wage_index (
    id                  BIGSERIAL PRIMARY KEY,
    cbsa_code           VARCHAR(5)     NOT NULL,
    cbsa_size           VARCHAR(1),               -- PIC X: L=Large Urban, O=Other Urban, R=Rural
    effective_date      DATE           NOT NULL,
    wage_index          NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04)
    pr_wage_index       NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04) Puerto Rico
    state_name          VARCHAR(30),

    CONSTRAINT uq_ipps_wi_cbsa_date UNIQUE (cbsa_code, effective_date)
);

CREATE INDEX idx_ipps_wi_cbsa ON ipps_wage_index (cbsa_code);
