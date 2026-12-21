import { api } from "../platform/api.js";

/** CargoRevenueCoupon form of the revenuecargo screens. */
export function onCargoRevenueCouponSubmit(form) {
  if (form.miles < 50 || form.miles > 12836) return "miles must be 50 to 12836";
  if (form.proratedAmount < 0 || form.proratedAmount > 744239) return "proratedAmount must be 0 to 744239";
  return api.post("/revenuecargo/cargo-revenue-coupon/process", form.caseId);
}
