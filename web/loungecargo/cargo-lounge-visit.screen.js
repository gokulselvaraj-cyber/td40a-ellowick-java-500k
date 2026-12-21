import { api } from "../platform/api.js";

/** CargoLoungeVisit form of the loungecargo screens. */
export function onCargoLoungeVisitSubmit(form) {
  if (form.guestCount < 0 || form.guestCount > 5) return "guestCount must be 0 to 5";
  if (form.dwellMin < 5 || form.dwellMin > 329) return "dwellMin must be 5 to 329";
  return api.post("/loungecargo/cargo-lounge-visit/process", form.caseId);
}
