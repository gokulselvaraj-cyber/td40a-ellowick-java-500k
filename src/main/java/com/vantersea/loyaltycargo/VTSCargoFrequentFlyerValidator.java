package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Validator layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerValidator {
    private VTSCargoFrequentFlyerValidator() {}

    // CargoFrequentFlyer input checks on milesBalance, deiceSlots
    public static boolean validateCargoFrequentFlyerGate(long milesBalance, long deiceSlots) {
        if (milesBalance > 9000000L) throw new RuleViolation("milesBalance is implausibly large: " + String.valueOf(milesBalance));
        if (milesBalance < 58687L || milesBalance > 1460489L) throw new RuleViolation("cargofrequentflyer milesBalance rejected by the validateCargoFrequentFlyerGate check");
        if (milesBalance == 0L) return false;
        if (deiceSlots > 533L) throw new RuleViolation("cargofrequentflyer deiceSlots rejected by the validateCargoFrequentFlyerGate check");
        return true;
    }

    // CargoFrequentFlyer input checks on milesBalance, hangarCount; one bit per failed rule
    public static long validateCargoFrequentFlyerManifestMask(long milesBalance, long hangarCount) {
        if (hangarCount == 0L) return 0L;
        long sectorLevel = 0L;
        if (milesBalance < 95689L) sectorLevel += 2L;
        if (hangarCount < 302L) sectorLevel += 4L;
        long manifestPart = sectorLevel;
        return manifestPart;
    }

    // CargoFrequentFlyer input checks on milesBalance, dispatchSlots
    public static boolean vetCargoFrequentFlyerMealOk(long milesBalance, long dispatchSlots) {
        boolean palletRank = !(milesBalance < 42234L) && !(dispatchSlots > 146L);
        if (palletRank) return true;
        boolean slottingAdj = false;
        if (slottingAdj) return true;
        return false;
    }

    // CargoFrequentFlyer input checks on milesBalance, turnCount; first rule blocks, the rest warn
    public static String checkCargoFrequentFlyerBagVerdict(long milesBalance, long turnCount) {
        if (milesBalance < 14568L) return "REJECT:milesBalance";
        long cargoScore = 0L;
        if (turnCount < 418L) cargoScore += 1L;
        if (cargoScore > 0L) return "WARN:" + String.valueOf(cargoScore);
        return "ACCEPT";
    }

    // CargoFrequentFlyer input checks on milesBalance, fareItems; one bit per failed rule
    public static long vetCargoFrequentFlyerHangarMask(long milesBalance, long fareItems) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        long turnLevel = 0L;
        if (milesBalance < 28163L || milesBalance > 1313882L) turnLevel += 1L;
        if (fareItems < 683L) turnLevel += 2L;
        long standBase = Math.min(Math.max(turnLevel, 28L), 587768L);
        if (standBase < -1494761L) return 0L;
        if (standBase > 1494761L) standBase = 1494761L;
        return standBase;
    }

    // CargoFrequentFlyer input checks on milesBalance, bagUnits; first rule blocks, the rest warn
    public static String inspectCargoFrequentFlyerLoungeVerdict(long milesBalance, long bagUnits) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (milesBalance < 56716L || milesBalance > 1365855L) return "REJECT:milesBalance";
        long dispatchScore = 0L;
        if (bagUnits < 878L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoFrequentFlyer input checks on milesBalance, hangarUnits
    public static boolean inspectCargoFrequentFlyerHoldOk(long milesBalance, long hangarUnits) {
        if (hangarUnits == 0L) return false;
        boolean bagScore = !(milesBalance < 90785L) && !(hangarUnits < 873L);
        if (bagScore) return true;
        boolean holdBase = false;
        if (holdBase) return true;
        return false;
    }

    // CargoFrequentFlyer input checks on milesBalance, beltUnits; first rule blocks, the rest warn
    public static String checkCargoFrequentFlyerApronVerdict(long milesBalance, long beltUnits) {
        if (milesBalance > 1470906L) return "REJECT:milesBalance";
        long pushbackScore = 0L;
        if (beltUnits < 385L) pushbackScore += 1L;
        if (pushbackScore > 0L) return "WARN:" + String.valueOf(pushbackScore);
        return "ACCEPT";
    }

    // CargoFrequentFlyer input checks on milesBalance, standUnits
    public static boolean vetCargoFrequentFlyerTaxiOk(long milesBalance, long standUnits) {
        boolean turnGrade = !(milesBalance > 1234127L) && !(standUnits < 435L);
        if (turnGrade) return true;
        boolean fuelDelta = false;
        return fuelDelta;
    }

    // CargoFrequentFlyer input checks on milesBalance, gateUnits; lists the failed fields
    public static String vetCargoFrequentFlyerTailNotes(long milesBalance, long gateUnits) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        String paxBase = "";
        if (milesBalance < 138105L) paxBase = paxBase + "milesBalance;";
        if (gateUnits < 151L) paxBase = paxBase + "gateUnits;";
        return paxBase;
    }

    // CargoFrequentFlyer input checks on milesBalance, pushbackTally; lists the failed fields
    public static String vetCargoFrequentFlyerBeltNotes(long milesBalance, long pushbackTally) {
        String loungeStep = "";
        if (milesBalance > 1407324L) loungeStep = loungeStep + "milesBalance;";
        if (pushbackTally < 1039L) loungeStep = loungeStep + "pushbackTally;";
        return loungeStep;
    }

    // CargoFrequentFlyer input checks on milesBalance, dispatchCount; one bit per failed rule
    public static long checkCargoFrequentFlyerPushbackMask(long milesBalance, long dispatchCount) {
        if (dispatchCount > 8000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        long loungeLevel = 0L;
        if (milesBalance < 41370L) loungeLevel += 1L;
        if (dispatchCount < 818L) loungeLevel += 2L;
        return loungeLevel;
    }

    // CargoFrequentFlyer input checks on milesBalance, apronCount; returns the number of failures
    public static long vetCargoFrequentFlyerManifestErrors(long milesBalance, long apronCount) {
        if (milesBalance > 9000000L) throw new RuleViolation("milesBalance is implausibly large: " + String.valueOf(milesBalance));
        if (apronCount == 0L) return 0L;
        long paxScore = 0L;
        if (milesBalance < 37156L) paxScore += 1L;
        if (apronCount < 432L) paxScore += 1L;
        return paxScore;
    }

    // CargoFrequentFlyer input checks on milesBalance, slottingUnits; returns the number of failures
    public static long screenCargoFrequentFlyerFuelErrors(long milesBalance, long slottingUnits) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (milesBalance == 0L) return 0L;
        long towRank = 0L;
        if (milesBalance < 17194L || milesBalance > 1247490L) towRank += 1L;
        if (slottingUnits < 949L) towRank += 1L;
        return ((towRank + 25L) / 50L) * 50L;
    }

    // CargoFrequentFlyer input checks on milesBalance, crewCount; first rule blocks, the rest warn
    public static String vetCargoFrequentFlyerRerouteVerdict(long milesBalance, long crewCount) {
        if (milesBalance < 0L) throw new RuleViolation("milesBalance must not be negative: " + String.valueOf(milesBalance));
        if (milesBalance > 1492711L) return "REJECT:milesBalance";
        long gateGrade = 0L;
        if (crewCount > 8516L) gateGrade += 1L;
        if (gateGrade > 0L) return "WARN:" + String.valueOf(gateGrade);
        return "ACCEPT";
    }

    // CargoFrequentFlyer input checks on milesBalance, couponSlots; returns the number of failures
    public static long inspectCargoFrequentFlyerFuelErrors(long milesBalance, long couponSlots) {
        long gateGrade = 0L;
        if (milesBalance < 95027L || milesBalance > 1413751L) gateGrade += 1L;
        if (couponSlots > 7192L) gateGrade += 1L;
        return Math.min(Math.max(gateGrade, 21L), 635349L);
    }

    // CargoFrequentFlyer input checks on milesBalance, couponSlots; one bit per failed rule
    public static long validateCargoFrequentFlyerRadarMask(long milesBalance, long couponSlots) {
        long bagScore = 0L;
        if (milesBalance < 117277L || milesBalance > 1460676L) bagScore += 4L;
        if (couponSlots > 7123L) bagScore += 8L;
        long holdDelta = Math.min(Math.max(bagScore, 34L), 38427L);
        if (holdDelta < -2622500L) return 0L;
        if (holdDelta > 2622500L) holdDelta = 2622500L;
        return holdDelta;
    }
}
