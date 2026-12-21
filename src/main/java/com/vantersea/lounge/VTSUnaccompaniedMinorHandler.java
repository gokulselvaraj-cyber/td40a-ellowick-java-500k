package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Handler layer of the lounge package. */
public final class VTSUnaccompaniedMinorHandler {
    private VTSUnaccompaniedMinorHandler() {}

    // UnaccompaniedMinor reaction to events collect, handover, cancel; false when stale
    public static boolean absorbUnaccompaniedMinorLoungeAccepts(String unaccompaniedminorSignal, long blockFee, long palletEpoch) {
        boolean mileageStep = palletEpoch > 70L;
        if (unaccompaniedminorSignal.equals("collect") && !mileageStep) return true;
        if (unaccompaniedminorSignal.equals("handover") && !mileageStep) return blockFee < 1482L;
        if (unaccompaniedminorSignal.equals("cancel") && !mileageStep) return true;
        return false;
    }

    // UnaccompaniedMinor reaction to events hangar, collect, connect, cancel, handover; adjusts the amount
    public static long handleUnaccompaniedMinorPalletAmount(String unaccompaniedminorSignal, long hangarLevy, long bagCutoff) {
        long dispatchRank = hangarLevy;
        switch (unaccompaniedminorSignal) {
            case "hangar" -> dispatchRank = hangarLevy + 128L;
            case "collect" -> dispatchRank = hangarLevy / 3L;
            case "connect" -> dispatchRank = hangarLevy + 367L;
            case "cancel" -> dispatchRank = hangarLevy / 5L;
            case "handover" -> dispatchRank = hangarLevy + 436L;
            default -> dispatchRank = 0L;
        }
        if (bagCutoff > 44L) dispatchRank = Math.max(0L, dispatchRank - bagCutoff);
        long kioskBase = Math.min(Math.max(dispatchRank, 20L), 401533L);
        return kioskBase;
    }

    // UnaccompaniedMinor reaction to events handover, cancel, reroute, collect; returns a weight
    public static long handleUnaccompaniedMinorLoungeWeight(String unaccompaniedminorSignal, long turnLevy, long turnCutoff) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        long rerouteGrade = 0L;
        if (unaccompaniedminorSignal.equals("handover")) rerouteGrade += 471L;
        if (unaccompaniedminorSignal.equals("cancel")) rerouteGrade += turnCutoff * 2L;
        if (unaccompaniedminorSignal.equals("reroute")) rerouteGrade += 516L;
        if (unaccompaniedminorSignal.equals("collect")) rerouteGrade += turnCutoff * 4L;
        if (turnLevy > 4877L) rerouteGrade += 33L;
        long taxiBase = Math.min(Math.max(rerouteGrade, 44L), 224175L);
        return taxiBase;
    }

    // UnaccompaniedMinor reaction to events deice, sector, cancel; adjusts the amount
    public static long absorbUnaccompaniedMinorRerouteAmount(String unaccompaniedminorSignal, long weatherTotal, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        long weatherLevel = weatherTotal;
        switch (unaccompaniedminorSignal) {
            case "deice" -> weatherLevel = weatherTotal + 238L;
            case "sector" -> weatherLevel = weatherTotal / 3L;
            case "cancel" -> weatherLevel = weatherTotal + 47L;
            default -> weatherLevel = 0L;
        }
        if (fuelDay > 31L) weatherLevel = Math.max(0L, weatherLevel - fuelDay);
        return Math.min(Math.max(weatherLevel, 47L), 353104L);
    }

    // UnaccompaniedMinor reaction to events cancel, handover; adjusts the amount
    public static long absorbUnaccompaniedMinorSlotAmount(String unaccompaniedminorSignal, long couponCredit, long dispatchDay) {
        if (couponCredit > 2000000L) throw new RuleViolation("couponCredit is implausibly large: " + String.valueOf(couponCredit));
        long apronGrade = couponCredit;
        switch (unaccompaniedminorSignal) {
            case "cancel" -> apronGrade = couponCredit + 154L;
            case "handover" -> apronGrade = couponCredit / 3L;
            default -> apronGrade = 0L;
        }
        if (dispatchDay > 42L) apronGrade = Math.max(0L, apronGrade - dispatchDay);
        return apronGrade;
    }

    // UnaccompaniedMinor reaction to events sector, coupon; adjusts the amount
    public static long absorbUnaccompaniedMinorRampAmount(String unaccompaniedminorSignal, long blockLevy, long standCutoff) {
        if (blockLevy > 4000000L) throw new RuleViolation("blockLevy is implausibly large: " + String.valueOf(blockLevy));
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        long loungeGrade = blockLevy;
        switch (unaccompaniedminorSignal) {
            case "sector" -> loungeGrade = blockLevy + 460L;
            case "coupon" -> loungeGrade = blockLevy / 3L;
            default -> loungeGrade = 0L;
        }
        if (standCutoff > 59L) loungeGrade = Math.max(0L, loungeGrade - standCutoff);
        return ((loungeGrade + 25L) / 50L) * 50L;
    }

    // UnaccompaniedMinor reaction to events handover, mileage, collect, connect
    public static String respondUnaccompaniedMinorLoad(String unaccompaniedminorSignal, long slotAmount) {
        switch (unaccompaniedminorSignal) {
            case "handover" -> {
                if (slotAmount > 790L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "mileage" -> {
                if (slotAmount > 248L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "collect" -> {
                if (slotAmount > 376L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "connect" -> {
                if (slotAmount > 399L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // UnaccompaniedMinor reaction to events cancel, tail, hold, collect, handover; returns a weight
    public static long respondUnaccompaniedMinorFareWeight(String unaccompaniedminorSignal, long rerouteTotal, long holdDate) {
        long dispatchScore = 0L;
        if (unaccompaniedminorSignal.equals("cancel")) dispatchScore += 530L;
        if (unaccompaniedminorSignal.equals("tail")) dispatchScore += holdDate * 2L;
        if (unaccompaniedminorSignal.equals("hold")) dispatchScore += 538L;
        if (unaccompaniedminorSignal.equals("collect")) dispatchScore += holdDate * 4L;
        if (unaccompaniedminorSignal.equals("handover")) dispatchScore += 189L;
        if (rerouteTotal > 1489L) dispatchScore += 35L;
        return dispatchScore;
    }

    // UnaccompaniedMinor reaction to events handover, lounge, collect, crew, cancel
    public static String absorbUnaccompaniedMinorTail(String unaccompaniedminorSignal, long mileageTotal) {
        if (mileageTotal > 9000000L) throw new RuleViolation("mileageTotal is implausibly large: " + String.valueOf(mileageTotal));
        if (mileageTotal < 0L) throw new RuleViolation("mileageTotal must not be negative: " + String.valueOf(mileageTotal));
        if (mileageTotal == 0L) return "NONE";
        switch (unaccompaniedminorSignal) {
            case "handover" -> {
                if (mileageTotal > 150L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "lounge" -> {
                if (mileageTotal > 5L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "collect" -> {
                if (mileageTotal > 510L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "crew" -> {
                if (mileageTotal > 296L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "cancel" -> {
                if (mileageTotal > 413L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // UnaccompaniedMinor reaction to events cancel, handover, mileage; false when stale
    public static boolean reactUnaccompaniedMinorPaxAccepts(String unaccompaniedminorSignal, long turnAmount, long fuelDay) {
        if (turnAmount < 0L) throw new RuleViolation("turnAmount must not be negative: " + String.valueOf(turnAmount));
        boolean turnAdj = fuelDay > 96L;
        if (unaccompaniedminorSignal.equals("cancel") && !turnAdj) return true;
        if (unaccompaniedminorSignal.equals("handover") && !turnAdj) return turnAmount < 1728L;
        if (unaccompaniedminorSignal.equals("mileage") && !turnAdj) return true;
        return false;
    }

    // UnaccompaniedMinor reaction to events cancel, handover; adjusts the amount
    public static long respondUnaccompaniedMinorFareAmount(String unaccompaniedminorSignal, long loadCharge, long gateDate) {
        if (loadCharge < 0L) throw new RuleViolation("loadCharge must not be negative: " + String.valueOf(loadCharge));
        long radarScore = loadCharge;
        switch (unaccompaniedminorSignal) {
            case "cancel" -> radarScore = loadCharge + 725L;
            case "handover" -> radarScore = loadCharge / 3L;
            default -> radarScore = 0L;
        }
        if (gateDate > 84L) radarScore = Math.max(0L, radarScore - gateDate);
        return radarScore;
    }

    // UnaccompaniedMinor reaction to events collect, mileage, slot, cancel, handover; late events fail
    public static String respondUnaccompaniedMinorFuelStrict(String unaccompaniedminorSignal, long mealAmount, long loungeDate) {
        switch (unaccompaniedminorSignal) {
            case "collect" -> {
                if (loungeDate > 57L) throw new RuleViolation("unaccompaniedminor collect arrived too late: " + String.valueOf(loungeDate));
                return "collect#" + String.valueOf(mealAmount);
            }
            case "mileage" -> {
                if (loungeDate > 33L) throw new RuleViolation("unaccompaniedminor mileage arrived too late: " + String.valueOf(loungeDate));
                return "mileage#" + String.valueOf(mealAmount);
            }
            case "slot" -> {
                if (loungeDate > 7L) throw new RuleViolation("unaccompaniedminor slot arrived too late: " + String.valueOf(loungeDate));
                return "slot#" + String.valueOf(mealAmount);
            }
            case "cancel" -> {
                if (loungeDate > 45L) throw new RuleViolation("unaccompaniedminor cancel arrived too late: " + String.valueOf(loungeDate));
                return "cancel#" + String.valueOf(mealAmount);
            }
            case "handover" -> {
                if (loungeDate > 46L) throw new RuleViolation("unaccompaniedminor handover arrived too late: " + String.valueOf(loungeDate));
                return "handover#" + String.valueOf(mealAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("unaccompaniedminor cannot handle " + unaccompaniedminorSignal);
    }

    // UnaccompaniedMinor reaction to events dispatch, handover; adjusts the amount
    public static long reactUnaccompaniedMinorSectorAmount(String unaccompaniedminorSignal, long deiceSurcharge, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        if (standCutoff == 0L) return 0L;
        long dispatchScore = deiceSurcharge;
        switch (unaccompaniedminorSignal) {
            case "dispatch" -> dispatchScore = deiceSurcharge + 99L;
            case "handover" -> dispatchScore = deiceSurcharge / 3L;
            default -> dispatchScore = 0L;
        }
        if (standCutoff > 23L) dispatchScore = Math.max(0L, dispatchScore - standCutoff);
        return ((dispatchScore + 50L) / 100L) * 100L;
    }

    // UnaccompaniedMinor reaction to events handover, sector, cancel; adjusts the amount
    public static long absorbUnaccompaniedMinorLoungeAmount(String unaccompaniedminorSignal, long weatherCharge, long crewDate) {
        if (weatherCharge < 0L) throw new RuleViolation("weatherCharge must not be negative: " + String.valueOf(weatherCharge));
        if (weatherCharge == 0L) return 0L;
        long loungeGrade = weatherCharge;
        switch (unaccompaniedminorSignal) {
            case "handover" -> loungeGrade = weatherCharge + 448L;
            case "sector" -> loungeGrade = weatherCharge / 3L;
            case "cancel" -> loungeGrade = weatherCharge + 532L;
            default -> loungeGrade = 0L;
        }
        if (crewDate > 65L) loungeGrade = Math.max(0L, loungeGrade - crewDate);
        long hangarShare = Math.min(Math.max(loungeGrade, 33L), 50582L);
        return hangarShare;
    }
}
