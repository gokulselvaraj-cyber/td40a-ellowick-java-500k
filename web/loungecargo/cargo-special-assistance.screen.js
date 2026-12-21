import { api } from "../platform/api.js";

/** CargoSpecialAssistance form of the loungecargo screens. */
export function onCargoSpecialAssistanceSubmit(form) {
  if (!form.serviceCode) return "serviceCode is required on a cargospecialassistance";
  if (form.escortMin < 5 || form.escortMin > 120) return "escortMin must be 5 to 120";
  return api.post("/loungecargo/cargo-special-assistance/process", form.caseId);
}
