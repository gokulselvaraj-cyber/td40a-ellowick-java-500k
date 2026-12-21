import { api } from "../platform/api.js";

/** CargoUnaccompaniedMinor form of the loungecargo screens. */
export function onCargoUnaccompaniedMinorSubmit(form) {
  if (form.age < 5 || form.age > 13) return "age must be 5 to 13";
  if (!form.guardianPin) return "guardianPin is required on a cargounaccompaniedminor";
  return api.post("/loungecargo/cargo-unaccompanied-minor/process", form.caseId);
}
