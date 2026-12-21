import { api } from "../platform/api.js";

/** CharterWeatherBrief form of the controlcharter screens. */
export function onCharterWeatherBriefSubmit(form) {
  if (form.crosswindKt < 0 || form.crosswindKt > 103) return "crosswindKt must be 0 to 103";
  if (form.visibilityM < 50 || form.visibilityM > 15733) return "visibilityM must be 50 to 15733";
  if (!form.station) return "station is required on a charterweatherbrief";
  return api.post("/controlcharter/charter-weather-brief/process", form.caseId);
}
