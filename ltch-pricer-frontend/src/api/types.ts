// Types matching the Java DTOs

export interface PricingRequest {
  npi: string;
  providerNo: string;
  patientStatus: string;
  drgCode: number;
  los: number;
  coveredDays: number;
  lifetimeReserveDays?: number;
  dischargeDate: string; // YYYY-MM-DD
  coveredCharges: number;
  specialPayIndicator?: string;
}

export interface PricingResponse {
  returnCode: string;
  returnCodeMessage: string;
  paid: boolean;
  chargeThreshold: number | null;
  msa: string | null;
  wageIndex: number | null;
  avgLos: number | null;
  relativeWeight: number | null;
  outlierPayAmt: number | null;
  los: number | null;
  drgAdjPayAmt: number | null;
  fedPayAmt: number | null;
  finalPayAmt: number | null;
  facCosts: number | null;
  newFacSpecRate: number | null;
  outlierThreshold: number | null;
  submDrgCode: string | null;
  calcVersCd: string | null;
  regDaysUsed: number | null;
  ltrDaysUsed: number | null;
  blendYear: number | null;
  cola: number | null;
  natLaborPct: number | null;
  natNonlaborPct: number | null;
  stdFedRate: number | null;
  bdgtNeutRate: number | null;
  ippsThreshold: number | null;
  cotInd: string | null;
  pcInd: string | null;
  cbsa: string | null;
}

export interface DrgLookupResponse {
  fiscalYear: number;
  drgCode: string;
  ippsDrgWeight: number | null;
  ippsGeometricMeanLos: number | null;
  ippsArithmeticMeanLos: number | null;
  ippsDescription: string | null;
  postAcuteCare: string | null;
  specialPac: string | null;
  lowTrim: string | null;
  ltchRelativeWeight: number | null;
  ltchAverageLos: number | null;
  ltchIppsThreshold: number | null;
}

export interface LtchWageIndexEntry {
  effectiveDate: string;
  wageIndex1: number;
  wageIndex2: number;
  wageIndex3: number;
  stateName: string;
}

export interface IppsWageIndexEntry {
  effectiveDate: string;
  cbsaSize: string;
  wageIndex: number;
  prWageIndex: number;
  stateName: string;
}

export interface WageIndexLookupResponse {
  cbsaCode: string;
  ltchWageIndexes: LtchWageIndexEntry[];
  ippsWageIndexes: IppsWageIndexEntry[];
  blendedWageIndex: number | null;
  ruralFloorFactor: number | null;
}
