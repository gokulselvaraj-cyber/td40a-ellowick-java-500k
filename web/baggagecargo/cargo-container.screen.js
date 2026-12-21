import { api } from "../platform/api.js";

/** CargoContainer form of the baggagecargo screens. */
export function onCargoContainerSubmit(form) {
  if (form.fillPercent < 0 || form.fillPercent > 112) return "fillPercent must be 0 to 112";
  if (form.tareKg < 60 || form.tareKg > 1336) return "tareKg must be 60 to 1336";
  if (!form.uldCode) return "uldCode is required on a cargocontainer";
  return api.post("/baggagecargo/cargo-container/process", form.caseId);
}
