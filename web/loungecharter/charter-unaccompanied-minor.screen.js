import { api } from "../platform/api.js";

/** CharterUnaccompaniedMinor form of the loungecharter screens. */
export function onCharterUnaccompaniedMinorSubmit(form) {
  if (form.fee < 0 || form.fee > 15269) return "fee must be 0 to 15269";
  if (form.age < 5 || form.age > 12) return "age must be 5 to 12";
  if (!form.guardianPin) return "guardianPin is required on a charterunaccompaniedminor";
  return api.post("/loungecharter/charter-unaccompanied-minor/process", form.caseId);
}
