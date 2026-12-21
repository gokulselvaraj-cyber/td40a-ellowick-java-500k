import { api } from "../platform/api.js";

/** ClaimTicket form of the baggage screens. */
export function onClaimTicketSubmit(form) {
  if (!form.claimRef) return "claimRef is required on a claimticket";
  if (form.itemCount < 1 || form.itemCount > 12) return "itemCount must be 1 to 12";
  if (form.declaredValue < 0 || form.declaredValue > 900000) return "declaredValue must be 0 to 900000";
  return api.post("/baggage/claim-ticket/process", form.caseId);
}
