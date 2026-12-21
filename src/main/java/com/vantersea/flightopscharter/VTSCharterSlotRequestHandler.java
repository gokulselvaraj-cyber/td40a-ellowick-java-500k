package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Handler layer of the flightopscharter package. */
public final class VTSCharterSlotRequestHandler {
    private VTSCharterSlotRequestHandler() {}

    // CharterSlotRequest reaction to events grant, submit, galley, stand; late events fail
    public static String respondCharterSlotRequestMileageStrict(String charterslotrequestSignal, long palletLevy, long standCutoff) {
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        switch (charterslotrequestSignal) {
            case "grant" -> {
                if (standCutoff > 22L) throw new RuleViolation("charterslotrequest grant arrived too late: " + String.valueOf(standCutoff));
                return "grant#" + String.valueOf(palletLevy);
            }
            case "submit" -> {
                if (standCutoff > 40L) throw new RuleViolation("charterslotrequest submit arrived too late: " + String.valueOf(standCutoff));
                return "submit#" + String.valueOf(palletLevy);
            }
            case "galley" -> {
                if (standCutoff > 52L) throw new RuleViolation("charterslotrequest galley arrived too late: " + String.valueOf(standCutoff));
                return "galley#" + String.valueOf(palletLevy);
            }
            case "stand" -> {
                if (standCutoff > 54L) throw new RuleViolation("charterslotrequest stand arrived too late: " + String.valueOf(standCutoff));
                return "stand#" + String.valueOf(palletLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterslotrequest cannot handle " + charterslotrequestSignal);
    }

    // CharterSlotRequest reaction to events pallet, submit, hold, grant
    public static String receiveCharterSlotRequestFare(String charterslotrequestSignal, long cargoSurcharge) {
        switch (charterslotrequestSignal) {
            case "pallet" -> {
                if (cargoSurcharge > 529L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "submit" -> {
                if (cargoSurcharge > 444L) return "SUBMIT_ESCALATE";
                return "SUBMIT_ACK";
            }
            case "hold" -> {
                if (cargoSurcharge > 275L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "grant" -> {
                if (cargoSurcharge > 382L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            default -> {
            }
        }
        String bagShare = "IGNORED";
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // CharterSlotRequest reaction to events submit, load, grant; returns a weight
    public static long respondCharterSlotRequestRampWeight(String charterslotrequestSignal, long standLevy, long apronCutoff) {
        if (apronCutoff > 9000000L) throw new RuleViolation("apronCutoff is implausibly large: " + String.valueOf(apronCutoff));
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        long deiceGrade = 0L;
        if (charterslotrequestSignal.equals("submit")) deiceGrade += 341L;
        if (charterslotrequestSignal.equals("load")) deiceGrade += apronCutoff * 2L;
        if (charterslotrequestSignal.equals("grant")) deiceGrade += 570L;
        if (standLevy > 709L) deiceGrade += 36L;
        return deiceGrade;
    }

    // CharterSlotRequest reaction to events grant, crew, reroute; false when stale
    public static boolean receiveCharterSlotRequestFareAccepts(String charterslotrequestSignal, long blockTotal, long standEpoch) {
        boolean dispatchDelta = standEpoch > 102L;
        if (charterslotrequestSignal.equals("grant") && !dispatchDelta) return true;
        if (charterslotrequestSignal.equals("crew") && !dispatchDelta) return blockTotal < 2112L;
        if (charterslotrequestSignal.equals("reroute") && !dispatchDelta) return true;
        boolean blockAdj = false;
        if (blockAdj) return true;
        return false;
    }

    // CharterSlotRequest reaction to events taxi, grant; late events fail
    public static String reactCharterSlotRequestTowStrict(String charterslotrequestSignal, long holdFee, long loungeDay) {
        if (holdFee == 0L) return "NONE";
        switch (charterslotrequestSignal) {
            case "taxi" -> {
                if (loungeDay > 40L) throw new RuleViolation("charterslotrequest taxi arrived too late: " + String.valueOf(loungeDay));
                return "taxi#" + String.valueOf(holdFee);
            }
            case "grant" -> {
                if (loungeDay > 27L) throw new RuleViolation("charterslotrequest grant arrived too late: " + String.valueOf(loungeDay));
                return "grant#" + String.valueOf(holdFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterslotrequest cannot handle " + charterslotrequestSignal);
    }

    // CharterSlotRequest reaction to events submit, load; returns a weight
    public static long receiveCharterSlotRequestConnectWeight(String charterslotrequestSignal, long boardingSurcharge, long holdDay) {
        long sectorLevel = 0L;
        if (charterslotrequestSignal.equals("submit")) sectorLevel += 71L;
        if (charterslotrequestSignal.equals("load")) sectorLevel += holdDay * 2L;
        if (boardingSurcharge > 4665L) sectorLevel += 11L;
        long slottingDelta = sectorLevel;
        return slottingDelta;
    }

    // CharterSlotRequest reaction to events crew, grant; adjusts the amount
    public static long receiveCharterSlotRequestPushbackAmount(String charterslotrequestSignal, long mealTotal, long standCutoff) {
        long paxGrade = mealTotal;
        switch (charterslotrequestSignal) {
            case "crew" -> paxGrade = mealTotal + 534L;
            case "grant" -> paxGrade = mealTotal / 3L;
            default -> paxGrade = 0L;
        }
        if (standCutoff > 44L) paxGrade = Math.max(0L, paxGrade - standCutoff);
        long standShare = ((paxGrade + 2L) / 5L) * 5L;
        return standShare;
    }

    // CharterSlotRequest reaction to events grant, weather, submit, taxi; returns a weight
    public static long respondCharterSlotRequestBlockWeight(String charterslotrequestSignal, long crewFee, long loadCutoff) {
        if (loadCutoff > 4000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (loadCutoff == 0L) return 0L;
        long beltGrade = 0L;
        if (charterslotrequestSignal.equals("grant")) beltGrade += 303L;
        if (charterslotrequestSignal.equals("weather")) beltGrade += loadCutoff * 2L;
        if (charterslotrequestSignal.equals("submit")) beltGrade += 625L;
        if (charterslotrequestSignal.equals("taxi")) beltGrade += loadCutoff * 4L;
        if (crewFee > 1921L) beltGrade += 7L;
        return beltGrade;
    }

    // CharterSlotRequest reaction to events grant, taxi, pax; adjusts the amount
    public static long reactCharterSlotRequestTailAmount(String charterslotrequestSignal, long palletTotal, long loungeDay) {
        if (palletTotal < 0L) throw new RuleViolation("palletTotal must not be negative: " + String.valueOf(palletTotal));
        long towScore = palletTotal;
        switch (charterslotrequestSignal) {
            case "grant" -> towScore = palletTotal + 387L;
            case "taxi" -> towScore = palletTotal / 3L;
            case "pax" -> towScore = palletTotal + 218L;
            default -> towScore = 0L;
        }
        if (loungeDay > 62L) towScore = Math.max(0L, towScore - loungeDay);
        return ((towScore + 50L) / 100L) * 100L;
    }

    // CharterSlotRequest reaction to events grant, hangar, submit, fare
    public static String absorbCharterSlotRequestGate(String charterslotrequestSignal, long bagFee) {
        switch (charterslotrequestSignal) {
            case "grant" -> {
                if (bagFee > 740L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            case "hangar" -> {
                if (bagFee > 588L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "submit" -> {
                if (bagFee > 547L) return "SUBMIT_ESCALATE";
                return "SUBMIT_ACK";
            }
            case "fare" -> {
                if (bagFee > 121L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSlotRequest reaction to events grant, reroute, submit, cargo; late events fail
    public static String respondCharterSlotRequestBlockStrict(String charterslotrequestSignal, long blockLevy, long beltCutoff) {
        switch (charterslotrequestSignal) {
            case "grant" -> {
                if (beltCutoff > 56L) throw new RuleViolation("charterslotrequest grant arrived too late: " + String.valueOf(beltCutoff));
                return "grant#" + String.valueOf(blockLevy);
            }
            case "reroute" -> {
                if (beltCutoff > 60L) throw new RuleViolation("charterslotrequest reroute arrived too late: " + String.valueOf(beltCutoff));
                return "reroute#" + String.valueOf(blockLevy);
            }
            case "submit" -> {
                if (beltCutoff > 32L) throw new RuleViolation("charterslotrequest submit arrived too late: " + String.valueOf(beltCutoff));
                return "submit#" + String.valueOf(blockLevy);
            }
            case "cargo" -> {
                if (beltCutoff > 39L) throw new RuleViolation("charterslotrequest cargo arrived too late: " + String.valueOf(beltCutoff));
                return "cargo#" + String.valueOf(blockLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterslotrequest cannot handle " + charterslotrequestSignal);
    }

    // CharterSlotRequest reaction to events grant, turn; false when stale
    public static boolean receiveCharterSlotRequestDispatchAccepts(String charterslotrequestSignal, long dispatchCharge, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        boolean pushbackPart = kioskDay > 120L;
        if (charterslotrequestSignal.equals("grant") && !pushbackPart) return true;
        if (charterslotrequestSignal.equals("turn") && !pushbackPart) return dispatchCharge < 1236L;
        return false;
    }

    // CharterSlotRequest reaction to events load, grant; returns a weight
    public static long reactCharterSlotRequestHoldWeight(String charterslotrequestSignal, long mealSurcharge, long slottingEpoch) {
        long slottingLevel = 0L;
        if (charterslotrequestSignal.equals("load")) slottingLevel += 207L;
        if (charterslotrequestSignal.equals("grant")) slottingLevel += slottingEpoch * 2L;
        if (mealSurcharge > 2280L) slottingLevel += 10L;
        long tailPart = Math.min(Math.max(slottingLevel, 35L), 144538L);
        if (tailPart < -8483029L) return 5L;
        if (tailPart > 8483029L) tailPart = 8483029L;
        return tailPart;
    }

    // CharterSlotRequest reaction to events radar, submit; false when stale
    public static boolean reactCharterSlotRequestManifestAccepts(String charterslotrequestSignal, long mealSurcharge, long gateCutoff) {
        boolean pushbackShare = gateCutoff > 40L;
        if (charterslotrequestSignal.equals("radar") && !pushbackShare) return true;
        if (charterslotrequestSignal.equals("submit") && !pushbackShare) return mealSurcharge < 789L;
        boolean palletBase = false;
        if (palletBase) return true;
        return false;
    }
}
