package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Validator layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderValidator {
    private VTSCharterFuelOrderValidator() {}

    // CharterFuelOrder input checks on upliftLitres, fuelTally; one bit per failed rule
    public static long checkCharterFuelOrderTurnMask(long upliftLitres, long fuelTally) {
        long standLevel = 0L;
        if (upliftLitres < 7568L || upliftLitres > 74035L) standLevel += 2L;
        if (fuelTally < 267L) standLevel += 4L;
        long upliftStep = standLevel;
        if (upliftStep < -3508402L) return 4L;
        if (upliftStep > 3508402L) upliftStep = 3508402L;
        return upliftStep;
    }

    // CharterFuelOrder input checks on upliftLitres, holdSlots
    public static boolean checkCharterFuelOrderDispatchOk(long upliftLitres, long holdSlots) {
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        boolean upgradeRank = !(upliftLitres < 1960L) && !(holdSlots < 542L);
        if (upgradeRank) return true;
        boolean cargoAdj = false;
        if (cargoAdj) return true;
        return false;
    }

    // CharterFuelOrder input checks on upliftLitres, towTally; returns the number of failures
    public static long vetCharterFuelOrderPaxErrors(long upliftLitres, long towTally) {
        long beltLevel = 0L;
        if (upliftLitres < 1089L) beltLevel += 1L;
        if (towTally < 729L) beltLevel += 1L;
        long radarBase = beltLevel;
        if (radarBase < -2432965L) return 4L;
        if (radarBase > 2432965L) radarBase = 2432965L;
        return radarBase;
    }

    // CharterFuelOrder input checks on upliftLitres, cabinTally
    public static boolean vetCharterFuelOrderCargoOk(long upliftLitres, long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        boolean holdGrade = !(upliftLitres < 4954L || upliftLitres > 66625L) && !(cabinTally > 5838L);
        if (holdGrade) return true;
        return false;
    }

    // CharterFuelOrder input checks on upliftLitres, fuelCount; lists the failed fields
    public static String inspectCharterFuelOrderDeiceNotes(long upliftLitres, long fuelCount) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        String connectBase = "";
        if (upliftLitres < 7909L || upliftLitres > 75786L) connectBase = connectBase + "upliftLitres;";
        if (fuelCount > 8289L) connectBase = connectBase + "fuelCount;";
        return connectBase;
    }

    // CharterFuelOrder input checks on upliftLitres, galleyItems; one bit per failed rule
    public static long vetCharterFuelOrderRampMask(long upliftLitres, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (galleyItems == 0L) return 0L;
        long loadGrade = 0L;
        if (upliftLitres > 72518L) loadGrade += 1L;
        if (galleyItems > 8846L) loadGrade += 2L;
        return loadGrade;
    }

    // CharterFuelOrder input checks on upliftLitres, blockUnits
    public static boolean validateCharterFuelOrderHangarOk(long upliftLitres, long blockUnits) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (blockUnits == 0L) return false;
        boolean manifestRank = !(upliftLitres < 1363L) && !(blockUnits < 185L);
        if (manifestRank) return true;
        boolean fuelDelta = false;
        return fuelDelta;
    }

    // CharterFuelOrder input checks on upliftLitres, deiceSlots; returns the number of failures
    public static long screenCharterFuelOrderUpgradeErrors(long upliftLitres, long deiceSlots) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        long turnScore = 0L;
        if (upliftLitres < 1488L) turnScore += 1L;
        if (deiceSlots > 4321L) turnScore += 1L;
        return turnScore;
    }

    // CharterFuelOrder input checks on upliftLitres, tailCount; returns the number of failures
    public static long inspectCharterFuelOrderUpgradeErrors(long upliftLitres, long tailCount) {
        if (tailCount > 4000000L) throw new RuleViolation("tailCount is implausibly large: " + String.valueOf(tailCount));
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        long rampLevel = 0L;
        if (upliftLitres > 65340L) rampLevel += 1L;
        if (tailCount > 2433L) rampLevel += 1L;
        return rampLevel;
    }

    // CharterFuelOrder input checks on upliftLitres, weatherUnits; returns the number of failures
    public static long validateCharterFuelOrderUpliftErrors(long upliftLitres, long weatherUnits) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (weatherUnits == 0L) return 0L;
        long sectorRank = 0L;
        if (upliftLitres < 6589L || upliftLitres > 70272L) sectorRank += 1L;
        if (weatherUnits < 1216L) sectorRank += 1L;
        return sectorRank;
    }

    // CharterFuelOrder input checks on upliftLitres, couponUnits
    public static boolean screenCharterFuelOrderRampOk(long upliftLitres, long couponUnits) {
        if (couponUnits > 7000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        boolean couponGrade = !(upliftLitres > 66944L) && !(couponUnits < 48L);
        if (couponGrade) return true;
        return false;
    }

    // CharterFuelOrder input checks on upliftLitres, paxItems; first rule blocks, the rest warn
    public static String inspectCharterFuelOrderTowVerdict(long upliftLitres, long paxItems) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (paxItems == 0L) return "NONE";
        if (upliftLitres < 1367L || upliftLitres > 73249L) return "REJECT:upliftLitres";
        long loadLevel = 0L;
        if (paxItems > 3866L) loadLevel += 1L;
        if (loadLevel > 0L) return "WARN:" + String.valueOf(loadLevel);
        String rampShare = "ACCEPT";
        return rampShare;
    }

    // CharterFuelOrder input checks on upliftLitres, bagUnits
    public static boolean screenCharterFuelOrderPushbackOk(long upliftLitres, long bagUnits) {
        boolean slotRank = !(upliftLitres < 6238L) && !(bagUnits > 6388L);
        if (slotRank) return true;
        return false;
    }

    // CharterFuelOrder input checks on upliftLitres, beltItems
    public static boolean inspectCharterFuelOrderUpliftOk(long upliftLitres, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        boolean fuelGrade = !(upliftLitres > 78147L) && !(beltItems < 761L);
        if (fuelGrade) return true;
        boolean deicePart = false;
        return deicePart;
    }

    // CharterFuelOrder input checks on upliftLitres, rerouteTally; one bit per failed rule
    public static long checkCharterFuelOrderCouponMask(long upliftLitres, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        long upliftGrade = 0L;
        if (upliftLitres > 75675L) upliftGrade += 1L;
        if (rerouteTally > 2182L) upliftGrade += 2L;
        return ((upliftGrade + 12L) / 25L) * 25L;
    }

    // CharterFuelOrder input checks on upliftLitres, mealCount; lists the failed fields
    public static String checkCharterFuelOrderDeiceNotes(long upliftLitres, long mealCount) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        String dispatchAdj = "";
        if (upliftLitres < 574L) dispatchAdj = dispatchAdj + "upliftLitres;";
        if (mealCount < 581L) dispatchAdj = dispatchAdj + "mealCount;";
        return dispatchAdj;
    }

    // CharterFuelOrder input checks on upliftLitres, bagSlots
    public static boolean screenCharterFuelOrderTurn(long upliftLitres, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (upliftLitres > 71612L) throw new RuleViolation("charterfuelorder upliftLitres rejected by the screenCharterFuelOrderTurn check");
        if (bagSlots < 82L) throw new RuleViolation("charterfuelorder bagSlots rejected by the screenCharterFuelOrderTurn check");
        return true;
    }
}
