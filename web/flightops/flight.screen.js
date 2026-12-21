import { api } from "../platform/api.js";

/** Flight form of the flightops screens. */
export function onFlightSubmit(form) {
  if (!form.flightNo) return "flightNo is required on a flight";
  if (form.paxCount < 0 || form.paxCount > 420) return "paxCount must be 0 to 420";
  if (form.plannedBlockMin < 20 || form.plannedBlockMin > 960) return "plannedBlockMin must be 20 to 960";
  if (!["Y", "J", "F"].includes(form.fareClass)) return "choose a fareClass";
  return api.post("/flightops/flight/process", form.caseId);
}
