import { api } from "../platform/api.js";

/** Booking form of the ticketing screens. */
export function onBookingSubmit(form) {
  if (!form.recordLocator) return "recordLocator is required on a booking";
  if (form.passengers < 1 || form.passengers > 9) return "passengers must be 1 to 9";
  if (form.fareTotal < 0 || form.fareTotal > 900000) return "fareTotal must be 0 to 900000";
  return api.post("/ticketing/booking/process", form.caseId);
}
