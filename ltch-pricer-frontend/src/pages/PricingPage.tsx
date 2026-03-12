import { useState } from "react";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Alert, AlertDescription } from "@/components/ui/alert";
import { ResultCard } from "@/components/ResultCard";
import { calculatePrice } from "@/api/client";
import type { PricingRequest, PricingResponse } from "@/api/types";
import { Calculator, Loader2, AlertCircle } from "lucide-react";

const SAMPLE_PROVIDERS = [
  { label: "012012 - Miami, FL", value: "012012", npi: "1234567890" },
  { label: "192006 - New Orleans, LA", value: "192006", npi: "2345678901" },
  { label: "452001 - Houston, TX", value: "452001", npi: "3456789012" },
  { label: "052001 - Los Angeles, CA", value: "052001", npi: "4567890123" },
  { label: "332006 - New York, NY", value: "332006", npi: "5678901234" },
  { label: "142006 - Chicago, IL", value: "142006", npi: "6789012345" },
  { label: "392024 - Philadelphia, PA", value: "392024", npi: "7890123456" },
  { label: "362001 - Cleveland, OH", value: "362001", npi: "8901234567" },
  { label: "232026 - Detroit, MI (Blend Yr 2)", value: "232026", npi: "9012345678" },
  { label: "012099 - Rural Alabama", value: "012099", npi: "0123456789" },
];

export function PricingPage() {
  const [form, setForm] = useState<PricingRequest>({
    npi: "1234567890",
    providerNo: "012012",
    patientStatus: "01",
    drgCode: 189,
    los: 25,
    coveredDays: 25,
    lifetimeReserveDays: 0,
    dischargeDate: "2014-03-15",
    coveredCharges: 125000,
    specialPayIndicator: "",
  });

  const [result, setResult] = useState<PricingResponse | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  function updateField<K extends keyof PricingRequest>(
    key: K,
    value: PricingRequest[K]
  ) {
    setForm((prev) => ({ ...prev, [key]: value }));
  }

  function handleProviderSelect(providerNo: string) {
    const provider = SAMPLE_PROVIDERS.find((p) => p.value === providerNo);
    if (provider) {
      setForm((prev) => ({
        ...prev,
        providerNo: provider.value,
        npi: provider.npi,
      }));
    }
  }

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setResult(null);
    try {
      const response = await calculatePrice(form);
      setResult(response);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error occurred");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">
          LTCH PPS Pricing Calculator
        </h1>
        <p className="text-zinc-500 mt-1">
          Calculate Long-Term Care Hospital Prospective Payment System payments
        </p>
      </div>

      <form onSubmit={handleSubmit}>
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2 text-base">
              <Calculator className="h-5 w-5" />
              Bill Input
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
              {/* Provider Selection */}
              <div className="space-y-2">
                <Label htmlFor="providerNo">Provider</Label>
                <select
                  id="providerNo"
                  value={form.providerNo}
                  onChange={(e) => handleProviderSelect(e.target.value)}
                  className="flex h-9 w-full rounded-md border border-zinc-200 bg-transparent px-3 py-1 text-sm shadow-sm transition-colors focus-visible:outline-none focus-visible:ring-1 focus-visible:ring-zinc-950"
                >
                  {SAMPLE_PROVIDERS.map((p) => (
                    <option key={p.value} value={p.value}>
                      {p.label}
                    </option>
                  ))}
                </select>
              </div>

              {/* NPI */}
              <div className="space-y-2">
                <Label htmlFor="npi">NPI</Label>
                <Input
                  id="npi"
                  value={form.npi}
                  onChange={(e) => updateField("npi", e.target.value)}
                  placeholder="10-digit NPI"
                  maxLength={10}
                />
              </div>

              {/* Patient Status */}
              <div className="space-y-2">
                <Label htmlFor="patientStatus">Patient Status</Label>
                <select
                  id="patientStatus"
                  value={form.patientStatus}
                  onChange={(e) =>
                    updateField("patientStatus", e.target.value)
                  }
                  className="flex h-9 w-full rounded-md border border-zinc-200 bg-transparent px-3 py-1 text-sm shadow-sm transition-colors focus-visible:outline-none focus-visible:ring-1 focus-visible:ring-zinc-950"
                >
                  <option value="01">01 - Discharged to home</option>
                  <option value="02">02 - Short-term hospital</option>
                  <option value="03">03 - SNF</option>
                  <option value="04">04 - ICF</option>
                  <option value="05">05 - Other facility</option>
                  <option value="06">06 - Home health</option>
                  <option value="07">07 - Left AMA</option>
                  <option value="20">20 - Expired</option>
                  <option value="30">30 - Still a patient</option>
                </select>
              </div>

              {/* DRG Code */}
              <div className="space-y-2">
                <Label htmlFor="drgCode">DRG Code</Label>
                <Input
                  id="drgCode"
                  type="number"
                  value={form.drgCode}
                  onChange={(e) =>
                    updateField("drgCode", parseInt(e.target.value) || 0)
                  }
                  min={1}
                  max={999}
                />
              </div>

              {/* Length of Stay */}
              <div className="space-y-2">
                <Label htmlFor="los">Length of Stay (days)</Label>
                <Input
                  id="los"
                  type="number"
                  value={form.los}
                  onChange={(e) =>
                    updateField("los", parseInt(e.target.value) || 0)
                  }
                  min={1}
                  max={999}
                />
              </div>

              {/* Covered Days */}
              <div className="space-y-2">
                <Label htmlFor="coveredDays">Covered Days</Label>
                <Input
                  id="coveredDays"
                  type="number"
                  value={form.coveredDays}
                  onChange={(e) =>
                    updateField("coveredDays", parseInt(e.target.value) || 0)
                  }
                  min={1}
                  max={999}
                />
              </div>

              {/* Lifetime Reserve Days */}
              <div className="space-y-2">
                <Label htmlFor="lifetimeReserveDays">LTR Days</Label>
                <Input
                  id="lifetimeReserveDays"
                  type="number"
                  value={form.lifetimeReserveDays ?? 0}
                  onChange={(e) =>
                    updateField(
                      "lifetimeReserveDays",
                      parseInt(e.target.value) || 0
                    )
                  }
                  min={0}
                  max={99}
                />
              </div>

              {/* Discharge Date */}
              <div className="space-y-2">
                <Label htmlFor="dischargeDate">Discharge Date</Label>
                <Input
                  id="dischargeDate"
                  type="date"
                  value={form.dischargeDate}
                  onChange={(e) =>
                    updateField("dischargeDate", e.target.value)
                  }
                />
              </div>

              {/* Covered Charges */}
              <div className="space-y-2">
                <Label htmlFor="coveredCharges">Covered Charges ($)</Label>
                <Input
                  id="coveredCharges"
                  type="number"
                  value={form.coveredCharges}
                  onChange={(e) =>
                    updateField(
                      "coveredCharges",
                      parseFloat(e.target.value) || 0
                    )
                  }
                  min={0}
                  step={0.01}
                />
              </div>
            </div>

            <div className="mt-6 flex gap-3">
              <Button type="submit" disabled={loading} className="px-8">
                {loading ? (
                  <>
                    <Loader2 className="mr-2 h-4 w-4 animate-spin" />
                    Calculating...
                  </>
                ) : (
                  <>
                    <Calculator className="mr-2 h-4 w-4" />
                    Calculate Payment
                  </>
                )}
              </Button>
              <Button
                type="button"
                variant="outline"
                onClick={() => {
                  setResult(null);
                  setError(null);
                }}
              >
                Clear Results
              </Button>
            </div>
          </CardContent>
        </Card>
      </form>

      {error && (
        <Alert variant="destructive">
          <AlertCircle className="h-4 w-4" />
          <AlertDescription>{error}</AlertDescription>
        </Alert>
      )}

      {result && <ResultCard result={result} />}
    </div>
  );
}
