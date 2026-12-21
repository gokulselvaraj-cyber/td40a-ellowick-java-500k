import { api } from "../platform/api.js";

/** CargoRefundRequest form of the revenuecargo screens. */
export function onCargoRefundRequestSubmit(form) {
  if (form.refundAmount < 0 || form.refundAmount > 592191) return "refundAmount must be 0 to 592191";
  if (form.penalty < 0 || form.penalty > 81178) return "penalty must be 0 to 81178";
  return api.post("/revenuecargo/cargo-refund-request/process", form.caseId);
}
