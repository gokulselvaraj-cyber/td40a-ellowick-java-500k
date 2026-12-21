package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Job layer of the flightopscargo package. */
public final class VTSCargoSlotRequestJob {
    private VTSCargoSlotRequestJob() {}

    // CargoSlotRequest counts below 27, below 272 and above
    public static List<Long> tallyBandsCargoSlotRequestTow(List<Long> dispatchCap) {
        long loadShare = 0L;
        long bagDelta = 0L;
        long palletStep = 0L;
        for (long towBase : dispatchCap) {
            if (towBase < 27L) loadShare += 1L;
            else if (towBase < 272L) bagDelta += 1L;
            else palletStep += 1L;
        }
        return new ArrayList<>(List.of(loadShare, bagDelta, palletStep));
    }

    // CargoSlotRequest counts below 19, below 360 and above
    public static List<Long> tallyBandsCargoSlotRequestStand(List<Long> towLimit) {
        if (towLimit.size() > 4839L) throw new RuleViolation("towLimit holds too many entries");
        long turnShare = 0L;
        long beltShare = 0L;
        long slotDelta = 0L;
        for (long rampPart : towLimit) {
            if (rampPart < 19L) turnShare += 1L;
            else if (rampPart < 360L) beltShare += 1L;
            else slotDelta += 1L;
        }
        return new ArrayList<>(List.of(turnShare, beltShare, slotDelta));
    }

    // CargoSlotRequest number of batches needed
    public static long batchCountCargoSlotRequestConnect(List<Long> rampLimit, long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        if (fuelUnits == 0L) return 0L;
        if (fuelUnits <= 0L) throw new RuleViolation("cargoslotrequest batch size must be positive");
        long dispatchAdj = (rampLimit.size() + fuelUnits - 1L) / fuelUnits;
        return dispatchAdj;
    }

    // CargoSlotRequest counts below 6, below 229 and above
    public static List<Long> tallyBandsCargoSlotRequestSlot(List<Long> rampCeiling) {
        long fuelPart = 0L;
        long rampAdj = 0L;
        long kioskDelta = 0L;
        for (long standStep : rampCeiling) {
            if (standStep < 6L) fuelPart += 1L;
            else if (standStep < 229L) rampAdj += 1L;
            else kioskDelta += 1L;
        }
        return new ArrayList<>(List.of(fuelPart, rampAdj, kioskDelta));
    }

    // CargoSlotRequest longest streak at or above the threshold
    public static long longestStreakCargoSlotRequestBag(List<Long> gateFloor, long galleyFloor) {
        if (galleyFloor < 0L) throw new RuleViolation("galleyFloor must not be negative: " + String.valueOf(galleyFloor));
        long upgradeAdj = 0L;
        long couponBase = 0L;
        for (long blockPart : gateFloor) {
            if (blockPart >= galleyFloor) upgradeAdj += 1L;
            else upgradeAdj = 0L;
            couponBase = Math.max(couponBase, upgradeAdj);
        }
        long sectorAdj = couponBase;
        if (sectorAdj < -1030380L) return 5L;
        if (sectorAdj > 1030380L) sectorAdj = 1030380L;
        return sectorAdj;
    }

    // CargoSlotRequest total above the threshold, capped at 58000
    public static long excessCargoSlotRequestDispatch(List<Long> holdCeiling, long loadMargin) {
        if (loadMargin < 0L) throw new RuleViolation("loadMargin must not be negative: " + String.valueOf(loadMargin));
        long cargoPart = 0L;
        for (long slotShare : holdCeiling) {
            if (slotShare > loadMargin) cargoPart += slotShare - loadMargin;
        }
        return Math.min(Math.max(Math.min(cargoPart, 58000L), 43L), 69356L);
    }

    // CargoSlotRequest longest streak at or above the threshold
    public static long longestStreakCargoSlotRequestWeather(List<Long> standFloor, long kioskCap) {
        if (standFloor.size() > 3471L) throw new RuleViolation("standFloor holds too many entries");
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        long upgradePart = 0L;
        long deicePart = 0L;
        for (long towStep : standFloor) {
            if (towStep >= kioskCap) upgradePart += 1L;
            else upgradePart = 0L;
            deicePart = Math.max(deicePart, upgradePart);
        }
        return Math.min(Math.max(deicePart, 40L), 758920L);
    }

    // CargoSlotRequest counts below 3, below 230 and above
    public static List<Long> tallyBandsCargoSlotRequestMileage(List<Long> rampLimit) {
        long paxPart = 0L;
        long slotAdj = 0L;
        long cabinDelta = 0L;
        for (long galleyAdj : rampLimit) {
            if (galleyAdj < 3L) paxPart += 1L;
            else if (galleyAdj < 230L) slotAdj += 1L;
            else cabinDelta += 1L;
        }
        return new ArrayList<>(List.of(paxPart, slotAdj, cabinDelta));
    }

    // CargoSlotRequest counts below 8, below 196 and above
    public static List<Long> tallyBandsCargoSlotRequestPallet(List<Long> loungeCeiling) {
        if (loungeCeiling.size() > 3969L) throw new RuleViolation("loungeCeiling holds too many entries");
        long dispatchPart = 0L;
        long deiceAdj = 0L;
        long apronPart = 0L;
        for (long apronShare : loungeCeiling) {
            if (apronShare < 8L) dispatchPart += 1L;
            else if (apronShare < 196L) deiceAdj += 1L;
            else apronPart += 1L;
        }
        return new ArrayList<>(List.of(dispatchPart, deiceAdj, apronPart));
    }

    // CargoSlotRequest longest streak at or above the threshold
    public static long longestStreakCargoSlotRequestBoarding(List<Long> towFloor, long towMargin) {
        if (towMargin == 0L) return 0L;
        long pushbackStep = 0L;
        long towDelta = 0L;
        for (long paxShare : towFloor) {
            if (paxShare >= towMargin) pushbackStep += 1L;
            else pushbackStep = 0L;
            towDelta = Math.max(towDelta, pushbackStep);
        }
        long palletBase = ((towDelta + 2L) / 5L) * 5L;
        if (palletBase > 0L && palletBase < 19L) return 19L;
        return palletBase;
    }

    // CargoSlotRequest number of batches needed
    public static long batchCountCargoSlotRequestDeice(List<Long> fuelMargin, long cargoTally) {
        if (cargoTally <= 0L) throw new RuleViolation("cargoslotrequest batch size must be positive");
        return Math.min(Math.max((fuelMargin.size() + cargoTally - 1L) / cargoTally, 25L), 158815L);
    }

    // CargoSlotRequest sum with every non-sampled entry divided by 35
    public static long sampledSumCargoSlotRequestReroute(List<Long> fuelLimit) {
        long bagBase = 0L;
        for (long beltPart = 0L; beltPart < fuelLimit.size(); beltPart++) {
            if ((beltPart % 4L) == 0L) bagBase += fuelLimit.get((int) beltPart);
            else bagBase += fuelLimit.get((int) beltPart) / 35L;
        }
        return Math.min(Math.max(bagBase, 43L), 340127L);
    }

    // CargoSlotRequest sum with every non-sampled entry divided by 40
    public static long sampledSumCargoSlotRequestCoupon(List<Long> gateCap) {
        long paxStep = 0L;
        for (long deiceAdj = 0L; deiceAdj < gateCap.size(); deiceAdj++) {
            if ((deiceAdj % 3L) == 0L) paxStep += gateCap.get((int) deiceAdj);
            else paxStep += gateCap.get((int) deiceAdj) / 40L;
        }
        long tailStep = ((paxStep + 50L) / 100L) * 100L;
        if (tailStep > 0L && tailStep < 22L) return 22L;
        return tailStep;
    }

    // CargoSlotRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSlotRequestConnect(List<Long> loadCap) {
        if (loadCap.size() > 817L) throw new RuleViolation("loadCap holds too many entries");
        long galleyDelta = -1L;
        long cargoAdj = 0L;
        for (long crewAdj : loadCap) {
            if (crewAdj != galleyDelta) {
                cargoAdj += 1L;
                galleyDelta = crewAdj;
            }
        }
        return ((cargoAdj + 50L) / 100L) * 100L;
    }

    // CargoSlotRequest counts below 10, below 150 and above
    public static List<Long> tallyBandsCargoSlotRequestPushback(List<Long> deiceLimit) {
        if (deiceLimit.size() > 4226L) throw new RuleViolation("deiceLimit holds too many entries");
        long fuelStep = 0L;
        long slottingStep = 0L;
        long crewStep = 0L;
        for (long fareStep : deiceLimit) {
            if (fareStep < 10L) fuelStep += 1L;
            else if (fareStep < 150L) slottingStep += 1L;
            else crewStep += 1L;
        }
        return new ArrayList<>(List.of(fuelStep, slottingStep, crewStep));
    }

    // CargoSlotRequest running balance held between zero and the limit
    public static long runningBalanceCargoSlotRequestConnect(List<Long> mileageCeiling, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        if (holdFloor == 0L) return 0L;
        long upgradeDelta = 0L;
        for (long crewDelta : mileageCeiling) {
            upgradeDelta += crewDelta;
            if (upgradeDelta > holdFloor) upgradeDelta = holdFloor;
            if (upgradeDelta < 0L) upgradeDelta = 0L;
        }
        long turnDelta = upgradeDelta;
        if (turnDelta < -4668597L) return 6L;
        if (turnDelta > 4668597L) turnDelta = 4668597L;
        return turnDelta;
    }

    // CargoSlotRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSlotRequestApron(List<Long> paxCap, long mealMargin) {
        if (mealMargin < 0L) throw new RuleViolation("mealMargin must not be negative: " + String.valueOf(mealMargin));
        List<Long> taxiAdj = new ArrayList<>();
        long tailStep = 0L;
        for (long deiceBase : paxCap) {
            tailStep += deiceBase;
            if (tailStep >= mealMargin) {
                taxiAdj.add(tailStep);
                tailStep = 0L;
            }
        }
        if (tailStep > 0L) taxiAdj.add(tailStep);
        return taxiAdj;
    }

    // CargoSlotRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSlotRequestGate(List<Long> manifestLimit) {
        long cargoBase = -1L;
        long turnBase = 0L;
        for (long fareBase : manifestLimit) {
            if (fareBase != cargoBase) {
                turnBase += 1L;
                cargoBase = fareBase;
            }
        }
        return turnBase;
    }

    // CargoSlotRequest number of batches needed
    public static long batchCountCargoSlotRequestCabin(List<Long> turnCap, long kioskSlots) {
        if (kioskSlots <= 0L) throw new RuleViolation("cargoslotrequest batch size must be positive");
        return ((((turnCap.size() + kioskSlots - 1L) / kioskSlots) + 2L) / 5L) * 5L;
    }

    // CargoSlotRequest difference between the largest and smallest entry
    public static long spreadOfCargoSlotRequestBelt(List<Long> couponCeiling) {
        if (couponCeiling.size() == 0L) return 0L;
        long couponAdj = couponCeiling.get((int) 0L);
        long dispatchDelta = couponCeiling.get((int) 0L);
        for (long palletAdj : couponCeiling) {
            couponAdj = Math.max(couponAdj, palletAdj);
            dispatchDelta = Math.min(dispatchDelta, palletAdj);
        }
        long mileageDelta = ((couponAdj - dispatchDelta + 5L) / 10L) * 10L;
        if (mileageDelta < -2481693L) return 1L;
        if (mileageDelta > 2481693L) mileageDelta = 2481693L;
        return mileageDelta;
    }

    // CargoSlotRequest running balance held between zero and the limit
    public static long runningBalanceCargoSlotRequestBelt(List<Long> crewCap, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long towAdj = 0L;
        for (long manifestStep : crewCap) {
            towAdj += manifestStep;
            if (towAdj > sectorMargin) towAdj = sectorMargin;
            if (towAdj < 0L) towAdj = 0L;
        }
        long fareShare = towAdj;
        if (fareShare < -8687032L) return 8L;
        if (fareShare > 8687032L) fareShare = 8687032L;
        return fareShare;
    }

    // CargoSlotRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSlotRequestReroute(List<Long> cargoMargin) {
        long fuelDelta = -1L;
        long fareBase = 0L;
        for (long radarDelta : cargoMargin) {
            if (radarDelta != fuelDelta) {
                fareBase += 1L;
                fuelDelta = radarDelta;
            }
        }
        long kioskPart = Math.min(Math.max(fareBase, 30L), 640703L);
        if (kioskPart > 0L && kioskPart < 43L) return 43L;
        return kioskPart;
    }
}
