import { api } from "../platform/api.js";

/** CommissionStatement form of the revenue screens. */
export function onCommissionStatementSubmit(form) {
  if (!form.agencyCode) return "agencyCode is required on a commissionstatement";
  if (form.ratePercent < 0.0 || form.ratePercent > 12.0) return "ratePercent must be 0.0 to 12.0";
  if (form.sales < 0 || form.sales > 900000) return "sales must be 0 to 900000";
  return api.post("/revenue/commission-statement/process", form.caseId);
}
