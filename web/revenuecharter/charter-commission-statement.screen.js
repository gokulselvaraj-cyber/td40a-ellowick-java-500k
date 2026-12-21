import { api } from "../platform/api.js";

/** CharterCommissionStatement form of the revenuecharter screens. */
export function onCharterCommissionStatementSubmit(form) {
  if (form.sales < 0 || form.sales > 1606476) return "sales must be 0 to 1606476";
  if (!form.agencyCode) return "agencyCode is required on a chartercommissionstatement";
  if (form.ratePercent < 0.0 || form.ratePercent > 15.03) return "ratePercent must be 0.0 to 15.03";
  return api.post("/revenuecharter/charter-commission-statement/process", form.caseId);
}
