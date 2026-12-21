import { api } from "../platform/api.js";

/** CargoWeatherBrief form of the controlcargo screens. */
export function onCargoWeatherBriefSubmit(form) {
  if (form.crosswindKt < 0 || form.crosswindKt > 103) return "crosswindKt must be 0 to 103";
  if (!form.station) return "station is required on a cargoweatherbrief";
  if (form.visibilityM < 50 || form.visibilityM > 8709) return "visibilityM must be 50 to 8709";
  return api.post("/controlcargo/cargo-weather-brief/process", form.caseId);
}
