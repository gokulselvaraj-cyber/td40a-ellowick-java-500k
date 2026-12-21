import { api } from "../platform/api.js";

/** CargoFrequentFlyer form of the loyaltycargo screens. */
export function onCargoFrequentFlyerSubmit(form) {
  if (form.milesBalance < 0 || form.milesBalance > 1528804) return "milesBalance must be 0 to 1528804";
  if (!form.memberNo) return "memberNo is required on a cargofrequentflyer";
  return api.post("/loyaltycargo/cargo-frequent-flyer/process", form.caseId);
}
