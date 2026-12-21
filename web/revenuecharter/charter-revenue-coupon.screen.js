import { api } from "../platform/api.js";

/** CharterRevenueCoupon form of the revenuecharter screens. */
export function onCharterRevenueCouponSubmit(form) {
  if (form.proratedAmount < 0 || form.proratedAmount > 262696) return "proratedAmount must be 0 to 262696";
  if (form.miles < 50 || form.miles > 6271) return "miles must be 50 to 6271";
  return api.post("/revenuecharter/charter-revenue-coupon/process", form.caseId);
}
