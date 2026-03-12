import type {
  PricingRequest,
  PricingResponse,
  DrgLookupResponse,
  WageIndexLookupResponse,
} from "./types";

const API_BASE = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

async function request<T>(url: string, options?: RequestInit): Promise<T> {
  const res = await fetch(`${API_BASE}${url}`, {
    headers: { "Content-Type": "application/json" },
    ...options,
  });

  if (!res.ok) {
    if (res.status === 404) {
      throw new Error("Not found");
    }
    const text = await res.text();
    throw new Error(`API error ${res.status}: ${text}`);
  }

  return res.json() as Promise<T>;
}

export async function calculatePrice(
  req: PricingRequest
): Promise<PricingResponse> {
  return request<PricingResponse>("/api/v1/price", {
    method: "POST",
    body: JSON.stringify(req),
  });
}

export async function lookupDrg(
  fiscalYear: number
): Promise<DrgLookupResponse[]> {
  return request<DrgLookupResponse[]>(`/api/v1/drg/${fiscalYear}`);
}

export async function lookupWageIndex(
  cbsa: string
): Promise<WageIndexLookupResponse> {
  return request<WageIndexLookupResponse>(`/api/v1/wage-index/${cbsa}`);
}
