import { api } from "../platform/api.js";

/** CargoComponentFit form of the maintenancecargo screens. */
export function onCargoComponentFitSubmit(form) {
  if (form.cycleLimit < 500 || form.cycleLimit > 84688) return "cycleLimit must be 500 to 84688";
  if (!form.partNo) return "partNo is required on a cargocomponentfit";
  return api.post("/maintenancecargo/cargo-component-fit/process", form.caseId);
}
