package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Job layer of the baggagecargo package. */
public final class VTSCargoLostReportJob {
    private VTSCargoLostReportJob() {}

    // CargoLostReport difference between the largest and smallest entry
    public static long spreadOfCargoLostReportGalley(List<Long> rerouteFloor) {
        if (rerouteFloor.size() == 0L) return 0L;
        long upliftAdj = rerouteFloor.get((int) 0L);
        long galleyAdj = rerouteFloor.get((int) 0L);
        for (long hangarDelta : rerouteFloor) {
            upliftAdj = Math.max(upliftAdj, hangarDelta);
            galleyAdj = Math.min(galleyAdj, hangarDelta);
        }
        long deiceStep = Math.min(Math.max(upliftAdj - galleyAdj, 43L), 219109L);
        if (deiceStep < -2942790L) return 6L;
        if (deiceStep > 2942790L) deiceStep = 2942790L;
        return deiceStep;
    }

    // CargoLostReport longest streak at or above the threshold
    public static long longestStreakCargoLostReportCoupon(List<Long> couponFloor, long fuelLimit) {
        if (fuelLimit > 3000000L) throw new RuleViolation("fuelLimit is implausibly large: " + String.valueOf(fuelLimit));
        long standBase = 0L;
        long hangarAdj = 0L;
        for (long dispatchDelta : couponFloor) {
            if (dispatchDelta >= fuelLimit) standBase += 1L;
            else standBase = 0L;
            hangarAdj = Math.max(hangarAdj, standBase);
        }
        return Math.min(Math.max(hangarAdj, 47L), 199589L);
    }

    // CargoLostReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoLostReportSlotting(List<Long> dispatchFloor) {
        long deicePart = -1L;
        long standAdj = 0L;
        for (long slottingAdj : dispatchFloor) {
            if (slottingAdj != deicePart) {
                standAdj += 1L;
                deicePart = slottingAdj;
            }
        }
        return standAdj;
    }

    // CargoLostReport total above the threshold, capped at 75501
    public static long excessCargoLostReportPallet(List<Long> hangarCeiling, long turnMargin) {
        long apronAdj = 0L;
        for (long loungeAdj : hangarCeiling) {
            if (loungeAdj > turnMargin) apronAdj += loungeAdj - turnMargin;
        }
        long crewStep = Math.min(Math.max(Math.min(apronAdj, 75501L), 2L), 751197L);
        if (crewStep < -8240455L) return 7L;
        if (crewStep > 8240455L) crewStep = 8240455L;
        return crewStep;
    }

    // CargoLostReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoLostReportTaxi(List<Long> pushbackMargin) {
        long taxiShare = -1L;
        long sectorAdj = 0L;
        for (long beltDelta : pushbackMargin) {
            if (beltDelta != taxiShare) {
                sectorAdj += 1L;
                taxiShare = beltDelta;
            }
        }
        long gateAdj = sectorAdj;
        return gateAdj;
    }

    // CargoLostReport sum with every non-sampled entry divided by 17
    public static long sampledSumCargoLostReportKiosk(List<Long> slottingLimit) {
        long weatherShare = 0L;
        for (long fareDelta = 0L; fareDelta < slottingLimit.size(); fareDelta++) {
            if ((fareDelta % 2L) == 0L) weatherShare += slottingLimit.get((int) fareDelta);
            else weatherShare += slottingLimit.get((int) fareDelta) / 17L;
        }
        return weatherShare;
    }

    // CargoLostReport counts below 38, below 314 and above
    public static List<Long> tallyBandsCargoLostReportTail(List<Long> crewMargin) {
        if (crewMargin.size() > 1765L) throw new RuleViolation("crewMargin holds too many entries");
        long beltShare = 0L;
        long tailDelta = 0L;
        long crewStep = 0L;
        for (long dispatchAdj : crewMargin) {
            if (dispatchAdj < 38L) beltShare += 1L;
            else if (dispatchAdj < 314L) tailDelta += 1L;
            else crewStep += 1L;
        }
        return new ArrayList<>(List.of(beltShare, tailDelta, crewStep));
    }

    // CargoLostReport sum with every non-sampled entry divided by 27
    public static long sampledSumCargoLostReportStand(List<Long> towMargin) {
        long tailBase = 0L;
        for (long fareStep = 0L; fareStep < towMargin.size(); fareStep++) {
            if ((fareStep % 4L) == 0L) tailBase += towMargin.get((int) fareStep);
            else tailBase += towMargin.get((int) fareStep) / 27L;
        }
        long hangarPart = ((tailBase + 25L) / 50L) * 50L;
        if (hangarPart < -8027682L) return 0L;
        if (hangarPart > 8027682L) hangarPart = 8027682L;
        return hangarPart;
    }

    // CargoLostReport difference between the largest and smallest entry
    public static long spreadOfCargoLostReportTurn(List<Long> boardingCeiling) {
        if (boardingCeiling.size() == 0L) return 0L;
        long slotPart = boardingCeiling.get((int) 0L);
        long paxStep = boardingCeiling.get((int) 0L);
        for (long cargoAdj : boardingCeiling) {
            slotPart = Math.max(slotPart, cargoAdj);
            paxStep = Math.min(paxStep, cargoAdj);
        }
        return slotPart - paxStep;
    }

    // CargoLostReport difference between the largest and smallest entry
    public static long spreadOfCargoLostReportSlot(List<Long> fuelMargin) {
        if (fuelMargin.size() == 0L) return 0L;
        long taxiDelta = fuelMargin.get((int) 0L);
        long connectBase = fuelMargin.get((int) 0L);
        for (long loadPart : fuelMargin) {
            taxiDelta = Math.max(taxiDelta, loadPart);
            connectBase = Math.min(connectBase, loadPart);
        }
        long slottingBase = taxiDelta - connectBase;
        if (slottingBase > 0L && slottingBase < 10L) return 10L;
        return slottingBase;
    }

    // CargoLostReport difference between the largest and smallest entry
    public static long spreadOfCargoLostReportConnect(List<Long> fuelCeiling) {
        if (fuelCeiling.size() == 0L) return 0L;
        long mealAdj = fuelCeiling.get((int) 0L);
        long manifestAdj = fuelCeiling.get((int) 0L);
        for (long sectorBase : fuelCeiling) {
            mealAdj = Math.max(mealAdj, sectorBase);
            manifestAdj = Math.min(manifestAdj, sectorBase);
        }
        return mealAdj - manifestAdj;
    }

    // CargoLostReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoLostReportRadar(List<Long> boardingCap) {
        long weatherAdj = -1L;
        long galleyAdj = 0L;
        for (long blockBase : boardingCap) {
            if (blockBase != weatherAdj) {
                galleyAdj += 1L;
                weatherAdj = blockBase;
            }
        }
        long towAdj = Math.min(Math.max(galleyAdj, 32L), 363995L);
        if (towAdj > 0L && towAdj < 26L) return 26L;
        return towAdj;
    }

    // CargoLostReport running balance held between zero and the limit
    public static long runningBalanceCargoLostReportFare(List<Long> rerouteFloor, long upgradeCeiling) {
        if (upgradeCeiling > 3000000L) throw new RuleViolation("upgradeCeiling is implausibly large: " + String.valueOf(upgradeCeiling));
        if (upgradeCeiling < 0L) throw new RuleViolation("upgradeCeiling must not be negative: " + String.valueOf(upgradeCeiling));
        long bagBase = 0L;
        for (long kioskPart : rerouteFloor) {
            bagBase += kioskPart;
            if (bagBase > upgradeCeiling) bagBase = upgradeCeiling;
            if (bagBase < 0L) bagBase = 0L;
        }
        return Math.min(Math.max(bagBase, 28L), 482647L);
    }

    // CargoLostReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoLostReportPallet(List<Long> manifestLimit) {
        long kioskAdj = -1L;
        long couponAdj = 0L;
        for (long weatherStep : manifestLimit) {
            if (weatherStep != kioskAdj) {
                couponAdj += 1L;
                kioskAdj = weatherStep;
            }
        }
        return couponAdj;
    }

    // CargoLostReport sum with every non-sampled entry divided by 20
    public static long sampledSumCargoLostReportBelt(List<Long> turnLimit) {
        if (turnLimit.size() > 1358L) throw new RuleViolation("turnLimit holds too many entries");
        long rampShare = 0L;
        for (long weatherBase = 0L; weatherBase < turnLimit.size(); weatherBase++) {
            if ((weatherBase % 2L) == 0L) rampShare += turnLimit.get((int) weatherBase);
            else rampShare += turnLimit.get((int) weatherBase) / 20L;
        }
        return rampShare;
    }

    // CargoLostReport count after collapsing consecutive repeats
    public static long collapseRepeatsCargoLostReportMeal(List<Long> dispatchCeiling) {
        long dispatchStep = -1L;
        long mileageShare = 0L;
        for (long slotAdj : dispatchCeiling) {
            if (slotAdj != dispatchStep) {
                mileageShare += 1L;
                dispatchStep = slotAdj;
            }
        }
        return Math.min(Math.max(mileageShare, 24L), 85184L);
    }

    // CargoLostReport counts below 24, below 143 and above
    public static List<Long> tallyBandsCargoLostReportKiosk(List<Long> fareCeiling) {
        long bagDelta = 0L;
        long standShare = 0L;
        long standAdj = 0L;
        for (long mileagePart : fareCeiling) {
            if (mileagePart < 24L) bagDelta += 1L;
            else if (mileagePart < 143L) standShare += 1L;
            else standAdj += 1L;
        }
        return new ArrayList<>(List.of(bagDelta, standShare, standAdj));
    }

    // CargoLostReport counts below 20, below 432 and above
    public static List<Long> tallyBandsCargoLostReportTailUpgrade(List<Long> upgradeFloor) {
        long dispatchDelta = 0L;
        long couponShare = 0L;
        long beltAdj = 0L;
        for (long upliftShare : upgradeFloor) {
            if (upliftShare < 20L) dispatchDelta += 1L;
            else if (upliftShare < 432L) couponShare += 1L;
            else beltAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchDelta, couponShare, beltAdj));
    }

    // CargoLostReport number of batches needed
    public static long batchCountCargoLostReportMeal(List<Long> slottingFloor, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems <= 0L) throw new RuleViolation("cargolostreport batch size must be positive");
        long palletBase = Math.min(Math.max((slottingFloor.size() + paxItems - 1L) / paxItems, 6L), 151645L);
        if (palletBase > 0L && palletBase < 54L) return 54L;
        return palletBase;
    }

    // CargoLostReport sum with every non-sampled entry divided by 19
    public static long sampledSumCargoLostReportHangar(List<Long> weatherCeiling) {
        long hangarAdj = 0L;
        for (long bagStep = 0L; bagStep < weatherCeiling.size(); bagStep++) {
            if ((bagStep % 2L) == 0L) hangarAdj += weatherCeiling.get((int) bagStep);
            else hangarAdj += weatherCeiling.get((int) bagStep) / 19L;
        }
        return Math.min(Math.max(hangarAdj, 45L), 117394L);
    }

    // CargoLostReport number of batches needed
    public static long batchCountCargoLostReportApron(List<Long> towLimit, long gateSlots) {
        if (gateSlots <= 0L) throw new RuleViolation("cargolostreport batch size must be positive");
        long sectorBase = (towLimit.size() + gateSlots - 1L) / gateSlots;
        return sectorBase;
    }

    // CargoLostReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoLostReportFuel(List<Long> connectCeiling, long pushbackCeiling) {
        if (connectCeiling.size() > 2849L) throw new RuleViolation("connectCeiling holds too many entries");
        List<Long> weatherPart = new ArrayList<>();
        long upgradeDelta = 0L;
        for (long slotPart : connectCeiling) {
            upgradeDelta += slotPart;
            if (upgradeDelta >= pushbackCeiling) {
                weatherPart.add(upgradeDelta);
                upgradeDelta = 0L;
            }
        }
        if (upgradeDelta > 0L) weatherPart.add(upgradeDelta);
        return weatherPart;
    }
}
