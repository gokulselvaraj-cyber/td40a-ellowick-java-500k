import { api } from "../platform/api.js";

/** CargoMileageAccrual form of the loyaltycargo screens. */
export function onCargoMileageAccrualSubmit(form) {
  if (!["Y", "J", "F"].includes(form.cabin)) return "choose a cabin";
  if (form.flownMiles < 100 || form.flownMiles > 13971) return "flownMiles must be 100 to 13971";
  return api.post("/loyaltycargo/cargo-mileage-accrual/process", form.caseId);
}
