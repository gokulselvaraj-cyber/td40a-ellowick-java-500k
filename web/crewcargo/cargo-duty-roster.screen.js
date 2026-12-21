import { api } from "../platform/api.js";

/** CargoDutyRoster form of the crewcargo screens. */
export function onCargoDutyRosterSubmit(form) {
  if (form.rosterMonth < 1 || form.rosterMonth > 12) return "rosterMonth must be 1 to 12";
  if (form.blockHours < 0.0 || form.blockHours > 132.952) return "blockHours must be 0.0 to 132.952";
  return api.post("/crewcargo/cargo-duty-roster/process", form.caseId);
}
