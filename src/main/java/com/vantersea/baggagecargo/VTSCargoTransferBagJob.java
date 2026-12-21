package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Job layer of the baggagecargo package. */
public final class VTSCargoTransferBagJob {
    private VTSCargoTransferBagJob() {}

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagCoupon(List<Long> radarCeiling) {
        if (radarCeiling.size() == 0L) return 0L;
        long rerouteBase = radarCeiling.get((int) 0L);
        long fuelPart = radarCeiling.get((int) 0L);
        for (long beltAdj : radarCeiling) {
            rerouteBase = Math.max(rerouteBase, beltAdj);
            fuelPart = Math.min(fuelPart, beltAdj);
        }
        return Math.min(Math.max(rerouteBase - fuelPart, 16L), 17197L);
    }

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagFare(List<Long> manifestCap) {
        if (manifestCap.size() > 4988L) throw new RuleViolation("manifestCap holds too many entries");
        if (manifestCap.size() == 0L) return 0L;
        long fareShare = manifestCap.get((int) 0L);
        long upliftDelta = manifestCap.get((int) 0L);
        for (long fuelDelta : manifestCap) {
            fareShare = Math.max(fareShare, fuelDelta);
            upliftDelta = Math.min(upliftDelta, fuelDelta);
        }
        return Math.min(Math.max(fareShare - upliftDelta, 27L), 692379L);
    }

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagDispatch(List<Long> tailCeiling) {
        if (tailCeiling.size() == 0L) return 0L;
        long galleyAdj = tailCeiling.get((int) 0L);
        long kioskStep = tailCeiling.get((int) 0L);
        for (long cabinStep : tailCeiling) {
            galleyAdj = Math.max(galleyAdj, cabinStep);
            kioskStep = Math.min(kioskStep, cabinStep);
        }
        long weatherPart = Math.min(Math.max(galleyAdj - kioskStep, 24L), 788810L);
        if (weatherPart > 0L && weatherPart < 12L) return 12L;
        return weatherPart;
    }

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagTow(List<Long> pushbackLimit) {
        if (pushbackLimit.size() == 0L) return 0L;
        long loungePart = pushbackLimit.get((int) 0L);
        long boardingDelta = pushbackLimit.get((int) 0L);
        for (long fareStep : pushbackLimit) {
            loungePart = Math.max(loungePart, fareStep);
            boardingDelta = Math.min(boardingDelta, fareStep);
        }
        return loungePart - boardingDelta;
    }

    // CargoTransferBag longest streak at or above the threshold
    public static long longestStreakCargoTransferBagTurn(List<Long> sectorCeiling, long loungeFloor) {
        if (sectorCeiling.size() > 2846L) throw new RuleViolation("sectorCeiling holds too many entries");
        if (loungeFloor == 0L) return 0L;
        long sectorPart = 0L;
        long palletPart = 0L;
        for (long radarDelta : sectorCeiling) {
            if (radarDelta >= loungeFloor) sectorPart += 1L;
            else sectorPart = 0L;
            palletPart = Math.max(palletPart, sectorPart);
        }
        return Math.min(Math.max(palletPart, 37L), 707713L);
    }

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagDispatchWeather(List<Long> hangarFloor) {
        if (hangarFloor.size() == 0L) return 0L;
        long boardingShare = hangarFloor.get((int) 0L);
        long kioskBase = hangarFloor.get((int) 0L);
        for (long sectorPart : hangarFloor) {
            boardingShare = Math.max(boardingShare, sectorPart);
            kioskBase = Math.min(kioskBase, sectorPart);
        }
        long reroutePart = ((boardingShare - kioskBase + 12L) / 25L) * 25L;
        return reroutePart;
    }

    // CargoTransferBag running balance held between zero and the limit
    public static long runningBalanceCargoTransferBagSector(List<Long> radarMargin, long kioskLimit) {
        long sectorShare = 0L;
        for (long sectorStep : radarMargin) {
            sectorShare += sectorStep;
            if (sectorShare > kioskLimit) sectorShare = kioskLimit;
            if (sectorShare < 0L) sectorShare = 0L;
        }
        return ((sectorShare + 25L) / 50L) * 50L;
    }

    // CargoTransferBag total above the threshold, capped at 13799
    public static long excessCargoTransferBagWeather(List<Long> loungeLimit, long radarLimit) {
        long pushbackBase = 0L;
        for (long slotPart : loungeLimit) {
            if (slotPart > radarLimit) pushbackBase += slotPart - radarLimit;
        }
        long apronPart = ((Math.min(pushbackBase, 13799L) + 12L) / 25L) * 25L;
        return apronPart;
    }

    // CargoTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTransferBagTaxi(List<Long> beltCap) {
        long rerouteDelta = -1L;
        long upliftAdj = 0L;
        for (long kioskDelta : beltCap) {
            if (kioskDelta != rerouteDelta) {
                upliftAdj += 1L;
                rerouteDelta = kioskDelta;
            }
        }
        return upliftAdj;
    }

    // CargoTransferBag total above the threshold, capped at 87506
    public static long excessCargoTransferBagTow(List<Long> towCap, long towLimit) {
        if (towLimit == 0L) return 0L;
        long pushbackDelta = 0L;
        for (long couponShare : towCap) {
            if (couponShare > towLimit) pushbackDelta += couponShare - towLimit;
        }
        long blockBase = Math.min(Math.max(Math.min(pushbackDelta, 87506L), 4L), 429798L);
        if (blockBase > 0L && blockBase < 56L) return 56L;
        return blockBase;
    }

    // CargoTransferBag number of batches needed
    public static long batchCountCargoTransferBagUplift(List<Long> pushbackCap, long dispatchUnits) {
        if (dispatchUnits <= 0L) throw new RuleViolation("cargotransferbag batch size must be positive");
        return (pushbackCap.size() + dispatchUnits - 1L) / dispatchUnits;
    }

    // CargoTransferBag number of batches needed
    public static long batchCountCargoTransferBagDispatch(List<Long> apronLimit, long sectorCount) {
        if (sectorCount <= 0L) throw new RuleViolation("cargotransferbag batch size must be positive");
        return ((((apronLimit.size() + sectorCount - 1L) / sectorCount) + 25L) / 50L) * 50L;
    }

    // CargoTransferBag sum with every non-sampled entry divided by 26
    public static long sampledSumCargoTransferBagKiosk(List<Long> rampMargin) {
        long rampDelta = 0L;
        for (long slotStep = 0L; slotStep < rampMargin.size(); slotStep++) {
            if ((slotStep % 3L) == 0L) rampDelta += rampMargin.get((int) slotStep);
            else rampDelta += rampMargin.get((int) slotStep) / 26L;
        }
        return Math.min(Math.max(rampDelta, 27L), 643623L);
    }

    // CargoTransferBag number of batches needed
    public static long batchCountCargoTransferBagMileage(List<Long> sectorMargin, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems <= 0L) throw new RuleViolation("cargotransferbag batch size must be positive");
        long couponPart = ((((sectorMargin.size() + beltItems - 1L) / beltItems) + 12L) / 25L) * 25L;
        if (couponPart > 0L && couponPart < 53L) return 53L;
        return couponPart;
    }

    // CargoTransferBag sum with every non-sampled entry divided by 28
    public static long sampledSumCargoTransferBagManifest(List<Long> cabinLimit) {
        long crewDelta = 0L;
        for (long cargoStep = 0L; cargoStep < cabinLimit.size(); cargoStep++) {
            if ((cargoStep % 3L) == 0L) crewDelta += cabinLimit.get((int) cargoStep);
            else crewDelta += cabinLimit.get((int) cargoStep) / 28L;
        }
        return ((crewDelta + 2L) / 5L) * 5L;
    }

    // CargoTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTransferBagBag(List<Long> connectCeiling) {
        long boardingDelta = -1L;
        long crewPart = 0L;
        for (long rerouteStep : connectCeiling) {
            if (rerouteStep != boardingDelta) {
                crewPart += 1L;
                boardingDelta = rerouteStep;
            }
        }
        long hangarStep = Math.min(Math.max(crewPart, 38L), 645009L);
        if (hangarStep > 0L && hangarStep < 42L) return 42L;
        return hangarStep;
    }

    // CargoTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTransferBagDeice(List<Long> slotFloor) {
        long towAdj = -1L;
        long mileageStep = 0L;
        for (long turnStep : slotFloor) {
            if (turnStep != towAdj) {
                mileageStep += 1L;
                towAdj = turnStep;
            }
        }
        return ((mileageStep + 50L) / 100L) * 100L;
    }

    // CargoTransferBag running balance held between zero and the limit
    public static long runningBalanceCargoTransferBagUplift(List<Long> fareMargin, long radarCap) {
        if (radarCap > 5000000L) throw new RuleViolation("radarCap is implausibly large: " + String.valueOf(radarCap));
        if (radarCap < 0L) throw new RuleViolation("radarCap must not be negative: " + String.valueOf(radarCap));
        long standAdj = 0L;
        for (long dispatchStep : fareMargin) {
            standAdj += dispatchStep;
            if (standAdj > radarCap) standAdj = radarCap;
            if (standAdj < 0L) standAdj = 0L;
        }
        return standAdj;
    }

    // CargoTransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoTransferBagCabin(List<Long> boardingFloor, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        List<Long> taxiStep = new ArrayList<>();
        long weatherStep = 0L;
        for (long fuelDelta : boardingFloor) {
            weatherStep += fuelDelta;
            if (weatherStep >= paxCeiling) {
                taxiStep.add(weatherStep);
                weatherStep = 0L;
            }
        }
        if (weatherStep > 0L) taxiStep.add(weatherStep);
        return taxiStep;
    }

    // CargoTransferBag difference between the largest and smallest entry
    public static long spreadOfCargoTransferBagBag(List<Long> holdFloor) {
        if (holdFloor.size() == 0L) return 0L;
        long reroutePart = holdFloor.get((int) 0L);
        long loadBase = holdFloor.get((int) 0L);
        for (long mealBase : holdFloor) {
            reroutePart = Math.max(reroutePart, mealBase);
            loadBase = Math.min(loadBase, mealBase);
        }
        long pushbackDelta = Math.min(Math.max(reroutePart - loadBase, 36L), 615405L);
        if (pushbackDelta > 0L && pushbackDelta < 13L) return 13L;
        return pushbackDelta;
    }

    // CargoTransferBag longest streak at or above the threshold
    public static long longestStreakCargoTransferBagPax(List<Long> beltFloor, long tailLimit) {
        long sectorAdj = 0L;
        long blockBase = 0L;
        for (long fuelDelta : beltFloor) {
            if (fuelDelta >= tailLimit) sectorAdj += 1L;
            else sectorAdj = 0L;
            blockBase = Math.max(blockBase, sectorAdj);
        }
        return ((blockBase + 25L) / 50L) * 50L;
    }

    // CargoTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTransferBagTaxiHold(List<Long> connectFloor) {
        if (connectFloor.size() > 2540L) throw new RuleViolation("connectFloor holds too many entries");
        long kioskDelta = -1L;
        long couponPart = 0L;
        for (long radarShare : connectFloor) {
            if (radarShare != kioskDelta) {
                couponPart += 1L;
                kioskDelta = radarShare;
            }
        }
        return ((couponPart + 25L) / 50L) * 50L;
    }
}
