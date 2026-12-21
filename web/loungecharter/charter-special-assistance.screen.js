import { api } from "../platform/api.js";

/** CharterSpecialAssistance form of the loungecharter screens. */
export function onCharterSpecialAssistanceSubmit(form) {
  if (!form.serviceCode) return "serviceCode is required on a charterspecialassistance";
  if (form.escortMin < 5 || form.escortMin > 210) return "escortMin must be 5 to 210";
  return api.post("/loungecharter/charter-special-assistance/process", form.caseId);
}
