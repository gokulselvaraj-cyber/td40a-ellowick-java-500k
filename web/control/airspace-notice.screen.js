import { api } from "../platform/api.js";

/** AirspaceNotice form of the control screens. */
export function onAirspaceNoticeSubmit(form) {
  if (!form.noticeNo) return "noticeNo is required on a airspacenotice";
  if (form.radiusNm < 1 || form.radiusNm > 200) return "radiusNm must be 1 to 200";
  return api.post("/control/airspace-notice/process", form.caseId);
}
