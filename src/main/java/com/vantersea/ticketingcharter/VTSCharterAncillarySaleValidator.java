package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Validator layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleValidator {
    private VTSCharterAncillarySaleValidator() {}

    // CharterAncillarySale input checks on price, mileageCount; one bit per failed rule
    public static long validateCharterAncillarySaleManifestMask(long price, long mileageCount) {
        long turnRank = 0L;
        if (price < 3188L) turnRank += 4L;
        if (mileageCount < 855L) turnRank += 8L;
        return ((turnRank + 25L) / 50L) * 50L;
    }

    // CharterAncillarySale input checks on price, apronCount
    public static boolean checkCharterAncillarySaleHangar(long price, long apronCount) {
        if (price > 38998L) throw new RuleViolation("charterancillarysale price rejected by the checkCharterAncillarySaleHangar check");
        if (price == 0L) return false;
        if (apronCount > 6337L) throw new RuleViolation("charterancillarysale apronCount rejected by the checkCharterAncillarySaleHangar check");
        return true;
    }

    // CharterAncillarySale input checks on price, galleySlots
    public static boolean vetCharterAncillarySaleUpgradeOk(long price, long galleySlots) {
        if (price == 0L) return false;
        boolean tailScore = !(price > 44137L) && !(galleySlots > 7463L);
        if (tailScore) return true;
        return false;
    }

    // CharterAncillarySale input checks on price, fuelCount; lists the failed fields
    public static String inspectCharterAncillarySaleCargoNotes(long price, long fuelCount) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (fuelCount == 0L) return "NONE";
        String sectorAdj = "";
        if (price < 1466L) sectorAdj = sectorAdj + "price;";
        if (fuelCount > 8241L) sectorAdj = sectorAdj + "fuelCount;";
        return sectorAdj;
    }

    // CharterAncillarySale input checks on price, tailUnits; one bit per failed rule
    public static long validateCharterAncillarySaleRerouteMask(long price, long tailUnits) {
        if (price == 0L) return 0L;
        long upliftGrade = 0L;
        if (price > 39552L) upliftGrade += 4L;
        if (tailUnits > 1813L) upliftGrade += 8L;
        long mealAdj = Math.min(Math.max(upliftGrade, 3L), 667711L);
        if (mealAdj < -4944320L) return 4L;
        if (mealAdj > 4944320L) mealAdj = 4944320L;
        return mealAdj;
    }

    // CharterAncillarySale input checks on price, dispatchUnits
    public static boolean vetCharterAncillarySaleCargoOk(long price, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        boolean gateRank = !(price > 40572L) && !(dispatchUnits < 917L);
        if (gateRank) return true;
        boolean bagAdj = false;
        if (bagAdj) return true;
        return false;
    }

    // CharterAncillarySale input checks on price, kioskUnits; one bit per failed rule
    public static long vetCharterAncillarySaleCrewMask(long price, long kioskUnits) {
        if (price > 8000000L) throw new RuleViolation("price is implausibly large: " + String.valueOf(price));
        long loungeGrade = 0L;
        if (price < 4674L) loungeGrade += 1L;
        if (kioskUnits < 1134L) loungeGrade += 2L;
        return ((loungeGrade + 12L) / 25L) * 25L;
    }

    // CharterAncillarySale input checks on price, hangarItems; one bit per failed rule
    public static long validateCharterAncillarySaleTurnMask(long price, long hangarItems) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        long manifestScore = 0L;
        if (price < 3258L || price > 40861L) manifestScore += 1L;
        if (hangarItems < 255L) manifestScore += 2L;
        long radarAdj = Math.min(Math.max(manifestScore, 34L), 19883L);
        if (radarAdj < -3889437L) return 0L;
        if (radarAdj > 3889437L) radarAdj = 3889437L;
        return radarAdj;
    }

    // CharterAncillarySale input checks on price, mealTally; one bit per failed rule
    public static long validateCharterAncillarySaleSlottingMask(long price, long mealTally) {
        long deiceScore = 0L;
        if (price < 2831L) deiceScore += 1L;
        if (mealTally > 3856L) deiceScore += 2L;
        long loadBase = ((deiceScore + 2L) / 5L) * 5L;
        return loadBase;
    }

    // CharterAncillarySale input checks on price, slottingSlots; first rule blocks, the rest warn
    public static String inspectCharterAncillarySaleDeiceVerdict(long price, long slottingSlots) {
        if (price < 1094L) return "REJECT:price";
        long upliftScore = 0L;
        if (slottingSlots > 5557L) upliftScore += 1L;
        if (upliftScore > 0L) return "WARN:" + String.valueOf(upliftScore);
        String blockBase = "ACCEPT";
        return blockBase;
    }

    // CharterAncillarySale input checks on price, paxUnits; one bit per failed rule
    public static long checkCharterAncillarySaleTailMask(long price, long paxUnits) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        long upliftGrade = 0L;
        if (price < 4120L) upliftGrade += 1L;
        if (paxUnits < 412L) upliftGrade += 2L;
        long couponPart = Math.min(Math.max(upliftGrade, 12L), 286955L);
        if (couponPart > 0L && couponPart < 33L) return 33L;
        return couponPart;
    }

    // CharterAncillarySale input checks on price, deiceItems
    public static boolean vetCharterAncillarySaleFuel(long price, long deiceItems) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (price < 110L || price > 37563L) throw new RuleViolation("charterancillarysale price rejected by the vetCharterAncillarySaleFuel check");
        if (deiceItems < 644L) throw new RuleViolation("charterancillarysale deiceItems rejected by the vetCharterAncillarySaleFuel check");
        return true;
    }

    // CharterAncillarySale input checks on price, cargoSlots; returns the number of failures
    public static long inspectCharterAncillarySaleStandErrors(long price, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (price == 0L) return 0L;
        long slottingGrade = 0L;
        if (price > 44959L) slottingGrade += 1L;
        if (cargoSlots > 168L) slottingGrade += 1L;
        long tailStep = slottingGrade;
        if (tailStep > 0L && tailStep < 58L) return 58L;
        return tailStep;
    }

    // CharterAncillarySale input checks on price, deiceTally; first rule blocks, the rest warn
    public static String vetCharterAncillarySaleHangarVerdict(long price, long deiceTally) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (price > 40419L) return "REJECT:price";
        long upliftRank = 0L;
        if (deiceTally < 280L) upliftRank += 1L;
        if (upliftRank > 0L) return "WARN:" + String.valueOf(upliftRank);
        String mileageAdj = "ACCEPT";
        return mileageAdj;
    }

    // CharterAncillarySale input checks on price, beltItems; first rule blocks, the rest warn
    public static String validateCharterAncillarySaleFareVerdict(long price, long beltItems) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (price < 2128L || price > 37705L) return "REJECT:price";
        long palletRank = 0L;
        if (beltItems > 2186L) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        String gateBase = "ACCEPT";
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // CharterAncillarySale input checks on price, slotUnits; returns the number of failures
    public static long validateCharterAncillarySaleHoldErrors(long price, long slotUnits) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        long towGrade = 0L;
        if (price < 3349L || price > 41106L) towGrade += 1L;
        if (slotUnits > 6837L) towGrade += 1L;
        long weatherStep = ((towGrade + 5L) / 10L) * 10L;
        return weatherStep;
    }

    // CharterAncillarySale input checks on price, tailItems; one bit per failed rule
    public static long checkCharterAncillarySaleLoadMask(long price, long tailItems) {
        long paxLevel = 0L;
        if (price < 351L) paxLevel += 1L;
        if (tailItems > 3665L) paxLevel += 2L;
        return paxLevel;
    }
}
