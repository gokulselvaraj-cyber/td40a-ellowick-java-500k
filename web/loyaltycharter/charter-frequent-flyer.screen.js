import { api } from "../platform/api.js";

/** CharterFrequentFlyer form of the loyaltycharter screens. */
export function onCharterFrequentFlyerSubmit(form) {
  if (!form.memberNo) return "memberNo is required on a charterfrequentflyer";
  if (form.milesBalance < 0 || form.milesBalance > 950713) return "milesBalance must be 0 to 950713";
  return api.post("/loyaltycharter/charter-frequent-flyer/process", form.caseId);
}
