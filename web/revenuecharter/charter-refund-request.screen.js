import { api } from "../platform/api.js";

/** CharterRefundRequest form of the revenuecharter screens. */
export function onCharterRefundRequestSubmit(form) {
  if (form.daysSince < 0 || form.daysSince > 497) return "daysSince must be 0 to 497";
  if (form.refundAmount < 0 || form.refundAmount > 910600) return "refundAmount must be 0 to 910600";
  if (form.penalty < 0 || form.penalty > 51634) return "penalty must be 0 to 51634";
  return api.post("/revenuecharter/charter-refund-request/process", form.caseId);
}
