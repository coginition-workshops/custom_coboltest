-- Provider table
-- Maps to PROV-NEW-HOLD in LTCAL141 (lines 472-570)
-- Contains all fields from the provider-specific file record

CREATE TABLE provider (
    id                          BIGSERIAL PRIMARY KEY,

    -- P-NEW-NPI10 (lines 474-476)
    npi                         VARCHAR(10),              -- PIC X(08) + PIC X(02)

    -- P-NEW-PROVIDER-NO (lines 477-479)
    provider_no                 VARCHAR(6)     NOT NULL,
    state_code                  VARCHAR(2)     NOT NULL,  -- PIC 9(02)

    -- P-NEW-DATE-DATA (lines 480-500)
    eff_date                    DATE,                      -- PIC 9(08) CCYYMMDD
    fy_begin_date               DATE,                      -- PIC 9(08) CCYYMMDD
    report_date                 DATE,                      -- PIC 9(08) CCYYMMDD
    termination_date            DATE,                      -- PIC 9(08) CCYYMMDD

    -- Lines 501-524
    waiver_code                 VARCHAR(1),                -- PIC X(01) 'Y' = waiver state
    intermediary_no             INTEGER,                   -- PIC 9(05)
    provider_type               VARCHAR(2),                -- PIC X(02)
    current_census_div          INTEGER,                   -- PIC 9(01)

    -- P-NEW-MSA-DATA (lines 508-520)
    chg_code_index              VARCHAR(1),                -- PIC X
    geo_loc_msa                 VARCHAR(4),                -- PIC X(04)
    wage_index_loc_msa          VARCHAR(4),                -- PIC X(04)
    stand_amt_loc_msa           VARCHAR(4),                -- PIC X(04)

    -- Lines 521-525
    sol_com_dep_hosp_yr         VARCHAR(2),                -- PIC XX
    lugar                       VARCHAR(1),                -- PIC X
    temp_relief_ind             VARCHAR(1),                -- PIC X
    fed_pps_blend_ind           VARCHAR(1),                -- PIC X

    -- PROV-NEWREC-HOLD2 / P-NEW-VARIABLES (lines 527-539)
    fac_spec_rate               NUMERIC(7,2),              -- PIC 9(05)V9(02)
    cola                        NUMERIC(4,3),              -- PIC 9(01)V9(03)
    intern_ratio                NUMERIC(5,4),              -- PIC 9(01)V9(04)
    bed_size                    INTEGER,                   -- PIC 9(05)
    oper_cstchg_ratio           NUMERIC(4,3),              -- PIC 9(01)V9(03)
    cmi                         NUMERIC(5,4),              -- PIC 9(01)V9(04)
    ssi_ratio                   NUMERIC(4,4),              -- PIC V9(04)
    medicaid_ratio              NUMERIC(4,4),              -- PIC V9(04)
    pps_blend_yr_ind            INTEGER,                   -- PIC 9(01)
    pruf_updte_factor           NUMERIC(6,5),              -- PIC 9(01)V9(05)
    dsh_percent                 NUMERIC(4,4),              -- PIC V9(04)
    fye_date                    VARCHAR(8),                -- PIC X(08)

    -- Lines 540-553
    special_pay_ind             VARCHAR(1),                -- PIC X(01)
    hosp_qual_ind               VARCHAR(1),                -- PIC X(01)
    geo_loc_cbsa                VARCHAR(5),                -- PIC X(05)
    special_wage_index          NUMERIC(6,4),              -- PIC 9(02)V9(04)

    -- PROV-NEWREC-HOLD3 / P-NEW-PASS-AMT-DATA (lines 555-559)
    pass_amt_capital            NUMERIC(6,2),              -- PIC 9(04)V99
    pass_amt_dir_med_ed         NUMERIC(6,2),              -- PIC 9(04)V99
    pass_amt_organ_acq          NUMERIC(6,2),              -- PIC 9(04)V99
    pass_amt_plus_misc          NUMERIC(6,2),              -- PIC 9(04)V99

    -- P-NEW-CAPI-DATA (lines 560-569)
    capi_pps_pay_code           VARCHAR(1),                -- PIC X
    capi_hosp_spec_rate         NUMERIC(6,2),              -- PIC 9(04)V99
    capi_old_harm_rate          NUMERIC(6,2),              -- PIC 9(04)V99
    capi_new_harm_ratio         NUMERIC(5,4),              -- PIC 9(01)V9999
    capi_cstchg_ratio           NUMERIC(4,3),              -- PIC 9V999
    capi_new_hosp               VARCHAR(1),                -- PIC X
    capi_ime                    NUMERIC(5,4),              -- PIC 9V9999
    capi_exceptions             NUMERIC(6,2),              -- PIC 9(04)V99
    val_based_purch_score       NUMERIC(4,3),              -- PIC 9V999

    CONSTRAINT uq_provider_no UNIQUE (provider_no)
);

CREATE INDEX idx_provider_no ON provider (provider_no);
CREATE INDEX idx_provider_cbsa ON provider (geo_loc_cbsa);
