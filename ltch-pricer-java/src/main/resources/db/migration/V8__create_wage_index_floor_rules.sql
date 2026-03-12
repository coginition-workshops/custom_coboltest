-- Wage Index Floor Rules table
-- Tracks fiscal-year-specific rules for wage index floor assignments

CREATE TABLE wage_index_floor_rules (
    id                  BIGSERIAL PRIMARY KEY,
    fiscal_year         INTEGER        NOT NULL,
    cbsa_code           VARCHAR(5)     NOT NULL,
    state_code          VARCHAR(2)     NOT NULL,
    requires_spec_pay   BOOLEAN        NOT NULL DEFAULT FALSE,
    target_cbsa         VARCHAR(5),

    CONSTRAINT uq_wi_floor_rules UNIQUE (fiscal_year, cbsa_code)
);

CREATE INDEX idx_wi_floor_rules_fy ON wage_index_floor_rules (fiscal_year);
