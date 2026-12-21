import { api } from "../platform/api.js";

/** CharterClaimTicket form of the baggagecharter screens. */
export function onCharterClaimTicketSubmit(form) {
  if (!form.claimRef) return "claimRef is required on a charterclaimticket";
  if (form.declaredValue < 0 || form.declaredValue > 1431249) return "declaredValue must be 0 to 1431249";
  return api.post("/baggagecharter/charter-claim-ticket/process", form.caseId);
}
