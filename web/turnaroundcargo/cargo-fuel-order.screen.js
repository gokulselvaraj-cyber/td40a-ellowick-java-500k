import { api } from "../platform/api.js";

/** CargoFuelOrder form of the turnaroundcargo screens. */
export function onCargoFuelOrderSubmit(form) {
  if (form.upliftLitres < 500 || form.upliftLitres > 113077) return "upliftLitres must be 500 to 113077";
  if (!form.truckId) return "truckId is required on a cargofuelorder";
  if (form.density < 0.7 || form.density > 0.833) return "density must be 0.7 to 0.833";
  return api.post("/turnaroundcargo/cargo-fuel-order/process", form.caseId);
}
