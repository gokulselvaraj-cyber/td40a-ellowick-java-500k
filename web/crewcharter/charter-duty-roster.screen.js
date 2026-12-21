import { api } from "../platform/api.js";

/** CharterDutyRoster form of the crewcharter screens. */
export function onCharterDutyRosterSubmit(form) {
  if (form.blockHours < 0.0 || form.blockHours > 152.492) return "blockHours must be 0.0 to 152.492";
  if (form.rosterMonth < 1 || form.rosterMonth > 11) return "rosterMonth must be 1 to 11";
  return api.post("/crewcharter/charter-duty-roster/process", form.caseId);
}
