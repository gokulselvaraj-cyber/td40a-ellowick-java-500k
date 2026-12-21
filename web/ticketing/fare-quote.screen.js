import { api } from "../platform/api.js";

/** FareQuote form of the ticketing screens. */
export function onFareQuoteSubmit(form) {
  if (form.baseFare < 1000 || form.baseFare > 500000) return "baseFare must be 1000 to 500000";
  if (form.taxPercent < 0 || form.taxPercent > 40) return "taxPercent must be 0 to 40";
  if (form.advanceDays < 0 || form.advanceDays > 330) return "advanceDays must be 0 to 330";
  return api.post("/ticketing/fare-quote/process", form.caseId);
}
