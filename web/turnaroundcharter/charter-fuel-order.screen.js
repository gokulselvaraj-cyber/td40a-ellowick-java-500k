import { api } from "../platform/api.js";

/** CharterFuelOrder form of the turnaroundcharter screens. */
export function onCharterFuelOrderSubmit(form) {
  if (!form.truckId) return "truckId is required on a charterfuelorder";
  if (form.upliftLitres < 500 || form.upliftLitres > 79310) return "upliftLitres must be 500 to 79310";
  return api.post("/turnaroundcharter/charter-fuel-order/process", form.caseId);
}
