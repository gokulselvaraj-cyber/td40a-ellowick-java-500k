import { api } from "../platform/api.js";

/** CharterWorkPackage form of the maintenancecharter screens. */
export function onCharterWorkPackageSubmit(form) {
  if (form.manHours < 1.0 || form.manHours > 1339.767) return "manHours must be 1.0 to 1339.767";
  if (!form.packageNo) return "packageNo is required on a charterworkpackage";
  return api.post("/maintenancecharter/charter-work-package/process", form.caseId);
}
