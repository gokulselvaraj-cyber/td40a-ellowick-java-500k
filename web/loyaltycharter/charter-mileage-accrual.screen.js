import { api } from "../platform/api.js";

/** CharterMileageAccrual form of the loyaltycharter screens. */
export function onCharterMileageAccrualSubmit(form) {
  if (form.flownMiles < 100 || form.flownMiles > 16045) return "flownMiles must be 100 to 16045";
  if (form.bonusPercent < 0 || form.bonusPercent > 108) return "bonusPercent must be 0 to 108";
  if (!["Y", "J", "F"].includes(form.cabin)) return "choose a cabin";
  return api.post("/loyaltycharter/charter-mileage-accrual/process", form.caseId);
}
