import { api } from "../platform/api.js";

/** CrewMember form of the crew screens. */
export function onCrewMemberSubmit(form) {
  if (!form.employeeNo) return "employeeNo is required on a crewmember";
  if (form.seniority < 0 || form.seniority > 45) return "seniority must be 0 to 45";
  return api.post("/crew/crew-member/process", form.caseId);
}
