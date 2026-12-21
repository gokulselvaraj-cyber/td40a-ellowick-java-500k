import { api } from "../platform/api.js";

/** CharterDefectReport form of the maintenancecharter screens. */
export function onCharterDefectReportSubmit(form) {
  if (form.recurrence < 0 || form.recurrence > 14) return "recurrence must be 0 to 14";
  if (form.ataChapter < 5 || form.ataChapter > 130) return "ataChapter must be 5 to 130";
  if (form.severity < 1 || form.severity > 6) return "severity must be 1 to 6";
  return api.post("/maintenancecharter/charter-defect-report/process", form.caseId);
}
