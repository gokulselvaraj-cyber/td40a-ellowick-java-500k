import { api } from "../platform/api.js";

/** CargoDefectReport form of the maintenancecargo screens. */
export function onCargoDefectReportSubmit(form) {
  if (form.ataChapter < 5 || form.ataChapter > 114) return "ataChapter must be 5 to 114";
  if (form.recurrence < 0 || form.recurrence > 17) return "recurrence must be 0 to 17";
  return api.post("/maintenancecargo/cargo-defect-report/process", form.caseId);
}
