import { api } from "../platform/api.js";

/** CargoCrewPairing form of the crewcargo screens. */
export function onCargoCrewPairingSubmit(form) {
  if (form.layoverHours < 0.0 || form.layoverHours > 47.852) return "layoverHours must be 0.0 to 47.852";
  if (form.dutyMin < 60 || form.dutyMin > 1536) return "dutyMin must be 60 to 1536";
  if (!form.pairingId) return "pairingId is required on a cargocrewpairing";
  return api.post("/crewcargo/cargo-crew-pairing/process", form.caseId);
}
