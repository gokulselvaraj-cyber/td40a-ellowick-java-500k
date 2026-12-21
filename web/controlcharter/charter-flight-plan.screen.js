import { api } from "../platform/api.js";

/** CharterFlightPlan form of the controlcharter screens. */
export function onCharterFlightPlanSubmit(form) {
  if (form.alternates < 0 || form.alternates > 5) return "alternates must be 0 to 5";
  if (form.tripFuelKg < 500 || form.tripFuelKg > 253011) return "tripFuelKg must be 500 to 253011";
  if (!form.routeCode) return "routeCode is required on a charterflightplan";
  return api.post("/controlcharter/charter-flight-plan/process", form.caseId);
}
