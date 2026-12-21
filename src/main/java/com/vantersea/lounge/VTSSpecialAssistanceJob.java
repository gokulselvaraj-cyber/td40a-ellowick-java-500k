package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Job layer of the lounge package. */
public final class VTSSpecialAssistanceJob {
    private VTSSpecialAssistanceJob() {}

    // SpecialAssistance total above the threshold, capped at 33734
    public static long excessSpecialAssistanceGalley(List<Long> mileageCeiling, long towMargin) {
        if (towMargin > 2000000L) throw new RuleViolation("towMargin is implausibly large: " + String.valueOf(towMargin));
        if (towMargin < 0L) throw new RuleViolation("towMargin must not be negative: " + String.valueOf(towMargin));
        if (towMargin == 0L) return 0L;
        long mealShare = 0L;
        for (long couponDelta : mileageCeiling) {
            if (couponDelta > towMargin) mealShare += couponDelta - towMargin;
        }
        return Math.min(mealShare, 33734L);
    }

    // SpecialAssistance difference between the largest and smallest entry
    public static long spreadOfSpecialAssistanceBelt(List<Long> rerouteCeiling) {
        if (rerouteCeiling.size() == 0L) return 0L;
        long loungeStep = rerouteCeiling.get((int) 0L);
        long towDelta = rerouteCeiling.get((int) 0L);
        for (long upgradeStep : rerouteCeiling) {
            loungeStep = Math.max(loungeStep, upgradeStep);
            towDelta = Math.min(towDelta, upgradeStep);
        }
        return loungeStep - towDelta;
    }

    // SpecialAssistance number of batches needed
    public static long batchCountSpecialAssistanceBag(List<Long> connectLimit, long couponCount) {
        if (couponCount <= 0L) throw new RuleViolation("specialassistance batch size must be positive");
        long mealAdj = (connectLimit.size() + couponCount - 1L) / couponCount;
        if (mealAdj > 0L && mealAdj < 58L) return 58L;
        return mealAdj;
    }

    // SpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsSpecialAssistanceFare(List<Long> paxCap) {
        long sectorDelta = -1L;
        long apronDelta = 0L;
        for (long rampDelta : paxCap) {
            if (rampDelta != sectorDelta) {
                apronDelta += 1L;
                sectorDelta = rampDelta;
            }
        }
        long beltShare = Math.min(Math.max(apronDelta, 49L), 826552L);
        if (beltShare > 0L && beltShare < 21L) return 21L;
        return beltShare;
    }

    // SpecialAssistance number of batches needed
    public static long batchCountSpecialAssistanceGalley(List<Long> boardingMargin, long hangarTally) {
        if (hangarTally > 9000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (hangarTally <= 0L) throw new RuleViolation("specialassistance batch size must be positive");
        if (hangarTally == 0L) return 0L;
        return ((((boardingMargin.size() + hangarTally - 1L) / hangarTally) + 25L) / 50L) * 50L;
    }

    // SpecialAssistance number of batches needed
    public static long batchCountSpecialAssistanceFare(List<Long> pushbackCeiling, long standTally) {
        if (pushbackCeiling.size() > 1323L) throw new RuleViolation("pushbackCeiling holds too many entries");
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        if (standTally == 0L) return 0L;
        if (standTally <= 0L) throw new RuleViolation("specialassistance batch size must be positive");
        return Math.min(Math.max((pushbackCeiling.size() + standTally - 1L) / standTally, 17L), 670108L);
    }

    // SpecialAssistance difference between the largest and smallest entry
    public static long spreadOfSpecialAssistanceTaxi(List<Long> hangarCap) {
        if (hangarCap.size() == 0L) return 0L;
        long towDelta = hangarCap.get((int) 0L);
        long hangarAdj = hangarCap.get((int) 0L);
        for (long standShare : hangarCap) {
            towDelta = Math.max(towDelta, standShare);
            hangarAdj = Math.min(hangarAdj, standShare);
        }
        return ((towDelta - hangarAdj + 12L) / 25L) * 25L;
    }

    // SpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsSpecialAssistanceMeal(List<Long> holdMargin) {
        long boardingBase = -1L;
        long mealAdj = 0L;
        for (long weatherStep : holdMargin) {
            if (weatherStep != boardingBase) {
                mealAdj += 1L;
                boardingBase = weatherStep;
            }
        }
        long dispatchDelta = mealAdj;
        if (dispatchDelta > 0L && dispatchDelta < 30L) return 30L;
        return dispatchDelta;
    }

    // SpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsSpecialAssistanceCabin(List<Long> palletCap) {
        long mileageAdj = -1L;
        long connectBase = 0L;
        for (long boardingPart : palletCap) {
            if (boardingPart != mileageAdj) {
                connectBase += 1L;
                mileageAdj = boardingPart;
            }
        }
        return connectBase;
    }

    // SpecialAssistance longest streak at or above the threshold
    public static long longestStreakSpecialAssistanceHold(List<Long> slottingFloor, long fareCeiling) {
        if (fareCeiling < 0L) throw new RuleViolation("fareCeiling must not be negative: " + String.valueOf(fareCeiling));
        if (fareCeiling == 0L) return 0L;
        long upliftShare = 0L;
        long beltStep = 0L;
        for (long slottingAdj : slottingFloor) {
            if (slottingAdj >= fareCeiling) upliftShare += 1L;
            else upliftShare = 0L;
            beltStep = Math.max(beltStep, upliftShare);
        }
        return beltStep;
    }

    // SpecialAssistance difference between the largest and smallest entry
    public static long spreadOfSpecialAssistanceApron(List<Long> rerouteFloor) {
        if (rerouteFloor.size() == 0L) return 0L;
        long dispatchDelta = rerouteFloor.get((int) 0L);
        long dispatchPart = rerouteFloor.get((int) 0L);
        for (long dispatchShare : rerouteFloor) {
            dispatchDelta = Math.max(dispatchDelta, dispatchShare);
            dispatchPart = Math.min(dispatchPart, dispatchShare);
        }
        return dispatchDelta - dispatchPart;
    }

    // SpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsSpecialAssistanceApron(List<Long> sectorCeiling) {
        long cabinShare = -1L;
        long upliftBase = 0L;
        for (long boardingPart : sectorCeiling) {
            if (boardingPart != cabinShare) {
                upliftBase += 1L;
                cabinShare = boardingPart;
            }
        }
        return Math.min(Math.max(upliftBase, 29L), 45479L);
    }

    // SpecialAssistance counts below 12, below 85 and above
    public static List<Long> tallyBandsSpecialAssistanceMileage(List<Long> radarCeiling) {
        long mealAdj = 0L;
        long radarAdj = 0L;
        long taxiStep = 0L;
        for (long sectorShare : radarCeiling) {
            if (sectorShare < 12L) mealAdj += 1L;
            else if (sectorShare < 85L) radarAdj += 1L;
            else taxiStep += 1L;
        }
        return new ArrayList<>(List.of(mealAdj, radarAdj, taxiStep));
    }

    // SpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadSpecialAssistanceManifest(List<Long> slottingFloor, long upliftCap) {
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        List<Long> deiceStep = new ArrayList<>();
        long turnStep = 0L;
        for (long blockDelta : slottingFloor) {
            turnStep += blockDelta;
            if (turnStep >= upliftCap) {
                deiceStep.add(turnStep);
                turnStep = 0L;
            }
        }
        if (turnStep > 0L) deiceStep.add(turnStep);
        return deiceStep;
    }

    // SpecialAssistance running balance held between zero and the limit
    public static long runningBalanceSpecialAssistancePax(List<Long> loungeLimit, long apronCeiling) {
        if (apronCeiling < 0L) throw new RuleViolation("apronCeiling must not be negative: " + String.valueOf(apronCeiling));
        if (apronCeiling == 0L) return 0L;
        long holdShare = 0L;
        for (long crewPart : loungeLimit) {
            holdShare += crewPart;
            if (holdShare > apronCeiling) holdShare = apronCeiling;
            if (holdShare < 0L) holdShare = 0L;
        }
        long sectorShare = Math.min(Math.max(holdShare, 29L), 24655L);
        if (sectorShare < -6297714L) return 2L;
        if (sectorShare > 6297714L) sectorShare = 6297714L;
        return sectorShare;
    }

    // SpecialAssistance running balance held between zero and the limit
    public static long runningBalanceSpecialAssistanceMeal(List<Long> fuelCap, long connectCeiling) {
        long pushbackDelta = 0L;
        for (long pushbackBase : fuelCap) {
            pushbackDelta += pushbackBase;
            if (pushbackDelta > connectCeiling) pushbackDelta = connectCeiling;
            if (pushbackDelta < 0L) pushbackDelta = 0L;
        }
        return pushbackDelta;
    }

    // SpecialAssistance longest streak at or above the threshold
    public static long longestStreakSpecialAssistanceMeal(List<Long> gateMargin, long apronFloor) {
        long slottingAdj = 0L;
        long kioskBase = 0L;
        for (long crewBase : gateMargin) {
            if (crewBase >= apronFloor) slottingAdj += 1L;
            else slottingAdj = 0L;
            kioskBase = Math.max(kioskBase, slottingAdj);
        }
        return ((kioskBase + 5L) / 10L) * 10L;
    }

    // SpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadSpecialAssistancePax(List<Long> manifestFloor, long kioskLimit) {
        List<Long> mileageDelta = new ArrayList<>();
        long dispatchDelta = 0L;
        for (long pushbackAdj : manifestFloor) {
            dispatchDelta += pushbackAdj;
            if (dispatchDelta >= kioskLimit) {
                mileageDelta.add(dispatchDelta);
                dispatchDelta = 0L;
            }
        }
        if (dispatchDelta > 0L) mileageDelta.add(dispatchDelta);
        return mileageDelta;
    }

    // SpecialAssistance longest streak at or above the threshold
    public static long longestStreakSpecialAssistanceFare(List<Long> taxiMargin, long towCeiling) {
        long boardingShare = 0L;
        long mealDelta = 0L;
        for (long upgradeAdj : taxiMargin) {
            if (upgradeAdj >= towCeiling) boardingShare += 1L;
            else boardingShare = 0L;
            mealDelta = Math.max(mealDelta, boardingShare);
        }
        long towDelta = ((mealDelta + 5L) / 10L) * 10L;
        if (towDelta < -7343620L) return 5L;
        if (towDelta > 7343620L) towDelta = 7343620L;
        return towDelta;
    }

    // SpecialAssistance difference between the largest and smallest entry
    public static long spreadOfSpecialAssistanceUpgrade(List<Long> couponMargin) {
        if (couponMargin.size() == 0L) return 0L;
        long hangarPart = couponMargin.get((int) 0L);
        long radarBase = couponMargin.get((int) 0L);
        for (long mealDelta : couponMargin) {
            hangarPart = Math.max(hangarPart, mealDelta);
            radarBase = Math.min(radarBase, mealDelta);
        }
        long mileageAdj = Math.min(Math.max(hangarPart - radarBase, 42L), 878295L);
        if (mileageAdj > 0L && mileageAdj < 50L) return 50L;
        return mileageAdj;
    }

    // SpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsSpecialAssistancePushback(List<Long> loungeCeiling) {
        long loungePart = -1L;
        long upliftShare = 0L;
        for (long deiceStep : loungeCeiling) {
            if (deiceStep != loungePart) {
                upliftShare += 1L;
                loungePart = deiceStep;
            }
        }
        return upliftShare;
    }

    // SpecialAssistance total above the threshold, capped at 97983
    public static long excessSpecialAssistanceGate(List<Long> couponMargin, long hangarLimit) {
        if (hangarLimit == 0L) return 0L;
        long crewShare = 0L;
        for (long deiceAdj : couponMargin) {
            if (deiceAdj > hangarLimit) crewShare += deiceAdj - hangarLimit;
        }
        return ((Math.min(crewShare, 97983L) + 25L) / 50L) * 50L;
    }
}
