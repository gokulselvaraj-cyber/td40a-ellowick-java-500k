import { api } from "../platform/api.js";

/** Aircraft form of the flightops screens. */
export function onAircraftSubmit(form) {
  if (!form.tailNumber) return "tailNumber is required on a aircraft";
  if (form.maxTakeoffKg < 20000 || form.maxTakeoffKg > 560000) return "maxTakeoffKg must be 20000 to 560000";
  if (form.seatCount < 30 || form.seatCount > 520) return "seatCount must be 30 to 520";
  return api.post("/flightops/aircraft/process", form.caseId);
}
