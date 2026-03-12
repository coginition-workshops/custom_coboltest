-- Pricing Result table
-- Maps to PPS-DATA-ALL in LTCAL141 (lines 416-451)
-- Stores calculated pricing results with audit fields

CREATE TABLE pricing_result (
    id                          BIGSERIAL PRIMARY KEY,

    -- PPS-RTC (line 417)
    return_code                 VARCHAR(2)     NOT NULL,   -- PIC 9(02)

    -- PPS-CHRG-THRESHOLD (line 418)
    charge_threshold            NUMERIC(9,2),              -- PIC 9(07)V9(02)

    -- PPS-DATA (lines 419-438)
    msa                         VARCHAR(4),                -- PIC X(04)
    wage_index                  NUMERIC(6,4),              -- PIC 9(02)V9(04)
    avg_los                     NUMERIC(3,1),              -- PIC 9(02)V9(01)
    relative_weight             NUMERIC(5,4),              -- PIC 9(01)V9(04)
    outlier_pay_amt             NUMERIC(9,2),              -- PIC 9(07)V9(02)
    los                         INTEGER,                   -- PIC 9(03)
    drg_adj_pay_amt             NUMERIC(9,2),              -- PIC 9(07)V9(02)
    fed_pay_amt                 NUMERIC(9,2),              -- PIC 9(07)V9(02)
    final_pay_amt               NUMERIC(9,2),              -- PIC 9(07)V9(02)
    fac_costs                   NUMERIC(9,2),              -- PIC 9(07)V9(02)
    new_fac_spec_rate           NUMERIC(9,2),              -- PIC 9(07)V9(02)
    outlier_threshold           NUMERIC(9,2),              -- PIC 9(07)V9(02)
    subm_drg_code               VARCHAR(3),                -- PIC X(03)
    calc_vers_cd                VARCHAR(5),                -- PIC X(05)
    reg_days_used               INTEGER,                   -- PIC 9(03)
    ltr_days_used               INTEGER,                   -- PIC 9(03)
    blend_year                  INTEGER,                   -- PIC 9(01)
    cola_value                  NUMERIC(4,3),              -- PIC 9(01)V9(03)

    -- PPS-OTHER-DATA (lines 439-445)
    nat_labor_pct               NUMERIC(6,5),              -- PIC 9(01)V9(05)
    nat_nonlabor_pct            NUMERIC(6,5),              -- PIC 9(01)V9(05)
    std_fed_rate                NUMERIC(7,2),              -- PIC 9(05)V9(02)
    bdgt_neut_rate              NUMERIC(4,3),              -- PIC 9(01)V9(03)
    ipps_threshold              NUMERIC(4,1),              -- PIC 9(03)V9(01)

    -- PPS-PC-DATA (lines 446-450)
    cot_ind                     VARCHAR(1),                -- PIC X(01)
    pc_ind                      VARCHAR(2),                -- PIC X(02)

    -- CBSA (line 452)
    cbsa                        VARCHAR(5),                -- PIC X(05)

    -- Audit fields
    provider_no                 VARCHAR(6),
    drg_code                    VARCHAR(3),
    discharge_date              DATE,
    created_at                  TIMESTAMP WITH TIME ZONE   NOT NULL DEFAULT NOW(),
    updated_at                  TIMESTAMP WITH TIME ZONE   NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_pricing_result_provider ON pricing_result (provider_no);
CREATE INDEX idx_pricing_result_created ON pricing_result (created_at);
