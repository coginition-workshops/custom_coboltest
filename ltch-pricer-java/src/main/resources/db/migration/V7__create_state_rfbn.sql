-- State-Specific RFBN (Reclassification from Budget Neutrality) table
-- Maps to PPS-SSRFBN-TABLE / SSRFBN-TAB in IRFBN102 (lines 147-158)
-- WK-SSRFBN-STATE PIC 99, WK-SSRFBN-RATE PIC 9(1)V9(5),
-- WK-SSRFBN-CODE2 PIC 99, WK-SSRFBN-STNAM PIC X(20)

CREATE TABLE state_rfbn (
    id              BIGSERIAL PRIMARY KEY,
    state_code      VARCHAR(2)     NOT NULL,
    rfbn_value      NUMERIC(6,5)   NOT NULL,   -- PIC 9(1)V9(5)
    state_fips      VARCHAR(2)     NOT NULL,   -- WK-SSRFBN-CODE2
    state_name      VARCHAR(20)    NOT NULL,

    CONSTRAINT uq_state_rfbn_code UNIQUE (state_code)
);
