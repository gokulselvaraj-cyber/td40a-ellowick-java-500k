import { api } from "../platform/api.js";

/** AwardRedemption form of the loyalty screens. */
export function onAwardRedemptionSubmit(form) {
  if (form.milesSpent < 5000 || form.milesSpent > 300000) return "milesSpent must be 5000 to 300000";
  if (form.surchargeFee < 0 || form.surchargeFee > 40000) return "surchargeFee must be 0 to 40000";
  return api.post("/loyalty/award-redemption/process", form.caseId);
}
