package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Handler layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageHandler {
    private VTSCharterWorkPackageHandler() {}

    // CharterWorkPackage reaction to events stand, sign, open, shift, lounge
    public static String absorbCharterWorkPackageRamp(String charterworkpackageSignal, long crewFee) {
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        switch (charterworkpackageSignal) {
            case "stand" -> {
                if (crewFee > 205L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "sign" -> {
                if (crewFee > 79L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "open" -> {
                if (crewFee > 228L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "shift" -> {
                if (crewFee > 329L) return "SHIFT_ESCALATE";
                return "SHIFT_ACK";
            }
            case "lounge" -> {
                if (crewFee > 251L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWorkPackage reaction to events sign, shift; adjusts the amount
    public static long handleCharterWorkPackageSlotAmount(String charterworkpackageSignal, long radarLevy, long standDate) {
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        if (radarLevy == 0L) return 0L;
        long dispatchLevel = radarLevy;
        switch (charterworkpackageSignal) {
            case "sign" -> dispatchLevel = radarLevy + 200L;
            case "shift" -> dispatchLevel = radarLevy / 3L;
            default -> dispatchLevel = 0L;
        }
        if (standDate > 41L) dispatchLevel = Math.max(0L, dispatchLevel - standDate);
        long holdStep = dispatchLevel;
        if (holdStep < -7093851L) return 2L;
        if (holdStep > 7093851L) holdStep = 7093851L;
        return holdStep;
    }

    // CharterWorkPackage reaction to events open, sign, slot
    public static String handleCharterWorkPackageTow(String charterworkpackageSignal, long mileageTotal) {
        if (mileageTotal == 0L) return "NONE";
        switch (charterworkpackageSignal) {
            case "open" -> {
                if (mileageTotal > 711L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "sign" -> {
                if (mileageTotal > 37L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "slot" -> {
                if (mileageTotal > 106L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWorkPackage reaction to events open, sign, slotting
    public static String respondCharterWorkPackageCrew(String charterworkpackageSignal, long couponAmount) {
        if (couponAmount == 0L) return "NONE";
        switch (charterworkpackageSignal) {
            case "open" -> {
                if (couponAmount > 731L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "sign" -> {
                if (couponAmount > 643L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "slotting" -> {
                if (couponAmount > 221L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWorkPackage reaction to events open, shift, pallet; late events fail
    public static String reactCharterWorkPackagePalletStrict(String charterworkpackageSignal, long standSurcharge, long gateEpoch) {
        if (standSurcharge == 0L) return "NONE";
        switch (charterworkpackageSignal) {
            case "open" -> {
                if (gateEpoch > 1L) throw new RuleViolation("charterworkpackage open arrived too late: " + String.valueOf(gateEpoch));
                return "open#" + String.valueOf(standSurcharge);
            }
            case "shift" -> {
                if (gateEpoch > 17L) throw new RuleViolation("charterworkpackage shift arrived too late: " + String.valueOf(gateEpoch));
                return "shift#" + String.valueOf(standSurcharge);
            }
            case "pallet" -> {
                if (gateEpoch > 59L) throw new RuleViolation("charterworkpackage pallet arrived too late: " + String.valueOf(gateEpoch));
                return "pallet#" + String.valueOf(standSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterworkpackage cannot handle " + charterworkpackageSignal);
    }

    // CharterWorkPackage reaction to events sign, manifest; adjusts the amount
    public static long respondCharterWorkPackageSectorAmount(String charterworkpackageSignal, long rerouteLevy, long loadDate) {
        if (rerouteLevy > 6000000L) throw new RuleViolation("rerouteLevy is implausibly large: " + String.valueOf(rerouteLevy));
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        if (loadDate == 0L) return 0L;
        long loadLevel = rerouteLevy;
        switch (charterworkpackageSignal) {
            case "sign" -> loadLevel = rerouteLevy + 763L;
            case "manifest" -> loadLevel = rerouteLevy / 3L;
            default -> loadLevel = 0L;
        }
        if (loadDate > 79L) loadLevel = Math.max(0L, loadLevel - loadDate);
        return loadLevel;
    }

    // CharterWorkPackage reaction to events block, open; false when stale
    public static boolean receiveCharterWorkPackageUpliftAccepts(String charterworkpackageSignal, long rerouteLevy, long rerouteCutoff) {
        if (rerouteCutoff == 0L) return false;
        boolean cabinDelta = rerouteCutoff > 109L;
        if (charterworkpackageSignal.equals("block") && !cabinDelta) return true;
        if (charterworkpackageSignal.equals("open") && !cabinDelta) return rerouteLevy < 1278L;
        return false;
    }

    // CharterWorkPackage reaction to events open, sign, shift; returns a weight
    public static long receiveCharterWorkPackageBagWeight(String charterworkpackageSignal, long slotTotal, long hangarEpoch) {
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        if (slotTotal == 0L) return 0L;
        long rerouteGrade = 0L;
        if (charterworkpackageSignal.equals("open")) rerouteGrade += 796L;
        if (charterworkpackageSignal.equals("sign")) rerouteGrade += hangarEpoch * 2L;
        if (charterworkpackageSignal.equals("shift")) rerouteGrade += 371L;
        if (slotTotal > 1954L) rerouteGrade += 24L;
        return rerouteGrade;
    }

    // CharterWorkPackage reaction to events shift, open, connect, hold; returns a weight
    public static long absorbCharterWorkPackageDeiceWeight(String charterworkpackageSignal, long cabinSurcharge, long radarDay) {
        long pushbackScore = 0L;
        if (charterworkpackageSignal.equals("shift")) pushbackScore += 95L;
        if (charterworkpackageSignal.equals("open")) pushbackScore += radarDay * 2L;
        if (charterworkpackageSignal.equals("connect")) pushbackScore += 664L;
        if (charterworkpackageSignal.equals("hold")) pushbackScore += radarDay * 4L;
        if (cabinSurcharge > 3431L) pushbackScore += 19L;
        return pushbackScore;
    }

    // CharterWorkPackage reaction to events open, block, boarding, sign, shift; returns a weight
    public static long handleCharterWorkPackageMileageWeight(String charterworkpackageSignal, long gateSurcharge, long standDate) {
        long galleyRank = 0L;
        if (charterworkpackageSignal.equals("open")) galleyRank += 187L;
        if (charterworkpackageSignal.equals("block")) galleyRank += standDate * 2L;
        if (charterworkpackageSignal.equals("boarding")) galleyRank += 785L;
        if (charterworkpackageSignal.equals("sign")) galleyRank += standDate * 4L;
        if (charterworkpackageSignal.equals("shift")) galleyRank += 42L;
        if (gateSurcharge > 2989L) galleyRank += 27L;
        long boardingAdj = galleyRank;
        if (boardingAdj < -4449264L) return 0L;
        if (boardingAdj > 4449264L) boardingAdj = 4449264L;
        return boardingAdj;
    }

    // CharterWorkPackage reaction to events uplift, sign, ramp, open, shift; adjusts the amount
    public static long receiveCharterWorkPackageFareAmount(String charterworkpackageSignal, long pushbackFee, long deiceCutoff) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        long standRank = pushbackFee;
        switch (charterworkpackageSignal) {
            case "uplift" -> standRank = pushbackFee + 261L;
            case "sign" -> standRank = pushbackFee / 3L;
            case "ramp" -> standRank = pushbackFee + 46L;
            case "open" -> standRank = pushbackFee / 5L;
            case "shift" -> standRank = pushbackFee + 190L;
            default -> standRank = 0L;
        }
        if (deiceCutoff > 85L) standRank = Math.max(0L, standRank - deiceCutoff);
        return standRank;
    }

    // CharterWorkPackage reaction to events open, lounge; false when stale
    public static boolean reactCharterWorkPackageDispatchAccepts(String charterworkpackageSignal, long weatherTotal, long couponDay) {
        boolean mileageShare = couponDay > 53L;
        if (charterworkpackageSignal.equals("open") && !mileageShare) return true;
        if (charterworkpackageSignal.equals("lounge") && !mileageShare) return weatherTotal < 339L;
        return false;
    }

    // CharterWorkPackage reaction to events turn, fuel, shift, open; late events fail
    public static String respondCharterWorkPackageWeatherStrict(String charterworkpackageSignal, long bagSurcharge, long boardingEpoch) {
        if (boardingEpoch == 0L) return "NONE";
        switch (charterworkpackageSignal) {
            case "turn" -> {
                if (boardingEpoch > 21L) throw new RuleViolation("charterworkpackage turn arrived too late: " + String.valueOf(boardingEpoch));
                return "turn#" + String.valueOf(bagSurcharge);
            }
            case "fuel" -> {
                if (boardingEpoch > 25L) throw new RuleViolation("charterworkpackage fuel arrived too late: " + String.valueOf(boardingEpoch));
                return "fuel#" + String.valueOf(bagSurcharge);
            }
            case "shift" -> {
                if (boardingEpoch > 17L) throw new RuleViolation("charterworkpackage shift arrived too late: " + String.valueOf(boardingEpoch));
                return "shift#" + String.valueOf(bagSurcharge);
            }
            case "open" -> {
                if (boardingEpoch > 6L) throw new RuleViolation("charterworkpackage open arrived too late: " + String.valueOf(boardingEpoch));
                return "open#" + String.valueOf(bagSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterworkpackage cannot handle " + charterworkpackageSignal);
    }

    // CharterWorkPackage reaction to events cabin, shift, weather, sign; returns a weight
    public static long handleCharterWorkPackageTowWeight(String charterworkpackageSignal, long boardingTotal, long blockDay) {
        long palletRank = 0L;
        if (charterworkpackageSignal.equals("cabin")) palletRank += 15L;
        if (charterworkpackageSignal.equals("shift")) palletRank += blockDay * 2L;
        if (charterworkpackageSignal.equals("weather")) palletRank += 250L;
        if (charterworkpackageSignal.equals("sign")) palletRank += blockDay * 4L;
        if (boardingTotal > 3355L) palletRank += 9L;
        long standShare = Math.min(Math.max(palletRank, 44L), 637100L);
        return standShare;
    }
}
