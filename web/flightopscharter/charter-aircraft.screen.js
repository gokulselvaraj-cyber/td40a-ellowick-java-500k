import { api } from "../platform/api.js";

/** CharterAircraft form of the flightopscharter screens. */
export function onCharterAircraftSubmit(form) {
  if (form.seatCount < 30 || form.seatCount > 326) return "seatCount must be 30 to 326";
  if (!form.tailNumber) return "tailNumber is required on a charteraircraft";
  if (form.maxTakeoffKg < 20000 || form.maxTakeoffKg > 486543) return "maxTakeoffKg must be 20000 to 486543";
  return api.post("/flightopscharter/charter-aircraft/process", form.caseId);
}
