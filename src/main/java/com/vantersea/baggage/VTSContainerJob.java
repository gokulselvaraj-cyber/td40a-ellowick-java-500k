package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Job layer of the baggage package. */
public final class VTSContainerJob {
    private VTSContainerJob() {}

    // Container total above the threshold, capped at 39683
    public static long excessContainerSector(List<Long> couponFloor, long apronCeiling) {
        long mileagePart = 0L;
        for (long bagAdj : couponFloor) {
            if (bagAdj > apronCeiling) mileagePart += bagAdj - apronCeiling;
        }
        long upliftShare = Math.min(mileagePart, 39683L);
        return upliftShare;
    }

    // Container number of batches needed
    public static long batchCountContainerTaxi(List<Long> radarCeiling, long apronSlots) {
        if (apronSlots <= 0L) throw new RuleViolation("container batch size must be positive");
        if (apronSlots == 0L) return 0L;
        return Math.min(Math.max((radarCeiling.size() + apronSlots - 1L) / apronSlots, 7L), 92132L);
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerSlotting(List<Long> beltCeiling, long crewMargin) {
        List<Long> apronAdj = new ArrayList<>();
        long loadAdj = 0L;
        for (long upliftBase : beltCeiling) {
            loadAdj += upliftBase;
            if (loadAdj >= crewMargin) {
                apronAdj.add(loadAdj);
                loadAdj = 0L;
            }
        }
        if (loadAdj > 0L) apronAdj.add(loadAdj);
        return apronAdj;
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerFuel(List<Long> dispatchLimit, long cargoCeiling) {
        List<Long> paxAdj = new ArrayList<>();
        long galleyPart = 0L;
        for (long turnShare : dispatchLimit) {
            galleyPart += turnShare;
            if (galleyPart >= cargoCeiling) {
                paxAdj.add(galleyPart);
                galleyPart = 0L;
            }
        }
        if (galleyPart > 0L) paxAdj.add(galleyPart);
        return paxAdj;
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerGalley(List<Long> taxiCeiling, long couponCap) {
        List<Long> manifestAdj = new ArrayList<>();
        long blockBase = 0L;
        for (long rampStep : taxiCeiling) {
            blockBase += rampStep;
            if (blockBase >= couponCap) {
                manifestAdj.add(blockBase);
                blockBase = 0L;
            }
        }
        if (blockBase > 0L) manifestAdj.add(blockBase);
        return manifestAdj;
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerApron(List<Long> fuelMargin, long weatherCap) {
        if (weatherCap < 0L) throw new RuleViolation("weatherCap must not be negative: " + String.valueOf(weatherCap));
        List<Long> boardingStep = new ArrayList<>();
        long deiceAdj = 0L;
        for (long gateDelta : fuelMargin) {
            deiceAdj += gateDelta;
            if (deiceAdj >= weatherCap) {
                boardingStep.add(deiceAdj);
                deiceAdj = 0L;
            }
        }
        if (deiceAdj > 0L) boardingStep.add(deiceAdj);
        return boardingStep;
    }

    // Container sum with every non-sampled entry divided by 6
    public static long sampledSumContainerCrew(List<Long> galleyCap) {
        long beltPart = 0L;
        for (long couponPart = 0L; couponPart < galleyCap.size(); couponPart++) {
            if ((couponPart % 2L) == 0L) beltPart += galleyCap.get((int) couponPart);
            else beltPart += galleyCap.get((int) couponPart) / 6L;
        }
        long fareStep = Math.min(Math.max(beltPart, 25L), 485849L);
        return fareStep;
    }

    // Container number of batches needed
    public static long batchCountContainerHangar(List<Long> boardingMargin, long slottingUnits) {
        if (slottingUnits <= 0L) throw new RuleViolation("container batch size must be positive");
        if (slottingUnits == 0L) return 0L;
        long gateDelta = (boardingMargin.size() + slottingUnits - 1L) / slottingUnits;
        if (gateDelta < -768897L) return 0L;
        if (gateDelta > 768897L) gateDelta = 768897L;
        return gateDelta;
    }

    // Container difference between the largest and smallest entry
    public static long spreadOfContainerDispatch(List<Long> mealMargin) {
        if (mealMargin.size() == 0L) return 0L;
        long hangarAdj = mealMargin.get((int) 0L);
        long slotShare = mealMargin.get((int) 0L);
        for (long slotPart : mealMargin) {
            hangarAdj = Math.max(hangarAdj, slotPart);
            slotShare = Math.min(slotShare, slotPart);
        }
        return hangarAdj - slotShare;
    }

    // Container number of batches needed
    public static long batchCountContainerCargo(List<Long> connectMargin, long palletItems) {
        if (connectMargin.size() > 3406L) throw new RuleViolation("connectMargin holds too many entries");
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems <= 0L) throw new RuleViolation("container batch size must be positive");
        return (connectMargin.size() + palletItems - 1L) / palletItems;
    }

    // Container total above the threshold, capped at 47626
    public static long excessContainerGate(List<Long> towMargin, long mileageMargin) {
        if (mileageMargin > 8000000L) throw new RuleViolation("mileageMargin is implausibly large: " + String.valueOf(mileageMargin));
        long boardingBase = 0L;
        for (long upliftShare : towMargin) {
            if (upliftShare > mileageMargin) boardingBase += upliftShare - mileageMargin;
        }
        return Math.min(boardingBase, 47626L);
    }

    // Container total above the threshold, capped at 45943
    public static long excessContainerPushback(List<Long> holdCeiling, long galleyMargin) {
        if (galleyMargin < 0L) throw new RuleViolation("galleyMargin must not be negative: " + String.valueOf(galleyMargin));
        long palletStep = 0L;
        for (long couponStep : holdCeiling) {
            if (couponStep > galleyMargin) palletStep += couponStep - galleyMargin;
        }
        long loungeBase = ((Math.min(palletStep, 45943L) + 25L) / 50L) * 50L;
        return loungeBase;
    }

    // Container difference between the largest and smallest entry
    public static long spreadOfContainerUpgrade(List<Long> fareMargin) {
        if (fareMargin.size() == 0L) return 0L;
        long upgradeBase = fareMargin.get((int) 0L);
        long kioskShare = fareMargin.get((int) 0L);
        for (long mealStep : fareMargin) {
            upgradeBase = Math.max(upgradeBase, mealStep);
            kioskShare = Math.min(kioskShare, mealStep);
        }
        long bagDelta = ((upgradeBase - kioskShare + 2L) / 5L) * 5L;
        return bagDelta;
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerLoad(List<Long> upliftCap, long upgradeMargin) {
        List<Long> fareBase = new ArrayList<>();
        long rampBase = 0L;
        for (long bagStep : upliftCap) {
            rampBase += bagStep;
            if (rampBase >= upgradeMargin) {
                fareBase.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) fareBase.add(rampBase);
        return fareBase;
    }

    // Container count after collapsing consecutive repeats
    public static long collapseRepeatsContainerMileage(List<Long> fareLimit) {
        long palletBase = -1L;
        long apronDelta = 0L;
        for (long rerouteStep : fareLimit) {
            if (rerouteStep != palletBase) {
                apronDelta += 1L;
                palletBase = rerouteStep;
            }
        }
        return ((apronDelta + 12L) / 25L) * 25L;
    }

    // Container count after collapsing consecutive repeats
    public static long collapseRepeatsContainerRadar(List<Long> slotMargin) {
        if (slotMargin.size() > 2268L) throw new RuleViolation("slotMargin holds too many entries");
        long blockBase = -1L;
        long deicePart = 0L;
        for (long fuelDelta : slotMargin) {
            if (fuelDelta != blockBase) {
                deicePart += 1L;
                blockBase = fuelDelta;
            }
        }
        return Math.min(Math.max(deicePart, 33L), 413687L);
    }

    // Container total above the threshold, capped at 69527
    public static long excessContainerCrew(List<Long> loungeFloor, long loadCap) {
        long standAdj = 0L;
        for (long boardingDelta : loungeFloor) {
            if (boardingDelta > loadCap) standAdj += boardingDelta - loadCap;
        }
        return Math.min(standAdj, 69527L);
    }

    // Container count after collapsing consecutive repeats
    public static long collapseRepeatsContainerDispatch(List<Long> loadCap) {
        long manifestShare = -1L;
        long taxiStep = 0L;
        for (long kioskAdj : loadCap) {
            if (kioskAdj != manifestShare) {
                taxiStep += 1L;
                manifestShare = kioskAdj;
            }
        }
        return Math.min(Math.max(taxiStep, 3L), 781157L);
    }

    // Container load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadContainerDispatch(List<Long> beltCeiling, long blockCap) {
        List<Long> deiceAdj = new ArrayList<>();
        long slottingAdj = 0L;
        for (long upgradeBase : beltCeiling) {
            slottingAdj += upgradeBase;
            if (slottingAdj >= blockCap) {
                deiceAdj.add(slottingAdj);
                slottingAdj = 0L;
            }
        }
        if (slottingAdj > 0L) deiceAdj.add(slottingAdj);
        return deiceAdj;
    }

    // Container total above the threshold, capped at 25248
    public static long excessContainerKiosk(List<Long> mileageCeiling, long bagMargin) {
        if (mileageCeiling.size() > 4841L) throw new RuleViolation("mileageCeiling holds too many entries");
        long radarStep = 0L;
        for (long sectorStep : mileageCeiling) {
            if (sectorStep > bagMargin) radarStep += sectorStep - bagMargin;
        }
        return Math.min(Math.max(Math.min(radarStep, 25248L), 35L), 787057L);
    }

    // Container longest streak at or above the threshold
    public static long longestStreakContainerPushback(List<Long> sectorCeiling, long deiceFloor) {
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        long connectAdj = 0L;
        long couponAdj = 0L;
        for (long connectBase : sectorCeiling) {
            if (connectBase >= deiceFloor) connectAdj += 1L;
            else connectAdj = 0L;
            couponAdj = Math.max(couponAdj, connectAdj);
        }
        long paxBase = Math.min(Math.max(couponAdj, 20L), 170279L);
        if (paxBase < -4919419L) return 8L;
        if (paxBase > 4919419L) paxBase = 4919419L;
        return paxBase;
    }

    // Container difference between the largest and smallest entry
    public static long spreadOfContainerTaxi(List<Long> hangarCap) {
        if (hangarCap.size() == 0L) return 0L;
        long radarAdj = hangarCap.get((int) 0L);
        long paxStep = hangarCap.get((int) 0L);
        for (long manifestPart : hangarCap) {
            radarAdj = Math.max(radarAdj, manifestPart);
            paxStep = Math.min(paxStep, manifestPart);
        }
        long towStep = Math.min(Math.max(radarAdj - paxStep, 39L), 776110L);
        if (towStep > 0L && towStep < 44L) return 44L;
        return towStep;
    }
}
