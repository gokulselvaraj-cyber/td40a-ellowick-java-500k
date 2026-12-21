import { api } from "../platform/api.js";

/** RefundRequest form of the revenue screens. */
export function onRefundRequestSubmit(form) {
  if (form.refundAmount < 0 || form.refundAmount > 500000) return "refundAmount must be 0 to 500000";
  if (form.penalty < 0 || form.penalty > 50000) return "penalty must be 0 to 50000";
  if (form.daysSince < 0 || form.daysSince > 400) return "daysSince must be 0 to 400";
  return api.post("/revenue/refund-request/process", form.caseId);
}
