import { api } from "../platform/api.js";

/** FlightPlan form of the control screens. */
export function onFlightPlanSubmit(form) {
  if (!form.routeCode) return "routeCode is required on a flightplan";
  if (form.alternates < 0 || form.alternates > 3) return "alternates must be 0 to 3";
  if (form.tripFuelKg < 500 || form.tripFuelKg > 150000) return "tripFuelKg must be 500 to 150000";
  return api.post("/control/flight-plan/process", form.caseId);
}
