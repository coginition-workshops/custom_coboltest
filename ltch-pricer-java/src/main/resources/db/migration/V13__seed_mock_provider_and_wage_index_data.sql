-- V13: Mock seed data for provider, LTCH wage index, IPPS wage index, and rural floor tables
-- These are realistic but FICTIONAL records for development/testing purposes.
--
-- ASSUMPTIONS:
-- 1. FY 2014 (Oct 1, 2013 - Sep 30, 2014) is the target fiscal year
-- 2. Provider numbers match those in BLEND152 where possible (e.g., 012012, 192006)
-- 3. Wage index values are based on realistic CMS ranges (0.7 - 1.3 typical)
-- 4. CBSA codes are real metropolitan area codes used by CMS
-- 5. Standard federal rate $40,607.31 is the FY2014 LTCH PPS base rate
-- 6. Cost-to-charge ratios are typical hospital values (0.3 - 0.9)
-- 7. COLA values default to 1.000 (no cost-of-living adjustment) except Alaska/Hawaii
-- 8. Blend year indicator 5 = fully transitioned to federal rate (no blending)
-- 9. Provider effective dates set to Oct 1, 2013 (start of FY2014)
-- 10. All providers are non-waiver, active (no termination date)

-- ============================================================
-- PROVIDER RECORDS (10 mock providers across different states/CBSAs)
-- ============================================================
INSERT INTO provider (
    npi, provider_no, state_code, eff_date, fy_begin_date,
    waiver_code, intermediary_no, provider_type, geo_loc_msa, geo_loc_cbsa,
    fac_spec_rate, cola, oper_cstchg_ratio, pps_blend_yr_ind,
    pruf_updte_factor, bed_size, special_wage_index
) VALUES
-- Provider 1: South Florida LTCH (Miami-Fort Lauderdale CBSA 33100)
('1234567890', '012012', '10', '2013-10-01', '2013-10-01',
 'N', 10001, 'LT', '5000', '33100',
 40607.31, 1.000, 0.750, 5,
 1.00000, 120, 0.0000),

-- Provider 2: Louisiana LTCH (New Orleans CBSA 35380)
('2345678901', '192006', '19', '2013-10-01', '2013-10-01',
 'N', 10002, 'LT', '5560', '35380',
 40607.31, 1.000, 0.680, 5,
 1.00000, 85, 0.0000),

-- Provider 3: Texas LTCH (Houston CBSA 26420)
('3456789012', '452001', '45', '2013-10-01', '2013-10-01',
 'N', 10003, 'LT', '3360', '26420',
 40607.31, 1.000, 0.720, 5,
 1.00000, 200, 0.0000),

-- Provider 4: California LTCH (Los Angeles CBSA 31080)
('4567890123', '052001', '05', '2013-10-01', '2013-10-01',
 'N', 10004, 'LT', '4480', '31080',
 40607.31, 1.000, 0.800, 5,
 1.00000, 150, 0.0000),

-- Provider 5: New York LTCH (New York City CBSA 35620)
('5678901234', '332006', '33', '2013-10-01', '2013-10-01',
 'N', 10005, 'LT', '5600', '35620',
 40607.31, 1.000, 0.850, 5,
 1.00000, 180, 0.0000),

-- Provider 6: Illinois LTCH (Chicago CBSA 16980)
('6789012345', '142006', '14', '2013-10-01', '2013-10-01',
 'N', 10006, 'LT', '1600', '16980',
 40607.31, 1.000, 0.700, 5,
 1.00000, 100, 0.0000),

-- Provider 7: Pennsylvania LTCH (Philadelphia CBSA 37980)
('7890123456', '392024', '39', '2013-10-01', '2013-10-01',
 'N', 10007, 'LT', '6160', '37980',
 40607.31, 1.000, 0.780, 5,
 1.00000, 95, 0.0000),

-- Provider 8: Ohio LTCH (Cleveland CBSA 17460)
('8901234567', '362001', '36', '2013-10-01', '2013-10-01',
 'N', 10008, 'LT', '1680', '17460',
 40607.31, 1.000, 0.650, 5,
 1.00000, 75, 0.0000),

-- Provider 9: Blend Year 2 provider - Michigan (Detroit CBSA 19820)
-- This provider is still in blend transition (year 2 = 60% facility / 40% federal)
('9012345678', '232026', '23', '2013-10-01', '2013-10-01',
 'N', 10009, 'LT', '2160', '19820',
 38500.00, 1.000, 0.710, 2,
 1.00000, 60, 0.0000),

-- Provider 10: Rural provider - Alabama (rural CBSA 99999)
('0123456789', '012099', '01', '2013-10-01', '2013-10-01',
 'N', 10010, 'LT', '0000', '99999',
 40607.31, 1.000, 0.620, 5,
 1.00000, 40, 0.0000);


-- ============================================================
-- LTCH WAGE INDEX RECORDS (one per provider CBSA, effective FY2014)
-- Values approximate real CMS LTCH wage indexes
-- ============================================================
INSERT INTO ltch_wage_index (cbsa_code, effective_date, wage_index1, wage_index2, wage_index3, state_name) VALUES
-- Miami-Fort Lauderdale, FL
('33100', '2013-10-01', 0.9548, 0.9548, 0.9548, 'FLORIDA'),
-- New Orleans, LA
('35380', '2013-10-01', 0.8291, 0.8291, 0.8291, 'LOUISIANA'),
-- Houston, TX
('26420', '2013-10-01', 1.0178, 1.0178, 1.0178, 'TEXAS'),
-- Los Angeles, CA
('31080', '2013-10-01', 1.2257, 1.2257, 1.2257, 'CALIFORNIA'),
-- New York City, NY
('35620', '2013-10-01', 1.2973, 1.2973, 1.2973, 'NEW YORK'),
-- Chicago, IL
('16980', '2013-10-01', 1.0179, 1.0179, 1.0179, 'ILLINOIS'),
-- Philadelphia, PA
('37980', '2013-10-01', 1.0332, 1.0332, 1.0332, 'PENNSYLVANIA'),
-- Cleveland, OH
('17460', '2013-10-01', 0.9284, 0.9284, 0.9284, 'OHIO'),
-- Detroit, MI
('19820', '2013-10-01', 1.0567, 1.0567, 1.0567, 'MICHIGAN'),
-- Rural Alabama (generic rural)
('99999', '2013-10-01', 0.7350, 0.7350, 0.7350, 'ALABAMA');


-- ============================================================
-- IPPS WAGE INDEX RECORDS (needed for short-stay IPPS comparable calculation)
-- IPPS wage indexes are typically slightly different from LTCH indexes
-- ============================================================
INSERT INTO ipps_wage_index (cbsa_code, cbsa_size, effective_date, wage_index, pr_wage_index, state_name) VALUES
-- Miami-Fort Lauderdale, FL (Large Urban)
('33100', 'L', '2013-10-01', 0.9612, 0.0000, 'FLORIDA'),
-- New Orleans, LA (Other Urban)
('35380', 'O', '2013-10-01', 0.8456, 0.0000, 'LOUISIANA'),
-- Houston, TX (Large Urban)
('26420', 'L', '2013-10-01', 1.0234, 0.0000, 'TEXAS'),
-- Los Angeles, CA (Large Urban)
('31080', 'L', '2013-10-01', 1.2389, 0.0000, 'CALIFORNIA'),
-- New York City, NY (Large Urban)
('35620', 'L', '2013-10-01', 1.3051, 0.0000, 'NEW YORK'),
-- Chicago, IL (Large Urban)
('16980', 'L', '2013-10-01', 1.0245, 0.0000, 'ILLINOIS'),
-- Philadelphia, PA (Large Urban)
('37980', 'L', '2013-10-01', 1.0412, 0.0000, 'PENNSYLVANIA'),
-- Cleveland, OH (Other Urban)
('17460', 'O', '2013-10-01', 0.9356, 0.0000, 'OHIO'),
-- Detroit, MI (Large Urban)
('19820', 'L', '2013-10-01', 1.0634, 0.0000, 'MICHIGAN'),
-- Rural Alabama
('99999', 'R', '2013-10-01', 0.7212, 0.0000, 'ALABAMA');


-- ============================================================
-- RURAL FLOOR RECORDS (floor wage index for rural areas by state)
-- Rural floor ensures providers in a state cannot have a wage index
-- below the rural area wage index for that state
-- ============================================================
INSERT INTO rural_floor (cbsa_code, effective_date, floor_factor) VALUES
-- Florida rural floor
('33100', '2013-10-01', 0.8742),
-- Louisiana rural floor
('35380', '2013-10-01', 0.7985),
-- Texas rural floor
('26420', '2013-10-01', 0.8123),
-- California rural floor
('31080', '2013-10-01', 0.9567),
-- New York rural floor
('35620', '2013-10-01', 0.9123),
-- Illinois rural floor
('16980', '2013-10-01', 0.8456),
-- Pennsylvania rural floor
('37980', '2013-10-01', 0.8734),
-- Ohio rural floor
('17460', '2013-10-01', 0.8234),
-- Michigan rural floor
('19820', '2013-10-01', 0.8567),
-- Alabama rural floor (the actual rural area)
('99999', '2013-10-01', 0.7350);
