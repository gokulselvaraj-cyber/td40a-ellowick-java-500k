import { api } from "../platform/api.js";

/** WeatherBrief form of the control screens. */
export function onWeatherBriefSubmit(form) {
  if (form.visibilityM < 50 || form.visibilityM > 9999) return "visibilityM must be 50 to 9999";
  if (form.crosswindKt < 0 || form.crosswindKt > 55) return "crosswindKt must be 0 to 55";
  if (!form.station) return "station is required on a weatherbrief";
  return api.post("/control/weather-brief/process", form.caseId);
}
