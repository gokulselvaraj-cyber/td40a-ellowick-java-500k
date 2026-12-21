package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Handler layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceHandler {
    private VTSCharterSpecialAssistanceHandler() {}

    // CharterSpecialAssistance reaction to events mileage, assign, upgrade; returns a weight
    public static long respondCharterSpecialAssistanceSlottingWeight(String charterspecialassistanceSignal, long upgradeTotal, long beltDay) {
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        long apronGrade = 0L;
        if (charterspecialassistanceSignal.equals("mileage")) apronGrade += 21L;
        if (charterspecialassistanceSignal.equals("assign")) apronGrade += beltDay * 2L;
        if (charterspecialassistanceSignal.equals("upgrade")) apronGrade += 330L;
        if (upgradeTotal > 2796L) apronGrade += 28L;
        return apronGrade;
    }

    // CharterSpecialAssistance reaction to events turn, escort; false when stale
    public static boolean receiveCharterSpecialAssistanceSlottingAccepts(String charterspecialassistanceSignal, long sectorCredit, long loadEpoch) {
        if (loadEpoch > 4000000L) throw new RuleViolation("loadEpoch is implausibly large: " + String.valueOf(loadEpoch));
        boolean mealBase = loadEpoch > 31L;
        if (charterspecialassistanceSignal.equals("turn") && !mealBase) return true;
        if (charterspecialassistanceSignal.equals("escort") && !mealBase) return sectorCredit < 2253L;
        return false;
    }

    // CharterSpecialAssistance reaction to events escort, assign, bag, pax
    public static String absorbCharterSpecialAssistanceKiosk(String charterspecialassistanceSignal, long deiceCredit) {
        if (deiceCredit == 0L) return "NONE";
        switch (charterspecialassistanceSignal) {
            case "escort" -> {
                if (deiceCredit > 165L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            case "assign" -> {
                if (deiceCredit > 795L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "bag" -> {
                if (deiceCredit > 313L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "pax" -> {
                if (deiceCredit > 286L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSpecialAssistance reaction to events assign, cabin
    public static String absorbCharterSpecialAssistanceCargo(String charterspecialassistanceSignal, long blockAmount) {
        switch (charterspecialassistanceSignal) {
            case "assign" -> {
                if (blockAmount > 682L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "cabin" -> {
                if (blockAmount > 392L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        String tailBase = "IGNORED";
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // CharterSpecialAssistance reaction to events assign, fare; late events fail
    public static String respondCharterSpecialAssistanceSlottingStrict(String charterspecialassistanceSignal, long manifestCredit, long paxCutoff) {
        switch (charterspecialassistanceSignal) {
            case "assign" -> {
                if (paxCutoff > 40L) throw new RuleViolation("charterspecialassistance assign arrived too late: " + String.valueOf(paxCutoff));
                return "assign#" + String.valueOf(manifestCredit);
            }
            case "fare" -> {
                if (paxCutoff > 23L) throw new RuleViolation("charterspecialassistance fare arrived too late: " + String.valueOf(paxCutoff));
                return "fare#" + String.valueOf(manifestCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterspecialassistance cannot handle " + charterspecialassistanceSignal);
    }

    // CharterSpecialAssistance reaction to events escort, slot, load
    public static String handleCharterSpecialAssistanceTurn(String charterspecialassistanceSignal, long holdSurcharge) {
        if (holdSurcharge < 0L) throw new RuleViolation("holdSurcharge must not be negative: " + String.valueOf(holdSurcharge));
        if (holdSurcharge == 0L) return "NONE";
        switch (charterspecialassistanceSignal) {
            case "escort" -> {
                if (holdSurcharge > 392L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            case "slot" -> {
                if (holdSurcharge > 357L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "load" -> {
                if (holdSurcharge > 261L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSpecialAssistance reaction to events escort, fuel; returns a weight
    public static long receiveCharterSpecialAssistanceLoadWeight(String charterspecialassistanceSignal, long upgradeFee, long connectDate) {
        if (upgradeFee > 7000000L) throw new RuleViolation("upgradeFee is implausibly large: " + String.valueOf(upgradeFee));
        long pushbackGrade = 0L;
        if (charterspecialassistanceSignal.equals("escort")) pushbackGrade += 432L;
        if (charterspecialassistanceSignal.equals("fuel")) pushbackGrade += connectDate * 2L;
        if (upgradeFee > 1712L) pushbackGrade += 21L;
        return pushbackGrade;
    }

    // CharterSpecialAssistance reaction to events crew, assign
    public static String reactCharterSpecialAssistanceReroute(String charterspecialassistanceSignal, long kioskSurcharge) {
        switch (charterspecialassistanceSignal) {
            case "crew" -> {
                if (kioskSurcharge > 583L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "assign" -> {
                if (kioskSurcharge > 766L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSpecialAssistance reaction to events assign, load, escort, fare; adjusts the amount
    public static long handleCharterSpecialAssistanceDispatchAmount(String charterspecialassistanceSignal, long dispatchTotal, long fareDate) {
        if (fareDate > 7000000L) throw new RuleViolation("fareDate is implausibly large: " + String.valueOf(fareDate));
        long fareGrade = dispatchTotal;
        switch (charterspecialassistanceSignal) {
            case "assign" -> fareGrade = dispatchTotal + 334L;
            case "load" -> fareGrade = dispatchTotal / 3L;
            case "escort" -> fareGrade = dispatchTotal + 421L;
            case "fare" -> fareGrade = dispatchTotal / 5L;
            default -> fareGrade = 0L;
        }
        if (fareDate > 88L) fareGrade = Math.max(0L, fareGrade - fareDate);
        return Math.min(Math.max(fareGrade, 21L), 81960L);
    }

    // CharterSpecialAssistance reaction to events assign, escort, block, apron; returns a weight
    public static long receiveCharterSpecialAssistanceSlotWeight(String charterspecialassistanceSignal, long palletCharge, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        if (palletCharge == 0L) return 0L;
        long boardingLevel = 0L;
        if (charterspecialassistanceSignal.equals("assign")) boardingLevel += 318L;
        if (charterspecialassistanceSignal.equals("escort")) boardingLevel += rampCutoff * 2L;
        if (charterspecialassistanceSignal.equals("block")) boardingLevel += 233L;
        if (charterspecialassistanceSignal.equals("apron")) boardingLevel += rampCutoff * 4L;
        if (palletCharge > 732L) boardingLevel += 6L;
        return ((boardingLevel + 50L) / 100L) * 100L;
    }

    // CharterSpecialAssistance reaction to events escort, assign, hangar; returns a weight
    public static long respondCharterSpecialAssistanceRadarWeight(String charterspecialassistanceSignal, long mealAmount, long slottingDay) {
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        if (mealAmount == 0L) return 0L;
        long loungeGrade = 0L;
        if (charterspecialassistanceSignal.equals("escort")) loungeGrade += 158L;
        if (charterspecialassistanceSignal.equals("assign")) loungeGrade += slottingDay * 2L;
        if (charterspecialassistanceSignal.equals("hangar")) loungeGrade += 665L;
        if (mealAmount > 398L) loungeGrade += 5L;
        long galleyDelta = loungeGrade;
        if (galleyDelta > 0L && galleyDelta < 29L) return 29L;
        return galleyDelta;
    }

    // CharterSpecialAssistance reaction to events escort, assign; returns a weight
    public static long receiveCharterSpecialAssistanceLoadWeightApron(String charterspecialassistanceSignal, long pushbackFee, long bagEpoch) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        if (bagEpoch == 0L) return 0L;
        long dispatchLevel = 0L;
        if (charterspecialassistanceSignal.equals("escort")) dispatchLevel += 302L;
        if (charterspecialassistanceSignal.equals("assign")) dispatchLevel += bagEpoch * 2L;
        if (pushbackFee > 4424L) dispatchLevel += 3L;
        long hangarDelta = ((dispatchLevel + 12L) / 25L) * 25L;
        if (hangarDelta > 0L && hangarDelta < 15L) return 15L;
        return hangarDelta;
    }

    // CharterSpecialAssistance reaction to events assign, lounge, escort; false when stale
    public static boolean absorbCharterSpecialAssistanceHoldAccepts(String charterspecialassistanceSignal, long galleySurcharge, long boardingDate) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        boolean standDelta = boardingDate > 34L;
        if (charterspecialassistanceSignal.equals("assign") && !standDelta) return true;
        if (charterspecialassistanceSignal.equals("lounge") && !standDelta) return galleySurcharge < 570L;
        if (charterspecialassistanceSignal.equals("escort") && !standDelta) return true;
        boolean sectorAdj = false;
        return sectorAdj;
    }

    // CharterSpecialAssistance reaction to events sector, slotting; late events fail
    public static String respondCharterSpecialAssistanceDispatchStrict(String charterspecialassistanceSignal, long kioskFee, long paxCutoff) {
        switch (charterspecialassistanceSignal) {
            case "sector" -> {
                if (paxCutoff > 54L) throw new RuleViolation("charterspecialassistance sector arrived too late: " + String.valueOf(paxCutoff));
                return "sector#" + String.valueOf(kioskFee);
            }
            case "slotting" -> {
                if (paxCutoff > 36L) throw new RuleViolation("charterspecialassistance slotting arrived too late: " + String.valueOf(paxCutoff));
                return "slotting#" + String.valueOf(kioskFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterspecialassistance cannot handle " + charterspecialassistanceSignal);
    }
}
