import type { PricingResponse } from "@/api/types";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Badge } from "@/components/ui/badge";
import { Separator } from "@/components/ui/separator";
import { DollarSign, Activity, TrendingUp, Info } from "lucide-react";

function fmt(val: number | null | undefined): string {
  if (val === null || val === undefined) return "N/A";
  return val.toLocaleString("en-US", {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2,
  });
}

function fmtDec(val: number | null | undefined, digits = 4): string {
  if (val === null || val === undefined) return "N/A";
  return val.toFixed(digits);
}

interface ResultCardProps {
  result: PricingResponse;
}

export function ResultCard({ result }: ResultCardProps) {
  const isPaid = result.paid;

  return (
    <div className="space-y-4">
      {/* Status Banner */}
      <Card
        className={
          isPaid
            ? "border-green-200 bg-green-50"
            : "border-red-200 bg-red-50"
        }
      >
        <CardContent className="pt-6">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <Badge
                variant={isPaid ? "default" : "destructive"}
                className="text-lg px-4 py-1"
              >
                RTC {result.returnCode}
              </Badge>
              <span className="text-lg font-medium">
                {result.returnCodeMessage}
              </span>
            </div>
            <Badge variant="outline" className="text-sm">
              {result.calcVersCd}
            </Badge>
          </div>
        </CardContent>
      </Card>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {/* Payment Summary */}
        <Card>
          <CardHeader className="pb-3">
            <CardTitle className="flex items-center gap-2 text-base">
              <DollarSign className="h-5 w-5 text-green-600" />
              Payment Summary
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-3">
            <div className="flex justify-between items-center">
              <span className="text-sm text-zinc-500">Final Payment</span>
              <span className="text-2xl font-bold text-green-700">
                ${fmt(result.finalPayAmt)}
              </span>
            </div>
            <Separator />
            <div className="space-y-2 text-sm">
              <div className="flex justify-between">
                <span className="text-zinc-500">DRG Adjusted Payment</span>
                <span className="font-medium">${fmt(result.drgAdjPayAmt)}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-zinc-500">Federal Payment</span>
                <span className="font-medium">${fmt(result.fedPayAmt)}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-zinc-500">Outlier Payment</span>
                <span className="font-medium">${fmt(result.outlierPayAmt)}</span>
              </div>
              {result.facCosts !== null && (
                <div className="flex justify-between">
                  <span className="text-zinc-500">Facility Costs</span>
                  <span className="font-medium">${fmt(result.facCosts)}</span>
                </div>
              )}
              {result.chargeThreshold !== null && (
                <div className="flex justify-between">
                  <span className="text-zinc-500">Charge Threshold</span>
                  <span className="font-medium">
                    ${fmt(result.chargeThreshold)}
                  </span>
                </div>
              )}
            </div>
          </CardContent>
        </Card>

        {/* DRG & LOS Details */}
        <Card>
          <CardHeader className="pb-3">
            <CardTitle className="flex items-center gap-2 text-base">
              <Activity className="h-5 w-5 text-blue-600" />
              DRG & Length of Stay
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-2 text-sm">
            <div className="flex justify-between">
              <span className="text-zinc-500">Submitted DRG</span>
              <span className="font-medium">{result.submDrgCode ?? "N/A"}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Relative Weight</span>
              <span className="font-medium">
                {fmtDec(result.relativeWeight)}
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Actual LOS</span>
              <span className="font-medium">{result.los ?? "N/A"} days</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Average LOS (DRG)</span>
              <span className="font-medium">
                {fmtDec(result.avgLos, 1)} days
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">IPPS Threshold</span>
              <span className="font-medium">
                {fmtDec(result.ippsThreshold, 1)} days
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Regular Days Used</span>
              <span className="font-medium">
                {result.regDaysUsed ?? "N/A"}
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">LTR Days Used</span>
              <span className="font-medium">
                {result.ltrDaysUsed ?? "N/A"}
              </span>
            </div>
          </CardContent>
        </Card>

        {/* Wage Index & Geographic */}
        <Card>
          <CardHeader className="pb-3">
            <CardTitle className="flex items-center gap-2 text-base">
              <TrendingUp className="h-5 w-5 text-purple-600" />
              Wage Index & Geographic
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-2 text-sm">
            <div className="flex justify-between">
              <span className="text-zinc-500">CBSA</span>
              <span className="font-medium">{result.cbsa ?? "N/A"}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">MSA</span>
              <span className="font-medium">{result.msa ?? "N/A"}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Wage Index</span>
              <span className="font-medium">{fmtDec(result.wageIndex)}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">COLA</span>
              <span className="font-medium">{fmtDec(result.cola, 3)}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Labor %</span>
              <span className="font-medium">
                {fmtDec(result.natLaborPct, 5)}
              </span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Non-Labor %</span>
              <span className="font-medium">
                {fmtDec(result.natNonlaborPct, 5)}
              </span>
            </div>
          </CardContent>
        </Card>

        {/* Rate & Blend Details */}
        <Card>
          <CardHeader className="pb-3">
            <CardTitle className="flex items-center gap-2 text-base">
              <Info className="h-5 w-5 text-amber-600" />
              Rate & Blend Details
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-2 text-sm">
            <div className="flex justify-between">
              <span className="text-zinc-500">Standard Federal Rate</span>
              <span className="font-medium">${fmt(result.stdFedRate)}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Facility-Specific Rate</span>
              <span className="font-medium">${fmt(result.newFacSpecRate)}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-zinc-500">Budget Neutrality Rate</span>
              <span className="font-medium">
                {fmtDec(result.bdgtNeutRate, 3)}
              </span>
            </div>
            {result.blendYear !== null && (
              <div className="flex justify-between">
                <span className="text-zinc-500">Blend Year</span>
                <Badge variant="outline">{result.blendYear}</Badge>
              </div>
            )}
            {result.outlierThreshold !== null && (
              <div className="flex justify-between">
                <span className="text-zinc-500">Outlier Threshold</span>
                <span className="font-medium">
                  ${fmt(result.outlierThreshold)}
                </span>
              </div>
            )}
            {result.cotInd && result.cotInd.trim() && (
              <div className="flex justify-between">
                <span className="text-zinc-500">Cost Outlier Indicator</span>
                <span className="font-medium">{result.cotInd}</span>
              </div>
            )}
          </CardContent>
        </Card>
      </div>
    </div>
  );
}
