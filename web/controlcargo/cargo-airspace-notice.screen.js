import { api } from "../platform/api.js";

/** CargoAirspaceNotice form of the controlcargo screens. */
export function onCargoAirspaceNoticeSubmit(form) {
  if (!form.noticeNo) return "noticeNo is required on a cargoairspacenotice";
  if (form.radiusNm < 1 || form.radiusNm > 337) return "radiusNm must be 1 to 337";
  return api.post("/controlcargo/cargo-airspace-notice/process", form.caseId);
}
