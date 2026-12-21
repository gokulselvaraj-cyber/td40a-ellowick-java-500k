import { api } from "../platform/api.js";

/** CargoCrewMember form of the crewcargo screens. */
export function onCargoCrewMemberSubmit(form) {
  if (!form.employeeNo) return "employeeNo is required on a cargocrewmember";
  if (form.seniority < 0 || form.seniority > 55) return "seniority must be 0 to 55";
  return api.post("/crewcargo/cargo-crew-member/process", form.caseId);
}
