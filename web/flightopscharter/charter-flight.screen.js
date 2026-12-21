import { api } from "../platform/api.js";

/** CharterFlight form of the flightopscharter screens. */
export function onCharterFlightSubmit(form) {
  if (form.plannedBlockMin < 20 || form.plannedBlockMin > 957) return "plannedBlockMin must be 20 to 957";
  if (!["Y", "J", "F"].includes(form.fareClass)) return "choose a fareClass";
  if (form.paxCount < 0 || form.paxCount > 284) return "paxCount must be 0 to 284";
  if (!form.flightNo) return "flightNo is required on a charterflight";
  return api.post("/flightopscharter/charter-flight/process", form.caseId);
}
