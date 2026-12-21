import { api } from "../platform/api.js";

/** RevenueCoupon form of the revenue screens. */
export function onRevenueCouponSubmit(form) {
  if (form.proratedAmount < 0 || form.proratedAmount > 400000) return "proratedAmount must be 0 to 400000";
  if (form.miles < 50 || form.miles > 9000) return "miles must be 50 to 9000";
  return api.post("/revenue/revenue-coupon/process", form.caseId);
}
