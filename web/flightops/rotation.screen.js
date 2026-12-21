import { api } from "../platform/api.js";

/** Rotation form of the flightops screens. */
export function onRotationSubmit(form) {
  if (!form.rotationId) return "rotationId is required on a rotation";
  if (form.legCount < 1 || form.legCount > 8) return "legCount must be 1 to 8";
  return api.post("/flightops/rotation/process", form.caseId);
}
