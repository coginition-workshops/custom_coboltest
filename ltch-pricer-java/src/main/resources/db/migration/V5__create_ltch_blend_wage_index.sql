-- LTCH Blend Wage Index table
-- Maps to W-IPPS-BLEND-WI-TBL / IBW-ENTRY in BLEND152 (lines 51-56)
-- IBW-PROV PIC X(6), IBW-WAGE-INDEX PIC S9(02)V9(04)

CREATE TABLE ltch_blend_wage_index (
    id              BIGSERIAL PRIMARY KEY,
    provider_id     VARCHAR(6)     NOT NULL,
    wage_index      NUMERIC(6,4)   NOT NULL,   -- PIC S9(02)V9(04)

    CONSTRAINT uq_ltch_blend_prov UNIQUE (provider_id)
);

CREATE INDEX idx_ltch_blend_prov ON ltch_blend_wage_index (provider_id);
