import { api } from "../platform/api.js";

/** CharterContainer form of the baggagecharter screens. */
export function onCharterContainerSubmit(form) {
  if (!form.uldCode) return "uldCode is required on a chartercontainer";
  if (form.tareKg < 60 || form.tareKg > 1303) return "tareKg must be 60 to 1303";
  if (form.fillPercent < 0 || form.fillPercent > 111) return "fillPercent must be 0 to 111";
  return api.post("/baggagecharter/charter-container/process", form.caseId);
}
