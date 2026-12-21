import { api } from "../platform/api.js";

/** CharterETicket form of the ticketingcharter screens. */
export function onCharterETicketSubmit(form) {
  if (!form.ticketNo) return "ticketNo is required on a chartereticket";
  if (form.couponCount < 1 || form.couponCount > 6) return "couponCount must be 1 to 6";
  return api.post("/ticketingcharter/charter-e-ticket/process", form.caseId);
}
