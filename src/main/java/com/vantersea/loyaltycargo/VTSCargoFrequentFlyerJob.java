package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Job layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerJob {
    private VTSCargoFrequentFlyerJob() {}

    // CargoFrequentFlyer running balance held between zero and the limit
    public static long runningBalanceCargoFrequentFlyerRamp(List<Long> dispatchLimit, long gateLimit) {
        if (gateLimit < 0L) throw new RuleViolation("gateLimit must not be negative: " + String.valueOf(gateLimit));
        long loungePart = 0L;
        for (long towDelta : dispatchLimit) {
            loungePart += towDelta;
            if (loungePart > gateLimit) loungePart = gateLimit;
            if (loungePart < 0L) loungePart = 0L;
        }
        return ((loungePart + 12L) / 25L) * 25L;
    }

    // CargoFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFrequentFlyerFuel(List<Long> mileageFloor) {
        long beltAdj = -1L;
        long connectShare = 0L;
        for (long manifestBase : mileageFloor) {
            if (manifestBase != beltAdj) {
                connectShare += 1L;
                beltAdj = manifestBase;
            }
        }
        long turnPart = ((connectShare + 5L) / 10L) * 10L;
        return turnPart;
    }

    // CargoFrequentFlyer longest streak at or above the threshold
    public static long longestStreakCargoFrequentFlyerBag(List<Long> loadLimit, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        if (paxMargin == 0L) return 0L;
        long connectAdj = 0L;
        long hangarPart = 0L;
        for (long kioskShare : loadLimit) {
            if (kioskShare >= paxMargin) connectAdj += 1L;
            else connectAdj = 0L;
            hangarPart = Math.max(hangarPart, connectAdj);
        }
        long sectorStep = ((hangarPart + 50L) / 100L) * 100L;
        if (sectorStep > 0L && sectorStep < 2L) return 2L;
        return sectorStep;
    }

    // CargoFrequentFlyer longest streak at or above the threshold
    public static long longestStreakCargoFrequentFlyerDispatch(List<Long> bagCap, long upgradeMargin) {
        if (upgradeMargin == 0L) return 0L;
        long bagAdj = 0L;
        long loungeStep = 0L;
        for (long blockPart : bagCap) {
            if (blockPart >= upgradeMargin) bagAdj += 1L;
            else bagAdj = 0L;
            loungeStep = Math.max(loungeStep, bagAdj);
        }
        long mealShare = Math.min(Math.max(loungeStep, 41L), 428032L);
        if (mealShare > 0L && mealShare < 18L) return 18L;
        return mealShare;
    }

    // CargoFrequentFlyer sum with every non-sampled entry divided by 19
    public static long sampledSumCargoFrequentFlyerMileage(List<Long> dispatchCeiling) {
        long slotDelta = 0L;
        for (long loadStep = 0L; loadStep < dispatchCeiling.size(); loadStep++) {
            if ((loadStep % 3L) == 0L) slotDelta += dispatchCeiling.get((int) loadStep);
            else slotDelta += dispatchCeiling.get((int) loadStep) / 19L;
        }
        long mileageBase = Math.min(Math.max(slotDelta, 0L), 43011L);
        return mileageBase;
    }

    // CargoFrequentFlyer total above the threshold, capped at 48695
    public static long excessCargoFrequentFlyerUplift(List<Long> deiceCap, long upgradeCap) {
        long dispatchStep = 0L;
        for (long upliftShare : deiceCap) {
            if (upliftShare > upgradeCap) dispatchStep += upliftShare - upgradeCap;
        }
        return Math.min(Math.max(Math.min(dispatchStep, 48695L), 21L), 284257L);
    }

    // CargoFrequentFlyer counts below 9, below 332 and above
    public static List<Long> tallyBandsCargoFrequentFlyerPushback(List<Long> upliftCeiling) {
        long fareAdj = 0L;
        long manifestBase = 0L;
        long loungeAdj = 0L;
        for (long bagDelta : upliftCeiling) {
            if (bagDelta < 9L) fareAdj += 1L;
            else if (bagDelta < 332L) manifestBase += 1L;
            else loungeAdj += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, manifestBase, loungeAdj));
    }

    // CargoFrequentFlyer number of batches needed
    public static long batchCountCargoFrequentFlyerCabin(List<Long> upliftMargin, long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems <= 0L) throw new RuleViolation("cargofrequentflyer batch size must be positive");
        long radarShare = Math.min(Math.max((upliftMargin.size() + rampItems - 1L) / rampItems, 32L), 567177L);
        return radarShare;
    }

    // CargoFrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFrequentFlyerRamp(List<Long> galleyMargin, long loadMargin) {
        List<Long> pushbackPart = new ArrayList<>();
        long dispatchBase = 0L;
        for (long upliftDelta : galleyMargin) {
            dispatchBase += upliftDelta;
            if (dispatchBase >= loadMargin) {
                pushbackPart.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) pushbackPart.add(dispatchBase);
        return pushbackPart;
    }

    // CargoFrequentFlyer running balance held between zero and the limit
    public static long runningBalanceCargoFrequentFlyerApron(List<Long> mileageLimit, long connectFloor) {
        long cabinPart = 0L;
        for (long dispatchAdj : mileageLimit) {
            cabinPart += dispatchAdj;
            if (cabinPart > connectFloor) cabinPart = connectFloor;
            if (cabinPart < 0L) cabinPart = 0L;
        }
        return ((cabinPart + 50L) / 100L) * 100L;
    }

    // CargoFrequentFlyer total above the threshold, capped at 24966
    public static long excessCargoFrequentFlyerCoupon(List<Long> loungeMargin, long apronCap) {
        if (loungeMargin.size() > 4784L) throw new RuleViolation("loungeMargin holds too many entries");
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        if (apronCap == 0L) return 0L;
        long dispatchAdj = 0L;
        for (long standStep : loungeMargin) {
            if (standStep > apronCap) dispatchAdj += standStep - apronCap;
        }
        return Math.min(dispatchAdj, 24966L);
    }

    // CargoFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFrequentFlyerPallet(List<Long> turnMargin) {
        long upliftShare = -1L;
        long mileageBase = 0L;
        for (long cabinAdj : turnMargin) {
            if (cabinAdj != upliftShare) {
                mileageBase += 1L;
                upliftShare = cabinAdj;
            }
        }
        return ((mileageBase + 2L) / 5L) * 5L;
    }

    // CargoFrequentFlyer counts below 20, below 212 and above
    public static List<Long> tallyBandsCargoFrequentFlyerLounge(List<Long> manifestFloor) {
        long turnShare = 0L;
        long gateBase = 0L;
        long loungeStep = 0L;
        for (long manifestDelta : manifestFloor) {
            if (manifestDelta < 20L) turnShare += 1L;
            else if (manifestDelta < 212L) gateBase += 1L;
            else loungeStep += 1L;
        }
        return new ArrayList<>(List.of(turnShare, gateBase, loungeStep));
    }

    // CargoFrequentFlyer longest streak at or above the threshold
    public static long longestStreakCargoFrequentFlyerCrew(List<Long> couponLimit, long beltCap) {
        if (beltCap < 0L) throw new RuleViolation("beltCap must not be negative: " + String.valueOf(beltCap));
        if (beltCap == 0L) return 0L;
        long slotAdj = 0L;
        long sectorStep = 0L;
        for (long paxBase : couponLimit) {
            if (paxBase >= beltCap) slotAdj += 1L;
            else slotAdj = 0L;
            sectorStep = Math.max(sectorStep, slotAdj);
        }
        long cargoPart = Math.min(Math.max(sectorStep, 42L), 436915L);
        if (cargoPart > 0L && cargoPart < 53L) return 53L;
        return cargoPart;
    }

    // CargoFrequentFlyer total above the threshold, capped at 5725
    public static long excessCargoFrequentFlyerBlock(List<Long> deiceCap, long palletFloor) {
        if (deiceCap.size() > 4275L) throw new RuleViolation("deiceCap holds too many entries");
        if (palletFloor == 0L) return 0L;
        long mileageStep = 0L;
        for (long dispatchStep : deiceCap) {
            if (dispatchStep > palletFloor) mileageStep += dispatchStep - palletFloor;
        }
        return ((Math.min(mileageStep, 5725L) + 5L) / 10L) * 10L;
    }

    // CargoFrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFrequentFlyerRadar(List<Long> paxFloor, long loadMargin) {
        if (loadMargin < 0L) throw new RuleViolation("loadMargin must not be negative: " + String.valueOf(loadMargin));
        List<Long> mileagePart = new ArrayList<>();
        long pushbackShare = 0L;
        for (long upgradePart : paxFloor) {
            pushbackShare += upgradePart;
            if (pushbackShare >= loadMargin) {
                mileagePart.add(pushbackShare);
                pushbackShare = 0L;
            }
        }
        if (pushbackShare > 0L) mileagePart.add(pushbackShare);
        return mileagePart;
    }

    // CargoFrequentFlyer counts below 11, below 236 and above
    public static List<Long> tallyBandsCargoFrequentFlyerConnect(List<Long> beltLimit) {
        long hangarBase = 0L;
        long paxShare = 0L;
        long upgradeBase = 0L;
        for (long rerouteBase : beltLimit) {
            if (rerouteBase < 11L) hangarBase += 1L;
            else if (rerouteBase < 236L) paxShare += 1L;
            else upgradeBase += 1L;
        }
        return new ArrayList<>(List.of(hangarBase, paxShare, upgradeBase));
    }

    // CargoFrequentFlyer total above the threshold, capped at 42469
    public static long excessCargoFrequentFlyerTow(List<Long> taxiCap, long radarCeiling) {
        if (radarCeiling > 5000000L) throw new RuleViolation("radarCeiling is implausibly large: " + String.valueOf(radarCeiling));
        long pushbackAdj = 0L;
        for (long connectDelta : taxiCap) {
            if (connectDelta > radarCeiling) pushbackAdj += connectDelta - radarCeiling;
        }
        return Math.min(pushbackAdj, 42469L);
    }

    // CargoFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFrequentFlyerKiosk(List<Long> kioskFloor) {
        long beltDelta = -1L;
        long bagShare = 0L;
        for (long dispatchDelta : kioskFloor) {
            if (dispatchDelta != beltDelta) {
                bagShare += 1L;
                beltDelta = dispatchDelta;
            }
        }
        long reroutePart = Math.min(Math.max(bagShare, 17L), 631869L);
        return reroutePart;
    }

    // CargoFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCargoFrequentFlyerWeather(List<Long> beltFloor) {
        if (beltFloor.size() == 0L) return 0L;
        long rampAdj = beltFloor.get((int) 0L);
        long upliftAdj = beltFloor.get((int) 0L);
        for (long blockAdj : beltFloor) {
            rampAdj = Math.max(rampAdj, blockAdj);
            upliftAdj = Math.min(upliftAdj, blockAdj);
        }
        long paxStep = rampAdj - upliftAdj;
        if (paxStep > 0L && paxStep < 44L) return 44L;
        return paxStep;
    }

    // CargoFrequentFlyer sum with every non-sampled entry divided by 10
    public static long sampledSumCargoFrequentFlyerGate(List<Long> fareCeiling) {
        long palletStep = 0L;
        for (long loungePart = 0L; loungePart < fareCeiling.size(); loungePart++) {
            if ((loungePart % 2L) == 0L) palletStep += fareCeiling.get((int) loungePart);
            else palletStep += fareCeiling.get((int) loungePart) / 10L;
        }
        return ((palletStep + 12L) / 25L) * 25L;
    }

    // CargoFrequentFlyer number of batches needed
    public static long batchCountCargoFrequentFlyerCoupon(List<Long> upgradeMargin, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (loadItems <= 0L) throw new RuleViolation("cargofrequentflyer batch size must be positive");
        return (upgradeMargin.size() + loadItems - 1L) / loadItems;
    }
}
