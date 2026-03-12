-- IPPS DRG reference table
-- Maps to IPDRG141-IPDRG190 COBOL copybook structures (PPS format)
-- Fields derived from DRG-TAB structure in IPDRG files

CREATE TABLE ipps_drg (
    id              BIGSERIAL PRIMARY KEY,
    fiscal_year     INTEGER        NOT NULL,
    effective_date  DATE           NOT NULL,
    drg_code        VARCHAR(3)     NOT NULL,
    weight          NUMERIC(6,4)   NOT NULL,   -- PIC 9(02)V9(04)
    geometric_mean_los NUMERIC(3,1) NOT NULL,  -- PIC 9(02)V9(01)
    arithmetic_mean_los NUMERIC(3,1) NOT NULL, -- PIC 9(02)V9(01)
    low_trim        VARCHAR(1),                -- PIC X(01) DRG-LOW
    post_acute_care VARCHAR(1),                -- PIC X(01) DRG-PAC
    special_pac     VARCHAR(1),                -- PIC X(01) DRG-SPPAC
    description     VARCHAR(26),               -- PIC X(26) DRG-DESC

    CONSTRAINT uq_ipps_drg_fy_code UNIQUE (fiscal_year, drg_code)
);

CREATE INDEX idx_ipps_drg_fiscal_year ON ipps_drg (fiscal_year);
CREATE INDEX idx_ipps_drg_code ON ipps_drg (drg_code);
