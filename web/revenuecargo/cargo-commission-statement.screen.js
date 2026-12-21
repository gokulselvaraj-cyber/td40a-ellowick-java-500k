import { api } from "../platform/api.js";

/** CargoCommissionStatement form of the revenuecargo screens. */
export function onCargoCommissionStatementSubmit(form) {
  if (form.ratePercent < 0.0 || form.ratePercent > 20.095) return "ratePercent must be 0.0 to 20.095";
  if (!form.agencyCode) return "agencyCode is required on a cargocommissionstatement";
  return api.post("/revenuecargo/cargo-commission-statement/process", form.caseId);
}
