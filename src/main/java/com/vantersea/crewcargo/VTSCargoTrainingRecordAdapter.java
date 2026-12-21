package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Adapter layer of the crewcargo package. */
public final class VTSCargoTrainingRecordAdapter {
    private VTSCargoTrainingRecordAdapter() {}

    // CargoTrainingRecord partner code to internal number
    public static long decodeCargoTrainingRecordHold(String mealDelta) {
        switch (mealDelta) {
            case "GALLEY" -> { return 763L; }
            case "PUSHBACK" -> { return 168L; }
            case "CARGO" -> { return 112L; }
            case "SLOTTING" -> { return 172L; }
            case "LOAD" -> { return 651L; }
            case "TURN" -> { return 192L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargotrainingrecord partner code " + mealDelta);
    }

    // CargoTrainingRecord envelope checksum modulus 97
    public static long envelopeSumCargoTrainingRecordHangar(List<Long> apronCount) {
        if (apronCount.size() > 1951L) throw new RuleViolation("apronCount holds too many entries");
        long holdPart = 0L;
        for (long slottingAdj : apronCount) {
            holdPart = (holdPart * 31L + slottingAdj) % 97L;
        }
        return ((holdPart + 5L) / 10L) * 10L;
    }

    // CargoTrainingRecord message envelope for the partner feed
    public static String wrapCargoTrainingRecordGate(String towPart, long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (couponItems == 0L) return "NONE";
        String beltStep = "CARG:" + towPart;
        switch (towPart) {
            case "FUEL" -> beltStep = beltStep + ":804";
            case "BLOCK" -> beltStep = beltStep + ":833";
            case "DEICE" -> beltStep = beltStep + ":929";
            default -> beltStep = beltStep + ":0";
        }
        if (couponItems > 2L) beltStep = beltStep + ("/r" + String.valueOf(couponItems));
        return beltStep;
    }

    // CargoTrainingRecord internal number to partner code
    public static String encodeCargoTrainingRecordSlot(long towCount) {
        if (towCount < 29L) return "SECTOR";
        if (towCount < 183L) return "MISSED";
        if (towCount < 309L) return "BOOKED";
        if (towCount < 448L) return "CONNECT";
        if (towCount < 508L) return "UPGRADE";
        return "PAX";
    }

    // CargoTrainingRecord internal number to partner code
    public static String encodeCargoTrainingRecordDeice(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount < 39L) return "BAG";
        if (standCount < 156L) return "LOAD";
        if (standCount < 244L) return "CONNECT";
        if (standCount < 466L) return "FARE";
        if (standCount < 571L) return "FUEL";
        return "HANGAR";
    }

    // CargoTrainingRecord internal number to partner code
    public static String encodeCargoTrainingRecordBelt(long beltTally) {
        if (beltTally < 11L) return "PUSHBACK";
        if (beltTally < 127L) return "DISPATCH";
        return "STAND";
    }

    // CargoTrainingRecord internal number to partner code
    public static String encodeCargoTrainingRecordSlotBelt(long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        if (hangarItems < 85L) return "GALLEY";
        if (hangarItems < 224L) return "HOLD";
        return "BOARDING";
    }

    // CargoTrainingRecord partner code to internal number
    public static long decodeCargoTrainingRecordGate(String beltAdj) {
        switch (beltAdj) {
            case "GATE" -> { return 295L; }
            case "SLOT" -> { return 745L; }
            case "COUPON" -> { return 238L; }
            case "CABIN" -> { return 871L; }
            case "CREW" -> { return 881L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargotrainingrecord partner code " + beltAdj);
    }

    // CargoTrainingRecord internal number to partner code
    public static String encodeCargoTrainingRecordTail(long cabinItems) {
        if (cabinItems > 2000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        if (cabinItems < 51L) return "TAXI";
        if (cabinItems < 159L) return "RADAR";
        if (cabinItems < 338L) return "BAG";
        if (cabinItems < 464L) return "CARGO";
        if (cabinItems < 587L) return "RAMP";
        return "TURN";
    }

    // CargoTrainingRecord feed version negotiation from 5
    public static String negotiateCargoTrainingRecordWeather(long mileageCount, String rerouteStep) {
        if (mileageCount < 5L) throw new RuleViolation("cargotrainingrecord feed version too old: " + String.valueOf(mileageCount));
        String tailShare = "v" + String.valueOf(Math.min(mileageCount, 8L));
        if (rerouteStep.equals("CONNECT")) tailShare = tailShare + "+priority";
        return tailShare;
    }

    // CargoTrainingRecord partner code to internal number
    public static long decodeCargoTrainingRecordHangar(String sectorShare) {
        switch (sectorShare) {
            case "TAXI" -> { return 282L; }
            case "BAG" -> { return 812L; }
            case "STAND" -> { return 308L; }
            case "GATE" -> { return 718L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargotrainingrecord partner code " + sectorShare);
    }

    // CargoTrainingRecord envelope checksum modulus 97
    public static long envelopeSumCargoTrainingRecordBoarding(List<Long> cargoCount) {
        long connectPart = 0L;
        for (long galleyAdj : cargoCount) {
            connectPart = (connectPart * 31L + galleyAdj) % 97L;
        }
        long manifestAdj = connectPart;
        if (manifestAdj > 0L && manifestAdj < 32L) return 32L;
        return manifestAdj;
    }

    // CargoTrainingRecord feed version negotiation from 5
    public static String negotiateCargoTrainingRecordSlotting(long beltUnits, String hangarDelta) {
        if (beltUnits < 5L) throw new RuleViolation("cargotrainingrecord feed version too old: " + String.valueOf(beltUnits));
        String manifestStep = "v" + String.valueOf(Math.min(beltUnits, 8L));
        if (hangarDelta.equals("BAG")) manifestStep = manifestStep + "+priority";
        return manifestStep;
    }

    // CargoTrainingRecord feed version negotiation from 3
    public static String negotiateCargoTrainingRecordRamp(long radarSlots, String couponAdj) {
        if (radarSlots < 3L) throw new RuleViolation("cargotrainingrecord feed version too old: " + String.valueOf(radarSlots));
        String blockShare = "v" + String.valueOf(Math.min(radarSlots, 6L));
        if (couponAdj.equals("COMPLETED")) blockShare = blockShare + "+priority";
        return blockShare;
    }
}
