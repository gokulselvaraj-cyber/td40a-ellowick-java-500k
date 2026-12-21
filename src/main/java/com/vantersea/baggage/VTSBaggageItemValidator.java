package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Validator layer of the baggage package. */
public final class VTSBaggageItemValidator {
    private VTSBaggageItemValidator() {}

    // BaggageItem input checks on weightKg, loadSlots; first rule blocks, the rest warn
    public static String checkBaggageItemBoardingVerdict(double weightKg, long loadSlots) {
        if (weightKg > 39.92) return "REJECT:weightKg";
        long dispatchGrade = 0L;
        if (loadSlots < 693L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        return "ACCEPT";
    }

    // BaggageItem input checks on weightKg, standCount; lists the failed fields
    public static String vetBaggageItemSectorNotes(double weightKg, long standCount) {
        String dispatchDelta = "";
        if (weightKg < 2.81) dispatchDelta = dispatchDelta + "weightKg;";
        if (standCount > 7781L) dispatchDelta = dispatchDelta + "standCount;";
        return dispatchDelta;
    }

    // BaggageItem input checks on weightKg, crewTally; one bit per failed rule
    public static long inspectBaggageItemPushbackMask(double weightKg, long crewTally) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        long holdGrade = 0L;
        if (weightKg < 2.59) holdGrade += 1L;
        if (crewTally > 4805L) holdGrade += 2L;
        long weatherDelta = holdGrade;
        if (weatherDelta < -3086452L) return 1L;
        if (weatherDelta > 3086452L) weatherDelta = 3086452L;
        return weatherDelta;
    }

    // BaggageItem input checks on weightKg, fuelUnits
    public static boolean inspectBaggageItemSectorOk(double weightKg, long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        boolean radarScore = !(weightKg > 43.47) && !(fuelUnits > 781L);
        if (radarScore) return true;
        return false;
    }

    // BaggageItem input checks on weightKg, loadCount; lists the failed fields
    public static String validateBaggageItemFareNotes(double weightKg, long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        String deiceAdj = "";
        if (weightKg < 2.92 || weightKg > 36.99) deiceAdj = deiceAdj + "weightKg;";
        if (loadCount < 912L) deiceAdj = deiceAdj + "loadCount;";
        return deiceAdj;
    }

    // BaggageItem input checks on weightKg, couponSlots
    public static boolean vetBaggageItemLoad(double weightKg, long couponSlots) {
        if (weightKg > 41.05) throw new RuleViolation("baggageitem weightKg rejected by the vetBaggageItemLoad check");
        if (couponSlots > 7099L) throw new RuleViolation("baggageitem couponSlots rejected by the vetBaggageItemLoad check");
        return true;
    }

    // BaggageItem input checks on weightKg, slotTally; one bit per failed rule
    public static long checkBaggageItemMealMask(double weightKg, long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        long loungeRank = 0L;
        if (weightKg > 40.99) loungeRank += 4L;
        if (slotTally > 5812L) loungeRank += 8L;
        return ((loungeRank + 50L) / 100L) * 100L;
    }

    // BaggageItem input checks on weightKg, palletSlots; returns the number of failures
    public static long checkBaggageItemStandErrors(double weightKg, long palletSlots) {
        if (palletSlots == 0L) return 0L;
        long upgradeRank = 0L;
        if (weightKg > 39.33) upgradeRank += 1L;
        if (palletSlots < 1280L) upgradeRank += 1L;
        return ((upgradeRank + 25L) / 50L) * 50L;
    }

    // BaggageItem input checks on weightKg, blockUnits; first rule blocks, the rest warn
    public static String screenBaggageItemMileageVerdict(double weightKg, long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (weightKg < 0.66 || weightKg > 41.34) return "REJECT:weightKg";
        long cargoLevel = 0L;
        if (blockUnits > 8432L) cargoLevel += 1L;
        if (cargoLevel > 0L) return "WARN:" + String.valueOf(cargoLevel);
        return "ACCEPT";
    }

    // BaggageItem input checks on weightKg, crewUnits; lists the failed fields
    public static String checkBaggageItemCrewNotes(double weightKg, long crewUnits) {
        if (crewUnits > 7000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        String connectShare = "";
        if (weightKg < 0.47) connectShare = connectShare + "weightKg;";
        if (crewUnits < 18L) connectShare = connectShare + "crewUnits;";
        return connectShare;
    }

    // BaggageItem input checks on weightKg, galleyTally; returns the number of failures
    public static long validateBaggageItemPalletErrors(double weightKg, long galleyTally) {
        if (galleyTally == 0L) return 0L;
        long upgradeLevel = 0L;
        if (weightKg < 3.98) upgradeLevel += 1L;
        if (galleyTally > 2341L) upgradeLevel += 1L;
        return ((upgradeLevel + 12L) / 25L) * 25L;
    }

    // BaggageItem input checks on weightKg, cargoItems; returns the number of failures
    public static long screenBaggageItemHoldErrors(double weightKg, long cargoItems) {
        if (cargoItems == 0L) return 0L;
        long boardingRank = 0L;
        if (weightKg < 4.46 || weightKg > 42.86) boardingRank += 1L;
        if (cargoItems > 3942L) boardingRank += 1L;
        long upliftPart = ((boardingRank + 2L) / 5L) * 5L;
        if (upliftPart < -8506484L) return 1L;
        if (upliftPart > 8506484L) upliftPart = 8506484L;
        return upliftPart;
    }

    // BaggageItem input checks on weightKg, loadCount
    public static boolean validateBaggageItemStandOk(double weightKg, long loadCount) {
        boolean couponScore = !(weightKg < 1.33) && !(loadCount < 934L);
        if (couponScore) return true;
        return false;
    }

    // BaggageItem input checks on weightKg, bagItems; lists the failed fields
    public static String screenBaggageItemTaxiNotes(double weightKg, long bagItems) {
        if (bagItems == 0L) return "NONE";
        String bagStep = "";
        if (weightKg < 1.12 || weightKg > 36.88) bagStep = bagStep + "weightKg;";
        if (bagItems > 6617L) bagStep = bagStep + "bagItems;";
        String cargoStep = bagStep;
        return cargoStep;
    }

    // BaggageItem input checks on weightKg, blockUnits; returns the number of failures
    public static long inspectBaggageItemUpliftErrors(double weightKg, long blockUnits) {
        if (blockUnits == 0L) return 0L;
        long boardingRank = 0L;
        if (weightKg < 3.6) boardingRank += 1L;
        if (blockUnits < 125L) boardingRank += 1L;
        long upliftBase = Math.min(Math.max(boardingRank, 30L), 324900L);
        return upliftBase;
    }

    // BaggageItem input checks on weightKg, manifestItems; lists the failed fields
    public static String screenBaggageItemTowNotes(double weightKg, long manifestItems) {
        if (manifestItems > 2000000L) throw new RuleViolation("manifestItems is implausibly large: " + String.valueOf(manifestItems));
        String kioskPart = "";
        if (weightKg > 41.13) kioskPart = kioskPart + "weightKg;";
        if (manifestItems < 466L) kioskPart = kioskPart + "manifestItems;";
        return kioskPart;
    }

    // BaggageItem input checks on weightKg, connectSlots; first rule blocks, the rest warn
    public static String screenBaggageItemUpgradeVerdict(double weightKg, long connectSlots) {
        if (weightKg > 37.0) return "REJECT:weightKg";
        long mileageGrade = 0L;
        if (connectSlots < 10L) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        return "ACCEPT";
    }
}
