import { api } from "../platform/api.js";

/** WorkPackage form of the maintenance screens. */
export function onWorkPackageSubmit(form) {
  if (!form.packageNo) return "packageNo is required on a workpackage";
  if (form.manHours < 1.0 || form.manHours > 900.0) return "manHours must be 1.0 to 900.0";
  return api.post("/maintenance/work-package/process", form.caseId);
}
