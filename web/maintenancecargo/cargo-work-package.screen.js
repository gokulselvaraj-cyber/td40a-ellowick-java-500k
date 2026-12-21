import { api } from "../platform/api.js";

/** CargoWorkPackage form of the maintenancecargo screens. */
export function onCargoWorkPackageSubmit(form) {
  if (!form.packageNo) return "packageNo is required on a cargoworkpackage";
  if (form.manHours < 1.0 || form.manHours > 1197.845) return "manHours must be 1.0 to 1197.845";
  return api.post("/maintenancecargo/cargo-work-package/process", form.caseId);
}
