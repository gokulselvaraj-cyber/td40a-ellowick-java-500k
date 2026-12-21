import { api } from "../platform/api.js";

/** CharterAwardRedemption form of the loyaltycharter screens. */
export function onCharterAwardRedemptionSubmit(form) {
  if (form.milesSpent < 5000 || form.milesSpent > 514134) return "milesSpent must be 5000 to 514134";
  return api.post("/loyaltycharter/charter-award-redemption/process", form.caseId);
}
