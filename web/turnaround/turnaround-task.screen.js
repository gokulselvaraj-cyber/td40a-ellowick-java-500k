import { api } from "../platform/api.js";

/** TurnaroundTask form of the turnaround screens. */
export function onTurnaroundTaskSubmit(form) {
  if (!form.taskCode) return "taskCode is required on a turnaroundtask";
  if (form.targetMin < 2 || form.targetMin > 120) return "targetMin must be 2 to 120";
  if (form.crewNeeded < 1 || form.crewNeeded > 9) return "crewNeeded must be 1 to 9";
  return api.post("/turnaround/turnaround-task/process", form.caseId);
}
