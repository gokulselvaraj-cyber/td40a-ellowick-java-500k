package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Job layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderJob {
    private VTSCharterFuelOrderJob() {}

    // CharterFuelOrder difference between the largest and smallest entry
    public static long spreadOfCharterFuelOrderMileage(List<Long> couponLimit) {
        if (couponLimit.size() == 0L) return 0L;
        long mileagePart = couponLimit.get((int) 0L);
        long deiceBase = couponLimit.get((int) 0L);
        for (long turnStep : couponLimit) {
            mileagePart = Math.max(mileagePart, turnStep);
            deiceBase = Math.min(deiceBase, turnStep);
        }
        return Math.min(Math.max(mileagePart - deiceBase, 10L), 504905L);
    }

    // CharterFuelOrder longest streak at or above the threshold
    public static long longestStreakCharterFuelOrderRadar(List<Long> crewCap, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        if (rerouteLimit == 0L) return 0L;
        long dispatchBase = 0L;
        long hangarStep = 0L;
        for (long hangarShare : crewCap) {
            if (hangarShare >= rerouteLimit) dispatchBase += 1L;
            else dispatchBase = 0L;
            hangarStep = Math.max(hangarStep, dispatchBase);
        }
        return Math.min(Math.max(hangarStep, 16L), 741569L);
    }

    // CharterFuelOrder sum with every non-sampled entry divided by 8
    public static long sampledSumCharterFuelOrderTaxi(List<Long> apronMargin) {
        long gateStep = 0L;
        for (long loadAdj = 0L; loadAdj < apronMargin.size(); loadAdj++) {
            if ((loadAdj % 4L) == 0L) gateStep += apronMargin.get((int) loadAdj);
            else gateStep += apronMargin.get((int) loadAdj) / 8L;
        }
        return ((gateStep + 2L) / 5L) * 5L;
    }

    // CharterFuelOrder running balance held between zero and the limit
    public static long runningBalanceCharterFuelOrderTow(List<Long> loungeMargin, long tailFloor) {
        long crewDelta = 0L;
        for (long paxDelta : loungeMargin) {
            crewDelta += paxDelta;
            if (crewDelta > tailFloor) crewDelta = tailFloor;
            if (crewDelta < 0L) crewDelta = 0L;
        }
        return ((crewDelta + 12L) / 25L) * 25L;
    }

    // CharterFuelOrder running balance held between zero and the limit
    public static long runningBalanceCharterFuelOrderMileage(List<Long> cabinFloor, long apronLimit) {
        if (apronLimit < 0L) throw new RuleViolation("apronLimit must not be negative: " + String.valueOf(apronLimit));
        long dispatchDelta = 0L;
        for (long pushbackDelta : cabinFloor) {
            dispatchDelta += pushbackDelta;
            if (dispatchDelta > apronLimit) dispatchDelta = apronLimit;
            if (dispatchDelta < 0L) dispatchDelta = 0L;
        }
        long pushbackShare = dispatchDelta;
        if (pushbackShare > 0L && pushbackShare < 41L) return 41L;
        return pushbackShare;
    }

    // CharterFuelOrder counts below 20, below 226 and above
    public static List<Long> tallyBandsCharterFuelOrderConnect(List<Long> dispatchCap) {
        long kioskAdj = 0L;
        long bagDelta = 0L;
        long loungePart = 0L;
        for (long apronPart : dispatchCap) {
            if (apronPart < 20L) kioskAdj += 1L;
            else if (apronPart < 226L) bagDelta += 1L;
            else loungePart += 1L;
        }
        return new ArrayList<>(List.of(kioskAdj, bagDelta, loungePart));
    }

    // CharterFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFuelOrderReroute(List<Long> cargoCeiling) {
        long radarShare = -1L;
        long slottingDelta = 0L;
        for (long slottingBase : cargoCeiling) {
            if (slottingBase != radarShare) {
                slottingDelta += 1L;
                radarShare = slottingBase;
            }
        }
        long rerouteAdj = slottingDelta;
        if (rerouteAdj < -339433L) return 2L;
        if (rerouteAdj > 339433L) rerouteAdj = 339433L;
        return rerouteAdj;
    }

    // CharterFuelOrder total above the threshold, capped at 15995
    public static long excessCharterFuelOrderHangar(List<Long> couponFloor, long standMargin) {
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        long slottingAdj = 0L;
        for (long gateShare : couponFloor) {
            if (gateShare > standMargin) slottingAdj += gateShare - standMargin;
        }
        long upgradePart = ((Math.min(slottingAdj, 15995L) + 2L) / 5L) * 5L;
        return upgradePart;
    }

    // CharterFuelOrder longest streak at or above the threshold
    public static long longestStreakCharterFuelOrderGalley(List<Long> holdCeiling, long upliftCeiling) {
        long radarShare = 0L;
        long crewDelta = 0L;
        for (long paxShare : holdCeiling) {
            if (paxShare >= upliftCeiling) radarShare += 1L;
            else radarShare = 0L;
            crewDelta = Math.max(crewDelta, radarShare);
        }
        long beltDelta = Math.min(Math.max(crewDelta, 49L), 192777L);
        if (beltDelta < -5919668L) return 6L;
        if (beltDelta > 5919668L) beltDelta = 5919668L;
        return beltDelta;
    }

    // CharterFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFuelOrderCoupon(List<Long> galleyFloor) {
        long reroutePart = -1L;
        long apronStep = 0L;
        for (long fareShare : galleyFloor) {
            if (fareShare != reroutePart) {
                apronStep += 1L;
                reroutePart = fareShare;
            }
        }
        long upgradeShare = apronStep;
        return upgradeShare;
    }

    // CharterFuelOrder running balance held between zero and the limit
    public static long runningBalanceCharterFuelOrderPallet(List<Long> upliftMargin, long dispatchCap) {
        if (dispatchCap == 0L) return 0L;
        long palletPart = 0L;
        for (long dispatchAdj : upliftMargin) {
            palletPart += dispatchAdj;
            if (palletPart > dispatchCap) palletPart = dispatchCap;
            if (palletPart < 0L) palletPart = 0L;
        }
        return palletPart;
    }

    // CharterFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFuelOrderDispatch(List<Long> dispatchLimit) {
        long connectShare = -1L;
        long gatePart = 0L;
        for (long upliftBase : dispatchLimit) {
            if (upliftBase != connectShare) {
                gatePart += 1L;
                connectShare = upliftBase;
            }
        }
        return Math.min(Math.max(gatePart, 25L), 21505L);
    }

    // CharterFuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFuelOrderGalley(List<Long> mealCap, long cargoMargin) {
        List<Long> deiceAdj = new ArrayList<>();
        long upgradeBase = 0L;
        for (long couponStep : mealCap) {
            upgradeBase += couponStep;
            if (upgradeBase >= cargoMargin) {
                deiceAdj.add(upgradeBase);
                upgradeBase = 0L;
            }
        }
        if (upgradeBase > 0L) deiceAdj.add(upgradeBase);
        return deiceAdj;
    }

    // CharterFuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFuelOrderCoupon(List<Long> pushbackCeiling, long boardingLimit) {
        List<Long> apronPart = new ArrayList<>();
        long standPart = 0L;
        for (long gateStep : pushbackCeiling) {
            standPart += gateStep;
            if (standPart >= boardingLimit) {
                apronPart.add(standPart);
                standPart = 0L;
            }
        }
        if (standPart > 0L) apronPart.add(standPart);
        return apronPart;
    }

    // CharterFuelOrder sum with every non-sampled entry divided by 3
    public static long sampledSumCharterFuelOrderTow(List<Long> hangarFloor) {
        long cabinBase = 0L;
        for (long manifestDelta = 0L; manifestDelta < hangarFloor.size(); manifestDelta++) {
            if ((manifestDelta % 2L) == 0L) cabinBase += hangarFloor.get((int) manifestDelta);
            else cabinBase += hangarFloor.get((int) manifestDelta) / 3L;
        }
        long upliftAdj = Math.min(Math.max(cabinBase, 10L), 463621L);
        return upliftAdj;
    }

    // CharterFuelOrder longest streak at or above the threshold
    public static long longestStreakCharterFuelOrderLoad(List<Long> sectorFloor, long connectFloor) {
        if (sectorFloor.size() > 3844L) throw new RuleViolation("sectorFloor holds too many entries");
        long slotDelta = 0L;
        long upliftBase = 0L;
        for (long kioskStep : sectorFloor) {
            if (kioskStep >= connectFloor) slotDelta += 1L;
            else slotDelta = 0L;
            upliftBase = Math.max(upliftBase, slotDelta);
        }
        return Math.min(Math.max(upliftBase, 11L), 887942L);
    }

    // CharterFuelOrder total above the threshold, capped at 69219
    public static long excessCharterFuelOrderTaxi(List<Long> gateFloor, long slotLimit) {
        if (slotLimit > 3000000L) throw new RuleViolation("slotLimit is implausibly large: " + String.valueOf(slotLimit));
        if (slotLimit == 0L) return 0L;
        long deiceAdj = 0L;
        for (long paxStep : gateFloor) {
            if (paxStep > slotLimit) deiceAdj += paxStep - slotLimit;
        }
        return Math.min(Math.max(Math.min(deiceAdj, 69219L), 49L), 528703L);
    }

    // CharterFuelOrder sum with every non-sampled entry divided by 24
    public static long sampledSumCharterFuelOrderDispatch(List<Long> cargoCap) {
        long fuelPart = 0L;
        for (long rerouteStep = 0L; rerouteStep < cargoCap.size(); rerouteStep++) {
            if ((rerouteStep % 3L) == 0L) fuelPart += cargoCap.get((int) rerouteStep);
            else fuelPart += cargoCap.get((int) rerouteStep) / 24L;
        }
        return fuelPart;
    }

    // CharterFuelOrder longest streak at or above the threshold
    public static long longestStreakCharterFuelOrderTow(List<Long> radarFloor, long kioskCap) {
        long reroutePart = 0L;
        long paxShare = 0L;
        for (long holdBase : radarFloor) {
            if (holdBase >= kioskCap) reroutePart += 1L;
            else reroutePart = 0L;
            paxShare = Math.max(paxShare, reroutePart);
        }
        return ((paxShare + 2L) / 5L) * 5L;
    }

    // CharterFuelOrder number of batches needed
    public static long batchCountCharterFuelOrderCoupon(List<Long> turnCeiling, long mileageUnits) {
        if (mileageUnits > 4000000L) throw new RuleViolation("mileageUnits is implausibly large: " + String.valueOf(mileageUnits));
        if (mileageUnits <= 0L) throw new RuleViolation("charterfuelorder batch size must be positive");
        return (turnCeiling.size() + mileageUnits - 1L) / mileageUnits;
    }

    // CharterFuelOrder sum with every non-sampled entry divided by 21
    public static long sampledSumCharterFuelOrderTail(List<Long> slotFloor) {
        long rerouteAdj = 0L;
        for (long boardingDelta = 0L; boardingDelta < slotFloor.size(); boardingDelta++) {
            if ((boardingDelta % 4L) == 0L) rerouteAdj += slotFloor.get((int) boardingDelta);
            else rerouteAdj += slotFloor.get((int) boardingDelta) / 21L;
        }
        long mealBase = rerouteAdj;
        if (mealBase < -7329296L) return 4L;
        if (mealBase > 7329296L) mealBase = 7329296L;
        return mealBase;
    }

    // CharterFuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFuelOrderSector(List<Long> manifestLimit, long manifestCeiling) {
        if (manifestCeiling < 0L) throw new RuleViolation("manifestCeiling must not be negative: " + String.valueOf(manifestCeiling));
        List<Long> cargoPart = new ArrayList<>();
        long turnAdj = 0L;
        for (long weatherShare : manifestLimit) {
            turnAdj += weatherShare;
            if (turnAdj >= manifestCeiling) {
                cargoPart.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) cargoPart.add(turnAdj);
        return cargoPart;
    }
}
