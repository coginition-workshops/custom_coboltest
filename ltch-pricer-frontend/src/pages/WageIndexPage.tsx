import { useState } from "react";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Alert, AlertDescription } from "@/components/ui/alert";
import { Badge } from "@/components/ui/badge";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import { lookupWageIndex } from "@/api/client";
import type { WageIndexLookupResponse } from "@/api/types";
import { Search, Loader2, AlertCircle, MapPin } from "lucide-react";

const SAMPLE_CBSAS = [
  { label: "33100 - Miami-Fort Lauderdale, FL", value: "33100" },
  { label: "35380 - New Orleans, LA", value: "35380" },
  { label: "26420 - Houston, TX", value: "26420" },
  { label: "31080 - Los Angeles, CA", value: "31080" },
  { label: "35620 - New York City, NY", value: "35620" },
  { label: "16980 - Chicago, IL", value: "16980" },
  { label: "37980 - Philadelphia, PA", value: "37980" },
  { label: "17460 - Cleveland, OH", value: "17460" },
  { label: "19820 - Detroit, MI", value: "19820" },
  { label: "99999 - Rural Alabama", value: "99999" },
];

export function WageIndexPage() {
  const [cbsa, setCbsa] = useState("33100");
  const [result, setResult] = useState<WageIndexLookupResponse | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  async function handleSearch(e: React.FormEvent) {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setResult(null);
    try {
      const data = await lookupWageIndex(cbsa);
      setResult(data);
    } catch (err) {
      if (err instanceof Error && err.message === "Not found") {
        setError(`No wage index data found for CBSA ${cbsa}`);
      } else {
        setError(
          err instanceof Error ? err.message : "Unknown error occurred"
        );
      }
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">
          Wage Index Lookup
        </h1>
        <p className="text-zinc-500 mt-1">
          Look up LTCH and IPPS wage index data by CBSA code
        </p>
      </div>

      <form onSubmit={handleSearch}>
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2 text-base">
              <MapPin className="h-5 w-5" />
              Search Wage Index
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-end gap-4">
              <div className="space-y-2">
                <Label htmlFor="cbsa">CBSA Code</Label>
                <select
                  id="cbsa"
                  value={cbsa}
                  onChange={(e) => setCbsa(e.target.value)}
                  className="flex h-9 w-80 rounded-md border border-zinc-200 bg-transparent px-3 py-1 text-sm shadow-sm transition-colors focus-visible:outline-none focus-visible:ring-1 focus-visible:ring-zinc-950"
                >
                  {SAMPLE_CBSAS.map((c) => (
                    <option key={c.value} value={c.value}>
                      {c.label}
                    </option>
                  ))}
                </select>
              </div>
              <div className="space-y-2">
                <Label htmlFor="cbsaCustom">Or enter custom CBSA</Label>
                <Input
                  id="cbsaCustom"
                  value={cbsa}
                  onChange={(e) => setCbsa(e.target.value)}
                  placeholder="e.g. 33100"
                  className="w-32"
                  maxLength={5}
                />
              </div>
              <Button type="submit" disabled={loading}>
                {loading ? (
                  <Loader2 className="mr-2 h-4 w-4 animate-spin" />
                ) : (
                  <Search className="mr-2 h-4 w-4" />
                )}
                Search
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

      {result && (
        <div className="grid grid-cols-1 lg:grid-cols-2 gap-4">
          {/* Summary Card */}
          <Card className="lg:col-span-2">
            <CardHeader>
              <CardTitle className="text-base">
                CBSA {result.cbsaCode} Summary
              </CardTitle>
            </CardHeader>
            <CardContent>
              <div className="flex flex-wrap gap-6">
                {result.blendedWageIndex !== null && (
                  <div>
                    <span className="text-sm text-zinc-500">
                      Blended Wage Index
                    </span>
                    <p className="text-xl font-bold">
                      {result.blendedWageIndex.toFixed(4)}
                    </p>
                  </div>
                )}
                {result.ruralFloorFactor !== null && (
                  <div>
                    <span className="text-sm text-zinc-500">
                      Rural Floor Factor
                    </span>
                    <p className="text-xl font-bold">
                      {result.ruralFloorFactor.toFixed(4)}
                    </p>
                  </div>
                )}
              </div>
            </CardContent>
          </Card>

          {/* LTCH Wage Indexes */}
          <Card>
            <CardHeader>
              <CardTitle className="text-base">
                LTCH Wage Indexes
                <Badge variant="outline" className="ml-2">
                  {result.ltchWageIndexes?.length ?? 0} records
                </Badge>
              </CardTitle>
            </CardHeader>
            <CardContent>
              {result.ltchWageIndexes && result.ltchWageIndexes.length > 0 ? (
                <Table>
                  <TableHeader>
                    <TableRow>
                      <TableHead>Effective Date</TableHead>
                      <TableHead>State</TableHead>
                      <TableHead className="text-right">Index 1</TableHead>
                      <TableHead className="text-right">Index 2</TableHead>
                      <TableHead className="text-right">Index 3</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {result.ltchWageIndexes.map((wi, i) => (
                      <TableRow key={i}>
                        <TableCell className="font-mono text-sm">
                          {wi.effectiveDate}
                        </TableCell>
                        <TableCell>{wi.stateName}</TableCell>
                        <TableCell className="text-right font-mono">
                          {wi.wageIndex1.toFixed(4)}
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {wi.wageIndex2.toFixed(4)}
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {wi.wageIndex3.toFixed(4)}
                        </TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              ) : (
                <p className="text-sm text-zinc-400">No LTCH wage index data</p>
              )}
            </CardContent>
          </Card>

          {/* IPPS Wage Indexes */}
          <Card>
            <CardHeader>
              <CardTitle className="text-base">
                IPPS Wage Indexes
                <Badge variant="outline" className="ml-2">
                  {result.ippsWageIndexes?.length ?? 0} records
                </Badge>
              </CardTitle>
            </CardHeader>
            <CardContent>
              {result.ippsWageIndexes && result.ippsWageIndexes.length > 0 ? (
                <Table>
                  <TableHeader>
                    <TableRow>
                      <TableHead>Effective Date</TableHead>
                      <TableHead>State</TableHead>
                      <TableHead>Size</TableHead>
                      <TableHead className="text-right">Index</TableHead>
                      <TableHead className="text-right">PR Index</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {result.ippsWageIndexes.map((wi, i) => (
                      <TableRow key={i}>
                        <TableCell className="font-mono text-sm">
                          {wi.effectiveDate}
                        </TableCell>
                        <TableCell>{wi.stateName}</TableCell>
                        <TableCell>
                          <Badge variant="outline" className="text-xs">
                            {wi.cbsaSize === "L"
                              ? "Large Urban"
                              : wi.cbsaSize === "O"
                              ? "Other Urban"
                              : "Rural"}
                          </Badge>
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {wi.wageIndex.toFixed(4)}
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {wi.prWageIndex.toFixed(4)}
                        </TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              ) : (
                <p className="text-sm text-zinc-400">No IPPS wage index data</p>
              )}
            </CardContent>
          </Card>
        </div>
      )}
    </div>
  );
}
