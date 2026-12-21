import { api } from "../platform/api.js";

/** UnaccompaniedMinor form of the lounge screens. */
export function onUnaccompaniedMinorSubmit(form) {
  if (form.age < 5 || form.age > 14) return "age must be 5 to 14";
  if (form.fee < 0 || form.fee > 15000) return "fee must be 0 to 15000";
  if (!form.guardianPin) return "guardianPin is required on a unaccompaniedminor";
  return api.post("/lounge/unaccompanied-minor/process", form.caseId);
}
