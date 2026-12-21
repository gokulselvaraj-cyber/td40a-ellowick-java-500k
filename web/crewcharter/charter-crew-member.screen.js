import { api } from "../platform/api.js";

/** CharterCrewMember form of the crewcharter screens. */
export function onCharterCrewMemberSubmit(form) {
  if (!form.employeeNo) return "employeeNo is required on a chartercrewmember";
  if (form.seniority < 0 || form.seniority > 72) return "seniority must be 0 to 72";
  return api.post("/crewcharter/charter-crew-member/process", form.caseId);
}
