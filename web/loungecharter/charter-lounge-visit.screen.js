import { api } from "../platform/api.js";

/** CharterLoungeVisit form of the loungecharter screens. */
export function onCharterLoungeVisitSubmit(form) {
  if (form.dwellMin < 5 || form.dwellMin > 301) return "dwellMin must be 5 to 301";
  if (form.guestCount < 0 || form.guestCount > 5) return "guestCount must be 0 to 5";
  return api.post("/loungecharter/charter-lounge-visit/process", form.caseId);
}
