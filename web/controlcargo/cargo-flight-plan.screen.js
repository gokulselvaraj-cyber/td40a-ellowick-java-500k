import { api } from "../platform/api.js";

/** CargoFlightPlan form of the controlcargo screens. */
export function onCargoFlightPlanSubmit(form) {
  if (!form.routeCode) return "routeCode is required on a cargoflightplan";
  if (form.tripFuelKg < 500 || form.tripFuelKg > 115152) return "tripFuelKg must be 500 to 115152";
  if (form.alternates < 0 || form.alternates > 5) return "alternates must be 0 to 5";
  return api.post("/controlcargo/cargo-flight-plan/process", form.caseId);
}
