import { api } from "../platform/api.js";

/** DutyRoster form of the crew screens. */
export function onDutyRosterSubmit(form) {
  if (form.rosterMonth < 1 || form.rosterMonth > 12) return "rosterMonth must be 1 to 12";
  if (form.blockHours < 0.0 || form.blockHours > 110.0) return "blockHours must be 0.0 to 110.0";
  if (form.reserveDays < 0 || form.reserveDays > 12) return "reserveDays must be 0 to 12";
  return api.post("/crew/duty-roster/process", form.caseId);
}
