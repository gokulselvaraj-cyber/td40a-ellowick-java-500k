import { api } from "../platform/api.js";

/** CargoFlight form of the flightopscargo screens. */
export function onCargoFlightSubmit(form) {
  if (!form.flightNo) return "flightNo is required on a cargoflight";
  if (form.plannedBlockMin < 20 || form.plannedBlockMin > 668) return "plannedBlockMin must be 20 to 668";
  if (!["Y", "J", "F"].includes(form.fareClass)) return "choose a fareClass";
  if (form.paxCount < 0 || form.paxCount > 262) return "paxCount must be 0 to 262";
  return api.post("/flightopscargo/cargo-flight/process", form.caseId);
}
