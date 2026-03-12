-- LTCH DRG reference table
-- Maps to W-DRG-TABLE / WWM-ENTRY in LTDRG141 (lines 496-503)
-- Fields: WWM-DRG PIC X(3), WWM-RELWT PIC 9(1)V9(4),
--         WWM-ALOS PIC 9(2)V9(1), WWM-IPTHRESH PIC 9(3)V9(1)

CREATE TABLE ltch_drg (
    id              BIGSERIAL PRIMARY KEY,
    fiscal_year     INTEGER        NOT NULL,
    drg_code        VARCHAR(3)     NOT NULL,
    relative_weight NUMERIC(5,4)   NOT NULL,   -- PIC 9(1)V9(4)
    average_los     NUMERIC(3,1)   NOT NULL,   -- PIC 9(2)V9(1)
    ipps_threshold  NUMERIC(4,1)   NOT NULL,   -- PIC 9(3)V9(1)

    CONSTRAINT uq_ltch_drg_fy_code UNIQUE (fiscal_year, drg_code)
);

CREATE INDEX idx_ltch_drg_fiscal_year ON ltch_drg (fiscal_year);
CREATE INDEX idx_ltch_drg_code ON ltch_drg (drg_code);
