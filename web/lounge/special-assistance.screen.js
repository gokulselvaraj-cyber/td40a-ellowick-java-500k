import { api } from "../platform/api.js";

/** SpecialAssistance form of the lounge screens. */
export function onSpecialAssistanceSubmit(form) {
  if (!form.serviceCode) return "serviceCode is required on a specialassistance";
  if (form.escortMin < 5 || form.escortMin > 120) return "escortMin must be 5 to 120";
  return api.post("/lounge/special-assistance/process", form.caseId);
}
