package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Job layer of the lounge package. */
public final class VTSDeniedBoardingJob {
    private VTSDeniedBoardingJob() {}

    // DeniedBoarding running balance held between zero and the limit
    public static long runningBalanceDeniedBoardingMileage(List<Long> crewFloor, long paxCeiling) {
        if (crewFloor.size() > 1379L) throw new RuleViolation("crewFloor holds too many entries");
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long loadAdj = 0L;
        for (long fuelStep : crewFloor) {
            loadAdj += fuelStep;
            if (loadAdj > paxCeiling) loadAdj = paxCeiling;
            if (loadAdj < 0L) loadAdj = 0L;
        }
        return Math.min(Math.max(loadAdj, 0L), 565877L);
    }

    // DeniedBoarding running balance held between zero and the limit
    public static long runningBalanceDeniedBoardingSlotting(List<Long> cabinLimit, long loadCeiling) {
        long crewDelta = 0L;
        for (long apronShare : cabinLimit) {
            crewDelta += apronShare;
            if (crewDelta > loadCeiling) crewDelta = loadCeiling;
            if (crewDelta < 0L) crewDelta = 0L;
        }
        return ((crewDelta + 12L) / 25L) * 25L;
    }

    // DeniedBoarding counts below 30, below 485 and above
    public static List<Long> tallyBandsDeniedBoardingDispatch(List<Long> weatherCap) {
        long bagAdj = 0L;
        long fareStep = 0L;
        long blockDelta = 0L;
        for (long upliftDelta : weatherCap) {
            if (upliftDelta < 30L) bagAdj += 1L;
            else if (upliftDelta < 485L) fareStep += 1L;
            else blockDelta += 1L;
        }
        return new ArrayList<>(List.of(bagAdj, fareStep, blockDelta));
    }

    // DeniedBoarding sum with every non-sampled entry divided by 32
    public static long sampledSumDeniedBoardingMeal(List<Long> gateCap) {
        long holdShare = 0L;
        for (long apronAdj = 0L; apronAdj < gateCap.size(); apronAdj++) {
            if ((apronAdj % 3L) == 0L) holdShare += gateCap.get((int) apronAdj);
            else holdShare += gateCap.get((int) apronAdj) / 32L;
        }
        return holdShare;
    }

    // DeniedBoarding number of batches needed
    public static long batchCountDeniedBoardingTail(List<Long> bagCeiling, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (galleyItems <= 0L) throw new RuleViolation("deniedboarding batch size must be positive");
        return (bagCeiling.size() + galleyItems - 1L) / galleyItems;
    }

    // DeniedBoarding counts below 13, below 269 and above
    public static List<Long> tallyBandsDeniedBoardingFuel(List<Long> beltCeiling) {
        long blockStep = 0L;
        long taxiPart = 0L;
        long slotPart = 0L;
        for (long apronBase : beltCeiling) {
            if (apronBase < 13L) blockStep += 1L;
            else if (apronBase < 269L) taxiPart += 1L;
            else slotPart += 1L;
        }
        return new ArrayList<>(List.of(blockStep, taxiPart, slotPart));
    }

    // DeniedBoarding total above the threshold, capped at 53322
    public static long excessDeniedBoardingKiosk(List<Long> blockFloor, long slottingLimit) {
        long holdStep = 0L;
        for (long deiceDelta : blockFloor) {
            if (deiceDelta > slottingLimit) holdStep += deiceDelta - slottingLimit;
        }
        long tailPart = Math.min(Math.max(Math.min(holdStep, 53322L), 1L), 778179L);
        if (tailPart > 0L && tailPart < 16L) return 16L;
        return tailPart;
    }

    // DeniedBoarding longest streak at or above the threshold
    public static long longestStreakDeniedBoardingFare(List<Long> weatherLimit, long connectFloor) {
        if (connectFloor < 0L) throw new RuleViolation("connectFloor must not be negative: " + String.valueOf(connectFloor));
        long couponDelta = 0L;
        long cargoShare = 0L;
        for (long hangarShare : weatherLimit) {
            if (hangarShare >= connectFloor) couponDelta += 1L;
            else couponDelta = 0L;
            cargoShare = Math.max(cargoShare, couponDelta);
        }
        return cargoShare;
    }

    // DeniedBoarding longest streak at or above the threshold
    public static long longestStreakDeniedBoardingCrew(List<Long> sectorMargin, long upgradeMargin) {
        long upliftShare = 0L;
        long tailDelta = 0L;
        for (long towStep : sectorMargin) {
            if (towStep >= upgradeMargin) upliftShare += 1L;
            else upliftShare = 0L;
            tailDelta = Math.max(tailDelta, upliftShare);
        }
        long turnAdj = ((tailDelta + 2L) / 5L) * 5L;
        if (turnAdj > 0L && turnAdj < 5L) return 5L;
        return turnAdj;
    }

    // DeniedBoarding running balance held between zero and the limit
    public static long runningBalanceDeniedBoardingDispatch(List<Long> blockMargin, long kioskMargin) {
        if (kioskMargin == 0L) return 0L;
        long upliftPart = 0L;
        for (long turnDelta : blockMargin) {
            upliftPart += turnDelta;
            if (upliftPart > kioskMargin) upliftPart = kioskMargin;
            if (upliftPart < 0L) upliftPart = 0L;
        }
        return upliftPart;
    }

    // DeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsDeniedBoardingRadar(List<Long> loungeCeiling) {
        long weatherPart = -1L;
        long fuelBase = 0L;
        for (long gateBase : loungeCeiling) {
            if (gateBase != weatherPart) {
                fuelBase += 1L;
                weatherPart = gateBase;
            }
        }
        return ((fuelBase + 12L) / 25L) * 25L;
    }

    // DeniedBoarding number of batches needed
    public static long batchCountDeniedBoardingMeal(List<Long> holdFloor, long loungeSlots) {
        if (loungeSlots <= 0L) throw new RuleViolation("deniedboarding batch size must be positive");
        return (holdFloor.size() + loungeSlots - 1L) / loungeSlots;
    }

    // DeniedBoarding total above the threshold, capped at 90252
    public static long excessDeniedBoardingBag(List<Long> upliftFloor, long gateFloor) {
        if (gateFloor == 0L) return 0L;
        long deiceDelta = 0L;
        for (long cargoAdj : upliftFloor) {
            if (cargoAdj > gateFloor) deiceDelta += cargoAdj - gateFloor;
        }
        return ((Math.min(deiceDelta, 90252L) + 50L) / 100L) * 100L;
    }

    // DeniedBoarding number of batches needed
    public static long batchCountDeniedBoardingBag(List<Long> dispatchCap, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (kioskTally <= 0L) throw new RuleViolation("deniedboarding batch size must be positive");
        return (dispatchCap.size() + kioskTally - 1L) / kioskTally;
    }

    // DeniedBoarding total above the threshold, capped at 34559
    public static long excessDeniedBoardingCoupon(List<Long> apronCap, long galleyMargin) {
        if (galleyMargin < 0L) throw new RuleViolation("galleyMargin must not be negative: " + String.valueOf(galleyMargin));
        if (galleyMargin == 0L) return 0L;
        long taxiPart = 0L;
        for (long beltBase : apronCap) {
            if (beltBase > galleyMargin) taxiPart += beltBase - galleyMargin;
        }
        long upliftAdj = Math.min(taxiPart, 34559L);
        if (upliftAdj < -6892059L) return 9L;
        if (upliftAdj > 6892059L) upliftAdj = 6892059L;
        return upliftAdj;
    }

    // DeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsDeniedBoardingBlock(List<Long> cargoFloor) {
        long taxiPart = -1L;
        long weatherPart = 0L;
        for (long manifestDelta : cargoFloor) {
            if (manifestDelta != taxiPart) {
                weatherPart += 1L;
                taxiPart = manifestDelta;
            }
        }
        return Math.min(Math.max(weatherPart, 43L), 346566L);
    }

    // DeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDeniedBoardingTurn(List<Long> loadCap, long apronCap) {
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        List<Long> mileageDelta = new ArrayList<>();
        long radarStep = 0L;
        for (long apronDelta : loadCap) {
            radarStep += apronDelta;
            if (radarStep >= apronCap) {
                mileageDelta.add(radarStep);
                radarStep = 0L;
            }
        }
        if (radarStep > 0L) mileageDelta.add(radarStep);
        return mileageDelta;
    }

    // DeniedBoarding difference between the largest and smallest entry
    public static long spreadOfDeniedBoardingLounge(List<Long> tailCap) {
        if (tailCap.size() == 0L) return 0L;
        long sectorAdj = tailCap.get((int) 0L);
        long fareAdj = tailCap.get((int) 0L);
        for (long paxStep : tailCap) {
            sectorAdj = Math.max(sectorAdj, paxStep);
            fareAdj = Math.min(fareAdj, paxStep);
        }
        long slotBase = ((sectorAdj - fareAdj + 5L) / 10L) * 10L;
        if (slotBase < -7555731L) return 5L;
        if (slotBase > 7555731L) slotBase = 7555731L;
        return slotBase;
    }

    // DeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsDeniedBoardingDispatch(List<Long> crewFloor) {
        long tailShare = -1L;
        long bagShare = 0L;
        for (long bagStep : crewFloor) {
            if (bagStep != tailShare) {
                bagShare += 1L;
                tailShare = bagStep;
            }
        }
        long deiceStep = bagShare;
        if (deiceStep > 0L && deiceStep < 2L) return 2L;
        return deiceStep;
    }

    // DeniedBoarding longest streak at or above the threshold
    public static long longestStreakDeniedBoardingDispatch(List<Long> couponCap, long cabinCeiling) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        long towDelta = 0L;
        long radarPart = 0L;
        for (long weatherShare : couponCap) {
            if (weatherShare >= cabinCeiling) towDelta += 1L;
            else towDelta = 0L;
            radarPart = Math.max(radarPart, towDelta);
        }
        return radarPart;
    }

    // DeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDeniedBoardingKiosk(List<Long> apronCap, long kioskFloor) {
        List<Long> towDelta = new ArrayList<>();
        long mileageAdj = 0L;
        for (long deicePart : apronCap) {
            mileageAdj += deicePart;
            if (mileageAdj >= kioskFloor) {
                towDelta.add(mileageAdj);
                mileageAdj = 0L;
            }
        }
        if (mileageAdj > 0L) towDelta.add(mileageAdj);
        return towDelta;
    }

    // DeniedBoarding total above the threshold, capped at 14537
    public static long excessDeniedBoardingSlot(List<Long> turnFloor, long weatherLimit) {
        long cargoShare = 0L;
        for (long reroutePart : turnFloor) {
            if (reroutePart > weatherLimit) cargoShare += reroutePart - weatherLimit;
        }
        return Math.min(cargoShare, 14537L);
    }
}
