import { api } from "../platform/api.js";

/** CharterCateringOrder form of the turnaroundcharter screens. */
export function onCharterCateringOrderSubmit(form) {
  if (form.mealCount < 0 || form.mealCount > 411) return "mealCount must be 0 to 411";
  if (form.trolleys < 0 || form.trolleys > 63) return "trolleys must be 0 to 63";
  if (form.specialMeals < 0 || form.specialMeals > 24) return "specialMeals must be 0 to 24";
  return api.post("/turnaroundcharter/charter-catering-order/process", form.caseId);
}
