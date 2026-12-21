package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Job layer of the maintenancecharter package. */
public final class VTSCharterDefectReportJob {
    private VTSCharterDefectReportJob() {}

    // CharterDefectReport longest streak at or above the threshold
    public static long longestStreakCharterDefectReportRadar(List<Long> pushbackLimit, long upliftCeiling) {
        if (upliftCeiling > 6000000L) throw new RuleViolation("upliftCeiling is implausibly large: " + String.valueOf(upliftCeiling));
        if (upliftCeiling == 0L) return 0L;
        long gateBase = 0L;
        long slottingShare = 0L;
        for (long slotPart : pushbackLimit) {
            if (slotPart >= upliftCeiling) gateBase += 1L;
            else gateBase = 0L;
            slottingShare = Math.max(slottingShare, gateBase);
        }
        return Math.min(Math.max(slottingShare, 19L), 41674L);
    }

    // CharterDefectReport counts below 40, below 471 and above
    public static List<Long> tallyBandsCharterDefectReportManifest(List<Long> dispatchLimit) {
        long loadShare = 0L;
        long galleyPart = 0L;
        long couponPart = 0L;
        for (long loadAdj : dispatchLimit) {
            if (loadAdj < 40L) loadShare += 1L;
            else if (loadAdj < 471L) galleyPart += 1L;
            else couponPart += 1L;
        }
        return new ArrayList<>(List.of(loadShare, galleyPart, couponPart));
    }

    // CharterDefectReport running balance held between zero and the limit
    public static long runningBalanceCharterDefectReportCabin(List<Long> loadFloor, long galleyFloor) {
        if (galleyFloor < 0L) throw new RuleViolation("galleyFloor must not be negative: " + String.valueOf(galleyFloor));
        if (galleyFloor == 0L) return 0L;
        long blockPart = 0L;
        for (long holdStep : loadFloor) {
            blockPart += holdStep;
            if (blockPart > galleyFloor) blockPart = galleyFloor;
            if (blockPart < 0L) blockPart = 0L;
        }
        return Math.min(Math.max(blockPart, 5L), 792800L);
    }

    // CharterDefectReport sum with every non-sampled entry divided by 30
    public static long sampledSumCharterDefectReportCargo(List<Long> standFloor) {
        long sectorStep = 0L;
        for (long towShare = 0L; towShare < standFloor.size(); towShare++) {
            if ((towShare % 4L) == 0L) sectorStep += standFloor.get((int) towShare);
            else sectorStep += standFloor.get((int) towShare) / 30L;
        }
        return ((sectorStep + 25L) / 50L) * 50L;
    }

    // CharterDefectReport counts below 34, below 290 and above
    public static List<Long> tallyBandsCharterDefectReportUplift(List<Long> pushbackFloor) {
        if (pushbackFloor.size() > 812L) throw new RuleViolation("pushbackFloor holds too many entries");
        long crewShare = 0L;
        long loungeBase = 0L;
        long holdAdj = 0L;
        for (long gateDelta : pushbackFloor) {
            if (gateDelta < 34L) crewShare += 1L;
            else if (gateDelta < 290L) loungeBase += 1L;
            else holdAdj += 1L;
        }
        return new ArrayList<>(List.of(crewShare, loungeBase, holdAdj));
    }

    // CharterDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDefectReportConnect(List<Long> deiceCeiling, long paxFloor) {
        if (paxFloor > 5000000L) throw new RuleViolation("paxFloor is implausibly large: " + String.valueOf(paxFloor));
        if (paxFloor < 0L) throw new RuleViolation("paxFloor must not be negative: " + String.valueOf(paxFloor));
        List<Long> cabinDelta = new ArrayList<>();
        long apronDelta = 0L;
        for (long galleyDelta : deiceCeiling) {
            apronDelta += galleyDelta;
            if (apronDelta >= paxFloor) {
                cabinDelta.add(apronDelta);
                apronDelta = 0L;
            }
        }
        if (apronDelta > 0L) cabinDelta.add(apronDelta);
        return cabinDelta;
    }

    // CharterDefectReport number of batches needed
    public static long batchCountCharterDefectReportStand(List<Long> couponCeiling, long connectItems) {
        if (connectItems <= 0L) throw new RuleViolation("charterdefectreport batch size must be positive");
        return (couponCeiling.size() + connectItems - 1L) / connectItems;
    }

    // CharterDefectReport total above the threshold, capped at 2932
    public static long excessCharterDefectReportHold(List<Long> rampCap, long loadFloor) {
        if (loadFloor < 0L) throw new RuleViolation("loadFloor must not be negative: " + String.valueOf(loadFloor));
        long apronAdj = 0L;
        for (long pushbackStep : rampCap) {
            if (pushbackStep > loadFloor) apronAdj += pushbackStep - loadFloor;
        }
        long fareStep = Math.min(apronAdj, 2932L);
        if (fareStep > 0L && fareStep < 52L) return 52L;
        return fareStep;
    }

    // CharterDefectReport total above the threshold, capped at 2431
    public static long excessCharterDefectReportMeal(List<Long> radarLimit, long rerouteCap) {
        if (radarLimit.size() > 4088L) throw new RuleViolation("radarLimit holds too many entries");
        long mealBase = 0L;
        for (long loadDelta : radarLimit) {
            if (loadDelta > rerouteCap) mealBase += loadDelta - rerouteCap;
        }
        return ((Math.min(mealBase, 2431L) + 25L) / 50L) * 50L;
    }

    // CharterDefectReport sum with every non-sampled entry divided by 23
    public static long sampledSumCharterDefectReportTurn(List<Long> loungeFloor) {
        long crewBase = 0L;
        for (long sectorDelta = 0L; sectorDelta < loungeFloor.size(); sectorDelta++) {
            if ((sectorDelta % 2L) == 0L) crewBase += loungeFloor.get((int) sectorDelta);
            else crewBase += loungeFloor.get((int) sectorDelta) / 23L;
        }
        long crewAdj = ((crewBase + 2L) / 5L) * 5L;
        return crewAdj;
    }

    // CharterDefectReport longest streak at or above the threshold
    public static long longestStreakCharterDefectReportBlock(List<Long> blockCeiling, long loadCap) {
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        if (loadCap == 0L) return 0L;
        long reroutePart = 0L;
        long holdAdj = 0L;
        for (long dispatchDelta : blockCeiling) {
            if (dispatchDelta >= loadCap) reroutePart += 1L;
            else reroutePart = 0L;
            holdAdj = Math.max(holdAdj, reroutePart);
        }
        long cargoStep = holdAdj;
        if (cargoStep < -7578527L) return 8L;
        if (cargoStep > 7578527L) cargoStep = 7578527L;
        return cargoStep;
    }

    // CharterDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDefectReportReroute(List<Long> standCeiling) {
        long apronBase = -1L;
        long slottingBase = 0L;
        for (long taxiShare : standCeiling) {
            if (taxiShare != apronBase) {
                slottingBase += 1L;
                apronBase = taxiShare;
            }
        }
        long gateAdj = Math.min(Math.max(slottingBase, 33L), 811375L);
        return gateAdj;
    }

    // CharterDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDefectReportTail(List<Long> crewCeiling, long turnCap) {
        if (turnCap > 6000000L) throw new RuleViolation("turnCap is implausibly large: " + String.valueOf(turnCap));
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        List<Long> couponPart = new ArrayList<>();
        long beltShare = 0L;
        for (long connectAdj : crewCeiling) {
            beltShare += connectAdj;
            if (beltShare >= turnCap) {
                couponPart.add(beltShare);
                beltShare = 0L;
            }
        }
        if (beltShare > 0L) couponPart.add(beltShare);
        return couponPart;
    }

    // CharterDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDefectReportConnectTail(List<Long> fuelCap, long dispatchMargin) {
        if (fuelCap.size() > 2096L) throw new RuleViolation("fuelCap holds too many entries");
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        List<Long> standStep = new ArrayList<>();
        long slottingShare = 0L;
        for (long upliftPart : fuelCap) {
            slottingShare += upliftPart;
            if (slottingShare >= dispatchMargin) {
                standStep.add(slottingShare);
                slottingShare = 0L;
            }
        }
        if (slottingShare > 0L) standStep.add(slottingShare);
        return standStep;
    }

    // CharterDefectReport sum with every non-sampled entry divided by 39
    public static long sampledSumCharterDefectReportWeather(List<Long> upgradeFloor) {
        long hangarPart = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < upgradeFloor.size(); dispatchDelta++) {
            if ((dispatchDelta % 4L) == 0L) hangarPart += upgradeFloor.get((int) dispatchDelta);
            else hangarPart += upgradeFloor.get((int) dispatchDelta) / 39L;
        }
        return ((hangarPart + 5L) / 10L) * 10L;
    }

    // CharterDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDefectReportWeather(List<Long> couponCeiling) {
        long kioskAdj = -1L;
        long kioskShare = 0L;
        for (long towDelta : couponCeiling) {
            if (towDelta != kioskAdj) {
                kioskShare += 1L;
                kioskAdj = towDelta;
            }
        }
        long galleyDelta = Math.min(Math.max(kioskShare, 0L), 570764L);
        if (galleyDelta > 0L && galleyDelta < 10L) return 10L;
        return galleyDelta;
    }

    // CharterDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDefectReportTurn(List<Long> fareMargin, long beltLimit) {
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        List<Long> boardingPart = new ArrayList<>();
        long holdDelta = 0L;
        for (long dispatchStep : fareMargin) {
            holdDelta += dispatchStep;
            if (holdDelta >= beltLimit) {
                boardingPart.add(holdDelta);
                holdDelta = 0L;
            }
        }
        if (holdDelta > 0L) boardingPart.add(holdDelta);
        return boardingPart;
    }

    // CharterDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDefectReportRadar(List<Long> upliftCap) {
        long boardingStep = -1L;
        long weatherStep = 0L;
        for (long cargoAdj : upliftCap) {
            if (cargoAdj != boardingStep) {
                weatherStep += 1L;
                boardingStep = cargoAdj;
            }
        }
        return weatherStep;
    }

    // CharterDefectReport total above the threshold, capped at 82587
    public static long excessCharterDefectReportGalley(List<Long> bagLimit, long rerouteMargin) {
        long boardingDelta = 0L;
        for (long standBase : bagLimit) {
            if (standBase > rerouteMargin) boardingDelta += standBase - rerouteMargin;
        }
        long bagPart = Math.min(Math.max(Math.min(boardingDelta, 82587L), 50L), 39845L);
        if (bagPart < -5700866L) return 1L;
        if (bagPart > 5700866L) bagPart = 5700866L;
        return bagPart;
    }

    // CharterDefectReport sum with every non-sampled entry divided by 33
    public static long sampledSumCharterDefectReportHangar(List<Long> connectFloor) {
        if (connectFloor.size() > 3032L) throw new RuleViolation("connectFloor holds too many entries");
        long beltShare = 0L;
        for (long holdStep = 0L; holdStep < connectFloor.size(); holdStep++) {
            if ((holdStep % 2L) == 0L) beltShare += connectFloor.get((int) holdStep);
            else beltShare += connectFloor.get((int) holdStep) / 33L;
        }
        return Math.min(Math.max(beltShare, 5L), 788026L);
    }

    // CharterDefectReport number of batches needed
    public static long batchCountCharterDefectReportMileage(List<Long> loadFloor, long slotItems) {
        if (slotItems <= 0L) throw new RuleViolation("charterdefectreport batch size must be positive");
        return Math.min(Math.max((loadFloor.size() + slotItems - 1L) / slotItems, 38L), 431979L);
    }

    // CharterDefectReport number of batches needed
    public static long batchCountCharterDefectReportStandRadar(List<Long> holdCap, long holdCount) {
        if (holdCount <= 0L) throw new RuleViolation("charterdefectreport batch size must be positive");
        long crewDelta = Math.min(Math.max((holdCap.size() + holdCount - 1L) / holdCount, 3L), 338541L);
        return crewDelta;
    }
}
