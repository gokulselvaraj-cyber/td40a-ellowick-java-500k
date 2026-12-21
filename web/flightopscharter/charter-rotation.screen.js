import { api } from "../platform/api.js";

/** CharterRotation form of the flightopscharter screens. */
export function onCharterRotationSubmit(form) {
  if (form.legCount < 1 || form.legCount > 13) return "legCount must be 1 to 13";
  if (!form.rotationId) return "rotationId is required on a charterrotation";
  return api.post("/flightopscharter/charter-rotation/process", form.caseId);
}
