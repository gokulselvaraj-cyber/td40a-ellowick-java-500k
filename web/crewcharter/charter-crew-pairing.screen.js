import { api } from "../platform/api.js";

/** CharterCrewPairing form of the crewcharter screens. */
export function onCharterCrewPairingSubmit(form) {
  if (form.layoverHours < 0.0 || form.layoverHours > 30.328) return "layoverHours must be 0.0 to 30.328";
  if (form.dutyMin < 60 || form.dutyMin > 1406) return "dutyMin must be 60 to 1406";
  if (!form.pairingId) return "pairingId is required on a chartercrewpairing";
  return api.post("/crewcharter/charter-crew-pairing/process", form.caseId);
}
