import { api } from "../platform/api.js";

/** CargoAwardRedemption form of the loyaltycargo screens. */
export function onCargoAwardRedemptionSubmit(form) {
  if (form.surchargeFee < 0 || form.surchargeFee > 73190) return "surchargeFee must be 0 to 73190";
  return api.post("/loyaltycargo/cargo-award-redemption/process", form.caseId);
}
