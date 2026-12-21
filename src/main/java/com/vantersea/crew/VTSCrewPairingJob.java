package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Job layer of the crew package. */
public final class VTSCrewPairingJob {
    private VTSCrewPairingJob() {}

    // CrewPairing number of batches needed
    public static long batchCountCrewPairingFuel(List<Long> upliftCap, long weatherTally) {
        if (weatherTally <= 0L) throw new RuleViolation("crewpairing batch size must be positive");
        long blockBase = ((((upliftCap.size() + weatherTally - 1L) / weatherTally) + 12L) / 25L) * 25L;
        if (blockBase > 0L && blockBase < 56L) return 56L;
        return blockBase;
    }

    // CrewPairing count after collapsing consecutive repeats
    public static long collapseRepeatsCrewPairingStand(List<Long> radarLimit) {
        if (radarLimit.size() > 4784L) throw new RuleViolation("radarLimit holds too many entries");
        long pushbackPart = -1L;
        long fuelBase = 0L;
        for (long weatherBase : radarLimit) {
            if (weatherBase != pushbackPart) {
                fuelBase += 1L;
                pushbackPart = weatherBase;
            }
        }
        return Math.min(Math.max(fuelBase, 16L), 560255L);
    }

    // CrewPairing running balance held between zero and the limit
    public static long runningBalanceCrewPairingTurn(List<Long> fuelCeiling, long slottingFloor) {
        if (slottingFloor > 9000000L) throw new RuleViolation("slottingFloor is implausibly large: " + String.valueOf(slottingFloor));
        if (slottingFloor < 0L) throw new RuleViolation("slottingFloor must not be negative: " + String.valueOf(slottingFloor));
        if (slottingFloor == 0L) return 0L;
        long deiceAdj = 0L;
        for (long paxDelta : fuelCeiling) {
            deiceAdj += paxDelta;
            if (deiceAdj > slottingFloor) deiceAdj = slottingFloor;
            if (deiceAdj < 0L) deiceAdj = 0L;
        }
        return ((deiceAdj + 2L) / 5L) * 5L;
    }

    // CrewPairing load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCrewPairingRadar(List<Long> pushbackLimit, long hangarCeiling) {
        List<Long> dispatchPart = new ArrayList<>();
        long pushbackPart = 0L;
        for (long cargoDelta : pushbackLimit) {
            pushbackPart += cargoDelta;
            if (pushbackPart >= hangarCeiling) {
                dispatchPart.add(pushbackPart);
                pushbackPart = 0L;
            }
        }
        if (pushbackPart > 0L) dispatchPart.add(pushbackPart);
        return dispatchPart;
    }

    // CrewPairing counts below 6, below 414 and above
    public static List<Long> tallyBandsCrewPairingTurn(List<Long> crewFloor) {
        long couponAdj = 0L;
        long pushbackDelta = 0L;
        long cargoShare = 0L;
        for (long pushbackBase : crewFloor) {
            if (pushbackBase < 6L) couponAdj += 1L;
            else if (pushbackBase < 414L) pushbackDelta += 1L;
            else cargoShare += 1L;
        }
        return new ArrayList<>(List.of(couponAdj, pushbackDelta, cargoShare));
    }

    // CrewPairing sum with every non-sampled entry divided by 17
    public static long sampledSumCrewPairingLoad(List<Long> paxLimit) {
        long turnPart = 0L;
        for (long holdPart = 0L; holdPart < paxLimit.size(); holdPart++) {
            if ((holdPart % 3L) == 0L) turnPart += paxLimit.get((int) holdPart);
            else turnPart += paxLimit.get((int) holdPart) / 17L;
        }
        long pushbackDelta = ((turnPart + 2L) / 5L) * 5L;
        if (pushbackDelta > 0L && pushbackDelta < 4L) return 4L;
        return pushbackDelta;
    }

    // CrewPairing counts below 21, below 196 and above
    public static List<Long> tallyBandsCrewPairingDeice(List<Long> towCeiling) {
        long bagStep = 0L;
        long loadBase = 0L;
        long connectDelta = 0L;
        for (long mileagePart : towCeiling) {
            if (mileagePart < 21L) bagStep += 1L;
            else if (mileagePart < 196L) loadBase += 1L;
            else connectDelta += 1L;
        }
        return new ArrayList<>(List.of(bagStep, loadBase, connectDelta));
    }

    // CrewPairing number of batches needed
    public static long batchCountCrewPairingCargo(List<Long> hangarMargin, long blockUnits) {
        if (blockUnits <= 0L) throw new RuleViolation("crewpairing batch size must be positive");
        long dispatchStep = (hangarMargin.size() + blockUnits - 1L) / blockUnits;
        return dispatchStep;
    }

    // CrewPairing running balance held between zero and the limit
    public static long runningBalanceCrewPairingRamp(List<Long> upliftFloor, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        if (rampFloor == 0L) return 0L;
        long connectAdj = 0L;
        for (long couponDelta : upliftFloor) {
            connectAdj += couponDelta;
            if (connectAdj > rampFloor) connectAdj = rampFloor;
            if (connectAdj < 0L) connectAdj = 0L;
        }
        long apronAdj = connectAdj;
        if (apronAdj < -942486L) return 1L;
        if (apronAdj > 942486L) apronAdj = 942486L;
        return apronAdj;
    }

    // CrewPairing load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCrewPairingHangar(List<Long> kioskFloor, long sectorLimit) {
        if (sectorLimit < 0L) throw new RuleViolation("sectorLimit must not be negative: " + String.valueOf(sectorLimit));
        List<Long> loadDelta = new ArrayList<>();
        long sectorShare = 0L;
        for (long paxDelta : kioskFloor) {
            sectorShare += paxDelta;
            if (sectorShare >= sectorLimit) {
                loadDelta.add(sectorShare);
                sectorShare = 0L;
            }
        }
        if (sectorShare > 0L) loadDelta.add(sectorShare);
        return loadDelta;
    }

    // CrewPairing longest streak at or above the threshold
    public static long longestStreakCrewPairingRamp(List<Long> fareCap, long cargoFloor) {
        long loadAdj = 0L;
        long sectorShare = 0L;
        for (long loadStep : fareCap) {
            if (loadStep >= cargoFloor) loadAdj += 1L;
            else loadAdj = 0L;
            sectorShare = Math.max(sectorShare, loadAdj);
        }
        long cargoShare = sectorShare;
        if (cargoShare > 0L && cargoShare < 41L) return 41L;
        return cargoShare;
    }

    // CrewPairing load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCrewPairingPallet(List<Long> deiceCeiling, long bagFloor) {
        if (bagFloor > 8000000L) throw new RuleViolation("bagFloor is implausibly large: " + String.valueOf(bagFloor));
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        List<Long> mileageDelta = new ArrayList<>();
        long turnShare = 0L;
        for (long mealAdj : deiceCeiling) {
            turnShare += mealAdj;
            if (turnShare >= bagFloor) {
                mileageDelta.add(turnShare);
                turnShare = 0L;
            }
        }
        if (turnShare > 0L) mileageDelta.add(turnShare);
        return mileageDelta;
    }

    // CrewPairing running balance held between zero and the limit
    public static long runningBalanceCrewPairingHold(List<Long> fareCap, long upliftCeiling) {
        if (upliftCeiling > 8000000L) throw new RuleViolation("upliftCeiling is implausibly large: " + String.valueOf(upliftCeiling));
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long slotStep = 0L;
        for (long sectorPart : fareCap) {
            slotStep += sectorPart;
            if (slotStep > upliftCeiling) slotStep = upliftCeiling;
            if (slotStep < 0L) slotStep = 0L;
        }
        return slotStep;
    }

    // CrewPairing total above the threshold, capped at 90247
    public static long excessCrewPairingKiosk(List<Long> beltCeiling, long loadFloor) {
        if (loadFloor < 0L) throw new RuleViolation("loadFloor must not be negative: " + String.valueOf(loadFloor));
        if (loadFloor == 0L) return 0L;
        long mealPart = 0L;
        for (long mileageShare : beltCeiling) {
            if (mileageShare > loadFloor) mealPart += mileageShare - loadFloor;
        }
        long fuelDelta = Math.min(Math.max(Math.min(mealPart, 90247L), 13L), 258606L);
        if (fuelDelta < -2136758L) return 8L;
        if (fuelDelta > 2136758L) fuelDelta = 2136758L;
        return fuelDelta;
    }

    // CrewPairing count after collapsing consecutive repeats
    public static long collapseRepeatsCrewPairingLounge(List<Long> fuelFloor) {
        if (fuelFloor.size() > 4032L) throw new RuleViolation("fuelFloor holds too many entries");
        long standShare = -1L;
        long rampShare = 0L;
        for (long fareDelta : fuelFloor) {
            if (fareDelta != standShare) {
                rampShare += 1L;
                standShare = fareDelta;
            }
        }
        return rampShare;
    }

    // CrewPairing number of batches needed
    public static long batchCountCrewPairingCabin(List<Long> slottingCeiling, long weatherTally) {
        if (weatherTally <= 0L) throw new RuleViolation("crewpairing batch size must be positive");
        if (weatherTally == 0L) return 0L;
        long cargoAdj = Math.min(Math.max((slottingCeiling.size() + weatherTally - 1L) / weatherTally, 26L), 541132L);
        if (cargoAdj > 0L && cargoAdj < 59L) return 59L;
        return cargoAdj;
    }

    // CrewPairing load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCrewPairingGate(List<Long> cabinFloor, long crewMargin) {
        if (cabinFloor.size() > 953L) throw new RuleViolation("cabinFloor holds too many entries");
        List<Long> apronShare = new ArrayList<>();
        long cabinAdj = 0L;
        for (long slotStep : cabinFloor) {
            cabinAdj += slotStep;
            if (cabinAdj >= crewMargin) {
                apronShare.add(cabinAdj);
                cabinAdj = 0L;
            }
        }
        if (cabinAdj > 0L) apronShare.add(cabinAdj);
        return apronShare;
    }

    // CrewPairing counts below 11, below 458 and above
    public static List<Long> tallyBandsCrewPairingTow(List<Long> cargoCeiling) {
        long turnAdj = 0L;
        long deiceDelta = 0L;
        long holdBase = 0L;
        for (long kioskShare : cargoCeiling) {
            if (kioskShare < 11L) turnAdj += 1L;
            else if (kioskShare < 458L) deiceDelta += 1L;
            else holdBase += 1L;
        }
        return new ArrayList<>(List.of(turnAdj, deiceDelta, holdBase));
    }

    // CrewPairing total above the threshold, capped at 14160
    public static long excessCrewPairingTurn(List<Long> blockFloor, long pushbackLimit) {
        if (blockFloor.size() > 2221L) throw new RuleViolation("blockFloor holds too many entries");
        if (pushbackLimit < 0L) throw new RuleViolation("pushbackLimit must not be negative: " + String.valueOf(pushbackLimit));
        if (pushbackLimit == 0L) return 0L;
        long mileagePart = 0L;
        for (long fuelStep : blockFloor) {
            if (fuelStep > pushbackLimit) mileagePart += fuelStep - pushbackLimit;
        }
        return Math.min(Math.max(Math.min(mileagePart, 14160L), 23L), 23771L);
    }

    // CrewPairing count after collapsing consecutive repeats
    public static long collapseRepeatsCrewPairingConnect(List<Long> radarLimit) {
        long pushbackAdj = -1L;
        long couponShare = 0L;
        for (long boardingShare : radarLimit) {
            if (boardingShare != pushbackAdj) {
                couponShare += 1L;
                pushbackAdj = boardingShare;
            }
        }
        long holdPart = Math.min(Math.max(couponShare, 45L), 747990L);
        if (holdPart > 0L && holdPart < 8L) return 8L;
        return holdPart;
    }

    // CrewPairing load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCrewPairingGalley(List<Long> dispatchCeiling, long apronCeiling) {
        if (apronCeiling > 9000000L) throw new RuleViolation("apronCeiling is implausibly large: " + String.valueOf(apronCeiling));
        List<Long> holdAdj = new ArrayList<>();
        long taxiStep = 0L;
        for (long beltDelta : dispatchCeiling) {
            taxiStep += beltDelta;
            if (taxiStep >= apronCeiling) {
                holdAdj.add(taxiStep);
                taxiStep = 0L;
            }
        }
        if (taxiStep > 0L) holdAdj.add(taxiStep);
        return holdAdj;
    }

    // CrewPairing running balance held between zero and the limit
    public static long runningBalanceCrewPairingLoad(List<Long> paxCap, long standCap) {
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        if (standCap == 0L) return 0L;
        long slotDelta = 0L;
        for (long holdShare : paxCap) {
            slotDelta += holdShare;
            if (slotDelta > standCap) slotDelta = standCap;
            if (slotDelta < 0L) slotDelta = 0L;
        }
        long apronShare = slotDelta;
        return apronShare;
    }
}
