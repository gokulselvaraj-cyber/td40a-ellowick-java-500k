import { api } from "../platform/api.js";

/** FrequentFlyer form of the loyalty screens. */
export function onFrequentFlyerSubmit(form) {
  if (!form.memberNo) return "memberNo is required on a frequentflyer";
  if (form.milesBalance < 0 || form.milesBalance > 900000) return "milesBalance must be 0 to 900000";
  if (form.tierPoints < 0 || form.tierPoints > 60000) return "tierPoints must be 0 to 60000";
  return api.post("/loyalty/frequent-flyer/process", form.caseId);
}
