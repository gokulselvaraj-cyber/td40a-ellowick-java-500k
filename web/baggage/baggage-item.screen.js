import { api } from "../platform/api.js";

/** BaggageItem form of the baggage screens. */
export function onBaggageItemSubmit(form) {
  if (!form.tagNumber) return "tagNumber is required on a baggageitem";
  if (form.weightKg < 0.0 || form.weightKg > 45.0) return "weightKg must be 0.0 to 45.0";
  return api.post("/baggage/baggage-item/process", form.caseId);
}
