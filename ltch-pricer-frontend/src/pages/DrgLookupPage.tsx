import { useState } from "react";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Alert, AlertDescription } from "@/components/ui/alert";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import { Badge } from "@/components/ui/badge";
import { lookupDrg } from "@/api/client";
import type { DrgLookupResponse } from "@/api/types";
import { Search, Loader2, AlertCircle, Database } from "lucide-react";

export function DrgLookupPage() {
  const [fiscalYear, setFiscalYear] = useState(2014);
  const [results, setResults] = useState<DrgLookupResponse[] | null>(null);
  const [filtered, setFiltered] = useState<DrgLookupResponse[] | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [searchTerm, setSearchTerm] = useState("");

  async function handleSearch(e: React.FormEvent) {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setResults(null);
    setFiltered(null);
    setSearchTerm("");
    try {
      const data = await lookupDrg(fiscalYear);
      setResults(data);
      setFiltered(data);
    } catch (err) {
      if (err instanceof Error && err.message === "Not found") {
        setError(`No DRG data found for fiscal year ${fiscalYear}`);
      } else {
        setError(
          err instanceof Error ? err.message : "Unknown error occurred"
        );
      }
    } finally {
      setLoading(false);
    }
  }

  function handleFilter(term: string) {
    setSearchTerm(term);
    if (!results) return;
    if (!term.trim()) {
      setFiltered(results);
      return;
    }
    const lower = term.toLowerCase();
    setFiltered(
      results.filter(
        (d) =>
          d.drgCode.includes(term) ||
          (d.ippsDescription && d.ippsDescription.toLowerCase().includes(lower))
      )
    );
  }

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">DRG Lookup</h1>
        <p className="text-zinc-500 mt-1">
          Look up LTCH and IPPS DRG data by fiscal year
        </p>
      </div>

      <form onSubmit={handleSearch}>
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2 text-base">
              <Database className="h-5 w-5" />
              Search DRG Data
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-end gap-4">
              <div className="space-y-2">
                <Label htmlFor="fiscalYear">Fiscal Year</Label>
                <Input
                  id="fiscalYear"
                  type="number"
                  value={fiscalYear}
                  onChange={(e) =>
                    setFiscalYear(parseInt(e.target.value) || 2014)
                  }
                  min={2000}
                  max={2030}
                  className="w-32"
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

      {filtered && (
        <Card>
          <CardHeader>
            <div className="flex items-center justify-between">
              <CardTitle className="text-base">
                FY {fiscalYear} DRG Data
                <Badge variant="outline" className="ml-2">
                  {filtered.length} of {results?.length ?? 0} records
                </Badge>
              </CardTitle>
              <Input
                placeholder="Filter by DRG code or description..."
                value={searchTerm}
                onChange={(e) => handleFilter(e.target.value)}
                className="w-72"
              />
            </div>
          </CardHeader>
          <CardContent>
            <div className="max-h-[600px] overflow-auto rounded-md border">
              <Table>
                <TableHeader>
                  <TableRow>
                    <TableHead className="sticky top-0 bg-white">DRG</TableHead>
                    <TableHead className="sticky top-0 bg-white">
                      Description
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-right">
                      LTCH Weight
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-right">
                      LTCH Avg LOS
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-right">
                      IPPS Threshold
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-right">
                      IPPS Weight
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-right">
                      Geo Mean LOS
                    </TableHead>
                    <TableHead className="sticky top-0 bg-white text-center">
                      PAC
                    </TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {filtered.map((drg) => (
                    <TableRow key={drg.drgCode}>
                      <TableCell className="font-mono font-medium">
                        {drg.drgCode}
                      </TableCell>
                      <TableCell className="max-w-xs truncate text-sm">
                        {drg.ippsDescription ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-right font-mono">
                        {drg.ltchRelativeWeight?.toFixed(4) ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-right font-mono">
                        {drg.ltchAverageLos?.toFixed(1) ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-right font-mono">
                        {drg.ltchIppsThreshold?.toFixed(1) ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-right font-mono">
                        {drg.ippsDrgWeight?.toFixed(4) ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-right font-mono">
                        {drg.ippsGeometricMeanLos?.toFixed(1) ?? "N/A"}
                      </TableCell>
                      <TableCell className="text-center">
                        {drg.postAcuteCare === "Y" ? (
                          <Badge variant="default" className="text-xs">
                            Y
                          </Badge>
                        ) : (
                          <span className="text-zinc-400">N</span>
                        )}
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </div>
          </CardContent>
        </Card>
      )}
    </div>
  );
}
