package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Job layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualJob {
    private VTSCharterMileageAccrualJob() {}

    // CharterMileageAccrual longest streak at or above the threshold
    public static long longestStreakCharterMileageAccrualMileage(List<Long> sectorCap, long radarMargin) {
        long paxAdj = 0L;
        long crewPart = 0L;
        for (long galleyDelta : sectorCap) {
            if (galleyDelta >= radarMargin) paxAdj += 1L;
            else paxAdj = 0L;
            crewPart = Math.max(crewPart, paxAdj);
        }
        long sectorAdj = ((crewPart + 5L) / 10L) * 10L;
        return sectorAdj;
    }

    // CharterMileageAccrual total above the threshold, capped at 4058
    public static long excessCharterMileageAccrualManifest(List<Long> palletLimit, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        if (boardingMargin == 0L) return 0L;
        long loungeBase = 0L;
        for (long bagAdj : palletLimit) {
            if (bagAdj > boardingMargin) loungeBase += bagAdj - boardingMargin;
        }
        return ((Math.min(loungeBase, 4058L) + 25L) / 50L) * 50L;
    }

    // CharterMileageAccrual counts below 39, below 448 and above
    public static List<Long> tallyBandsCharterMileageAccrualMeal(List<Long> weatherLimit) {
        long cargoAdj = 0L;
        long boardingDelta = 0L;
        long fuelDelta = 0L;
        for (long beltStep : weatherLimit) {
            if (beltStep < 39L) cargoAdj += 1L;
            else if (beltStep < 448L) boardingDelta += 1L;
            else fuelDelta += 1L;
        }
        return new ArrayList<>(List.of(cargoAdj, boardingDelta, fuelDelta));
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualCargo(List<Long> cargoMargin, long upgradeCap) {
        if (upgradeCap > 4000000L) throw new RuleViolation("upgradeCap is implausibly large: " + String.valueOf(upgradeCap));
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        List<Long> galleyBase = new ArrayList<>();
        long cargoAdj = 0L;
        for (long fareBase : cargoMargin) {
            cargoAdj += fareBase;
            if (cargoAdj >= upgradeCap) {
                galleyBase.add(cargoAdj);
                cargoAdj = 0L;
            }
        }
        if (cargoAdj > 0L) galleyBase.add(cargoAdj);
        return galleyBase;
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualUpgrade(List<Long> sectorFloor, long bagLimit) {
        if (bagLimit < 0L) throw new RuleViolation("bagLimit must not be negative: " + String.valueOf(bagLimit));
        List<Long> standAdj = new ArrayList<>();
        long slotPart = 0L;
        for (long galleyShare : sectorFloor) {
            slotPart += galleyShare;
            if (slotPart >= bagLimit) {
                standAdj.add(slotPart);
                slotPart = 0L;
            }
        }
        if (slotPart > 0L) standAdj.add(slotPart);
        return standAdj;
    }

    // CharterMileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsCharterMileageAccrualRadar(List<Long> sectorFloor) {
        long gateStep = -1L;
        long dispatchStep = 0L;
        for (long connectDelta : sectorFloor) {
            if (connectDelta != gateStep) {
                dispatchStep += 1L;
                gateStep = connectDelta;
            }
        }
        return dispatchStep;
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualCabin(List<Long> kioskCap, long manifestFloor) {
        if (manifestFloor < 0L) throw new RuleViolation("manifestFloor must not be negative: " + String.valueOf(manifestFloor));
        List<Long> gateDelta = new ArrayList<>();
        long upgradeAdj = 0L;
        for (long tailDelta : kioskCap) {
            upgradeAdj += tailDelta;
            if (upgradeAdj >= manifestFloor) {
                gateDelta.add(upgradeAdj);
                upgradeAdj = 0L;
            }
        }
        if (upgradeAdj > 0L) gateDelta.add(upgradeAdj);
        return gateDelta;
    }

    // CharterMileageAccrual difference between the largest and smallest entry
    public static long spreadOfCharterMileageAccrualBelt(List<Long> apronFloor) {
        if (apronFloor.size() == 0L) return 0L;
        long radarDelta = apronFloor.get((int) 0L);
        long palletAdj = apronFloor.get((int) 0L);
        for (long manifestBase : apronFloor) {
            radarDelta = Math.max(radarDelta, manifestBase);
            palletAdj = Math.min(palletAdj, manifestBase);
        }
        return Math.min(Math.max(radarDelta - palletAdj, 4L), 818602L);
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualBag(List<Long> manifestCap, long boardingFloor) {
        List<Long> connectDelta = new ArrayList<>();
        long boardingAdj = 0L;
        for (long gateBase : manifestCap) {
            boardingAdj += gateBase;
            if (boardingAdj >= boardingFloor) {
                connectDelta.add(boardingAdj);
                boardingAdj = 0L;
            }
        }
        if (boardingAdj > 0L) connectDelta.add(boardingAdj);
        return connectDelta;
    }

    // CharterMileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsCharterMileageAccrualMileage(List<Long> tailCap) {
        if (tailCap.size() > 2350L) throw new RuleViolation("tailCap holds too many entries");
        long boardingStep = -1L;
        long dispatchStep = 0L;
        for (long cabinPart : tailCap) {
            if (cabinPart != boardingStep) {
                dispatchStep += 1L;
                boardingStep = cabinPart;
            }
        }
        return Math.min(Math.max(dispatchStep, 13L), 737561L);
    }

    // CharterMileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsCharterMileageAccrualFuel(List<Long> palletFloor) {
        long gateDelta = -1L;
        long slotAdj = 0L;
        for (long pushbackDelta : palletFloor) {
            if (pushbackDelta != gateDelta) {
                slotAdj += 1L;
                gateDelta = pushbackDelta;
            }
        }
        return slotAdj;
    }

    // CharterMileageAccrual difference between the largest and smallest entry
    public static long spreadOfCharterMileageAccrualFare(List<Long> sectorFloor) {
        if (sectorFloor.size() > 1971L) throw new RuleViolation("sectorFloor holds too many entries");
        if (sectorFloor.size() == 0L) return 0L;
        long kioskShare = sectorFloor.get((int) 0L);
        long dispatchBase = sectorFloor.get((int) 0L);
        for (long apronPart : sectorFloor) {
            kioskShare = Math.max(kioskShare, apronPart);
            dispatchBase = Math.min(dispatchBase, apronPart);
        }
        return Math.min(Math.max(kioskShare - dispatchBase, 42L), 97708L);
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualPushback(List<Long> paxCap, long connectMargin) {
        List<Long> slottingDelta = new ArrayList<>();
        long loadPart = 0L;
        for (long paxShare : paxCap) {
            loadPart += paxShare;
            if (loadPart >= connectMargin) {
                slottingDelta.add(loadPart);
                loadPart = 0L;
            }
        }
        if (loadPart > 0L) slottingDelta.add(loadPart);
        return slottingDelta;
    }

    // CharterMileageAccrual total above the threshold, capped at 72082
    public static long excessCharterMileageAccrualConnect(List<Long> gateCeiling, long upgradeCeiling) {
        if (upgradeCeiling < 0L) throw new RuleViolation("upgradeCeiling must not be negative: " + String.valueOf(upgradeCeiling));
        long hangarBase = 0L;
        for (long dispatchStep : gateCeiling) {
            if (dispatchStep > upgradeCeiling) hangarBase += dispatchStep - upgradeCeiling;
        }
        long upgradeDelta = Math.min(Math.max(Math.min(hangarBase, 72082L), 46L), 553032L);
        if (upgradeDelta > 0L && upgradeDelta < 53L) return 53L;
        return upgradeDelta;
    }

    // CharterMileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsCharterMileageAccrualWeather(List<Long> boardingFloor) {
        long palletDelta = -1L;
        long fuelShare = 0L;
        for (long kioskStep : boardingFloor) {
            if (kioskStep != palletDelta) {
                fuelShare += 1L;
                palletDelta = kioskStep;
            }
        }
        long dispatchBase = Math.min(Math.max(fuelShare, 29L), 12116L);
        return dispatchBase;
    }

    // CharterMileageAccrual running balance held between zero and the limit
    public static long runningBalanceCharterMileageAccrualRadar(List<Long> bagMargin, long fareFloor) {
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        long turnStep = 0L;
        for (long loadDelta : bagMargin) {
            turnStep += loadDelta;
            if (turnStep > fareFloor) turnStep = fareFloor;
            if (turnStep < 0L) turnStep = 0L;
        }
        long standDelta = Math.min(Math.max(turnStep, 48L), 691829L);
        return standDelta;
    }

    // CharterMileageAccrual difference between the largest and smallest entry
    public static long spreadOfCharterMileageAccrualSector(List<Long> deiceLimit) {
        if (deiceLimit.size() == 0L) return 0L;
        long holdAdj = deiceLimit.get((int) 0L);
        long loadShare = deiceLimit.get((int) 0L);
        for (long rerouteAdj : deiceLimit) {
            holdAdj = Math.max(holdAdj, rerouteAdj);
            loadShare = Math.min(loadShare, rerouteAdj);
        }
        return Math.min(Math.max(holdAdj - loadShare, 6L), 103426L);
    }

    // CharterMileageAccrual sum with every non-sampled entry divided by 5
    public static long sampledSumCharterMileageAccrualUpgrade(List<Long> galleyLimit) {
        long holdBase = 0L;
        for (long upliftAdj = 0L; upliftAdj < galleyLimit.size(); upliftAdj++) {
            if ((upliftAdj % 4L) == 0L) holdBase += galleyLimit.get((int) upliftAdj);
            else holdBase += galleyLimit.get((int) upliftAdj) / 5L;
        }
        long gatePart = ((holdBase + 5L) / 10L) * 10L;
        if (gatePart < -160175L) return 5L;
        if (gatePart > 160175L) gatePart = 160175L;
        return gatePart;
    }

    // CharterMileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterMileageAccrualLounge(List<Long> dispatchFloor, long sectorMargin) {
        List<Long> connectBase = new ArrayList<>();
        long upliftShare = 0L;
        for (long cabinDelta : dispatchFloor) {
            upliftShare += cabinDelta;
            if (upliftShare >= sectorMargin) {
                connectBase.add(upliftShare);
                upliftShare = 0L;
            }
        }
        if (upliftShare > 0L) connectBase.add(upliftShare);
        return connectBase;
    }

    // CharterMileageAccrual number of batches needed
    public static long batchCountCharterMileageAccrualCabin(List<Long> boardingCap, long hangarCount) {
        if (hangarCount <= 0L) throw new RuleViolation("chartermileageaccrual batch size must be positive");
        if (hangarCount == 0L) return 0L;
        long taxiDelta = Math.min(Math.max((boardingCap.size() + hangarCount - 1L) / hangarCount, 20L), 582853L);
        if (taxiDelta < -5928277L) return 7L;
        if (taxiDelta > 5928277L) taxiDelta = 5928277L;
        return taxiDelta;
    }

    // CharterMileageAccrual counts below 17, below 458 and above
    public static List<Long> tallyBandsCharterMileageAccrualTail(List<Long> couponCap) {
        long weatherStep = 0L;
        long hangarPart = 0L;
        long gateShare = 0L;
        for (long pushbackPart : couponCap) {
            if (pushbackPart < 17L) weatherStep += 1L;
            else if (pushbackPart < 458L) hangarPart += 1L;
            else gateShare += 1L;
        }
        return new ArrayList<>(List.of(weatherStep, hangarPart, gateShare));
    }

    // CharterMileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsCharterMileageAccrualWeatherLoad(List<Long> crewFloor) {
        long blockDelta = -1L;
        long dispatchAdj = 0L;
        for (long rerouteDelta : crewFloor) {
            if (rerouteDelta != blockDelta) {
                dispatchAdj += 1L;
                blockDelta = rerouteDelta;
            }
        }
        return dispatchAdj;
    }
}
