import { api } from "../platform/api.js";

/** DefectReport form of the maintenance screens. */
export function onDefectReportSubmit(form) {
  if (form.ataChapter < 5 || form.ataChapter > 80) return "ataChapter must be 5 to 80";
  if (form.severity < 1 || form.severity > 5) return "severity must be 1 to 5";
  if (form.recurrence < 0 || form.recurrence > 12) return "recurrence must be 0 to 12";
  return api.post("/maintenance/defect-report/process", form.caseId);
}
