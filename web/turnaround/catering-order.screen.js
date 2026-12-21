import { api } from "../platform/api.js";

/** CateringOrder form of the turnaround screens. */
export function onCateringOrderSubmit(form) {
  if (form.mealCount < 0 || form.mealCount > 500) return "mealCount must be 0 to 500";
  if (form.specialMeals < 0 || form.specialMeals > 40) return "specialMeals must be 0 to 40";
  if (form.trolleys < 0 || form.trolleys > 60) return "trolleys must be 0 to 60";
  return api.post("/turnaround/catering-order/process", form.caseId);
}
