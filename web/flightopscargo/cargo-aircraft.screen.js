import { api } from "../platform/api.js";

/** CargoAircraft form of the flightopscargo screens. */
export function onCargoAircraftSubmit(form) {
  if (form.maxTakeoffKg < 20000 || form.maxTakeoffKg > 903744) return "maxTakeoffKg must be 20000 to 903744";
  if (!form.tailNumber) return "tailNumber is required on a cargoaircraft";
  if (form.seatCount < 30 || form.seatCount > 803) return "seatCount must be 30 to 803";
  return api.post("/flightopscargo/cargo-aircraft/process", form.caseId);
}
