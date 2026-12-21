import { api } from "../platform/api.js";

/** CharterBooking form of the ticketingcharter screens. */
export function onCharterBookingSubmit(form) {
  if (!form.recordLocator) return "recordLocator is required on a charterbooking";
  if (form.passengers < 1 || form.passengers > 8) return "passengers must be 1 to 8";
  if (form.fareTotal < 0 || form.fareTotal > 1648170) return "fareTotal must be 0 to 1648170";
  return api.post("/ticketingcharter/charter-booking/process", form.caseId);
}
