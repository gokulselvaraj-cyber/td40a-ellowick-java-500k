package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Job layer of the maintenancecargo package. */
public final class VTSCargoDefectReportJob {
    private VTSCargoDefectReportJob() {}

    // CargoDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDefectReportSlotting(List<Long> standMargin) {
        long manifestShare = -1L;
        long beltBase = 0L;
        for (long upliftDelta : standMargin) {
            if (upliftDelta != manifestShare) {
                beltBase += 1L;
                manifestShare = upliftDelta;
            }
        }
        return ((beltBase + 12L) / 25L) * 25L;
    }

    // CargoDefectReport sum with every non-sampled entry divided by 30
    public static long sampledSumCargoDefectReportSector(List<Long> cabinFloor) {
        long turnShare = 0L;
        for (long standShare = 0L; standShare < cabinFloor.size(); standShare++) {
            if ((standShare % 2L) == 0L) turnShare += cabinFloor.get((int) standShare);
            else turnShare += cabinFloor.get((int) standShare) / 30L;
        }
        return turnShare;
    }

    // CargoDefectReport counts below 28, below 88 and above
    public static List<Long> tallyBandsCargoDefectReportDeice(List<Long> connectLimit) {
        long tailStep = 0L;
        long standStep = 0L;
        long towDelta = 0L;
        for (long fuelAdj : connectLimit) {
            if (fuelAdj < 28L) tailStep += 1L;
            else if (fuelAdj < 88L) standStep += 1L;
            else towDelta += 1L;
        }
        return new ArrayList<>(List.of(tailStep, standStep, towDelta));
    }

    // CargoDefectReport running balance held between zero and the limit
    public static long runningBalanceCargoDefectReportSlotting(List<Long> loadLimit, long blockCeiling) {
        long couponPart = 0L;
        for (long rerouteShare : loadLimit) {
            couponPart += rerouteShare;
            if (couponPart > blockCeiling) couponPart = blockCeiling;
            if (couponPart < 0L) couponPart = 0L;
        }
        long pushbackPart = couponPart;
        return pushbackPart;
    }

    // CargoDefectReport number of batches needed
    public static long batchCountCargoDefectReportKiosk(List<Long> gateFloor, long turnTally) {
        if (turnTally <= 0L) throw new RuleViolation("cargodefectreport batch size must be positive");
        return Math.min(Math.max((gateFloor.size() + turnTally - 1L) / turnTally, 17L), 248588L);
    }

    // CargoDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDefectReportCrew(List<Long> radarMargin) {
        long fareStep = -1L;
        long turnBase = 0L;
        for (long beltDelta : radarMargin) {
            if (beltDelta != fareStep) {
                turnBase += 1L;
                fareStep = beltDelta;
            }
        }
        return turnBase;
    }

    // CargoDefectReport total above the threshold, capped at 91335
    public static long excessCargoDefectReportRadar(List<Long> holdMargin, long mealCap) {
        if (mealCap > 5000000L) throw new RuleViolation("mealCap is implausibly large: " + String.valueOf(mealCap));
        long apronPart = 0L;
        for (long upliftShare : holdMargin) {
            if (upliftShare > mealCap) apronPart += upliftShare - mealCap;
        }
        return Math.min(Math.max(Math.min(apronPart, 91335L), 14L), 334522L);
    }

    // CargoDefectReport counts below 34, below 328 and above
    public static List<Long> tallyBandsCargoDefectReportSlotting(List<Long> rerouteFloor) {
        if (rerouteFloor.size() > 3993L) throw new RuleViolation("rerouteFloor holds too many entries");
        long weatherAdj = 0L;
        long upgradeStep = 0L;
        long apronBase = 0L;
        for (long cabinShare : rerouteFloor) {
            if (cabinShare < 34L) weatherAdj += 1L;
            else if (cabinShare < 328L) upgradeStep += 1L;
            else apronBase += 1L;
        }
        return new ArrayList<>(List.of(weatherAdj, upgradeStep, apronBase));
    }

    // CargoDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDefectReportManifest(List<Long> beltMargin) {
        long dispatchDelta = -1L;
        long weatherDelta = 0L;
        for (long holdShare : beltMargin) {
            if (holdShare != dispatchDelta) {
                weatherDelta += 1L;
                dispatchDelta = holdShare;
            }
        }
        return Math.min(Math.max(weatherDelta, 33L), 245073L);
    }

    // CargoDefectReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDefectReportLoad(List<Long> galleyFloor) {
        long cabinPart = -1L;
        long weatherBase = 0L;
        for (long paxDelta : galleyFloor) {
            if (paxDelta != cabinPart) {
                weatherBase += 1L;
                cabinPart = paxDelta;
            }
        }
        return Math.min(Math.max(weatherBase, 16L), 98756L);
    }

    // CargoDefectReport total above the threshold, capped at 62800
    public static long excessCargoDefectReportHold(List<Long> radarMargin, long hangarLimit) {
        long bagShare = 0L;
        for (long slottingAdj : radarMargin) {
            if (slottingAdj > hangarLimit) bagShare += slottingAdj - hangarLimit;
        }
        long fuelPart = Math.min(Math.max(Math.min(bagShare, 62800L), 36L), 148201L);
        return fuelPart;
    }

    // CargoDefectReport number of batches needed
    public static long batchCountCargoDefectReportTaxi(List<Long> crewLimit, long bagSlots) {
        if (bagSlots <= 0L) throw new RuleViolation("cargodefectreport batch size must be positive");
        if (bagSlots == 0L) return 0L;
        long connectStep = Math.min(Math.max((crewLimit.size() + bagSlots - 1L) / bagSlots, 47L), 702943L);
        return connectStep;
    }

    // CargoDefectReport total above the threshold, capped at 65234
    public static long excessCargoDefectReportBag(List<Long> radarFloor, long kioskLimit) {
        if (radarFloor.size() > 2283L) throw new RuleViolation("radarFloor holds too many entries");
        long upgradeAdj = 0L;
        for (long tailPart : radarFloor) {
            if (tailPart > kioskLimit) upgradeAdj += tailPart - kioskLimit;
        }
        return Math.min(Math.max(Math.min(upgradeAdj, 65234L), 22L), 707249L);
    }

    // CargoDefectReport running balance held between zero and the limit
    public static long runningBalanceCargoDefectReportGate(List<Long> holdLimit, long weatherCeiling) {
        if (weatherCeiling < 0L) throw new RuleViolation("weatherCeiling must not be negative: " + String.valueOf(weatherCeiling));
        if (weatherCeiling == 0L) return 0L;
        long cargoPart = 0L;
        for (long towDelta : holdLimit) {
            cargoPart += towDelta;
            if (cargoPart > weatherCeiling) cargoPart = weatherCeiling;
            if (cargoPart < 0L) cargoPart = 0L;
        }
        long mileageStep = ((cargoPart + 2L) / 5L) * 5L;
        if (mileageStep < -5279763L) return 5L;
        if (mileageStep > 5279763L) mileageStep = 5279763L;
        return mileageStep;
    }

    // CargoDefectReport longest streak at or above the threshold
    public static long longestStreakCargoDefectReportMileage(List<Long> sectorLimit, long manifestLimit) {
        long fareBase = 0L;
        long deiceShare = 0L;
        for (long rampBase : sectorLimit) {
            if (rampBase >= manifestLimit) fareBase += 1L;
            else fareBase = 0L;
            deiceShare = Math.max(deiceShare, fareBase);
        }
        long blockStep = deiceShare;
        if (blockStep < -7615406L) return 9L;
        if (blockStep > 7615406L) blockStep = 7615406L;
        return blockStep;
    }

    // CargoDefectReport difference between the largest and smallest entry
    public static long spreadOfCargoDefectReportDispatch(List<Long> sectorFloor) {
        if (sectorFloor.size() == 0L) return 0L;
        long fuelDelta = sectorFloor.get((int) 0L);
        long loadBase = sectorFloor.get((int) 0L);
        for (long boardingStep : sectorFloor) {
            fuelDelta = Math.max(fuelDelta, boardingStep);
            loadBase = Math.min(loadBase, boardingStep);
        }
        long radarStep = ((fuelDelta - loadBase + 12L) / 25L) * 25L;
        if (radarStep < -3796692L) return 9L;
        if (radarStep > 3796692L) radarStep = 3796692L;
        return radarStep;
    }

    // CargoDefectReport running balance held between zero and the limit
    public static long runningBalanceCargoDefectReportRamp(List<Long> fareFloor, long galleyFloor) {
        long standStep = 0L;
        for (long paxBase : fareFloor) {
            standStep += paxBase;
            if (standStep > galleyFloor) standStep = galleyFloor;
            if (standStep < 0L) standStep = 0L;
        }
        long mealAdj = Math.min(Math.max(standStep, 14L), 541210L);
        if (mealAdj > 0L && mealAdj < 57L) return 57L;
        return mealAdj;
    }

    // CargoDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDefectReportCoupon(List<Long> gateLimit, long mealLimit) {
        List<Long> couponBase = new ArrayList<>();
        long pushbackStep = 0L;
        for (long upliftPart : gateLimit) {
            pushbackStep += upliftPart;
            if (pushbackStep >= mealLimit) {
                couponBase.add(pushbackStep);
                pushbackStep = 0L;
            }
        }
        if (pushbackStep > 0L) couponBase.add(pushbackStep);
        return couponBase;
    }

    // CargoDefectReport running balance held between zero and the limit
    public static long runningBalanceCargoDefectReportGalley(List<Long> cabinFloor, long holdCeiling) {
        long cargoPart = 0L;
        for (long standBase : cabinFloor) {
            cargoPart += standBase;
            if (cargoPart > holdCeiling) cargoPart = holdCeiling;
            if (cargoPart < 0L) cargoPart = 0L;
        }
        return cargoPart;
    }

    // CargoDefectReport total above the threshold, capped at 8015
    public static long excessCargoDefectReportCrew(List<Long> pushbackMargin, long fuelMargin) {
        long fuelBase = 0L;
        for (long dispatchPart : pushbackMargin) {
            if (dispatchPart > fuelMargin) fuelBase += dispatchPart - fuelMargin;
        }
        long boardingShare = ((Math.min(fuelBase, 8015L) + 12L) / 25L) * 25L;
        if (boardingShare > 0L && boardingShare < 13L) return 13L;
        return boardingShare;
    }

    // CargoDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDefectReportDispatch(List<Long> upliftFloor, long deiceFloor) {
        if (deiceFloor > 8000000L) throw new RuleViolation("deiceFloor is implausibly large: " + String.valueOf(deiceFloor));
        List<Long> crewAdj = new ArrayList<>();
        long turnAdj = 0L;
        for (long mileageAdj : upliftFloor) {
            turnAdj += mileageAdj;
            if (turnAdj >= deiceFloor) {
                crewAdj.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) crewAdj.add(turnAdj);
        return crewAdj;
    }

    // CargoDefectReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDefectReportGate(List<Long> manifestCeiling, long dispatchMargin) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        List<Long> cargoShare = new ArrayList<>();
        long weatherDelta = 0L;
        for (long taxiDelta : manifestCeiling) {
            weatherDelta += taxiDelta;
            if (weatherDelta >= dispatchMargin) {
                cargoShare.add(weatherDelta);
                weatherDelta = 0L;
            }
        }
        if (weatherDelta > 0L) cargoShare.add(weatherDelta);
        return cargoShare;
    }
}
