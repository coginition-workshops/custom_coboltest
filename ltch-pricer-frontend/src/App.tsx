import { useState } from "react";
import { PricingPage } from "@/pages/PricingPage";
import { DrgLookupPage } from "@/pages/DrgLookupPage";
import { WageIndexPage } from "@/pages/WageIndexPage";
import { Tabs, TabsList, TabsTrigger } from "@/components/ui/tabs";
import { Calculator, Database, MapPin } from "lucide-react";

type Page = "pricing" | "drg" | "wageindex";

function App() {
  const [page, setPage] = useState<Page>("pricing");

  return (
    <div className="min-h-screen bg-zinc-50">
      {/* Header */}
      <header className="border-b bg-white shadow-sm">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex items-center justify-between h-16">
            <div className="flex items-center gap-3">
              <div className="bg-zinc-900 text-white rounded-lg p-2">
                <Calculator className="h-5 w-5" />
              </div>
              <div>
                <h1 className="text-lg font-bold tracking-tight">
                  LTCH PPS Pricer
                </h1>
                <p className="text-xs text-zinc-500">
                  Long-Term Care Hospital Prospective Payment System
                </p>
              </div>
            </div>
            <Tabs
              value={page}
              onValueChange={(v) => setPage(v as Page)}
            >
              <TabsList>
                <TabsTrigger value="pricing" className="gap-1.5">
                  <Calculator className="h-4 w-4" />
                  <span className="hidden sm:inline">Pricing</span>
                </TabsTrigger>
                <TabsTrigger value="drg" className="gap-1.5">
                  <Database className="h-4 w-4" />
                  <span className="hidden sm:inline">DRG Lookup</span>
                </TabsTrigger>
                <TabsTrigger value="wageindex" className="gap-1.5">
                  <MapPin className="h-4 w-4" />
                  <span className="hidden sm:inline">Wage Index</span>
                </TabsTrigger>
              </TabsList>
            </Tabs>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
        {page === "pricing" && <PricingPage />}
        {page === "drg" && <DrgLookupPage />}
        {page === "wageindex" && <WageIndexPage />}
      </main>

      {/* Footer */}
      <footer className="border-t bg-white mt-auto">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-4">
          <p className="text-xs text-zinc-400 text-center">
            LTCH PPS Pricer v14.1 &middot; CMS FY2014 Reference Data &middot;
            Development/Testing Only
          </p>
        </div>
      </footer>
    </div>
  );
}

export default App;
