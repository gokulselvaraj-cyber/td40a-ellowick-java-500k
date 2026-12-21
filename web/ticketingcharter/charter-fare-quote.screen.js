import { api } from "../platform/api.js";

/** CharterFareQuote form of the ticketingcharter screens. */
export function onCharterFareQuoteSubmit(form) {
  if (form.taxPercent < 0 || form.taxPercent > 72) return "taxPercent must be 0 to 72";
  if (form.baseFare < 1000 || form.baseFare > 600914) return "baseFare must be 1000 to 600914";
  return api.post("/ticketingcharter/charter-fare-quote/process", form.caseId);
}
