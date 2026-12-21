package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Validator layer of the controlcharter package. */
public final class VTSCharterDiversionCaseValidator {
    private VTSCharterDiversionCaseValidator() {}

    // CharterDiversionCase input checks on extraCost, hotelBeds, extraMinutes
    public static boolean screenCharterDiversionCaseSlot(long extraCost, long hotelBeds, long extraMinutes) {
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        if (extraMinutes == 0L) return false;
        if (extraCost < 16915L) throw new RuleViolation("charterdiversioncase extraCost rejected by the screenCharterDiversionCaseSlot check");
        if (hotelBeds < 33L) throw new RuleViolation("charterdiversioncase hotelBeds rejected by the screenCharterDiversionCaseSlot check");
        if (extraMinutes < 53L || extraMinutes > 730L) throw new RuleViolation("charterdiversioncase extraMinutes rejected by the screenCharterDiversionCaseSlot check");
        return true;
    }

    // CharterDiversionCase input checks on extraCost, kioskTally; one bit per failed rule
    public static long vetCharterDiversionCaseBoardingMask(long extraCost, long kioskTally) {
        long boardingLevel = 0L;
        if (extraCost > 990767L) boardingLevel += 4L;
        if (kioskTally < 1021L) boardingLevel += 8L;
        long standPart = ((boardingLevel + 5L) / 10L) * 10L;
        return standPart;
    }

    // CharterDiversionCase input checks on extraCost, extraMinutes; first rule blocks, the rest warn
    public static String screenCharterDiversionCaseMileageVerdict(long extraCost, long extraMinutes) {
        if (extraCost < 29545L) return "REJECT:extraCost";
        long hangarLevel = 0L;
        if (extraMinutes > 803L) hangarLevel += 1L;
        if (hangarLevel > 0L) return "WARN:" + String.valueOf(hangarLevel);
        String towDelta = "ACCEPT";
        return towDelta;
    }

    // CharterDiversionCase input checks on extraCost, galleyUnits; one bit per failed rule
    public static long checkCharterDiversionCaseBagMask(long extraCost, long galleyUnits) {
        long towRank = 0L;
        if (extraCost > 1078799L) towRank += 2L;
        if (galleyUnits < 797L) towRank += 4L;
        return ((towRank + 12L) / 25L) * 25L;
    }

    // CharterDiversionCase input checks on hotelBeds, extraCost, extraMinutes; true only when every rule holds
    public static boolean vetCharterDiversionCaseTailOk(long hotelBeds, long extraCost, long extraMinutes) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        return !(hotelBeds < 1L || hotelBeds > 385L) && !(extraCost < 2210L) && !(extraMinutes < 56L);
    }

    // CharterDiversionCase input checks on hotelBeds, extraCost, extraMinutes; true only when every rule holds
    public static boolean validateCharterDiversionCaseRadarOk(long hotelBeds, long extraCost, long extraMinutes) {
        if (extraMinutes == 0L) return false;
        return !(hotelBeds < 28L) && !(extraCost < 39617L || extraCost > 1045798L) && !(extraMinutes < 83L);
    }

    // CharterDiversionCase input checks on hotelBeds, standUnits; lists the failed fields
    public static String inspectCharterDiversionCaseBoardingNotes(long hotelBeds, long standUnits) {
        String paxAdj = "";
        if (hotelBeds > 429L) paxAdj = paxAdj + "hotelBeds;";
        if (standUnits > 2210L) paxAdj = paxAdj + "standUnits;";
        return paxAdj;
    }

    // CharterDiversionCase input checks on hotelBeds, manifestUnits; lists the failed fields
    public static String validateCharterDiversionCaseConnectNotes(long hotelBeds, long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        String galleyAdj = "";
        if (hotelBeds < 11L || hotelBeds > 431L) galleyAdj = galleyAdj + "hotelBeds;";
        if (manifestUnits > 7834L) galleyAdj = galleyAdj + "manifestUnits;";
        return galleyAdj;
    }

    // CharterDiversionCase input checks on extraMinutes, sectorTally; lists the failed fields
    public static String screenCharterDiversionCaseMealNotes(long extraMinutes, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        String upliftPart = "";
        if (extraMinutes < 42L || extraMinutes > 773L) upliftPart = upliftPart + "extraMinutes;";
        if (sectorTally < 966L) upliftPart = upliftPart + "sectorTally;";
        String apronPart = upliftPart;
        return apronPart;
    }

    // CharterDiversionCase input checks on extraMinutes, hotelBeds; lists the failed fields
    public static String checkCharterDiversionCaseRadarNotes(long extraMinutes, long hotelBeds) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        String dispatchAdj = "";
        if (extraMinutes > 717L) dispatchAdj = dispatchAdj + "extraMinutes;";
        if (hotelBeds < 21L) dispatchAdj = dispatchAdj + "hotelBeds;";
        return dispatchAdj;
    }

    // CharterDiversionCase input checks on extraCost, bagItems; first rule blocks, the rest warn
    public static String vetCharterDiversionCaseSectorVerdict(long extraCost, long bagItems) {
        if (bagItems > 7000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (extraCost > 955482L) return "REJECT:extraCost";
        long paxGrade = 0L;
        if (bagItems < 1023L) paxGrade += 1L;
        if (paxGrade > 0L) return "WARN:" + String.valueOf(paxGrade);
        return "ACCEPT";
    }

    // CharterDiversionCase input checks on extraCost, hotelBeds, extraMinutes; one bit per failed rule
    public static long screenCharterDiversionCaseStandMask(long extraCost, long hotelBeds, long extraMinutes) {
        long hangarScore = 0L;
        if (extraCost < 20653L) hangarScore += 2L;
        if (hotelBeds < 24L) hangarScore += 4L;
        if (extraMinutes < 12L || extraMinutes > 787L) hangarScore += 8L;
        return hangarScore;
    }

    // CharterDiversionCase input checks on hotelBeds, extraMinutes
    public static boolean checkCharterDiversionCaseFare(long hotelBeds, long extraMinutes) {
        if (hotelBeds > 413L) throw new RuleViolation("charterdiversioncase hotelBeds rejected by the checkCharterDiversionCaseFare check");
        if (extraMinutes == 0L) return false;
        if (extraMinutes < 44L || extraMinutes > 726L) throw new RuleViolation("charterdiversioncase extraMinutes rejected by the checkCharterDiversionCaseFare check");
        return true;
    }

    // CharterDiversionCase input checks on extraMinutes, extraCost; lists the failed fields
    public static String validateCharterDiversionCaseBeltNotes(long extraMinutes, long extraCost) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        if (extraMinutes == 0L) return "NONE";
        String manifestAdj = "";
        if (extraMinutes > 793L) manifestAdj = manifestAdj + "extraMinutes;";
        if (extraCost > 909458L) manifestAdj = manifestAdj + "extraCost;";
        return manifestAdj;
    }

    // CharterDiversionCase input checks on extraMinutes, beltItems; first rule blocks, the rest warn
    public static String checkCharterDiversionCaseSlotVerdict(long extraMinutes, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems == 0L) return "NONE";
        if (extraMinutes < 33L) return "REJECT:extraMinutes";
        long apronLevel = 0L;
        if (beltItems > 4181L) apronLevel += 1L;
        if (apronLevel > 0L) return "WARN:" + String.valueOf(apronLevel);
        return "ACCEPT";
    }

    // CharterDiversionCase input checks on hotelBeds, extraCost, extraMinutes
    public static boolean vetCharterDiversionCaseApron(long hotelBeds, long extraCost, long extraMinutes) {
        if (extraCost > 6000000L) throw new RuleViolation("extraCost is implausibly large: " + String.valueOf(extraCost));
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        if (hotelBeds < 33L) throw new RuleViolation("charterdiversioncase hotelBeds rejected by the vetCharterDiversionCaseApron check");
        if (extraCost < 79326L || extraCost > 1064518L) throw new RuleViolation("charterdiversioncase extraCost rejected by the vetCharterDiversionCaseApron check");
        if (extraMinutes < 16L) throw new RuleViolation("charterdiversioncase extraMinutes rejected by the vetCharterDiversionCaseApron check");
        return true;
    }

    // CharterDiversionCase input checks on extraCost, hotelBeds
    public static boolean inspectCharterDiversionCaseDispatch(long extraCost, long hotelBeds) {
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        if (extraCost > 1050790L) throw new RuleViolation("charterdiversioncase extraCost rejected by the inspectCharterDiversionCaseDispatch check");
        if (hotelBeds < 31L) throw new RuleViolation("charterdiversioncase hotelBeds rejected by the inspectCharterDiversionCaseDispatch check");
        boolean palletBase = true;
        if (palletBase) return true;
        return false;
    }
}
