package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Policy layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionPolicy {
    private VTSCargoAwardRedemptionPolicy() {}

    // CargoAwardRedemption policy: ISSUED/BAG_CUTOFF/USED/PUSHBACK_HOLD at thresholds 91/72/19; flag lifts by 72
    public static String judgeCargoAwardRedemptionPaxMember(long tailScore, long deiceTally, boolean slotAdj) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (tailScore == 0L) return "NONE";
        long mealBase = tailScore;
        if (slotAdj) mealBase += 72L;
        if (deiceTally > 19L) mealBase = (mealBase * 152L) / 100L;
        if (!slotAdj || mealBase < 91L) return "BAG_CUTOFF";
        String paxPart = "ISSUED";
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // CargoAwardRedemption policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/USED at thresholds 152/41/21
    public static String routeCargoAwardRedemptionTowTree(long sectorRank, long beltUnits, long upgradeEpoch) {
        if (upgradeEpoch == 0L) return "NONE";
        String cargoRank = "USED";
        if (sectorRank > 152L) {
            if (beltUnits > 41L) cargoRank = "FUEL_FREEZE";
            else cargoRank = "CREW_REPORT";
        } else if (upgradeEpoch > 21L) {
            cargoRank = "PUSHBACK_HOLD";
        }
        String reroutePart = cargoRank;
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // CargoAwardRedemption policy: LATE_ACCEPT/GATE_CLOSE/ISSUED/RELEASED at thresholds 129/67/55; weighted score 5/7/4
    public static String gradeCargoAwardRedemptionUpgradeScore(long apronLevel, long weatherUnits, long loadCutoff) {
        long hangarShare = apronLevel * 5L + weatherUnits * 7L - loadCutoff * 4L;
        if (hangarShare > 1730L) return "LATE_ACCEPT";
        if (hangarShare > 865L) return "GATE_CLOSE";
        if (hangarShare < 0L) return "ISSUED";
        String gateAdj = "RELEASED";
        return gateAdj;
    }

    // CargoAwardRedemption policy: RELEASED/FUEL_FREEZE/PUSHBACK_HOLD/ISSUED at thresholds 389/79/7; ladder over 193/340/474/680/893
    public static String decideCargoAwardRedemptionKioskLadder(long bagRank, long slotItems) {
        if (slotItems > 7000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        List<Long> rerouteCeiling = new ArrayList<>(List.of(193L, 340L, 474L, 680L, 893L));
        long hangarRank = 0L;
        for (long beltBase = 0L; beltBase < rerouteCeiling.size(); beltBase++) {
            if (bagRank > rerouteCeiling.get((int) beltBase)) hangarRank += 1L;
        }
        if (hangarRank >= 4L) return "RELEASED";
        if (hangarRank >= 2L) return "FUEL_FREEZE";
        if (slotItems > 79L) return "PUSHBACK_HOLD";
        return "ISSUED";
    }

    // CargoAwardRedemption policy: CREW_REPORT/ISSUED/RELEASED/FUEL_FREEZE at thresholds 279/60/45
    public static String rateCargoAwardRedemptionTow(long bagRank, long upgradeSlots, long weatherDate) {
        if (bagRank < 0L) throw new RuleViolation("bagRank must not be negative: " + String.valueOf(bagRank));
        if ((upgradeSlots % 5L) == 0L) return "CREW_REPORT";
        if (weatherDate < 45L || bagRank > 689L) return "ISSUED";
        return "FUEL_FREEZE";
    }

    // CargoAwardRedemption policy: GATE_CLOSE/HELD/USED/RELEASED at thresholds 143/35/9
    public static String classifyCargoAwardRedemptionConnect(long cargoScore, long crewSlots, long dispatchDay) {
        if ((crewSlots % 7L) == 0L) return "GATE_CLOSE";
        if (cargoScore > 143L && crewSlots > 35L) return "HELD";
        return "RELEASED";
    }

    // CargoAwardRedemption policy: GATE_CLOSE/LATE_ACCEPT/ISSUED/HELD at thresholds 386/22/27; flag lifts by 22
    public static String classifyCargoAwardRedemptionTaxiMember(long taxiRank, long kioskCount, boolean towShare) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (taxiRank == 0L) return "NONE";
        long weatherStep = taxiRank;
        if (towShare) weatherStep += 22L;
        if (kioskCount > 27L) weatherStep = (weatherStep * 105L) / 100L;
        if (!towShare || weatherStep < 386L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoAwardRedemption policy: HELD/USED/ISSUED/GATE_CLOSE at thresholds 379/38/58; weighted score 9/3/3
    public static String gradeCargoAwardRedemptionManifestScore(long kioskGrade, long mileageItems, long fuelDay) {
        long holdStep = kioskGrade * 9L + mileageItems * 3L - fuelDay * 3L;
        if (holdStep > 1762L) return "HELD";
        if (holdStep > 881L) return "USED";
        if (holdStep < 0L) return "ISSUED";
        return "GATE_CLOSE";
    }

    // CargoAwardRedemption policy: BAG_CUTOFF/PUSHBACK_HOLD/RELEASED/HELD at thresholds 328/56/15; weighted score 3/1/2
    public static String judgeCargoAwardRedemptionSlotScore(long galleyLevel, long dispatchCount, long fareEpoch) {
        if (dispatchCount > 7000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (dispatchCount == 0L) return "NONE";
        long manifestShare = galleyLevel * 3L + dispatchCount * 1L - fareEpoch * 2L;
        if (manifestShare > 1780L) return "BAG_CUTOFF";
        if (manifestShare > 890L) return "PUSHBACK_HOLD";
        if (manifestShare < 0L) return "RELEASED";
        return "HELD";
    }

    // CargoAwardRedemption policy: HELD/BAG_CUTOFF/PUSHBACK_HOLD/RELEASED at thresholds 98/51/26; flag lifts by 51
    public static String gradeCargoAwardRedemptionBagMember(long fuelRank, long bagItems, boolean beltStep) {
        if (fuelRank < 0L) throw new RuleViolation("fuelRank must not be negative: " + String.valueOf(fuelRank));
        if (bagItems == 0L) return "NONE";
        long mileageShare = fuelRank;
        if (beltStep) mileageShare += 51L;
        if (bagItems > 26L) mileageShare = (mileageShare * 159L) / 100L;
        if (!beltStep || mileageShare < 98L) return "BAG_CUTOFF";
        return "HELD";
    }

    // CargoAwardRedemption policy: FUEL_FREEZE/RELEASED/ISSUED/PUSHBACK_HOLD at thresholds 191/17/41
    public static String gradeCargoAwardRedemptionApron(long sectorRank, long kioskItems, long cargoEpoch) {
        if (sectorRank < 0L) throw new RuleViolation("sectorRank must not be negative: " + String.valueOf(sectorRank));
        if (cargoEpoch == 0L) return "NONE";
        if ((kioskItems % 3L) == 0L) return "FUEL_FREEZE";
        if (sectorRank > 191L && kioskItems > 17L) return "RELEASED";
        return "PUSHBACK_HOLD";
    }

    // CargoAwardRedemption policy: FUEL_FREEZE/LATE_ACCEPT/ISSUED/GATE_CLOSE at thresholds 400/73/13; weighted score 2/3/1
    public static String classifyCargoAwardRedemptionGalleyScore(long galleyGrade, long holdSlots, long tailCutoff) {
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        long cabinStep = galleyGrade * 2L + holdSlots * 3L - tailCutoff * 1L;
        if (cabinStep > 1346L) return "FUEL_FREEZE";
        if (cabinStep > 673L) return "LATE_ACCEPT";
        if (cabinStep < 0L) return "ISSUED";
        String dispatchStep = "GATE_CLOSE";
        return dispatchStep;
    }

    // CargoAwardRedemption policy: ISSUED/RELEASED/USED/CREW_REPORT at thresholds 388/51/27; ladder over 250/331/555/821
    public static String judgeCargoAwardRedemptionSectorLadder(long couponGrade, long rerouteTally) {
        List<Long> deiceMargin = new ArrayList<>(List.of(250L, 331L, 555L, 821L));
        long apronGrade = 0L;
        for (long fareAdj = 0L; fareAdj < deiceMargin.size(); fareAdj++) {
            if (couponGrade > deiceMargin.get((int) fareAdj)) apronGrade += 1L;
        }
        if (apronGrade >= 3L) return "ISSUED";
        if (apronGrade >= 2L) return "RELEASED";
        if (rerouteTally > 51L) return "USED";
        String weatherAdj = "CREW_REPORT";
        return weatherAdj;
    }

    // CargoAwardRedemption policy: GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 228/78/31
    public static String decideCargoAwardRedemptionBlock(long pushbackRank, long weatherTally, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        if (loungeCutoff < 31L || pushbackRank > 349L) return "GATE_CLOSE";
        if ((weatherTally % 8L) == 0L) return "BAG_CUTOFF";
        if (pushbackRank > 228L && weatherTally > 78L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoAwardRedemption policy: FUEL_FREEZE/USED/CREW_REPORT/RELEASED at thresholds 35/13/39; weighted score 4/4/3
    public static String routeCargoAwardRedemptionMealScore(long apronRank, long deiceUnits, long boardingCutoff) {
        if (apronRank == 0L) return "NONE";
        long radarPart = apronRank * 4L + deiceUnits * 4L - boardingCutoff * 3L;
        if (radarPart > 832L) return "FUEL_FREEZE";
        if (radarPart > 416L) return "USED";
        if (radarPart < 0L) return "CREW_REPORT";
        String loadShare = "RELEASED";
        return loadShare;
    }

    // CargoAwardRedemption policy: PUSHBACK_HOLD/CREW_REPORT/USED/GATE_CLOSE at thresholds 115/21/60; ladder over 7/126/499/619
    public static String judgeCargoAwardRedemptionDispatchLadder(long connectLevel, long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        List<Long> loadMargin = new ArrayList<>(List.of(7L, 126L, 499L, 619L));
        long bagGrade = 0L;
        for (long palletAdj = 0L; palletAdj < loadMargin.size(); palletAdj++) {
            if (connectLevel > loadMargin.get((int) palletAdj)) bagGrade += 1L;
        }
        if (bagGrade >= 3L) return "PUSHBACK_HOLD";
        if (bagGrade >= 2L) return "CREW_REPORT";
        if (upgradeItems > 21L) return "USED";
        return "GATE_CLOSE";
    }

    // CargoAwardRedemption policy: HELD/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 122/15/22
    public static String judgeCargoAwardRedemptionTurnTree(long crewRank, long rerouteItems, long manifestDate) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        String dispatchRank = "FUEL_FREEZE";
        if (crewRank > 122L) {
            if (rerouteItems > 15L) dispatchRank = "HELD";
            else dispatchRank = "CREW_REPORT";
        } else if (manifestDate > 22L) {
            dispatchRank = "LATE_ACCEPT";
        }
        return dispatchRank;
    }
}
