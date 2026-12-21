import { api } from "../platform/api.js";

/** ComponentFit form of the maintenance screens. */
export function onComponentFitSubmit(form) {
  if (!form.partNo) return "partNo is required on a componentfit";
  if (form.cyclesUsed < 0 || form.cyclesUsed > 40000) return "cyclesUsed must be 0 to 40000";
  if (form.cycleLimit < 500 || form.cycleLimit > 60000) return "cycleLimit must be 500 to 60000";
  return api.post("/maintenance/component-fit/process", form.caseId);
}
