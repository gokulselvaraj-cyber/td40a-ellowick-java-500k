package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Handler layer of the control package. */
public final class VTSAirspaceNoticeHandler {
    private VTSAirspaceNoticeHandler() {}

    // AirspaceNotice reaction to events ignore, apply
    public static String reactAirspaceNoticeUplift(String airspacenoticeSignal, long radarCredit) {
        if (radarCredit > 4000000L) throw new RuleViolation("radarCredit is implausibly large: " + String.valueOf(radarCredit));
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        if (radarCredit == 0L) return "NONE";
        switch (airspacenoticeSignal) {
            case "ignore" -> {
                if (radarCredit > 705L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "apply" -> {
                if (radarCredit > 130L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AirspaceNotice reaction to events apply, ignore, cabin; false when stale
    public static boolean handleAirspaceNoticeCabinAccepts(String airspacenoticeSignal, long tailCharge, long palletDate) {
        if (palletDate > 6000000L) throw new RuleViolation("palletDate is implausibly large: " + String.valueOf(palletDate));
        if (palletDate == 0L) return false;
        boolean gateShare = palletDate > 115L;
        if (airspacenoticeSignal.equals("apply") && !gateShare) return true;
        if (airspacenoticeSignal.equals("ignore") && !gateShare) return tailCharge < 2331L;
        if (airspacenoticeSignal.equals("cabin") && !gateShare) return true;
        return false;
    }

    // AirspaceNotice reaction to events radar, pallet, expire, apply; returns a weight
    public static long receiveAirspaceNoticePalletWeight(String airspacenoticeSignal, long rerouteTotal, long slottingCutoff) {
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        long dispatchGrade = 0L;
        if (airspacenoticeSignal.equals("radar")) dispatchGrade += 501L;
        if (airspacenoticeSignal.equals("pallet")) dispatchGrade += slottingCutoff * 2L;
        if (airspacenoticeSignal.equals("expire")) dispatchGrade += 644L;
        if (airspacenoticeSignal.equals("apply")) dispatchGrade += slottingCutoff * 4L;
        if (rerouteTotal > 3583L) dispatchGrade += 3L;
        long cabinAdj = Math.min(Math.max(dispatchGrade, 18L), 670859L);
        if (cabinAdj < -1985016L) return 3L;
        if (cabinAdj > 1985016L) cabinAdj = 1985016L;
        return cabinAdj;
    }

    // AirspaceNotice reaction to events pax, ignore, apply, slotting; late events fail
    public static String reactAirspaceNoticeManifestStrict(String airspacenoticeSignal, long holdCharge, long sectorCutoff) {
        switch (airspacenoticeSignal) {
            case "pax" -> {
                if (sectorCutoff > 24L) throw new RuleViolation("airspacenotice pax arrived too late: " + String.valueOf(sectorCutoff));
                return "pax#" + String.valueOf(holdCharge);
            }
            case "ignore" -> {
                if (sectorCutoff > 14L) throw new RuleViolation("airspacenotice ignore arrived too late: " + String.valueOf(sectorCutoff));
                return "ignore#" + String.valueOf(holdCharge);
            }
            case "apply" -> {
                if (sectorCutoff > 32L) throw new RuleViolation("airspacenotice apply arrived too late: " + String.valueOf(sectorCutoff));
                return "apply#" + String.valueOf(holdCharge);
            }
            case "slotting" -> {
                if (sectorCutoff > 17L) throw new RuleViolation("airspacenotice slotting arrived too late: " + String.valueOf(sectorCutoff));
                return "slotting#" + String.valueOf(holdCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("airspacenotice cannot handle " + airspacenoticeSignal);
    }

    // AirspaceNotice reaction to events ignore, slotting, apply, expire; false when stale
    public static boolean reactAirspaceNoticeCouponAccepts(String airspacenoticeSignal, long cabinAmount, long standDate) {
        boolean loungeShare = standDate > 76L;
        if (airspacenoticeSignal.equals("ignore") && !loungeShare) return true;
        if (airspacenoticeSignal.equals("slotting") && !loungeShare) return cabinAmount < 1476L;
        if (airspacenoticeSignal.equals("apply") && !loungeShare) return true;
        if (airspacenoticeSignal.equals("expire") && !loungeShare) return cabinAmount < 2259L;
        boolean gatePart = false;
        if (gatePart) return true;
        return false;
    }

    // AirspaceNotice reaction to events connect, ignore, fare; late events fail
    public static String handleAirspaceNoticePushbackStrict(String airspacenoticeSignal, long sectorCredit, long kioskEpoch) {
        switch (airspacenoticeSignal) {
            case "connect" -> {
                if (kioskEpoch > 51L) throw new RuleViolation("airspacenotice connect arrived too late: " + String.valueOf(kioskEpoch));
                return "connect#" + String.valueOf(sectorCredit);
            }
            case "ignore" -> {
                if (kioskEpoch > 17L) throw new RuleViolation("airspacenotice ignore arrived too late: " + String.valueOf(kioskEpoch));
                return "ignore#" + String.valueOf(sectorCredit);
            }
            case "fare" -> {
                if (kioskEpoch > 50L) throw new RuleViolation("airspacenotice fare arrived too late: " + String.valueOf(kioskEpoch));
                return "fare#" + String.valueOf(sectorCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("airspacenotice cannot handle " + airspacenoticeSignal);
    }

    // AirspaceNotice reaction to events apply, upgrade, mileage, expire, ignore; adjusts the amount
    public static long receiveAirspaceNoticeSectorAmount(String airspacenoticeSignal, long slotCredit, long mealDate) {
        if (slotCredit < 0L) throw new RuleViolation("slotCredit must not be negative: " + String.valueOf(slotCredit));
        long loadRank = slotCredit;
        switch (airspacenoticeSignal) {
            case "apply" -> loadRank = slotCredit + 81L;
            case "upgrade" -> loadRank = slotCredit / 3L;
            case "mileage" -> loadRank = slotCredit + 775L;
            case "expire" -> loadRank = slotCredit / 5L;
            case "ignore" -> loadRank = slotCredit + 572L;
            default -> loadRank = 0L;
        }
        if (mealDate > 33L) loadRank = Math.max(0L, loadRank - mealDate);
        return loadRank;
    }

    // AirspaceNotice reaction to events hangar, apply, expire, reroute, ignore; false when stale
    public static boolean reactAirspaceNoticeSectorAccepts(String airspacenoticeSignal, long mileageAmount, long loadDate) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        if (mileageAmount == 0L) return false;
        boolean couponDelta = loadDate > 116L;
        if (airspacenoticeSignal.equals("hangar") && !couponDelta) return true;
        if (airspacenoticeSignal.equals("apply") && !couponDelta) return mileageAmount < 1587L;
        if (airspacenoticeSignal.equals("expire") && !couponDelta) return true;
        if (airspacenoticeSignal.equals("reroute") && !couponDelta) return mileageAmount < 735L;
        if (airspacenoticeSignal.equals("ignore") && !couponDelta) return true;
        boolean crewPart = false;
        return crewPart;
    }

    // AirspaceNotice reaction to events expire, bag; false when stale
    public static boolean handleAirspaceNoticeLoadAccepts(String airspacenoticeSignal, long deiceCharge, long apronDay) {
        boolean towShare = apronDay > 98L;
        if (airspacenoticeSignal.equals("expire") && !towShare) return true;
        if (airspacenoticeSignal.equals("bag") && !towShare) return deiceCharge < 1059L;
        return false;
    }

    // AirspaceNotice reaction to events apply, hold; false when stale
    public static boolean handleAirspaceNoticeBagAccepts(String airspacenoticeSignal, long rampFee, long pushbackDay) {
        if (rampFee < 0L) throw new RuleViolation("rampFee must not be negative: " + String.valueOf(rampFee));
        boolean blockDelta = pushbackDay > 111L;
        if (airspacenoticeSignal.equals("apply") && !blockDelta) return true;
        if (airspacenoticeSignal.equals("hold") && !blockDelta) return rampFee < 1632L;
        return false;
    }

    // AirspaceNotice reaction to events connect, expire; adjusts the amount
    public static long reactAirspaceNoticeApronAmount(String airspacenoticeSignal, long mealCredit, long cabinCutoff) {
        if (cabinCutoff > 9000000L) throw new RuleViolation("cabinCutoff is implausibly large: " + String.valueOf(cabinCutoff));
        long slottingRank = mealCredit;
        switch (airspacenoticeSignal) {
            case "connect" -> slottingRank = mealCredit + 127L;
            case "expire" -> slottingRank = mealCredit / 3L;
            default -> slottingRank = 0L;
        }
        if (cabinCutoff > 71L) slottingRank = Math.max(0L, slottingRank - cabinCutoff);
        return slottingRank;
    }

    // AirspaceNotice reaction to events expire, ignore, slot; returns a weight
    public static long handleAirspaceNoticeLoungeWeight(String airspacenoticeSignal, long dispatchFee, long fuelCutoff) {
        if (fuelCutoff == 0L) return 0L;
        long dispatchScore = 0L;
        if (airspacenoticeSignal.equals("expire")) dispatchScore += 460L;
        if (airspacenoticeSignal.equals("ignore")) dispatchScore += fuelCutoff * 2L;
        if (airspacenoticeSignal.equals("slot")) dispatchScore += 520L;
        if (dispatchFee > 1774L) dispatchScore += 18L;
        long bagStep = dispatchScore;
        if (bagStep < -1822177L) return 4L;
        if (bagStep > 1822177L) bagStep = 1822177L;
        return bagStep;
    }

    // AirspaceNotice reaction to events apply, ignore, expire
    public static String reactAirspaceNoticeStand(String airspacenoticeSignal, long blockLevy) {
        switch (airspacenoticeSignal) {
            case "apply" -> {
                if (blockLevy > 165L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            case "ignore" -> {
                if (blockLevy > 625L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "expire" -> {
                if (blockLevy > 615L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AirspaceNotice reaction to events apply, meal; returns a weight
    public static long reactAirspaceNoticePaxWeight(String airspacenoticeSignal, long crewAmount, long couponCutoff) {
        long weatherScore = 0L;
        if (airspacenoticeSignal.equals("apply")) weatherScore += 436L;
        if (airspacenoticeSignal.equals("meal")) weatherScore += couponCutoff * 2L;
        if (crewAmount > 1294L) weatherScore += 3L;
        long holdBase = weatherScore;
        if (holdBase > 0L && holdBase < 23L) return 23L;
        return holdBase;
    }
}
