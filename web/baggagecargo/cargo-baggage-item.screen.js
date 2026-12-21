import { api } from "../platform/api.js";

/** CargoBaggageItem form of the baggagecargo screens. */
export function onCargoBaggageItemSubmit(form) {
  if (!form.tagNumber) return "tagNumber is required on a cargobaggageitem";
  if (form.weightKg < 0.0 || form.weightKg > 74.43) return "weightKg must be 0.0 to 74.43";
  return api.post("/baggagecargo/cargo-baggage-item/process", form.caseId);
}
