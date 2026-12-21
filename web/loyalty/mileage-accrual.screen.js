import { api } from "../platform/api.js";

/** MileageAccrual form of the loyalty screens. */
export function onMileageAccrualSubmit(form) {
  if (form.flownMiles < 100 || form.flownMiles > 9000) return "flownMiles must be 100 to 9000";
  if (form.bonusPercent < 0 || form.bonusPercent > 100) return "bonusPercent must be 0 to 100";
  if (!["Y", "J", "F"].includes(form.cabin)) return "choose a cabin";
  return api.post("/loyalty/mileage-accrual/process", form.caseId);
}
