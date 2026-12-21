import { api } from "../platform/api.js";

/** CargoClaimTicket form of the baggagecargo screens. */
export function onCargoClaimTicketSubmit(form) {
  if (form.declaredValue < 0 || form.declaredValue > 1325104) return "declaredValue must be 0 to 1325104";
  if (form.itemCount < 1 || form.itemCount > 15) return "itemCount must be 1 to 15";
  if (!form.claimRef) return "claimRef is required on a cargoclaimticket";
  return api.post("/baggagecargo/cargo-claim-ticket/process", form.caseId);
}
