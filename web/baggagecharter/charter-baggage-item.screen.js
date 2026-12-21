import { api } from "../platform/api.js";

/** CharterBaggageItem form of the baggagecharter screens. */
export function onCharterBaggageItemSubmit(form) {
  if (form.weightKg < 0.0 || form.weightKg > 80.952) return "weightKg must be 0.0 to 80.952";
  if (!form.tagNumber) return "tagNumber is required on a charterbaggageitem";
  return api.post("/baggagecharter/charter-baggage-item/process", form.caseId);
}
