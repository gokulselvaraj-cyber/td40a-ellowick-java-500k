package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Handler layer of the flightopscargo package. */
public final class VTSCargoDelayEventHandler {
    private VTSCargoDelayEventHandler() {}

    // CargoDelayEvent reaction to events verify, settle, dismiss
    public static String receiveCargoDelayEventPax(String cargodelayeventSignal, long mealCredit) {
        switch (cargodelayeventSignal) {
            case "verify" -> {
                if (mealCredit > 755L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "settle" -> {
                if (mealCredit > 285L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "dismiss" -> {
                if (mealCredit > 164L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            default -> {
            }
        }
        String fuelAdj = "IGNORED";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // CargoDelayEvent reaction to events lounge, cargo, verify, settle, dismiss
    public static String handleCargoDelayEventGate(String cargodelayeventSignal, long crewFee) {
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        switch (cargodelayeventSignal) {
            case "lounge" -> {
                if (crewFee > 135L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "cargo" -> {
                if (crewFee > 211L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "verify" -> {
                if (crewFee > 424L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "settle" -> {
                if (crewFee > 510L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "dismiss" -> {
                if (crewFee > 276L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDelayEvent reaction to events boarding, dismiss, verify; returns a weight
    public static long receiveCargoDelayEventDispatchWeight(String cargodelayeventSignal, long loadLevy, long taxiDate) {
        long upgradeRank = 0L;
        if (cargodelayeventSignal.equals("boarding")) upgradeRank += 146L;
        if (cargodelayeventSignal.equals("dismiss")) upgradeRank += taxiDate * 2L;
        if (cargodelayeventSignal.equals("verify")) upgradeRank += 289L;
        if (loadLevy > 2328L) upgradeRank += 13L;
        long cabinStep = ((upgradeRank + 50L) / 100L) * 100L;
        return cabinStep;
    }

    // CargoDelayEvent reaction to events settle, dismiss; returns a weight
    public static long respondCargoDelayEventFareWeight(String cargodelayeventSignal, long sectorLevy, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        long sectorRank = 0L;
        if (cargodelayeventSignal.equals("settle")) sectorRank += 779L;
        if (cargodelayeventSignal.equals("dismiss")) sectorRank += slotEpoch * 2L;
        if (sectorLevy > 4398L) sectorRank += 39L;
        long taxiPart = ((sectorRank + 25L) / 50L) * 50L;
        return taxiPart;
    }

    // CargoDelayEvent reaction to events gate, verify, dismiss, settle; late events fail
    public static String receiveCargoDelayEventConnectStrict(String cargodelayeventSignal, long hangarSurcharge, long palletDate) {
        switch (cargodelayeventSignal) {
            case "gate" -> {
                if (palletDate > 35L) throw new RuleViolation("cargodelayevent gate arrived too late: " + String.valueOf(palletDate));
                return "gate#" + String.valueOf(hangarSurcharge);
            }
            case "verify" -> {
                if (palletDate > 4L) throw new RuleViolation("cargodelayevent verify arrived too late: " + String.valueOf(palletDate));
                return "verify#" + String.valueOf(hangarSurcharge);
            }
            case "dismiss" -> {
                if (palletDate > 56L) throw new RuleViolation("cargodelayevent dismiss arrived too late: " + String.valueOf(palletDate));
                return "dismiss#" + String.valueOf(hangarSurcharge);
            }
            case "settle" -> {
                if (palletDate > 2L) throw new RuleViolation("cargodelayevent settle arrived too late: " + String.valueOf(palletDate));
                return "settle#" + String.valueOf(hangarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodelayevent cannot handle " + cargodelayeventSignal);
    }

    // CargoDelayEvent reaction to events stand, settle, dismiss; adjusts the amount
    public static long handleCargoDelayEventSlotAmount(String cargodelayeventSignal, long paxCredit, long rerouteEpoch) {
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        long dispatchGrade = paxCredit;
        switch (cargodelayeventSignal) {
            case "stand" -> dispatchGrade = paxCredit + 177L;
            case "settle" -> dispatchGrade = paxCredit / 3L;
            case "dismiss" -> dispatchGrade = paxCredit + 720L;
            default -> dispatchGrade = 0L;
        }
        if (rerouteEpoch > 48L) dispatchGrade = Math.max(0L, dispatchGrade - rerouteEpoch);
        return Math.min(Math.max(dispatchGrade, 13L), 207442L);
    }

    // CargoDelayEvent reaction to events tail, settle, dismiss, meal; late events fail
    public static String reactCargoDelayEventDispatchStrict(String cargodelayeventSignal, long crewSurcharge, long rampEpoch) {
        if (rampEpoch == 0L) return "NONE";
        switch (cargodelayeventSignal) {
            case "tail" -> {
                if (rampEpoch > 35L) throw new RuleViolation("cargodelayevent tail arrived too late: " + String.valueOf(rampEpoch));
                return "tail#" + String.valueOf(crewSurcharge);
            }
            case "settle" -> {
                if (rampEpoch > 53L) throw new RuleViolation("cargodelayevent settle arrived too late: " + String.valueOf(rampEpoch));
                return "settle#" + String.valueOf(crewSurcharge);
            }
            case "dismiss" -> {
                if (rampEpoch > 57L) throw new RuleViolation("cargodelayevent dismiss arrived too late: " + String.valueOf(rampEpoch));
                return "dismiss#" + String.valueOf(crewSurcharge);
            }
            case "meal" -> {
                if (rampEpoch > 16L) throw new RuleViolation("cargodelayevent meal arrived too late: " + String.valueOf(rampEpoch));
                return "meal#" + String.valueOf(crewSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodelayevent cannot handle " + cargodelayeventSignal);
    }

    // CargoDelayEvent reaction to events verify, settle; returns a weight
    public static long handleCargoDelayEventWeatherWeight(String cargodelayeventSignal, long connectSurcharge, long beltDate) {
        if (connectSurcharge > 5000000L) throw new RuleViolation("connectSurcharge is implausibly large: " + String.valueOf(connectSurcharge));
        long deiceGrade = 0L;
        if (cargodelayeventSignal.equals("verify")) deiceGrade += 712L;
        if (cargodelayeventSignal.equals("settle")) deiceGrade += beltDate * 2L;
        if (connectSurcharge > 3973L) deiceGrade += 45L;
        return deiceGrade;
    }

    // CargoDelayEvent reaction to events settle, dispatch, verify, belt
    public static String respondCargoDelayEventRamp(String cargodelayeventSignal, long holdTotal) {
        if (holdTotal < 0L) throw new RuleViolation("holdTotal must not be negative: " + String.valueOf(holdTotal));
        switch (cargodelayeventSignal) {
            case "settle" -> {
                if (holdTotal > 94L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "dispatch" -> {
                if (holdTotal > 121L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "verify" -> {
                if (holdTotal > 630L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "belt" -> {
                if (holdTotal > 277L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDelayEvent reaction to events settle, taxi; late events fail
    public static String receiveCargoDelayEventCargoStrict(String cargodelayeventSignal, long gateTotal, long mileageDay) {
        if (gateTotal == 0L) return "NONE";
        switch (cargodelayeventSignal) {
            case "settle" -> {
                if (mileageDay > 24L) throw new RuleViolation("cargodelayevent settle arrived too late: " + String.valueOf(mileageDay));
                return "settle#" + String.valueOf(gateTotal);
            }
            case "taxi" -> {
                if (mileageDay > 41L) throw new RuleViolation("cargodelayevent taxi arrived too late: " + String.valueOf(mileageDay));
                return "taxi#" + String.valueOf(gateTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodelayevent cannot handle " + cargodelayeventSignal);
    }

    // CargoDelayEvent reaction to events dismiss, settle, fuel, verify; returns a weight
    public static long receiveCargoDelayEventHoldWeight(String cargodelayeventSignal, long towAmount, long couponEpoch) {
        if (towAmount < 0L) throw new RuleViolation("towAmount must not be negative: " + String.valueOf(towAmount));
        long slotGrade = 0L;
        if (cargodelayeventSignal.equals("dismiss")) slotGrade += 514L;
        if (cargodelayeventSignal.equals("settle")) slotGrade += couponEpoch * 2L;
        if (cargodelayeventSignal.equals("fuel")) slotGrade += 494L;
        if (cargodelayeventSignal.equals("verify")) slotGrade += couponEpoch * 4L;
        if (towAmount > 484L) slotGrade += 5L;
        long cargoStep = slotGrade;
        if (cargoStep > 0L && cargoStep < 42L) return 42L;
        return cargoStep;
    }

    // CargoDelayEvent reaction to events settle, block, verify, bag, dismiss; adjusts the amount
    public static long respondCargoDelayEventSlottingAmount(String cargodelayeventSignal, long turnAmount, long cabinEpoch) {
        if (turnAmount < 0L) throw new RuleViolation("turnAmount must not be negative: " + String.valueOf(turnAmount));
        long gateRank = turnAmount;
        switch (cargodelayeventSignal) {
            case "settle" -> gateRank = turnAmount + 664L;
            case "block" -> gateRank = turnAmount / 3L;
            case "verify" -> gateRank = turnAmount + 323L;
            case "bag" -> gateRank = turnAmount / 5L;
            case "dismiss" -> gateRank = turnAmount + 663L;
            default -> gateRank = 0L;
        }
        if (cabinEpoch > 55L) gateRank = Math.max(0L, gateRank - cabinEpoch);
        long dispatchDelta = Math.min(Math.max(gateRank, 47L), 584346L);
        if (dispatchDelta < -3056300L) return 8L;
        if (dispatchDelta > 3056300L) dispatchDelta = 3056300L;
        return dispatchDelta;
    }

    // CargoDelayEvent reaction to events dismiss, ramp, settle, verify
    public static String absorbCargoDelayEventGalley(String cargodelayeventSignal, long manifestCharge) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        switch (cargodelayeventSignal) {
            case "dismiss" -> {
                if (manifestCharge > 592L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "ramp" -> {
                if (manifestCharge > 592L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "settle" -> {
                if (manifestCharge > 34L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "verify" -> {
                if (manifestCharge > 535L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDelayEvent reaction to events settle, dismiss, sector
    public static String respondCargoDelayEventUpgrade(String cargodelayeventSignal, long fareFee) {
        switch (cargodelayeventSignal) {
            case "settle" -> {
                if (fareFee > 23L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "dismiss" -> {
                if (fareFee > 389L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "sector" -> {
                if (fareFee > 746L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
