import { api } from "../platform/api.js";

/** CargoFareQuote form of the ticketingcargo screens. */
export function onCargoFareQuoteSubmit(form) {
  if (form.taxPercent < 0 || form.taxPercent > 58) return "taxPercent must be 0 to 58";
  if (form.baseFare < 1000 || form.baseFare > 424465) return "baseFare must be 1000 to 424465";
  return api.post("/ticketingcargo/cargo-fare-quote/process", form.caseId);
}
