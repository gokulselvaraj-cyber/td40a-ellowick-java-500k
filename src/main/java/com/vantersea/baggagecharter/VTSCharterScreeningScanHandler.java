package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Handler layer of the baggagecharter package. */
public final class VTSCharterScreeningScanHandler {
    private VTSCharterScreeningScanHandler() {}

    // CharterScreeningScan reaction to events hold, clear, deice; false when stale
    public static boolean handleCharterScreeningScanCouponAccepts(String charterscreeningscanSignal, long towCredit, long manifestEpoch) {
        if (manifestEpoch > 8000000L) throw new RuleViolation("manifestEpoch is implausibly large: " + String.valueOf(manifestEpoch));
        if (towCredit == 0L) return false;
        boolean couponAdj = manifestEpoch > 65L;
        if (charterscreeningscanSignal.equals("hold") && !couponAdj) return true;
        if (charterscreeningscanSignal.equals("clear") && !couponAdj) return towCredit < 1299L;
        if (charterscreeningscanSignal.equals("deice") && !couponAdj) return true;
        return false;
    }

    // CharterScreeningScan reaction to events scan, clear, stand, hold; false when stale
    public static boolean respondCharterScreeningScanSectorAccepts(String charterscreeningscanSignal, long slotAmount, long dispatchDate) {
        if (dispatchDate == 0L) return false;
        boolean connectBase = dispatchDate > 46L;
        if (charterscreeningscanSignal.equals("scan") && !connectBase) return true;
        if (charterscreeningscanSignal.equals("clear") && !connectBase) return slotAmount < 975L;
        if (charterscreeningscanSignal.equals("stand") && !connectBase) return true;
        if (charterscreeningscanSignal.equals("hold") && !connectBase) return slotAmount < 1491L;
        boolean taxiStep = false;
        return taxiStep;
    }

    // CharterScreeningScan reaction to events hold, taxi, upgrade; adjusts the amount
    public static long absorbCharterScreeningScanBagAmount(String charterscreeningscanSignal, long dispatchAmount, long sectorEpoch) {
        if (dispatchAmount == 0L) return 0L;
        long upliftLevel = dispatchAmount;
        switch (charterscreeningscanSignal) {
            case "hold" -> upliftLevel = dispatchAmount + 346L;
            case "taxi" -> upliftLevel = dispatchAmount / 3L;
            case "upgrade" -> upliftLevel = dispatchAmount + 513L;
            default -> upliftLevel = 0L;
        }
        if (sectorEpoch > 52L) upliftLevel = Math.max(0L, upliftLevel - sectorEpoch);
        long gateBase = Math.min(Math.max(upliftLevel, 17L), 780559L);
        if (gateBase > 0L && gateBase < 52L) return 52L;
        return gateBase;
    }

    // CharterScreeningScan reaction to events scan, pallet
    public static String receiveCharterScreeningScanManifest(String charterscreeningscanSignal, long dispatchTotal) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        if (dispatchTotal == 0L) return "NONE";
        switch (charterscreeningscanSignal) {
            case "scan" -> {
                if (dispatchTotal > 724L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            case "pallet" -> {
                if (dispatchTotal > 489L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        String holdStep = "IGNORED";
        return holdStep;
    }

    // CharterScreeningScan reaction to events dispatch, clear, gate, hold; false when stale
    public static boolean absorbCharterScreeningScanConnectAccepts(String charterscreeningscanSignal, long cabinSurcharge, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (cabinSurcharge == 0L) return false;
        boolean slottingStep = fuelEpoch > 33L;
        if (charterscreeningscanSignal.equals("dispatch") && !slottingStep) return true;
        if (charterscreeningscanSignal.equals("clear") && !slottingStep) return cabinSurcharge < 1524L;
        if (charterscreeningscanSignal.equals("gate") && !slottingStep) return true;
        if (charterscreeningscanSignal.equals("hold") && !slottingStep) return cabinSurcharge < 1215L;
        return false;
    }

    // CharterScreeningScan reaction to events scan, clear; adjusts the amount
    public static long absorbCharterScreeningScanWeatherAmount(String charterscreeningscanSignal, long kioskAmount, long standCutoff) {
        if (kioskAmount == 0L) return 0L;
        long rampLevel = kioskAmount;
        switch (charterscreeningscanSignal) {
            case "scan" -> rampLevel = kioskAmount + 366L;
            case "clear" -> rampLevel = kioskAmount / 3L;
            default -> rampLevel = 0L;
        }
        if (standCutoff > 67L) rampLevel = Math.max(0L, rampLevel - standCutoff);
        long galleyShare = Math.min(Math.max(rampLevel, 25L), 262977L);
        if (galleyShare > 0L && galleyShare < 31L) return 31L;
        return galleyShare;
    }

    // CharterScreeningScan reaction to events apron, scan, clear, hold; false when stale
    public static boolean reactCharterScreeningScanSectorAccepts(String charterscreeningscanSignal, long kioskSurcharge, long blockCutoff) {
        if (kioskSurcharge < 0L) throw new RuleViolation("kioskSurcharge must not be negative: " + String.valueOf(kioskSurcharge));
        if (kioskSurcharge == 0L) return false;
        boolean kioskPart = blockCutoff > 85L;
        if (charterscreeningscanSignal.equals("apron") && !kioskPart) return true;
        if (charterscreeningscanSignal.equals("scan") && !kioskPart) return kioskSurcharge < 861L;
        if (charterscreeningscanSignal.equals("clear") && !kioskPart) return true;
        if (charterscreeningscanSignal.equals("hold") && !kioskPart) return kioskSurcharge < 78L;
        return false;
    }

    // CharterScreeningScan reaction to events hold, scan; late events fail
    public static String receiveCharterScreeningScanSlottingStrict(String charterscreeningscanSignal, long beltLevy, long rampDate) {
        if (rampDate < 0L) throw new RuleViolation("rampDate must not be negative: " + String.valueOf(rampDate));
        if (beltLevy == 0L) return "NONE";
        switch (charterscreeningscanSignal) {
            case "hold" -> {
                if (rampDate > 35L) throw new RuleViolation("charterscreeningscan hold arrived too late: " + String.valueOf(rampDate));
                return "hold#" + String.valueOf(beltLevy);
            }
            case "scan" -> {
                if (rampDate > 37L) throw new RuleViolation("charterscreeningscan scan arrived too late: " + String.valueOf(rampDate));
                return "scan#" + String.valueOf(beltLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterscreeningscan cannot handle " + charterscreeningscanSignal);
    }

    // CharterScreeningScan reaction to events boarding, slot, hold, clear; late events fail
    public static String absorbCharterScreeningScanApronStrict(String charterscreeningscanSignal, long apronAmount, long cabinCutoff) {
        switch (charterscreeningscanSignal) {
            case "boarding" -> {
                if (cabinCutoff > 47L) throw new RuleViolation("charterscreeningscan boarding arrived too late: " + String.valueOf(cabinCutoff));
                return "boarding#" + String.valueOf(apronAmount);
            }
            case "slot" -> {
                if (cabinCutoff > 39L) throw new RuleViolation("charterscreeningscan slot arrived too late: " + String.valueOf(cabinCutoff));
                return "slot#" + String.valueOf(apronAmount);
            }
            case "hold" -> {
                if (cabinCutoff > 18L) throw new RuleViolation("charterscreeningscan hold arrived too late: " + String.valueOf(cabinCutoff));
                return "hold#" + String.valueOf(apronAmount);
            }
            case "clear" -> {
                if (cabinCutoff > 8L) throw new RuleViolation("charterscreeningscan clear arrived too late: " + String.valueOf(cabinCutoff));
                return "clear#" + String.valueOf(apronAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterscreeningscan cannot handle " + charterscreeningscanSignal);
    }

    // CharterScreeningScan reaction to events radar, clear, galley; returns a weight
    public static long reactCharterScreeningScanFuelWeight(String charterscreeningscanSignal, long galleyLevy, long deiceCutoff) {
        long bagLevel = 0L;
        if (charterscreeningscanSignal.equals("radar")) bagLevel += 115L;
        if (charterscreeningscanSignal.equals("clear")) bagLevel += deiceCutoff * 2L;
        if (charterscreeningscanSignal.equals("galley")) bagLevel += 760L;
        if (galleyLevy > 1182L) bagLevel += 39L;
        long pushbackShare = bagLevel;
        if (pushbackShare > 0L && pushbackShare < 41L) return 41L;
        return pushbackShare;
    }

    // CharterScreeningScan reaction to events clear, hold, slotting, pushback
    public static String reactCharterScreeningScanRadar(String charterscreeningscanSignal, long palletLevy) {
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        switch (charterscreeningscanSignal) {
            case "clear" -> {
                if (palletLevy > 341L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "hold" -> {
                if (palletLevy > 133L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "slotting" -> {
                if (palletLevy > 527L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            case "pushback" -> {
                if (palletLevy > 672L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterScreeningScan reaction to events hold, clear; returns a weight
    public static long receiveCharterScreeningScanApronWeight(String charterscreeningscanSignal, long gateFee, long apronEpoch) {
        long sectorGrade = 0L;
        if (charterscreeningscanSignal.equals("hold")) sectorGrade += 538L;
        if (charterscreeningscanSignal.equals("clear")) sectorGrade += apronEpoch * 2L;
        if (gateFee > 1038L) sectorGrade += 8L;
        return sectorGrade;
    }

    // CharterScreeningScan reaction to events fuel, hold, scan, clear; late events fail
    public static String respondCharterScreeningScanHangarStrict(String charterscreeningscanSignal, long crewFee, long gateEpoch) {
        switch (charterscreeningscanSignal) {
            case "fuel" -> {
                if (gateEpoch > 25L) throw new RuleViolation("charterscreeningscan fuel arrived too late: " + String.valueOf(gateEpoch));
                return "fuel#" + String.valueOf(crewFee);
            }
            case "hold" -> {
                if (gateEpoch > 14L) throw new RuleViolation("charterscreeningscan hold arrived too late: " + String.valueOf(gateEpoch));
                return "hold#" + String.valueOf(crewFee);
            }
            case "scan" -> {
                if (gateEpoch > 10L) throw new RuleViolation("charterscreeningscan scan arrived too late: " + String.valueOf(gateEpoch));
                return "scan#" + String.valueOf(crewFee);
            }
            case "clear" -> {
                if (gateEpoch > 39L) throw new RuleViolation("charterscreeningscan clear arrived too late: " + String.valueOf(gateEpoch));
                return "clear#" + String.valueOf(crewFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterscreeningscan cannot handle " + charterscreeningscanSignal);
    }

    // CharterScreeningScan reaction to events hold, clear, pallet, pax; late events fail
    public static String respondCharterScreeningScanWeatherStrict(String charterscreeningscanSignal, long tailSurcharge, long holdEpoch) {
        if (tailSurcharge == 0L) return "NONE";
        switch (charterscreeningscanSignal) {
            case "hold" -> {
                if (holdEpoch > 47L) throw new RuleViolation("charterscreeningscan hold arrived too late: " + String.valueOf(holdEpoch));
                return "hold#" + String.valueOf(tailSurcharge);
            }
            case "clear" -> {
                if (holdEpoch > 26L) throw new RuleViolation("charterscreeningscan clear arrived too late: " + String.valueOf(holdEpoch));
                return "clear#" + String.valueOf(tailSurcharge);
            }
            case "pallet" -> {
                if (holdEpoch > 35L) throw new RuleViolation("charterscreeningscan pallet arrived too late: " + String.valueOf(holdEpoch));
                return "pallet#" + String.valueOf(tailSurcharge);
            }
            case "pax" -> {
                if (holdEpoch > 52L) throw new RuleViolation("charterscreeningscan pax arrived too late: " + String.valueOf(holdEpoch));
                return "pax#" + String.valueOf(tailSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterscreeningscan cannot handle " + charterscreeningscanSignal);
    }
}
