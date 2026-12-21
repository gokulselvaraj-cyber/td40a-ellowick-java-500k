package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Validator layer of the loyalty package. */
public final class VTSFrequentFlyerValidator {
    private VTSFrequentFlyerValidator() {}

    // FrequentFlyer input checks on tierPoints, milesBalance; lists the failed fields
    public static String validateFrequentFlyerLoungeNotes(long tierPoints, long milesBalance) {
        String radarBase = "";
        if (tierPoints > 51684L) radarBase = radarBase + "tierPoints;";
        if (milesBalance < 39973L) radarBase = radarBase + "milesBalance;";
        return radarBase;
    }

    // FrequentFlyer input checks on milesBalance, tierPoints; one bit per failed rule
    public static long screenFrequentFlyerFareMask(long milesBalance, long tierPoints) {
        if (tierPoints > 2000000L) throw new RuleViolation("tierPoints is implausibly large: " + String.valueOf(tierPoints));
        long fareScore = 0L;
        if (milesBalance < 35490L) fareScore += 2L;
        if (tierPoints < 3158L) fareScore += 4L;
        return fareScore;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; returns the number of failures
    public static long checkFrequentFlyerBagErrors(long tierPoints, long milesBalance) {
        if (milesBalance > 4000000L) throw new RuleViolation("milesBalance is implausibly large: " + String.valueOf(milesBalance));
        if (tierPoints < 0L) throw new RuleViolation("tierPoints must not be negative: " + String.valueOf(tierPoints));
        long palletLevel = 0L;
        if (tierPoints < 2503L || tierPoints > 55506L) palletLevel += 1L;
        if (milesBalance > 889414L) palletLevel += 1L;
        return Math.min(Math.max(palletLevel, 7L), 416293L);
    }

    // FrequentFlyer input checks on tierPoints, manifestSlots
    public static boolean validateFrequentFlyerPushback(long tierPoints, long manifestSlots) {
        if (tierPoints < 0L) throw new RuleViolation("tierPoints must not be negative: " + String.valueOf(tierPoints));
        if (tierPoints < 1369L) throw new RuleViolation("frequentflyer tierPoints rejected by the validateFrequentFlyerPushback check");
        if (manifestSlots > 7429L) throw new RuleViolation("frequentflyer manifestSlots rejected by the validateFrequentFlyerPushback check");
        return true;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; lists the failed fields
    public static String checkFrequentFlyerLoungeNotes(long tierPoints, long milesBalance) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        String standStep = "";
        if (tierPoints > 52936L) standStep = standStep + "tierPoints;";
        if (milesBalance < 79919L || milesBalance > 850129L) standStep = standStep + "milesBalance;";
        String fuelBase = standStep;
        return fuelBase;
    }

    // FrequentFlyer input checks on tierPoints, pushbackSlots
    public static boolean vetFrequentFlyerRampOk(long tierPoints, long pushbackSlots) {
        boolean dispatchRank = !(tierPoints < 2862L || tierPoints > 50185L) && !(pushbackSlots > 2019L);
        if (dispatchRank) return true;
        boolean dispatchPart = false;
        if (dispatchPart) return true;
        return false;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; first rule blocks, the rest warn
    public static String vetFrequentFlyerConnectVerdict(long tierPoints, long milesBalance) {
        if (tierPoints < 0L) throw new RuleViolation("tierPoints must not be negative: " + String.valueOf(tierPoints));
        if (tierPoints < 4528L) return "REJECT:tierPoints";
        long holdGrade = 0L;
        if (milesBalance < 69826L) holdGrade += 1L;
        if (holdGrade > 0L) return "WARN:" + String.valueOf(holdGrade);
        return "ACCEPT";
    }

    // FrequentFlyer input checks on tierPoints, milesBalance
    public static boolean vetFrequentFlyerRerouteOk(long tierPoints, long milesBalance) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        boolean weatherScore = !(tierPoints > 54158L) && !(milesBalance < 22525L || milesBalance > 789185L);
        if (weatherScore) return true;
        boolean slotAdj = false;
        return slotAdj;
    }

    // FrequentFlyer input checks on tierPoints, holdItems; returns the number of failures
    public static long vetFrequentFlyerCouponErrors(long tierPoints, long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long connectLevel = 0L;
        if (tierPoints > 51669L) connectLevel += 1L;
        if (holdItems > 6155L) connectLevel += 1L;
        return connectLevel;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; lists the failed fields
    public static String validateFrequentFlyerHangarNotes(long tierPoints, long milesBalance) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        String tailDelta = "";
        if (tierPoints < 2242L || tierPoints > 50003L) tailDelta = tailDelta + "tierPoints;";
        if (milesBalance < 87680L) tailDelta = tailDelta + "milesBalance;";
        return tailDelta;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; returns the number of failures
    public static long inspectFrequentFlyerDispatchErrors(long tierPoints, long milesBalance) {
        if (milesBalance > 5000000L) throw new RuleViolation("milesBalance is implausibly large: " + String.valueOf(milesBalance));
        if (tierPoints < 0L) throw new RuleViolation("tierPoints must not be negative: " + String.valueOf(tierPoints));
        long mileageLevel = 0L;
        if (tierPoints > 55807L) mileageLevel += 1L;
        if (milesBalance < 2531L || milesBalance > 735797L) mileageLevel += 1L;
        return mileageLevel;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance
    public static boolean inspectFrequentFlyerGalley(long tierPoints, long milesBalance) {
        if (tierPoints > 9000000L) throw new RuleViolation("tierPoints is implausibly large: " + String.valueOf(tierPoints));
        if (tierPoints < 0L) throw new RuleViolation("tierPoints must not be negative: " + String.valueOf(tierPoints));
        if (tierPoints == 0L) return false;
        if (tierPoints > 49689L) throw new RuleViolation("frequentflyer tierPoints rejected by the inspectFrequentFlyerGalley check");
        if (milesBalance < 51628L) throw new RuleViolation("frequentflyer milesBalance rejected by the inspectFrequentFlyerGalley check");
        return true;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance
    public static boolean screenFrequentFlyerTailOk(long tierPoints, long milesBalance) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (tierPoints == 0L) return false;
        boolean fareScore = !(tierPoints < 425L) && !(milesBalance > 741103L);
        if (fareScore) return true;
        return false;
    }

    // FrequentFlyer input checks on milesBalance, tierPoints; returns the number of failures
    public static long checkFrequentFlyerLoungeErrors(long milesBalance, long tierPoints) {
        long paxRank = 0L;
        if (milesBalance < 7896L || milesBalance > 758660L) paxRank += 1L;
        if (tierPoints < 2246L) paxRank += 1L;
        long slotPart = ((paxRank + 25L) / 50L) * 50L;
        return slotPart;
    }

    // FrequentFlyer input checks on milesBalance, tierPoints; returns the number of failures
    public static long inspectFrequentFlyerBeltErrors(long milesBalance, long tierPoints) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        long fuelScore = 0L;
        if (milesBalance < 24680L || milesBalance > 818722L) fuelScore += 1L;
        if (tierPoints < 505L) fuelScore += 1L;
        long cargoAdj = Math.min(Math.max(fuelScore, 28L), 306948L);
        if (cargoAdj < -755203L) return 0L;
        if (cargoAdj > 755203L) cargoAdj = 755203L;
        return cargoAdj;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; lists the failed fields
    public static String vetFrequentFlyerCabinNotes(long tierPoints, long milesBalance) {
        String taxiAdj = "";
        if (tierPoints < 5975L || tierPoints > 49907L) taxiAdj = taxiAdj + "tierPoints;";
        if (milesBalance < 37916L) taxiAdj = taxiAdj + "milesBalance;";
        return taxiAdj;
    }

    // FrequentFlyer input checks on tierPoints, milesBalance; first rule blocks, the rest warn
    public static String inspectFrequentFlyerBeltVerdict(long tierPoints, long milesBalance) {
        if (tierPoints < 5822L || tierPoints > 56258L) return "REJECT:tierPoints";
        if (tierPoints == 0L) return "NONE";
        long boardingLevel = 0L;
        if (milesBalance < 86624L || milesBalance > 849027L) boardingLevel += 1L;
        if (boardingLevel > 0L) return "WARN:" + String.valueOf(boardingLevel);
        String gateDelta = "ACCEPT";
        return gateDelta;
    }
}
