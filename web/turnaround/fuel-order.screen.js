import { api } from "../platform/api.js";

/** FuelOrder form of the turnaround screens. */
export function onFuelOrderSubmit(form) {
  if (form.upliftLitres < 500 || form.upliftLitres > 90000) return "upliftLitres must be 500 to 90000";
  if (form.density < 0.7 || form.density > 0.9) return "density must be 0.7 to 0.9";
  if (!form.truckId) return "truckId is required on a fuelorder";
  return api.post("/turnaround/fuel-order/process", form.caseId);
}
