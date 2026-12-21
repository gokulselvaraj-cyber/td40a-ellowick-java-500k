import { api } from "../platform/api.js";

/** CharterAirspaceNotice form of the controlcharter screens. */
export function onCharterAirspaceNoticeSubmit(form) {
  if (!form.noticeNo) return "noticeNo is required on a charterairspacenotice";
  return api.post("/controlcharter/charter-airspace-notice/process", form.caseId);
}
