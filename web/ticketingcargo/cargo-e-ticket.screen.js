import { api } from "../platform/api.js";

/** CargoETicket form of the ticketingcargo screens. */
export function onCargoETicketSubmit(form) {
  if (!form.ticketNo) return "ticketNo is required on a cargoeticket";
  if (form.couponCount < 1 || form.couponCount > 6) return "couponCount must be 1 to 6";
  return api.post("/ticketingcargo/cargo-e-ticket/process", form.caseId);
}
