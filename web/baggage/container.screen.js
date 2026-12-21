import { api } from "../platform/api.js";

/** Container form of the baggage screens. */
export function onContainerSubmit(form) {
  if (!form.uldCode) return "uldCode is required on a container";
  if (form.tareKg < 60 || form.tareKg > 900) return "tareKg must be 60 to 900";
  if (form.fillPercent < 0 || form.fillPercent > 100) return "fillPercent must be 0 to 100";
  return api.post("/baggage/container/process", form.caseId);
}
