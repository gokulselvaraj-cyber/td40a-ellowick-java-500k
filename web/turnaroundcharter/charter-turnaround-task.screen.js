import { api } from "../platform/api.js";

/** CharterTurnaroundTask form of the turnaroundcharter screens. */
export function onCharterTurnaroundTaskSubmit(form) {
  if (form.crewNeeded < 1 || form.crewNeeded > 15) return "crewNeeded must be 1 to 15";
  if (form.targetMin < 2 || form.targetMin > 115) return "targetMin must be 2 to 115";
  if (!form.taskCode) return "taskCode is required on a charterturnaroundtask";
  return api.post("/turnaroundcharter/charter-turnaround-task/process", form.caseId);
}
