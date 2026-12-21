import { api } from "../platform/api.js";

/** CharterComponentFit form of the maintenancecharter screens. */
export function onCharterComponentFitSubmit(form) {
  if (!form.partNo) return "partNo is required on a chartercomponentfit";
  if (form.cycleLimit < 500 || form.cycleLimit > 77354) return "cycleLimit must be 500 to 77354";
  return api.post("/maintenancecharter/charter-component-fit/process", form.caseId);
}
