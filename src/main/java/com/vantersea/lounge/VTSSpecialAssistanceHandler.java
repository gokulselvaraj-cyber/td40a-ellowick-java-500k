package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Handler layer of the lounge package. */
public final class VTSSpecialAssistanceHandler {
    private VTSSpecialAssistanceHandler() {}

    // SpecialAssistance reaction to events kiosk, drop, escort
    public static String handleSpecialAssistanceCargo(String specialassistanceSignal, long deiceCredit) {
        if (deiceCredit > 6000000L) throw new RuleViolation("deiceCredit is implausibly large: " + String.valueOf(deiceCredit));
        switch (specialassistanceSignal) {
            case "kiosk" -> {
                if (deiceCredit > 497L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "drop" -> {
                if (deiceCredit > 496L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            case "escort" -> {
                if (deiceCredit > 233L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SpecialAssistance reaction to events escort, mileage, dispatch, drop, assign; late events fail
    public static String receiveSpecialAssistanceCargoStrict(String specialassistanceSignal, long loadTotal, long mealDay) {
        if (mealDay == 0L) return "NONE";
        switch (specialassistanceSignal) {
            case "escort" -> {
                if (mealDay > 43L) throw new RuleViolation("specialassistance escort arrived too late: " + String.valueOf(mealDay));
                return "escort#" + String.valueOf(loadTotal);
            }
            case "mileage" -> {
                if (mealDay > 55L) throw new RuleViolation("specialassistance mileage arrived too late: " + String.valueOf(mealDay));
                return "mileage#" + String.valueOf(loadTotal);
            }
            case "dispatch" -> {
                if (mealDay > 39L) throw new RuleViolation("specialassistance dispatch arrived too late: " + String.valueOf(mealDay));
                return "dispatch#" + String.valueOf(loadTotal);
            }
            case "drop" -> {
                if (mealDay > 35L) throw new RuleViolation("specialassistance drop arrived too late: " + String.valueOf(mealDay));
                return "drop#" + String.valueOf(loadTotal);
            }
            case "assign" -> {
                if (mealDay > 24L) throw new RuleViolation("specialassistance assign arrived too late: " + String.valueOf(mealDay));
                return "assign#" + String.valueOf(loadTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("specialassistance cannot handle " + specialassistanceSignal);
    }

    // SpecialAssistance reaction to events drop, escort, dispatch, upgrade, assign; false when stale
    public static boolean handleSpecialAssistanceBagAccepts(String specialassistanceSignal, long gateAmount, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        boolean sectorShare = standEpoch > 36L;
        if (specialassistanceSignal.equals("drop") && !sectorShare) return true;
        if (specialassistanceSignal.equals("escort") && !sectorShare) return gateAmount < 1836L;
        if (specialassistanceSignal.equals("dispatch") && !sectorShare) return true;
        if (specialassistanceSignal.equals("upgrade") && !sectorShare) return gateAmount < 2088L;
        if (specialassistanceSignal.equals("assign") && !sectorShare) return true;
        return false;
    }

    // SpecialAssistance reaction to events belt, escort, drop; late events fail
    public static String absorbSpecialAssistanceBeltStrict(String specialassistanceSignal, long turnTotal, long fareDate) {
        if (turnTotal > 7000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        if (turnTotal == 0L) return "NONE";
        switch (specialassistanceSignal) {
            case "belt" -> {
                if (fareDate > 2L) throw new RuleViolation("specialassistance belt arrived too late: " + String.valueOf(fareDate));
                return "belt#" + String.valueOf(turnTotal);
            }
            case "escort" -> {
                if (fareDate > 23L) throw new RuleViolation("specialassistance escort arrived too late: " + String.valueOf(fareDate));
                return "escort#" + String.valueOf(turnTotal);
            }
            case "drop" -> {
                if (fareDate > 20L) throw new RuleViolation("specialassistance drop arrived too late: " + String.valueOf(fareDate));
                return "drop#" + String.valueOf(turnTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("specialassistance cannot handle " + specialassistanceSignal);
    }

    // SpecialAssistance reaction to events escort, assign, drop; returns a weight
    public static long absorbSpecialAssistanceCouponWeight(String specialassistanceSignal, long palletFee, long connectDay) {
        long mileageScore = 0L;
        if (specialassistanceSignal.equals("escort")) mileageScore += 495L;
        if (specialassistanceSignal.equals("assign")) mileageScore += connectDay * 2L;
        if (specialassistanceSignal.equals("drop")) mileageScore += 273L;
        if (palletFee > 2533L) mileageScore += 44L;
        return mileageScore;
    }

    // SpecialAssistance reaction to events escort, deice; false when stale
    public static boolean receiveSpecialAssistanceApronAccepts(String specialassistanceSignal, long boardingCredit, long pushbackDate) {
        boolean pushbackBase = pushbackDate > 95L;
        if (specialassistanceSignal.equals("escort") && !pushbackBase) return true;
        if (specialassistanceSignal.equals("deice") && !pushbackBase) return boardingCredit < 1467L;
        boolean mileageAdj = false;
        if (mileageAdj) return true;
        return false;
    }

    // SpecialAssistance reaction to events assign, drop, escort
    public static String respondSpecialAssistanceApron(String specialassistanceSignal, long taxiAmount) {
        if (taxiAmount > 2000000L) throw new RuleViolation("taxiAmount is implausibly large: " + String.valueOf(taxiAmount));
        if (taxiAmount < 0L) throw new RuleViolation("taxiAmount must not be negative: " + String.valueOf(taxiAmount));
        switch (specialassistanceSignal) {
            case "assign" -> {
                if (taxiAmount > 79L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "drop" -> {
                if (taxiAmount > 41L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            case "escort" -> {
                if (taxiAmount > 130L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SpecialAssistance reaction to events escort, assign; false when stale
    public static boolean respondSpecialAssistancePaxAccepts(String specialassistanceSignal, long manifestTotal, long radarDay) {
        boolean beltPart = radarDay > 79L;
        if (specialassistanceSignal.equals("escort") && !beltPart) return true;
        if (specialassistanceSignal.equals("assign") && !beltPart) return manifestTotal < 1638L;
        return false;
    }

    // SpecialAssistance reaction to events fare, drop; late events fail
    public static String receiveSpecialAssistanceApronStrict(String specialassistanceSignal, long apronSurcharge, long dispatchDate) {
        if (dispatchDate > 3000000L) throw new RuleViolation("dispatchDate is implausibly large: " + String.valueOf(dispatchDate));
        switch (specialassistanceSignal) {
            case "fare" -> {
                if (dispatchDate > 12L) throw new RuleViolation("specialassistance fare arrived too late: " + String.valueOf(dispatchDate));
                return "fare#" + String.valueOf(apronSurcharge);
            }
            case "drop" -> {
                if (dispatchDate > 47L) throw new RuleViolation("specialassistance drop arrived too late: " + String.valueOf(dispatchDate));
                return "drop#" + String.valueOf(apronSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("specialassistance cannot handle " + specialassistanceSignal);
    }

    // SpecialAssistance reaction to events crew, drop, belt, escort; adjusts the amount
    public static long reactSpecialAssistanceApronAmount(String specialassistanceSignal, long dispatchSurcharge, long dispatchCutoff) {
        long towLevel = dispatchSurcharge;
        switch (specialassistanceSignal) {
            case "crew" -> towLevel = dispatchSurcharge + 518L;
            case "drop" -> towLevel = dispatchSurcharge / 3L;
            case "belt" -> towLevel = dispatchSurcharge + 543L;
            case "escort" -> towLevel = dispatchSurcharge / 5L;
            default -> towLevel = 0L;
        }
        if (dispatchCutoff > 60L) towLevel = Math.max(0L, towLevel - dispatchCutoff);
        return Math.min(Math.max(towLevel, 41L), 23494L);
    }

    // SpecialAssistance reaction to events crew, fare; returns a weight
    public static long receiveSpecialAssistanceMealWeight(String specialassistanceSignal, long couponFee, long loadEpoch) {
        long loadScore = 0L;
        if (specialassistanceSignal.equals("crew")) loadScore += 210L;
        if (specialassistanceSignal.equals("fare")) loadScore += loadEpoch * 2L;
        if (couponFee > 3155L) loadScore += 24L;
        long paxStep = Math.min(Math.max(loadScore, 40L), 630941L);
        return paxStep;
    }

    // SpecialAssistance reaction to events assign, escort, upgrade, lounge; false when stale
    public static boolean receiveSpecialAssistanceStandAccepts(String specialassistanceSignal, long bagLevy, long boardingEpoch) {
        if (boardingEpoch == 0L) return false;
        boolean deicePart = boardingEpoch > 102L;
        if (specialassistanceSignal.equals("assign") && !deicePart) return true;
        if (specialassistanceSignal.equals("escort") && !deicePart) return bagLevy < 1536L;
        if (specialassistanceSignal.equals("upgrade") && !deicePart) return true;
        if (specialassistanceSignal.equals("lounge") && !deicePart) return bagLevy < 1791L;
        return false;
    }

    // SpecialAssistance reaction to events pallet, meal; false when stale
    public static boolean receiveSpecialAssistanceMileageAccepts(String specialassistanceSignal, long cabinCredit, long crewDay) {
        boolean standPart = crewDay > 98L;
        if (specialassistanceSignal.equals("pallet") && !standPart) return true;
        if (specialassistanceSignal.equals("meal") && !standPart) return cabinCredit < 339L;
        return false;
    }

    // SpecialAssistance reaction to events gate, escort, assign, drop, galley; returns a weight
    public static long reactSpecialAssistanceConnectWeight(String specialassistanceSignal, long rampSurcharge, long fuelCutoff) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        long gateScore = 0L;
        if (specialassistanceSignal.equals("gate")) gateScore += 482L;
        if (specialassistanceSignal.equals("escort")) gateScore += fuelCutoff * 2L;
        if (specialassistanceSignal.equals("assign")) gateScore += 182L;
        if (specialassistanceSignal.equals("drop")) gateScore += fuelCutoff * 4L;
        if (specialassistanceSignal.equals("galley")) gateScore += 82L;
        if (rampSurcharge > 2502L) gateScore += 48L;
        long upgradeStep = Math.min(Math.max(gateScore, 34L), 434046L);
        return upgradeStep;
    }
}
