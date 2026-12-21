import { api } from "../platform/api.js";

/** ETicket form of the ticketing screens. */
export function onETicketSubmit(form) {
  if (!form.ticketNo) return "ticketNo is required on a eticket";
  if (form.couponCount < 1 || form.couponCount > 4) return "couponCount must be 1 to 4";
  return api.post("/ticketing/e-ticket/process", form.caseId);
}
