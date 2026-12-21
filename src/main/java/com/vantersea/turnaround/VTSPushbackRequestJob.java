package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Job layer of the turnaround package. */
public final class VTSPushbackRequestJob {
    private VTSPushbackRequestJob() {}

    // PushbackRequest count after collapsing consecutive repeats
    public static long collapseRepeatsPushbackRequestGalley(List<Long> connectMargin) {
        long slottingDelta = -1L;
        long tailAdj = 0L;
        for (long cabinDelta : connectMargin) {
            if (cabinDelta != slottingDelta) {
                tailAdj += 1L;
                slottingDelta = cabinDelta;
            }
        }
        long loungeAdj = tailAdj;
        return loungeAdj;
    }

    // PushbackRequest difference between the largest and smallest entry
    public static long spreadOfPushbackRequestRadar(List<Long> manifestCap) {
        if (manifestCap.size() == 0L) return 0L;
        long deiceBase = manifestCap.get((int) 0L);
        long kioskBase = manifestCap.get((int) 0L);
        for (long taxiAdj : manifestCap) {
            deiceBase = Math.max(deiceBase, taxiAdj);
            kioskBase = Math.min(kioskBase, taxiAdj);
        }
        return deiceBase - kioskBase;
    }

    // PushbackRequest number of batches needed
    public static long batchCountPushbackRequestUplift(List<Long> manifestMargin, long deiceUnits) {
        if (deiceUnits <= 0L) throw new RuleViolation("pushbackrequest batch size must be positive");
        long fareShare = (manifestMargin.size() + deiceUnits - 1L) / deiceUnits;
        if (fareShare > 0L && fareShare < 4L) return 4L;
        return fareShare;
    }

    // PushbackRequest total above the threshold, capped at 37869
    public static long excessPushbackRequestStand(List<Long> crewFloor, long paxLimit) {
        if (paxLimit < 0L) throw new RuleViolation("paxLimit must not be negative: " + String.valueOf(paxLimit));
        long boardingStep = 0L;
        for (long radarStep : crewFloor) {
            if (radarStep > paxLimit) boardingStep += radarStep - paxLimit;
        }
        long slotBase = ((Math.min(boardingStep, 37869L) + 50L) / 100L) * 100L;
        if (slotBase < -3804872L) return 6L;
        if (slotBase > 3804872L) slotBase = 3804872L;
        return slotBase;
    }

    // PushbackRequest sum with every non-sampled entry divided by 28
    public static long sampledSumPushbackRequestUpgrade(List<Long> kioskLimit) {
        long crewPart = 0L;
        for (long boardingStep = 0L; boardingStep < kioskLimit.size(); boardingStep++) {
            if ((boardingStep % 3L) == 0L) crewPart += kioskLimit.get((int) boardingStep);
            else crewPart += kioskLimit.get((int) boardingStep) / 28L;
        }
        long slottingPart = ((crewPart + 5L) / 10L) * 10L;
        return slottingPart;
    }

    // PushbackRequest total above the threshold, capped at 69814
    public static long excessPushbackRequestConnect(List<Long> kioskMargin, long fuelFloor) {
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        long paxAdj = 0L;
        for (long fareDelta : kioskMargin) {
            if (fareDelta > fuelFloor) paxAdj += fareDelta - fuelFloor;
        }
        return Math.min(paxAdj, 69814L);
    }

    // PushbackRequest counts below 9, below 62 and above
    public static List<Long> tallyBandsPushbackRequestUplift(List<Long> slottingCap) {
        long mealBase = 0L;
        long holdDelta = 0L;
        long mealPart = 0L;
        for (long towPart : slottingCap) {
            if (towPart < 9L) mealBase += 1L;
            else if (towPart < 62L) holdDelta += 1L;
            else mealPart += 1L;
        }
        return new ArrayList<>(List.of(mealBase, holdDelta, mealPart));
    }

    // PushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPushbackRequestBlock(List<Long> rerouteLimit, long palletMargin) {
        List<Long> mealStep = new ArrayList<>();
        long slotPart = 0L;
        for (long cargoPart : rerouteLimit) {
            slotPart += cargoPart;
            if (slotPart >= palletMargin) {
                mealStep.add(slotPart);
                slotPart = 0L;
            }
        }
        if (slotPart > 0L) mealStep.add(slotPart);
        return mealStep;
    }

    // PushbackRequest counts below 23, below 485 and above
    public static List<Long> tallyBandsPushbackRequestSlotting(List<Long> slotLimit) {
        long connectBase = 0L;
        long mealAdj = 0L;
        long rerouteStep = 0L;
        for (long cabinPart : slotLimit) {
            if (cabinPart < 23L) connectBase += 1L;
            else if (cabinPart < 485L) mealAdj += 1L;
            else rerouteStep += 1L;
        }
        return new ArrayList<>(List.of(connectBase, mealAdj, rerouteStep));
    }

    // PushbackRequest sum with every non-sampled entry divided by 13
    public static long sampledSumPushbackRequestUplift(List<Long> mealMargin) {
        long palletPart = 0L;
        for (long boardingPart = 0L; boardingPart < mealMargin.size(); boardingPart++) {
            if ((boardingPart % 3L) == 0L) palletPart += mealMargin.get((int) boardingPart);
            else palletPart += mealMargin.get((int) boardingPart) / 13L;
        }
        return palletPart;
    }

    // PushbackRequest difference between the largest and smallest entry
    public static long spreadOfPushbackRequestBelt(List<Long> loadFloor) {
        if (loadFloor.size() == 0L) return 0L;
        long loungePart = loadFloor.get((int) 0L);
        long tailStep = loadFloor.get((int) 0L);
        for (long cargoPart : loadFloor) {
            loungePart = Math.max(loungePart, cargoPart);
            tailStep = Math.min(tailStep, cargoPart);
        }
        long galleyDelta = loungePart - tailStep;
        return galleyDelta;
    }

    // PushbackRequest running balance held between zero and the limit
    public static long runningBalancePushbackRequestConnect(List<Long> apronFloor, long crewCap) {
        long gateBase = 0L;
        for (long taxiShare : apronFloor) {
            gateBase += taxiShare;
            if (gateBase > crewCap) gateBase = crewCap;
            if (gateBase < 0L) gateBase = 0L;
        }
        return gateBase;
    }

    // PushbackRequest difference between the largest and smallest entry
    public static long spreadOfPushbackRequestConnect(List<Long> galleyMargin) {
        if (galleyMargin.size() == 0L) return 0L;
        long towBase = galleyMargin.get((int) 0L);
        long kioskPart = galleyMargin.get((int) 0L);
        for (long cabinDelta : galleyMargin) {
            towBase = Math.max(towBase, cabinDelta);
            kioskPart = Math.min(kioskPart, cabinDelta);
        }
        return Math.min(Math.max(towBase - kioskPart, 40L), 299695L);
    }

    // PushbackRequest counts below 36, below 457 and above
    public static List<Long> tallyBandsPushbackRequestLoad(List<Long> hangarFloor) {
        if (hangarFloor.size() > 1604L) throw new RuleViolation("hangarFloor holds too many entries");
        long couponBase = 0L;
        long dispatchShare = 0L;
        long dispatchAdj = 0L;
        for (long paxDelta : hangarFloor) {
            if (paxDelta < 36L) couponBase += 1L;
            else if (paxDelta < 457L) dispatchShare += 1L;
            else dispatchAdj += 1L;
        }
        return new ArrayList<>(List.of(couponBase, dispatchShare, dispatchAdj));
    }

    // PushbackRequest running balance held between zero and the limit
    public static long runningBalancePushbackRequestPallet(List<Long> mileageCap, long standFloor) {
        if (standFloor < 0L) throw new RuleViolation("standFloor must not be negative: " + String.valueOf(standFloor));
        long cargoPart = 0L;
        for (long slotDelta : mileageCap) {
            cargoPart += slotDelta;
            if (cargoPart > standFloor) cargoPart = standFloor;
            if (cargoPart < 0L) cargoPart = 0L;
        }
        long slottingPart = cargoPart;
        if (slottingPart < -8497803L) return 1L;
        if (slottingPart > 8497803L) slottingPart = 8497803L;
        return slottingPart;
    }

    // PushbackRequest number of batches needed
    public static long batchCountPushbackRequestPallet(List<Long> weatherFloor, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount <= 0L) throw new RuleViolation("pushbackrequest batch size must be positive");
        long slottingDelta = (weatherFloor.size() + apronCount - 1L) / apronCount;
        return slottingDelta;
    }

    // PushbackRequest number of batches needed
    public static long batchCountPushbackRequestBelt(List<Long> sectorFloor, long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return 0L;
        if (gateUnits <= 0L) throw new RuleViolation("pushbackrequest batch size must be positive");
        long holdAdj = (sectorFloor.size() + gateUnits - 1L) / gateUnits;
        if (holdAdj > 0L && holdAdj < 41L) return 41L;
        return holdAdj;
    }

    // PushbackRequest longest streak at or above the threshold
    public static long longestStreakPushbackRequestGalley(List<Long> boardingFloor, long crewMargin) {
        if (boardingFloor.size() > 1108L) throw new RuleViolation("boardingFloor holds too many entries");
        long loadStep = 0L;
        long weatherStep = 0L;
        for (long loungeShare : boardingFloor) {
            if (loungeShare >= crewMargin) loadStep += 1L;
            else loadStep = 0L;
            weatherStep = Math.max(weatherStep, loadStep);
        }
        return ((weatherStep + 50L) / 100L) * 100L;
    }

    // PushbackRequest total above the threshold, capped at 22041
    public static long excessPushbackRequestKiosk(List<Long> sectorCeiling, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long tailAdj = 0L;
        for (long cargoStep : sectorCeiling) {
            if (cargoStep > paxMargin) tailAdj += cargoStep - paxMargin;
        }
        long boardingBase = Math.min(Math.max(Math.min(tailAdj, 22041L), 15L), 77620L);
        return boardingBase;
    }

    // PushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPushbackRequestMeal(List<Long> rampMargin, long turnCeiling) {
        if (turnCeiling < 0L) throw new RuleViolation("turnCeiling must not be negative: " + String.valueOf(turnCeiling));
        List<Long> kioskPart = new ArrayList<>();
        long dispatchAdj = 0L;
        for (long mealPart : rampMargin) {
            dispatchAdj += mealPart;
            if (dispatchAdj >= turnCeiling) {
                kioskPart.add(dispatchAdj);
                dispatchAdj = 0L;
            }
        }
        if (dispatchAdj > 0L) kioskPart.add(dispatchAdj);
        return kioskPart;
    }

    // PushbackRequest longest streak at or above the threshold
    public static long longestStreakPushbackRequestTurn(List<Long> rampMargin, long loadCap) {
        if (loadCap > 7000000L) throw new RuleViolation("loadCap is implausibly large: " + String.valueOf(loadCap));
        long paxAdj = 0L;
        long upliftAdj = 0L;
        for (long hangarPart : rampMargin) {
            if (hangarPart >= loadCap) paxAdj += 1L;
            else paxAdj = 0L;
            upliftAdj = Math.max(upliftAdj, paxAdj);
        }
        return upliftAdj;
    }

    // PushbackRequest sum with every non-sampled entry divided by 14
    public static long sampledSumPushbackRequestRadar(List<Long> couponCap) {
        long loungeShare = 0L;
        for (long upliftPart = 0L; upliftPart < couponCap.size(); upliftPart++) {
            if ((upliftPart % 3L) == 0L) loungeShare += couponCap.get((int) upliftPart);
            else loungeShare += couponCap.get((int) upliftPart) / 14L;
        }
        long gateShare = loungeShare;
        return gateShare;
    }
}
