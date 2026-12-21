import { api } from "../platform/api.js";

/** CargoRotation form of the flightopscargo screens. */
export function onCargoRotationSubmit(form) {
  if (form.legCount < 1 || form.legCount > 10) return "legCount must be 1 to 10";
  if (!form.rotationId) return "rotationId is required on a cargorotation";
  return api.post("/flightopscargo/cargo-rotation/process", form.caseId);
}
