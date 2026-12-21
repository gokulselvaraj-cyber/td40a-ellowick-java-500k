import { api } from "../platform/api.js";

/** CargoTurnaroundTask form of the turnaroundcargo screens. */
export function onCargoTurnaroundTaskSubmit(form) {
  if (!form.taskCode) return "taskCode is required on a cargoturnaroundtask";
  if (form.targetMin < 2 || form.targetMin > 150) return "targetMin must be 2 to 150";
  return api.post("/turnaroundcargo/cargo-turnaround-task/process", form.caseId);
}
