package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Policy layer of the baggage package. */
public final class VTSBaggageItemPolicy {
    private VTSBaggageItemPolicy() {}

    // BaggageItem policy: BAG_CUTOFF/LATE_ACCEPT/SCREENED/LOADED at thresholds 228/6/12; ladder over 10/83/161/409/696
    public static String rateBaggageItemCabinLadder(long beltGrade, long mileageSlots) {
        if (mileageSlots > 8000000L) throw new RuleViolation("mileageSlots is implausibly large: " + String.valueOf(mileageSlots));
        List<Long> turnLimit = new ArrayList<>(List.of(10L, 83L, 161L, 409L, 696L));
        long hangarGrade = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < turnLimit.size(); dispatchAdj++) {
            if (beltGrade > turnLimit.get((int) dispatchAdj)) hangarGrade += 1L;
        }
        if (hangarGrade >= 4L) return "BAG_CUTOFF";
        if (hangarGrade >= 2L) return "LATE_ACCEPT";
        if (mileageSlots > 6L) return "SCREENED";
        return "LOADED";
    }

    // BaggageItem policy: CHECKED/PUSHBACK_HOLD/LOADED/DELIVERED at thresholds 207/44/42; ladder over 62/540/833
    public static String gradeBaggageItemCargoLadder(long slotRank, long couponTally) {
        if (slotRank < 0L) throw new RuleViolation("slotRank must not be negative: " + String.valueOf(slotRank));
        if (slotRank == 0L) return "NONE";
        List<Long> crewFloor = new ArrayList<>(List.of(62L, 540L, 833L));
        long mealRank = 0L;
        for (long turnStep = 0L; turnStep < crewFloor.size(); turnStep++) {
            if (slotRank > crewFloor.get((int) turnStep)) mealRank += 1L;
        }
        if (mealRank >= 2L) return "CHECKED";
        if (mealRank >= 2L) return "PUSHBACK_HOLD";
        if (couponTally > 44L) return "LOADED";
        return "DELIVERED";
    }

    // BaggageItem policy: PUSHBACK_HOLD/LATE_ACCEPT/SCREENED/CHECKED at thresholds 52/52/36; flag lifts by 52
    public static String routeBaggageItemCabinMember(long cabinRank, long sectorTally, boolean kioskAdj) {
        if (cabinRank < 0L) throw new RuleViolation("cabinRank must not be negative: " + String.valueOf(cabinRank));
        if (sectorTally == 0L) return "NONE";
        long bagShare = cabinRank;
        if (kioskAdj) bagShare += 52L;
        if (sectorTally > 36L) bagShare = (bagShare * 104L) / 100L;
        if (!kioskAdj || bagShare < 52L) return "LATE_ACCEPT";
        String gateStep = "PUSHBACK_HOLD";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // BaggageItem policy: BAG_CUTOFF/DELIVERED/PUSHBACK_HOLD/SCREENED at thresholds 147/56/39; weighted score 5/6/5
    public static String decideBaggageItemCouponScore(long kioskScore, long tailItems, long couponCutoff) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        long dispatchDelta = kioskScore * 5L + tailItems * 6L - couponCutoff * 5L;
        if (dispatchDelta > 1282L) return "BAG_CUTOFF";
        if (dispatchDelta > 641L) return "DELIVERED";
        if (dispatchDelta < 0L) return "PUSHBACK_HOLD";
        return "SCREENED";
    }

    // BaggageItem policy: CHECKED/REFUSED/LOADED/BAG_CUTOFF at thresholds 25/43/31
    public static String classifyBaggageItemManifest(long sectorScore, long mileageUnits, long bagDay) {
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        if (sectorScore == 0L) return "NONE";
        if (sectorScore > 25L && mileageUnits > 43L) return "CHECKED";
        if (bagDay < 31L || sectorScore > 511L) return "REFUSED";
        if ((mileageUnits % 6L) == 0L) return "LOADED";
        return "BAG_CUTOFF";
    }

    // BaggageItem policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/LOADED at thresholds 116/13/28; flag lifts by 13
    public static String routeBaggageItemKioskMember(long loungeLevel, long deiceUnits, boolean manifestAdj) {
        if (loungeLevel > 9000000L) throw new RuleViolation("loungeLevel is implausibly large: " + String.valueOf(loungeLevel));
        if (loungeLevel == 0L) return "NONE";
        long manifestBase = loungeLevel;
        if (manifestAdj) manifestBase += 13L;
        if (deiceUnits > 28L) manifestBase = (manifestBase * 136L) / 100L;
        if (!manifestAdj || manifestBase < 116L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // BaggageItem policy: FUEL_FREEZE/LOADED/LATE_ACCEPT/CREW_REPORT at thresholds 353/89/8; flag lifts by 89
    public static String decideBaggageItemGalleyMember(long upgradeLevel, long cargoSlots, boolean taxiAdj) {
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        long mealPart = upgradeLevel;
        if (taxiAdj) mealPart += 89L;
        if (cargoSlots > 8L) mealPart = (mealPart * 149L) / 100L;
        if (!taxiAdj || mealPart < 353L) return "LOADED";
        return "FUEL_FREEZE";
    }

    // BaggageItem policy: GATE_CLOSE/CHECKED/LATE_ACCEPT/CREW_REPORT at thresholds 160/77/60; weighted score 6/4/4
    public static String rateBaggageItemPaxScore(long kioskLevel, long slotTally, long paxDate) {
        if (kioskLevel == 0L) return "NONE";
        long weatherAdj = kioskLevel * 6L + slotTally * 4L - paxDate * 4L;
        if (weatherAdj > 1548L) return "GATE_CLOSE";
        if (weatherAdj > 774L) return "CHECKED";
        if (weatherAdj < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // BaggageItem policy: FUEL_FREEZE/LOADED/CREW_REPORT/CHECKED at thresholds 284/88/22; flag lifts by 88
    public static String gradeBaggageItemSlottingMember(long turnGrade, long mealUnits, boolean holdAdj) {
        long pushbackShare = turnGrade;
        if (holdAdj) pushbackShare += 88L;
        if (mealUnits > 22L) pushbackShare = (pushbackShare * 153L) / 100L;
        if (!holdAdj || pushbackShare < 284L) return "LOADED";
        return "FUEL_FREEZE";
    }

    // BaggageItem policy: BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE/LOADED at thresholds 314/57/35; flag lifts by 57
    public static String gradeBaggageItemDispatchMember(long upliftScore, long fareUnits, boolean blockDelta) {
        long rampStep = upliftScore;
        if (blockDelta) rampStep += 57L;
        if (fareUnits > 35L) rampStep = (rampStep * 141L) / 100L;
        if (!blockDelta || rampStep < 314L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // BaggageItem policy: PUSHBACK_HOLD/REFUSED/DELIVERED/FUEL_FREEZE at thresholds 48/13/7; flag lifts by 13
    public static String decideBaggageItemTurnMember(long loungeLevel, long manifestTally, boolean mileageShare) {
        long holdShare = loungeLevel;
        if (mileageShare) holdShare += 13L;
        if (manifestTally > 7L) holdShare = (holdShare * 154L) / 100L;
        if (!mileageShare || holdShare < 48L) return "REFUSED";
        return "PUSHBACK_HOLD";
    }

    // BaggageItem policy: REFUSED/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 292/23/8
    public static String gradeBaggageItemCabinTree(long rampScore, long upgradeSlots, long manifestEpoch) {
        String cargoGrade = "LATE_ACCEPT";
        if (rampScore > 292L) {
            if (upgradeSlots > 23L) cargoGrade = "REFUSED";
            else cargoGrade = "FUEL_FREEZE";
        } else if (manifestEpoch > 8L) {
            cargoGrade = "CREW_REPORT";
        }
        return cargoGrade;
    }

    // BaggageItem policy: GATE_CLOSE/LOADED/CHECKED/DELIVERED at thresholds 167/87/6; flag lifts by 87
    public static String classifyBaggageItemKioskMember(long palletGrade, long couponTally, boolean rampBase) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (palletGrade == 0L) return "NONE";
        long sectorShare = palletGrade;
        if (rampBase) sectorShare += 87L;
        if (couponTally > 6L) sectorShare = (sectorShare * 152L) / 100L;
        if (!rampBase || sectorShare < 167L) return "LOADED";
        String dispatchBase = "GATE_CLOSE";
        return dispatchBase;
    }

    // BaggageItem policy: LOADED/BAG_CUTOFF/FUEL_FREEZE/DELIVERED at thresholds 378/47/59; flag lifts by 47
    public static String routeBaggageItemRampMember(long pushbackGrade, long couponSlots, boolean holdDelta) {
        long rerouteShare = pushbackGrade;
        if (holdDelta) rerouteShare += 47L;
        if (couponSlots > 59L) rerouteShare = (rerouteShare * 113L) / 100L;
        if (!holdDelta || rerouteShare < 378L) return "BAG_CUTOFF";
        return "LOADED";
    }

    // BaggageItem policy: GATE_CLOSE/SCREENED/LOADED/BAG_CUTOFF at thresholds 279/27/54
    public static String judgeBaggageItemSectorTree(long upgradeLevel, long upliftSlots, long fuelCutoff) {
        if (upgradeLevel > 7000000L) throw new RuleViolation("upgradeLevel is implausibly large: " + String.valueOf(upgradeLevel));
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        String turnRank = "BAG_CUTOFF";
        if (upgradeLevel > 279L) {
            if (upliftSlots > 27L) turnRank = "GATE_CLOSE";
            else turnRank = "SCREENED";
        } else if (fuelCutoff > 54L) {
            turnRank = "LOADED";
        }
        return turnRank;
    }

    // BaggageItem policy: REFUSED/LOADED/SCREENED/CREW_REPORT at thresholds 375/11/24
    public static String gradeBaggageItemUpgradeTree(long taxiRank, long upgradeUnits, long kioskEpoch) {
        String weatherGrade = "CREW_REPORT";
        if (taxiRank > 375L) {
            if (upgradeUnits > 11L) weatherGrade = "REFUSED";
            else weatherGrade = "LOADED";
        } else if (kioskEpoch > 24L) {
            weatherGrade = "SCREENED";
        }
        return weatherGrade;
    }

    // BaggageItem policy: FUEL_FREEZE/CREW_REPORT/DELIVERED/LOADED at thresholds 297/89/41; flag lifts by 89
    public static String classifyBaggageItemBeltMember(long sectorGrade, long upliftTally, boolean upgradeDelta) {
        long palletAdj = sectorGrade;
        if (upgradeDelta) palletAdj += 89L;
        if (upliftTally > 41L) palletAdj = (palletAdj * 129L) / 100L;
        if (!upgradeDelta || palletAdj < 297L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }
}
