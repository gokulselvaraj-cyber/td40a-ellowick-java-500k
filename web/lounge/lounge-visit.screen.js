import { api } from "../platform/api.js";

/** LoungeVisit form of the lounge screens. */
export function onLoungeVisitSubmit(form) {
  if (form.guestCount < 0 || form.guestCount > 4) return "guestCount must be 0 to 4";
  if (form.dwellMin < 5 || form.dwellMin > 480) return "dwellMin must be 5 to 480";
  return api.post("/lounge/lounge-visit/process", form.caseId);
}
