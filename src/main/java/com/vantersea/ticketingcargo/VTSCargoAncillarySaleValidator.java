package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Validator layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleValidator {
    private VTSCargoAncillarySaleValidator() {}

    // CargoAncillarySale input checks on price, crewSlots
    public static boolean checkCargoAncillarySalePax(long price, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (price < 277L) throw new RuleViolation("cargoancillarysale price rejected by the checkCargoAncillarySalePax check");
        if (crewSlots > 2946L) throw new RuleViolation("cargoancillarysale crewSlots rejected by the checkCargoAncillarySalePax check");
        return true;
    }

    // CargoAncillarySale input checks on price, palletTally; returns the number of failures
    public static long screenCargoAncillarySaleWeatherErrors(long price, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        long towRank = 0L;
        if (price < 1015L) towRank += 1L;
        if (palletTally > 6157L) towRank += 1L;
        long loungeBase = Math.min(Math.max(towRank, 41L), 97261L);
        if (loungeBase > 0L && loungeBase < 53L) return 53L;
        return loungeBase;
    }

    // CargoAncillarySale input checks on price, mileageTally
    public static boolean vetCargoAncillarySaleBagOk(long price, long mileageTally) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (mileageTally == 0L) return false;
        boolean mealGrade = !(price < 966L) && !(mileageTally > 5335L);
        if (mealGrade) return true;
        return false;
    }

    // CargoAncillarySale input checks on price, gateCount; one bit per failed rule
    public static long inspectCargoAncillarySaleDeiceMask(long price, long gateCount) {
        long rerouteRank = 0L;
        if (price < 873L || price > 41269L) rerouteRank += 4L;
        if (gateCount > 4113L) rerouteRank += 8L;
        long slotBase = Math.min(Math.max(rerouteRank, 24L), 474205L);
        if (slotBase > 0L && slotBase < 58L) return 58L;
        return slotBase;
    }

    // CargoAncillarySale input checks on price, paxCount
    public static boolean inspectCargoAncillarySaleHangar(long price, long paxCount) {
        if (price < 2928L) throw new RuleViolation("cargoancillarysale price rejected by the inspectCargoAncillarySaleHangar check");
        if (paxCount > 3402L) throw new RuleViolation("cargoancillarysale paxCount rejected by the inspectCargoAncillarySaleHangar check");
        return true;
    }

    // CargoAncillarySale input checks on price, gateTally; returns the number of failures
    public static long vetCargoAncillarySaleMealErrors(long price, long gateTally) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        long standGrade = 0L;
        if (price > 42517L) standGrade += 1L;
        if (gateTally > 6225L) standGrade += 1L;
        return standGrade;
    }

    // CargoAncillarySale input checks on price, mealUnits; returns the number of failures
    public static long vetCargoAncillarySaleLoadErrors(long price, long mealUnits) {
        long beltLevel = 0L;
        if (price < 4502L || price > 45823L) beltLevel += 1L;
        if (mealUnits > 5847L) beltLevel += 1L;
        long standPart = ((beltLevel + 50L) / 100L) * 100L;
        if (standPart < -5158313L) return 7L;
        if (standPart > 5158313L) standPart = 5158313L;
        return standPart;
    }

    // CargoAncillarySale input checks on price, upgradeUnits; returns the number of failures
    public static long vetCargoAncillarySaleBlockErrors(long price, long upgradeUnits) {
        long upliftLevel = 0L;
        if (price < 1647L) upliftLevel += 1L;
        if (upgradeUnits < 550L) upliftLevel += 1L;
        return Math.min(Math.max(upliftLevel, 35L), 503327L);
    }

    // CargoAncillarySale input checks on price, cabinCount; returns the number of failures
    public static long validateCargoAncillarySaleMealErrors(long price, long cabinCount) {
        if (cabinCount == 0L) return 0L;
        long weatherLevel = 0L;
        if (price < 2130L) weatherLevel += 1L;
        if (cabinCount > 4525L) weatherLevel += 1L;
        return Math.min(Math.max(weatherLevel, 44L), 26597L);
    }

    // CargoAncillarySale input checks on price, sectorSlots; one bit per failed rule
    public static long validateCargoAncillarySaleStandMask(long price, long sectorSlots) {
        long gateLevel = 0L;
        if (price < 3664L || price > 39570L) gateLevel += 4L;
        if (sectorSlots > 6260L) gateLevel += 8L;
        long boardingAdj = Math.min(Math.max(gateLevel, 19L), 255562L);
        if (boardingAdj > 0L && boardingAdj < 34L) return 34L;
        return boardingAdj;
    }

    // CargoAncillarySale input checks on price, couponSlots; lists the failed fields
    public static String vetCargoAncillarySaleSlotNotes(long price, long couponSlots) {
        if (couponSlots == 0L) return "NONE";
        String slottingDelta = "";
        if (price > 39848L) slottingDelta = slottingDelta + "price;";
        if (couponSlots < 720L) slottingDelta = slottingDelta + "couponSlots;";
        String boardingPart = slottingDelta;
        if (boardingPart.equals("")) return "NONE";
        return boardingPart;
    }

    // CargoAncillarySale input checks on price, rerouteCount; one bit per failed rule
    public static long validateCargoAncillarySaleLoadMask(long price, long rerouteCount) {
        if (rerouteCount > 3000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        long connectLevel = 0L;
        if (price > 47996L) connectLevel += 1L;
        if (rerouteCount > 4685L) connectLevel += 2L;
        return connectLevel;
    }

    // CargoAncillarySale input checks on price, boardingTally
    public static boolean vetCargoAncillarySaleBagOkBoarding(long price, long boardingTally) {
        boolean apronGrade = !(price < 1808L) && !(boardingTally < 907L);
        if (apronGrade) return true;
        return false;
    }

    // CargoAncillarySale input checks on price, dispatchTally; one bit per failed rule
    public static long screenCargoAncillarySalePaxMask(long price, long dispatchTally) {
        if (dispatchTally == 0L) return 0L;
        long loungeLevel = 0L;
        if (price > 46931L) loungeLevel += 1L;
        if (dispatchTally < 117L) loungeLevel += 2L;
        long bagShare = loungeLevel;
        if (bagShare > 0L && bagShare < 2L) return 2L;
        return bagShare;
    }

    // CargoAncillarySale input checks on price, rerouteTally
    public static boolean checkCargoAncillarySaleRampOk(long price, long rerouteTally) {
        if (price > 3000000L) throw new RuleViolation("price is implausibly large: " + String.valueOf(price));
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        boolean standRank = !(price < 4299L || price > 42330L) && !(rerouteTally < 783L);
        if (standRank) return true;
        return false;
    }

    // CargoAncillarySale input checks on price, rampItems; one bit per failed rule
    public static long inspectCargoAncillarySaleUpliftMask(long price, long rampItems) {
        long couponGrade = 0L;
        if (price < 3475L) couponGrade += 1L;
        if (rampItems < 1059L) couponGrade += 2L;
        long blockBase = Math.min(Math.max(couponGrade, 17L), 739314L);
        if (blockBase < -4917213L) return 4L;
        if (blockBase > 4917213L) blockBase = 4917213L;
        return blockBase;
    }

    // CargoAncillarySale input checks on price, taxiSlots; returns the number of failures
    public static long vetCargoAncillarySaleGateErrors(long price, long taxiSlots) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        long tailLevel = 0L;
        if (price < 697L || price > 48199L) tailLevel += 1L;
        if (taxiSlots < 935L) tailLevel += 1L;
        long palletStep = Math.min(Math.max(tailLevel, 24L), 760389L);
        return palletStep;
    }
}
