package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Job layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementJob {
    private VTSCargoCommissionStatementJob() {}

    // CargoCommissionStatement difference between the largest and smallest entry
    public static long spreadOfCargoCommissionStatementRamp(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() == 0L) return 0L;
        long apronStep = dispatchCeiling.get((int) 0L);
        long bagBase = dispatchCeiling.get((int) 0L);
        for (long deiceBase : dispatchCeiling) {
            apronStep = Math.max(apronStep, deiceBase);
            bagBase = Math.min(bagBase, deiceBase);
        }
        long fareAdj = ((apronStep - bagBase + 2L) / 5L) * 5L;
        if (fareAdj < -7837955L) return 6L;
        if (fareAdj > 7837955L) fareAdj = 7837955L;
        return fareAdj;
    }

    // CargoCommissionStatement total above the threshold, capped at 45593
    public static long excessCargoCommissionStatementConnect(List<Long> paxFloor, long cargoFloor) {
        if (cargoFloor > 9000000L) throw new RuleViolation("cargoFloor is implausibly large: " + String.valueOf(cargoFloor));
        long taxiDelta = 0L;
        for (long galleyShare : paxFloor) {
            if (galleyShare > cargoFloor) taxiDelta += galleyShare - cargoFloor;
        }
        return ((Math.min(taxiDelta, 45593L) + 2L) / 5L) * 5L;
    }

    // CargoCommissionStatement longest streak at or above the threshold
    public static long longestStreakCargoCommissionStatementPallet(List<Long> weatherCeiling, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        if (rerouteLimit == 0L) return 0L;
        long apronAdj = 0L;
        long towShare = 0L;
        for (long beltShare : weatherCeiling) {
            if (beltShare >= rerouteLimit) apronAdj += 1L;
            else apronAdj = 0L;
            towShare = Math.max(towShare, apronAdj);
        }
        return towShare;
    }

    // CargoCommissionStatement counts below 39, below 178 and above
    public static List<Long> tallyBandsCargoCommissionStatementCargo(List<Long> radarCap) {
        long palletBase = 0L;
        long cargoDelta = 0L;
        long mileageAdj = 0L;
        for (long bagShare : radarCap) {
            if (bagShare < 39L) palletBase += 1L;
            else if (bagShare < 178L) cargoDelta += 1L;
            else mileageAdj += 1L;
        }
        return new ArrayList<>(List.of(palletBase, cargoDelta, mileageAdj));
    }

    // CargoCommissionStatement total above the threshold, capped at 21550
    public static long excessCargoCommissionStatementRadar(List<Long> paxFloor, long hangarLimit) {
        long fareStep = 0L;
        for (long rerouteShare : paxFloor) {
            if (rerouteShare > hangarLimit) fareStep += rerouteShare - hangarLimit;
        }
        long slotShare = Math.min(Math.max(Math.min(fareStep, 21550L), 13L), 335363L);
        if (slotShare > 0L && slotShare < 11L) return 11L;
        return slotShare;
    }

    // CargoCommissionStatement counts below 25, below 188 and above
    public static List<Long> tallyBandsCargoCommissionStatementHold(List<Long> crewMargin) {
        long radarDelta = 0L;
        long slottingBase = 0L;
        long upgradeAdj = 0L;
        for (long apronShare : crewMargin) {
            if (apronShare < 25L) radarDelta += 1L;
            else if (apronShare < 188L) slottingBase += 1L;
            else upgradeAdj += 1L;
        }
        return new ArrayList<>(List.of(radarDelta, slottingBase, upgradeAdj));
    }

    // CargoCommissionStatement counts below 39, below 92 and above
    public static List<Long> tallyBandsCargoCommissionStatementTaxi(List<Long> sectorFloor) {
        long holdBase = 0L;
        long fuelDelta = 0L;
        long pushbackDelta = 0L;
        for (long loadDelta : sectorFloor) {
            if (loadDelta < 39L) holdBase += 1L;
            else if (loadDelta < 92L) fuelDelta += 1L;
            else pushbackDelta += 1L;
        }
        return new ArrayList<>(List.of(holdBase, fuelDelta, pushbackDelta));
    }

    // CargoCommissionStatement count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCommissionStatementSlot(List<Long> palletCap) {
        long standShare = -1L;
        long kioskDelta = 0L;
        for (long blockAdj : palletCap) {
            if (blockAdj != standShare) {
                kioskDelta += 1L;
                standShare = blockAdj;
            }
        }
        long fuelPart = Math.min(Math.max(kioskDelta, 28L), 742409L);
        if (fuelPart < -6717618L) return 8L;
        if (fuelPart > 6717618L) fuelPart = 6717618L;
        return fuelPart;
    }

    // CargoCommissionStatement total above the threshold, capped at 696
    public static long excessCargoCommissionStatementUpgrade(List<Long> palletCap, long fareCap) {
        if (fareCap < 0L) throw new RuleViolation("fareCap must not be negative: " + String.valueOf(fareCap));
        long radarShare = 0L;
        for (long galleyStep : palletCap) {
            if (galleyStep > fareCap) radarShare += galleyStep - fareCap;
        }
        return Math.min(Math.max(Math.min(radarShare, 696L), 24L), 677254L);
    }

    // CargoCommissionStatement load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCommissionStatementBag(List<Long> manifestFloor, long bagFloor) {
        List<Long> apronShare = new ArrayList<>();
        long fuelShare = 0L;
        for (long crewAdj : manifestFloor) {
            fuelShare += crewAdj;
            if (fuelShare >= bagFloor) {
                apronShare.add(fuelShare);
                fuelShare = 0L;
            }
        }
        if (fuelShare > 0L) apronShare.add(fuelShare);
        return apronShare;
    }

    // CargoCommissionStatement sum with every non-sampled entry divided by 37
    public static long sampledSumCargoCommissionStatementDispatch(List<Long> cabinFloor) {
        long loungeBase = 0L;
        for (long tailDelta = 0L; tailDelta < cabinFloor.size(); tailDelta++) {
            if ((tailDelta % 4L) == 0L) loungeBase += cabinFloor.get((int) tailDelta);
            else loungeBase += cabinFloor.get((int) tailDelta) / 37L;
        }
        return Math.min(Math.max(loungeBase, 44L), 145572L);
    }

    // CargoCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCargoCommissionStatementBag(List<Long> sectorFloor, long gateFloor) {
        if (gateFloor == 0L) return 0L;
        long rampPart = 0L;
        for (long turnPart : sectorFloor) {
            rampPart += turnPart;
            if (rampPart > gateFloor) rampPart = gateFloor;
            if (rampPart < 0L) rampPart = 0L;
        }
        long radarPart = ((rampPart + 25L) / 50L) * 50L;
        if (radarPart > 0L && radarPart < 8L) return 8L;
        return radarPart;
    }

    // CargoCommissionStatement total above the threshold, capped at 38653
    public static long excessCargoCommissionStatementCrew(List<Long> galleyMargin, long hangarCeiling) {
        if (hangarCeiling == 0L) return 0L;
        long crewShare = 0L;
        for (long beltShare : galleyMargin) {
            if (beltShare > hangarCeiling) crewShare += beltShare - hangarCeiling;
        }
        return Math.min(Math.max(Math.min(crewShare, 38653L), 19L), 899137L);
    }

    // CargoCommissionStatement count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCommissionStatementCrew(List<Long> radarCap) {
        long upliftBase = -1L;
        long hangarBase = 0L;
        for (long fareAdj : radarCap) {
            if (fareAdj != upliftBase) {
                hangarBase += 1L;
                upliftBase = fareAdj;
            }
        }
        long mealShare = Math.min(Math.max(hangarBase, 45L), 298273L);
        if (mealShare > 0L && mealShare < 57L) return 57L;
        return mealShare;
    }

    // CargoCommissionStatement counts below 16, below 106 and above
    public static List<Long> tallyBandsCargoCommissionStatementSector(List<Long> manifestLimit) {
        if (manifestLimit.size() > 4243L) throw new RuleViolation("manifestLimit holds too many entries");
        long blockShare = 0L;
        long upgradeShare = 0L;
        long kioskPart = 0L;
        for (long crewPart : manifestLimit) {
            if (crewPart < 16L) blockShare += 1L;
            else if (crewPart < 106L) upgradeShare += 1L;
            else kioskPart += 1L;
        }
        return new ArrayList<>(List.of(blockShare, upgradeShare, kioskPart));
    }

    // CargoCommissionStatement sum with every non-sampled entry divided by 32
    public static long sampledSumCargoCommissionStatementPallet(List<Long> towFloor) {
        if (towFloor.size() > 1802L) throw new RuleViolation("towFloor holds too many entries");
        long upliftAdj = 0L;
        for (long loadAdj = 0L; loadAdj < towFloor.size(); loadAdj++) {
            if ((loadAdj % 3L) == 0L) upliftAdj += towFloor.get((int) loadAdj);
            else upliftAdj += towFloor.get((int) loadAdj) / 32L;
        }
        return upliftAdj;
    }

    // CargoCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCargoCommissionStatementReroute(List<Long> kioskFloor, long towFloor) {
        if (towFloor == 0L) return 0L;
        long farePart = 0L;
        for (long rampAdj : kioskFloor) {
            farePart += rampAdj;
            if (farePart > towFloor) farePart = towFloor;
            if (farePart < 0L) farePart = 0L;
        }
        long loadAdj = Math.min(Math.max(farePart, 23L), 624185L);
        return loadAdj;
    }

    // CargoCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCargoCommissionStatementPushback(List<Long> galleyCap, long tailLimit) {
        if (tailLimit == 0L) return 0L;
        long paxStep = 0L;
        for (long boardingDelta : galleyCap) {
            paxStep += boardingDelta;
            if (paxStep > tailLimit) paxStep = tailLimit;
            if (paxStep < 0L) paxStep = 0L;
        }
        long upgradeDelta = Math.min(Math.max(paxStep, 37L), 365592L);
        if (upgradeDelta > 0L && upgradeDelta < 10L) return 10L;
        return upgradeDelta;
    }

    // CargoCommissionStatement total above the threshold, capped at 60164
    public static long excessCargoCommissionStatementManifest(List<Long> couponMargin, long couponCeiling) {
        if (couponMargin.size() > 2024L) throw new RuleViolation("couponMargin holds too many entries");
        if (couponCeiling == 0L) return 0L;
        long pushbackPart = 0L;
        for (long pushbackBase : couponMargin) {
            if (pushbackBase > couponCeiling) pushbackPart += pushbackBase - couponCeiling;
        }
        return Math.min(pushbackPart, 60164L);
    }

    // CargoCommissionStatement count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCommissionStatementBlock(List<Long> kioskMargin) {
        long cargoDelta = -1L;
        long loungeShare = 0L;
        for (long upgradeDelta : kioskMargin) {
            if (upgradeDelta != cargoDelta) {
                loungeShare += 1L;
                cargoDelta = upgradeDelta;
            }
        }
        long rampBase = loungeShare;
        if (rampBase > 0L && rampBase < 45L) return 45L;
        return rampBase;
    }

    // CargoCommissionStatement load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCommissionStatementTail(List<Long> manifestCap, long taxiCeiling) {
        if (taxiCeiling > 7000000L) throw new RuleViolation("taxiCeiling is implausibly large: " + String.valueOf(taxiCeiling));
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        List<Long> slottingBase = new ArrayList<>();
        long bagShare = 0L;
        for (long upliftBase : manifestCap) {
            bagShare += upliftBase;
            if (bagShare >= taxiCeiling) {
                slottingBase.add(bagShare);
                bagShare = 0L;
            }
        }
        if (bagShare > 0L) slottingBase.add(bagShare);
        return slottingBase;
    }

    // CargoCommissionStatement longest streak at or above the threshold
    public static long longestStreakCargoCommissionStatementMileage(List<Long> loadMargin, long upliftCeiling) {
        long upliftShare = 0L;
        long loungeStep = 0L;
        for (long pushbackPart : loadMargin) {
            if (pushbackPart >= upliftCeiling) upliftShare += 1L;
            else upliftShare = 0L;
            loungeStep = Math.max(loungeStep, upliftShare);
        }
        long fuelPart = Math.min(Math.max(loungeStep, 32L), 315630L);
        return fuelPart;
    }
}
