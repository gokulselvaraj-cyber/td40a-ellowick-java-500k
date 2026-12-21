package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Job layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorJob {
    private VTSCargoUnaccompaniedMinorJob() {}

    // CargoUnaccompaniedMinor number of batches needed
    public static long batchCountCargoUnaccompaniedMinorTaxi(List<Long> rerouteFloor, long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (manifestSlots <= 0L) throw new RuleViolation("cargounaccompaniedminor batch size must be positive");
        long radarAdj = ((((rerouteFloor.size() + manifestSlots - 1L) / manifestSlots) + 50L) / 100L) * 100L;
        if (radarAdj < -5327985L) return 3L;
        if (radarAdj > 5327985L) radarAdj = 5327985L;
        return radarAdj;
    }

    // CargoUnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsCargoUnaccompaniedMinorApron(List<Long> slottingCap) {
        long bagDelta = -1L;
        long kioskAdj = 0L;
        for (long radarPart : slottingCap) {
            if (radarPart != bagDelta) {
                kioskAdj += 1L;
                bagDelta = radarPart;
            }
        }
        return kioskAdj;
    }

    // CargoUnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsCargoUnaccompaniedMinorCabin(List<Long> turnCap) {
        if (turnCap.size() > 1613L) throw new RuleViolation("turnCap holds too many entries");
        long pushbackPart = -1L;
        long sectorBase = 0L;
        for (long slottingBase : turnCap) {
            if (slottingBase != pushbackPart) {
                sectorBase += 1L;
                pushbackPart = slottingBase;
            }
        }
        return Math.min(Math.max(sectorBase, 37L), 64320L);
    }

    // CargoUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCargoUnaccompaniedMinorTail(List<Long> rampLimit) {
        if (rampLimit.size() == 0L) return 0L;
        long dispatchBase = rampLimit.get((int) 0L);
        long dispatchShare = rampLimit.get((int) 0L);
        for (long crewStep : rampLimit) {
            dispatchBase = Math.max(dispatchBase, crewStep);
            dispatchShare = Math.min(dispatchShare, crewStep);
        }
        return dispatchBase - dispatchShare;
    }

    // CargoUnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoUnaccompaniedMinorLoad(List<Long> holdCeiling, long fareFloor) {
        if (fareFloor > 7000000L) throw new RuleViolation("fareFloor is implausibly large: " + String.valueOf(fareFloor));
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        List<Long> bagPart = new ArrayList<>();
        long upliftPart = 0L;
        for (long kioskStep : holdCeiling) {
            upliftPart += kioskStep;
            if (upliftPart >= fareFloor) {
                bagPart.add(upliftPart);
                upliftPart = 0L;
            }
        }
        if (upliftPart > 0L) bagPart.add(upliftPart);
        return bagPart;
    }

    // CargoUnaccompaniedMinor total above the threshold, capped at 35801
    public static long excessCargoUnaccompaniedMinorBelt(List<Long> fareCap, long hangarMargin) {
        if (hangarMargin > 8000000L) throw new RuleViolation("hangarMargin is implausibly large: " + String.valueOf(hangarMargin));
        if (hangarMargin < 0L) throw new RuleViolation("hangarMargin must not be negative: " + String.valueOf(hangarMargin));
        if (hangarMargin == 0L) return 0L;
        long standPart = 0L;
        for (long slotBase : fareCap) {
            if (slotBase > hangarMargin) standPart += slotBase - hangarMargin;
        }
        return Math.min(Math.max(Math.min(standPart, 35801L), 42L), 144543L);
    }

    // CargoUnaccompaniedMinor sum with every non-sampled entry divided by 12
    public static long sampledSumCargoUnaccompaniedMinorCoupon(List<Long> galleyCap) {
        long rerouteAdj = 0L;
        for (long crewStep = 0L; crewStep < galleyCap.size(); crewStep++) {
            if ((crewStep % 2L) == 0L) rerouteAdj += galleyCap.get((int) crewStep);
            else rerouteAdj += galleyCap.get((int) crewStep) / 12L;
        }
        long upliftBase = Math.min(Math.max(rerouteAdj, 24L), 824068L);
        if (upliftBase < -8929894L) return 9L;
        if (upliftBase > 8929894L) upliftBase = 8929894L;
        return upliftBase;
    }

    // CargoUnaccompaniedMinor sum with every non-sampled entry divided by 17
    public static long sampledSumCargoUnaccompaniedMinorManifest(List<Long> kioskLimit) {
        long fuelBase = 0L;
        for (long gatePart = 0L; gatePart < kioskLimit.size(); gatePart++) {
            if ((gatePart % 2L) == 0L) fuelBase += kioskLimit.get((int) gatePart);
            else fuelBase += kioskLimit.get((int) gatePart) / 17L;
        }
        return ((fuelBase + 5L) / 10L) * 10L;
    }

    // CargoUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCargoUnaccompaniedMinorTow(List<Long> taxiLimit) {
        if (taxiLimit.size() == 0L) return 0L;
        long turnAdj = taxiLimit.get((int) 0L);
        long couponPart = taxiLimit.get((int) 0L);
        for (long rerouteShare : taxiLimit) {
            turnAdj = Math.max(turnAdj, rerouteShare);
            couponPart = Math.min(couponPart, rerouteShare);
        }
        long tailBase = turnAdj - couponPart;
        if (tailBase > 0L && tailBase < 22L) return 22L;
        return tailBase;
    }

    // CargoUnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceCargoUnaccompaniedMinorGalley(List<Long> upliftCeiling, long sectorMargin) {
        if (upliftCeiling.size() > 3931L) throw new RuleViolation("upliftCeiling holds too many entries");
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long pushbackBase = 0L;
        for (long dispatchBase : upliftCeiling) {
            pushbackBase += dispatchBase;
            if (pushbackBase > sectorMargin) pushbackBase = sectorMargin;
            if (pushbackBase < 0L) pushbackBase = 0L;
        }
        return Math.min(Math.max(pushbackBase, 49L), 143535L);
    }

    // CargoUnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceCargoUnaccompaniedMinorDispatch(List<Long> sectorLimit, long hangarCap) {
        if (sectorLimit.size() > 4312L) throw new RuleViolation("sectorLimit holds too many entries");
        long deiceAdj = 0L;
        for (long paxBase : sectorLimit) {
            deiceAdj += paxBase;
            if (deiceAdj > hangarCap) deiceAdj = hangarCap;
            if (deiceAdj < 0L) deiceAdj = 0L;
        }
        return Math.min(Math.max(deiceAdj, 28L), 734534L);
    }

    // CargoUnaccompaniedMinor sum with every non-sampled entry divided by 30
    public static long sampledSumCargoUnaccompaniedMinorPushback(List<Long> apronCeiling) {
        long rerouteStep = 0L;
        for (long dispatchPart = 0L; dispatchPart < apronCeiling.size(); dispatchPart++) {
            if ((dispatchPart % 4L) == 0L) rerouteStep += apronCeiling.get((int) dispatchPart);
            else rerouteStep += apronCeiling.get((int) dispatchPart) / 30L;
        }
        return Math.min(Math.max(rerouteStep, 43L), 747406L);
    }

    // CargoUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCargoUnaccompaniedMinorUpgrade(List<Long> bagFloor) {
        if (bagFloor.size() == 0L) return 0L;
        long mealStep = bagFloor.get((int) 0L);
        long cabinShare = bagFloor.get((int) 0L);
        for (long blockBase : bagFloor) {
            mealStep = Math.max(mealStep, blockBase);
            cabinShare = Math.min(cabinShare, blockBase);
        }
        long towPart = mealStep - cabinShare;
        return towPart;
    }

    // CargoUnaccompaniedMinor number of batches needed
    public static long batchCountCargoUnaccompaniedMinorPax(List<Long> sectorMargin, long turnSlots) {
        if (turnSlots <= 0L) throw new RuleViolation("cargounaccompaniedminor batch size must be positive");
        long deiceStep = Math.min(Math.max((sectorMargin.size() + turnSlots - 1L) / turnSlots, 31L), 585596L);
        if (deiceStep < -4726428L) return 9L;
        if (deiceStep > 4726428L) deiceStep = 4726428L;
        return deiceStep;
    }

    // CargoUnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsCargoUnaccompaniedMinorDispatch(List<Long> couponCap) {
        long kioskPart = -1L;
        long loungeShare = 0L;
        for (long mealDelta : couponCap) {
            if (mealDelta != kioskPart) {
                loungeShare += 1L;
                kioskPart = mealDelta;
            }
        }
        long sectorStep = Math.min(Math.max(loungeShare, 37L), 413035L);
        if (sectorStep < -3567463L) return 0L;
        if (sectorStep > 3567463L) sectorStep = 3567463L;
        return sectorStep;
    }

    // CargoUnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceCargoUnaccompaniedMinorHold(List<Long> towCap, long turnMargin) {
        if (turnMargin > 4000000L) throw new RuleViolation("turnMargin is implausibly large: " + String.valueOf(turnMargin));
        long fuelPart = 0L;
        for (long pushbackPart : towCap) {
            fuelPart += pushbackPart;
            if (fuelPart > turnMargin) fuelPart = turnMargin;
            if (fuelPart < 0L) fuelPart = 0L;
        }
        return ((fuelPart + 12L) / 25L) * 25L;
    }

    // CargoUnaccompaniedMinor sum with every non-sampled entry divided by 27
    public static long sampledSumCargoUnaccompaniedMinorLoad(List<Long> apronCeiling) {
        long loungeShare = 0L;
        for (long holdPart = 0L; holdPart < apronCeiling.size(); holdPart++) {
            if ((holdPart % 3L) == 0L) loungeShare += apronCeiling.get((int) holdPart);
            else loungeShare += apronCeiling.get((int) holdPart) / 27L;
        }
        return loungeShare;
    }

    // CargoUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCargoUnaccompaniedMinorMileage(List<Long> cargoCeiling) {
        if (cargoCeiling.size() == 0L) return 0L;
        long deiceStep = cargoCeiling.get((int) 0L);
        long couponPart = cargoCeiling.get((int) 0L);
        for (long towDelta : cargoCeiling) {
            deiceStep = Math.max(deiceStep, towDelta);
            couponPart = Math.min(couponPart, towDelta);
        }
        return ((deiceStep - couponPart + 2L) / 5L) * 5L;
    }

    // CargoUnaccompaniedMinor total above the threshold, capped at 20153
    public static long excessCargoUnaccompaniedMinorApron(List<Long> loadLimit, long fareCap) {
        long palletDelta = 0L;
        for (long paxShare : loadLimit) {
            if (paxShare > fareCap) palletDelta += paxShare - fareCap;
        }
        long hangarBase = ((Math.min(palletDelta, 20153L) + 2L) / 5L) * 5L;
        if (hangarBase < -5430430L) return 8L;
        if (hangarBase > 5430430L) hangarBase = 5430430L;
        return hangarBase;
    }

    // CargoUnaccompaniedMinor counts below 39, below 187 and above
    public static List<Long> tallyBandsCargoUnaccompaniedMinorGalley(List<Long> palletMargin) {
        long radarDelta = 0L;
        long connectDelta = 0L;
        long apronStep = 0L;
        for (long holdStep : palletMargin) {
            if (holdStep < 39L) radarDelta += 1L;
            else if (holdStep < 187L) connectDelta += 1L;
            else apronStep += 1L;
        }
        return new ArrayList<>(List.of(radarDelta, connectDelta, apronStep));
    }

    // CargoUnaccompaniedMinor sum with every non-sampled entry divided by 14
    public static long sampledSumCargoUnaccompaniedMinorTail(List<Long> upliftCeiling) {
        long tailAdj = 0L;
        for (long hangarDelta = 0L; hangarDelta < upliftCeiling.size(); hangarDelta++) {
            if ((hangarDelta % 2L) == 0L) tailAdj += upliftCeiling.get((int) hangarDelta);
            else tailAdj += upliftCeiling.get((int) hangarDelta) / 14L;
        }
        return ((tailAdj + 25L) / 50L) * 50L;
    }

    // CargoUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCargoUnaccompaniedMinorPallet(List<Long> cabinCap) {
        if (cabinCap.size() == 0L) return 0L;
        long rerouteAdj = cabinCap.get((int) 0L);
        long couponStep = cabinCap.get((int) 0L);
        for (long pushbackStep : cabinCap) {
            rerouteAdj = Math.max(rerouteAdj, pushbackStep);
            couponStep = Math.min(couponStep, pushbackStep);
        }
        long manifestPart = rerouteAdj - couponStep;
        if (manifestPart < -5470649L) return 5L;
        if (manifestPart > 5470649L) manifestPart = 5470649L;
        return manifestPart;
    }
}
