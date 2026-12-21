import { api } from "../platform/api.js";

/** CargoBooking form of the ticketingcargo screens. */
export function onCargoBookingSubmit(form) {
  if (!form.recordLocator) return "recordLocator is required on a cargobooking";
  if (form.passengers < 1 || form.passengers > 15) return "passengers must be 1 to 15";
  return api.post("/ticketingcargo/cargo-booking/process", form.caseId);
}
