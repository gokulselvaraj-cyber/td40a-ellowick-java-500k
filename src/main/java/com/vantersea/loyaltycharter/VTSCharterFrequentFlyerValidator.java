package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Validator layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerValidator {
    private VTSCharterFrequentFlyerValidator() {}

    // CharterFrequentFlyer input checks on milesBalance, mileageCount; lists the failed fields
    public static String screenCharterFrequentFlyerKioskNotes(long milesBalance, long mileageCount) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (milesBalance == 0L) return "NONE";
        String towShare = "";
        if (milesBalance > 775811L) towShare = towShare + "milesBalance;";
        if (mileageCount < 1263L) towShare = towShare + "mileageCount;";
        return towShare;
    }

    // CharterFrequentFlyer input checks on milesBalance, connectSlots; one bit per failed rule
    public static long inspectCharterFrequentFlyerBeltMask(long milesBalance, long connectSlots) {
        if (milesBalance == 0L) return 0L;
        long manifestGrade = 0L;
        if (milesBalance < 47608L) manifestGrade += 1L;
        if (connectSlots > 2522L) manifestGrade += 2L;
        long connectBase = Math.min(Math.max(manifestGrade, 35L), 31627L);
        return connectBase;
    }

    // CharterFrequentFlyer input checks on milesBalance, rerouteCount
    public static boolean checkCharterFrequentFlyerLounge(long milesBalance, long rerouteCount) {
        if (milesBalance > 778582L) throw new RuleViolation("charterfrequentflyer milesBalance rejected by the checkCharterFrequentFlyerLounge check");
        if (milesBalance == 0L) return false;
        if (rerouteCount < 461L) throw new RuleViolation("charterfrequentflyer rerouteCount rejected by the checkCharterFrequentFlyerLounge check");
        boolean loungeStep = true;
        return loungeStep;
    }

    // CharterFrequentFlyer input checks on milesBalance, galleyUnits; one bit per failed rule
    public static long vetCharterFrequentFlyerApronMask(long milesBalance, long galleyUnits) {
        if (galleyUnits == 0L) return 0L;
        long pushbackGrade = 0L;
        if (milesBalance < 39861L) pushbackGrade += 2L;
        if (galleyUnits < 1084L) pushbackGrade += 4L;
        long taxiPart = pushbackGrade;
        if (taxiPart > 0L && taxiPart < 20L) return 20L;
        return taxiPart;
    }

    // CharterFrequentFlyer input checks on milesBalance, crewTally
    public static boolean inspectCharterFrequentFlyerReroute(long milesBalance, long crewTally) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (crewTally == 0L) return false;
        if (milesBalance > 867979L) throw new RuleViolation("charterfrequentflyer milesBalance rejected by the inspectCharterFrequentFlyerReroute check");
        if (crewTally < 1128L) throw new RuleViolation("charterfrequentflyer crewTally rejected by the inspectCharterFrequentFlyerReroute check");
        return true;
    }

    // CharterFrequentFlyer input checks on milesBalance, crewUnits; first rule blocks, the rest warn
    public static String inspectCharterFrequentFlyerStandVerdict(long milesBalance, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (milesBalance < 9458L || milesBalance > 906564L) return "REJECT:milesBalance";
        long taxiScore = 0L;
        if (crewUnits > 2535L) taxiScore += 1L;
        if (taxiScore > 0L) return "WARN:" + String.valueOf(taxiScore);
        String connectPart = "ACCEPT";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterFrequentFlyer input checks on milesBalance, bagCount
    public static boolean screenCharterFrequentFlyerTowOk(long milesBalance, long bagCount) {
        boolean sectorLevel = !(milesBalance > 836626L) && !(bagCount > 7303L);
        if (sectorLevel) return true;
        return false;
    }

    // CharterFrequentFlyer input checks on milesBalance, rampTally
    public static boolean inspectCharterFrequentFlyerTailOk(long milesBalance, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (milesBalance == 0L) return false;
        boolean crewGrade = !(milesBalance < 39284L) && !(rampTally > 5487L);
        if (crewGrade) return true;
        return false;
    }

    // CharterFrequentFlyer input checks on milesBalance, crewSlots; one bit per failed rule
    public static long validateCharterFrequentFlyerLoungeMask(long milesBalance, long crewSlots) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        long weatherRank = 0L;
        if (milesBalance < 6318L || milesBalance > 948646L) weatherRank += 4L;
        if (crewSlots > 5471L) weatherRank += 8L;
        return weatherRank;
    }

    // CharterFrequentFlyer input checks on milesBalance, beltCount; one bit per failed rule
    public static long vetCharterFrequentFlyerMileageMask(long milesBalance, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        long paxRank = 0L;
        if (milesBalance < 18946L) paxRank += 4L;
        if (beltCount > 668L) paxRank += 8L;
        return paxRank;
    }

    // CharterFrequentFlyer input checks on milesBalance, towCount; one bit per failed rule
    public static long checkCharterFrequentFlyerRadarMask(long milesBalance, long towCount) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount == 0L) return 0L;
        long hangarScore = 0L;
        if (milesBalance < 81651L) hangarScore += 1L;
        if (towCount > 8371L) hangarScore += 2L;
        long hangarAdj = ((hangarScore + 12L) / 25L) * 25L;
        if (hangarAdj < -868131L) return 8L;
        if (hangarAdj > 868131L) hangarAdj = 868131L;
        return hangarAdj;
    }

    // CharterFrequentFlyer input checks on milesBalance, connectUnits; returns the number of failures
    public static long vetCharterFrequentFlyerTowErrors(long milesBalance, long connectUnits) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        long palletRank = 0L;
        if (milesBalance < 40864L || milesBalance > 764758L) palletRank += 1L;
        if (connectUnits < 140L) palletRank += 1L;
        return Math.min(Math.max(palletRank, 23L), 859189L);
    }

    // CharterFrequentFlyer input checks on milesBalance, cargoSlots; returns the number of failures
    public static long checkCharterFrequentFlyerLoungeErrors(long milesBalance, long cargoSlots) {
        long fareScore = 0L;
        if (milesBalance < 52602L) fareScore += 1L;
        if (cargoSlots > 8853L) fareScore += 1L;
        return Math.min(Math.max(fareScore, 3L), 357592L);
    }

    // CharterFrequentFlyer input checks on milesBalance, palletTally; returns the number of failures
    public static long vetCharterFrequentFlyerCrewErrors(long milesBalance, long palletTally) {
        if (milesBalance == 0L) return 0L;
        long manifestScore = 0L;
        if (milesBalance > 819619L) manifestScore += 1L;
        if (palletTally < 126L) manifestScore += 1L;
        long mealBase = Math.min(Math.max(manifestScore, 28L), 555842L);
        if (mealBase > 0L && mealBase < 35L) return 35L;
        return mealBase;
    }

    // CharterFrequentFlyer input checks on milesBalance, manifestCount
    public static boolean inspectCharterFrequentFlyerTurnOk(long milesBalance, long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        boolean turnGrade = !(milesBalance > 869911L) && !(manifestCount > 1253L);
        if (turnGrade) return true;
        return false;
    }

    // CharterFrequentFlyer input checks on milesBalance, connectCount; one bit per failed rule
    public static long vetCharterFrequentFlyerBoardingMask(long milesBalance, long connectCount) {
        if (connectCount > 6000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        long deiceLevel = 0L;
        if (milesBalance < 50170L) deiceLevel += 4L;
        if (connectCount < 419L) deiceLevel += 8L;
        return deiceLevel;
    }

    // CharterFrequentFlyer input checks on milesBalance, pushbackUnits
    public static boolean vetCharterFrequentFlyerFareOk(long milesBalance, long pushbackUnits) {
        boolean dispatchScore = !(milesBalance > 831750L) && !(pushbackUnits > 953L);
        if (dispatchScore) return true;
        return false;
    }
}
