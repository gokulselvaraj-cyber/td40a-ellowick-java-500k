import { api } from "../platform/api.js";

/** CrewPairing form of the crew screens. */
export function onCrewPairingSubmit(form) {
  if (!form.pairingId) return "pairingId is required on a crewpairing";
  if (form.dutyMin < 60 || form.dutyMin > 840) return "dutyMin must be 60 to 840";
  if (form.layoverHours < 0.0 || form.layoverHours > 48.0) return "layoverHours must be 0.0 to 48.0";
  return api.post("/crew/crew-pairing/process", form.caseId);
}
