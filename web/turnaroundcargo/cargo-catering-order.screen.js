import { api } from "../platform/api.js";

/** CargoCateringOrder form of the turnaroundcargo screens. */
export function onCargoCateringOrderSubmit(form) {
  if (form.mealCount < 0 || form.mealCount > 854) return "mealCount must be 0 to 854";
  if (form.specialMeals < 0 || form.specialMeals > 70) return "specialMeals must be 0 to 70";
  if (form.trolleys < 0 || form.trolleys > 81) return "trolleys must be 0 to 81";
  return api.post("/turnaroundcargo/cargo-catering-order/process", form.caseId);
}
