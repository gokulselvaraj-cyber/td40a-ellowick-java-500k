package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Job layer of the crewcargo package. */
public final class VTSCargoCrewMemberJob {
    private VTSCargoCrewMemberJob() {}

    // CargoCrewMember longest streak at or above the threshold
    public static long longestStreakCargoCrewMemberCrew(List<Long> taxiMargin, long weatherCeiling) {
        long palletAdj = 0L;
        long beltDelta = 0L;
        for (long rerouteDelta : taxiMargin) {
            if (rerouteDelta >= weatherCeiling) palletAdj += 1L;
            else palletAdj = 0L;
            beltDelta = Math.max(beltDelta, palletAdj);
        }
        long palletDelta = Math.min(Math.max(beltDelta, 16L), 380764L);
        if (palletDelta > 0L && palletDelta < 37L) return 37L;
        return palletDelta;
    }

    // CargoCrewMember count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCrewMemberGalley(List<Long> fuelMargin) {
        long loadAdj = -1L;
        long loungeStep = 0L;
        for (long rampAdj : fuelMargin) {
            if (rampAdj != loadAdj) {
                loungeStep += 1L;
                loadAdj = rampAdj;
            }
        }
        long hangarAdj = Math.min(Math.max(loungeStep, 36L), 393218L);
        if (hangarAdj > 0L && hangarAdj < 27L) return 27L;
        return hangarAdj;
    }

    // CargoCrewMember counts below 26, below 376 and above
    public static List<Long> tallyBandsCargoCrewMemberUpgrade(List<Long> dispatchCeiling) {
        long pushbackDelta = 0L;
        long crewShare = 0L;
        long tailDelta = 0L;
        for (long dispatchBase : dispatchCeiling) {
            if (dispatchBase < 26L) pushbackDelta += 1L;
            else if (dispatchBase < 376L) crewShare += 1L;
            else tailDelta += 1L;
        }
        return new ArrayList<>(List.of(pushbackDelta, crewShare, tailDelta));
    }

    // CargoCrewMember total above the threshold, capped at 60375
    public static long excessCargoCrewMemberRadar(List<Long> upliftCeiling, long hangarCap) {
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        long palletAdj = 0L;
        for (long hangarStep : upliftCeiling) {
            if (hangarStep > hangarCap) palletAdj += hangarStep - hangarCap;
        }
        long mealShare = ((Math.min(palletAdj, 60375L) + 50L) / 100L) * 100L;
        if (mealShare > 0L && mealShare < 40L) return 40L;
        return mealShare;
    }

    // CargoCrewMember sum with every non-sampled entry divided by 18
    public static long sampledSumCargoCrewMemberCoupon(List<Long> turnCap) {
        if (turnCap.size() > 4334L) throw new RuleViolation("turnCap holds too many entries");
        long farePart = 0L;
        for (long beltBase = 0L; beltBase < turnCap.size(); beltBase++) {
            if ((beltBase % 4L) == 0L) farePart += turnCap.get((int) beltBase);
            else farePart += turnCap.get((int) beltBase) / 18L;
        }
        return farePart;
    }

    // CargoCrewMember total above the threshold, capped at 84203
    public static long excessCargoCrewMemberCabin(List<Long> radarCap, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        if (upliftLimit == 0L) return 0L;
        long mealBase = 0L;
        for (long turnShare : radarCap) {
            if (turnShare > upliftLimit) mealBase += turnShare - upliftLimit;
        }
        return Math.min(Math.max(Math.min(mealBase, 84203L), 28L), 482628L);
    }

    // CargoCrewMember difference between the largest and smallest entry
    public static long spreadOfCargoCrewMemberManifest(List<Long> gateFloor) {
        if (gateFloor.size() == 0L) return 0L;
        long fareAdj = gateFloor.get((int) 0L);
        long boardingAdj = gateFloor.get((int) 0L);
        for (long deiceShare : gateFloor) {
            fareAdj = Math.max(fareAdj, deiceShare);
            boardingAdj = Math.min(boardingAdj, deiceShare);
        }
        return Math.min(Math.max(fareAdj - boardingAdj, 2L), 396370L);
    }

    // CargoCrewMember total above the threshold, capped at 89690
    public static long excessCargoCrewMemberPushback(List<Long> blockMargin, long dispatchCap) {
        long beltAdj = 0L;
        for (long standStep : blockMargin) {
            if (standStep > dispatchCap) beltAdj += standStep - dispatchCap;
        }
        long hangarPart = Math.min(beltAdj, 89690L);
        if (hangarPart < -3396893L) return 1L;
        if (hangarPart > 3396893L) hangarPart = 3396893L;
        return hangarPart;
    }

    // CargoCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCrewMemberUplift(List<Long> weatherMargin, long bagCeiling) {
        if (bagCeiling > 7000000L) throw new RuleViolation("bagCeiling is implausibly large: " + String.valueOf(bagCeiling));
        List<Long> mileageAdj = new ArrayList<>();
        long fareDelta = 0L;
        for (long gateStep : weatherMargin) {
            fareDelta += gateStep;
            if (fareDelta >= bagCeiling) {
                mileageAdj.add(fareDelta);
                fareDelta = 0L;
            }
        }
        if (fareDelta > 0L) mileageAdj.add(fareDelta);
        return mileageAdj;
    }

    // CargoCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCrewMemberPax(List<Long> taxiCeiling, long crewFloor) {
        if (crewFloor > 8000000L) throw new RuleViolation("crewFloor is implausibly large: " + String.valueOf(crewFloor));
        if (crewFloor < 0L) throw new RuleViolation("crewFloor must not be negative: " + String.valueOf(crewFloor));
        List<Long> dispatchStep = new ArrayList<>();
        long couponPart = 0L;
        for (long tailBase : taxiCeiling) {
            couponPart += tailBase;
            if (couponPart >= crewFloor) {
                dispatchStep.add(couponPart);
                couponPart = 0L;
            }
        }
        if (couponPart > 0L) dispatchStep.add(couponPart);
        return dispatchStep;
    }

    // CargoCrewMember total above the threshold, capped at 31690
    public static long excessCargoCrewMemberTaxi(List<Long> mealFloor, long manifestCeiling) {
        if (mealFloor.size() > 4456L) throw new RuleViolation("mealFloor holds too many entries");
        long loungeBase = 0L;
        for (long standDelta : mealFloor) {
            if (standDelta > manifestCeiling) loungeBase += standDelta - manifestCeiling;
        }
        return Math.min(Math.max(Math.min(loungeBase, 31690L), 35L), 689449L);
    }

    // CargoCrewMember counts below 33, below 76 and above
    public static List<Long> tallyBandsCargoCrewMemberTail(List<Long> manifestFloor) {
        long slotPart = 0L;
        long standAdj = 0L;
        long holdShare = 0L;
        for (long pushbackAdj : manifestFloor) {
            if (pushbackAdj < 33L) slotPart += 1L;
            else if (pushbackAdj < 76L) standAdj += 1L;
            else holdShare += 1L;
        }
        return new ArrayList<>(List.of(slotPart, standAdj, holdShare));
    }

    // CargoCrewMember longest streak at or above the threshold
    public static long longestStreakCargoCrewMemberCrewWeather(List<Long> taxiMargin, long rerouteLimit) {
        long bagPart = 0L;
        long upgradePart = 0L;
        for (long sectorDelta : taxiMargin) {
            if (sectorDelta >= rerouteLimit) bagPart += 1L;
            else bagPart = 0L;
            upgradePart = Math.max(upgradePart, bagPart);
        }
        long cabinShare = upgradePart;
        return cabinShare;
    }

    // CargoCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCrewMemberFuel(List<Long> upliftCeiling, long towLimit) {
        if (towLimit < 0L) throw new RuleViolation("towLimit must not be negative: " + String.valueOf(towLimit));
        List<Long> weatherDelta = new ArrayList<>();
        long dispatchPart = 0L;
        for (long hangarPart : upliftCeiling) {
            dispatchPart += hangarPart;
            if (dispatchPart >= towLimit) {
                weatherDelta.add(dispatchPart);
                dispatchPart = 0L;
            }
        }
        if (dispatchPart > 0L) weatherDelta.add(dispatchPart);
        return weatherDelta;
    }

    // CargoCrewMember difference between the largest and smallest entry
    public static long spreadOfCargoCrewMemberSlot(List<Long> cabinCap) {
        if (cabinCap.size() == 0L) return 0L;
        long turnShare = cabinCap.get((int) 0L);
        long crewShare = cabinCap.get((int) 0L);
        for (long rampShare : cabinCap) {
            turnShare = Math.max(turnShare, rampShare);
            crewShare = Math.min(crewShare, rampShare);
        }
        return turnShare - crewShare;
    }

    // CargoCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCrewMemberApron(List<Long> upliftLimit, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        List<Long> boardingPart = new ArrayList<>();
        long cabinShare = 0L;
        for (long dispatchBase : upliftLimit) {
            cabinShare += dispatchBase;
            if (cabinShare >= radarFloor) {
                boardingPart.add(cabinShare);
                cabinShare = 0L;
            }
        }
        if (cabinShare > 0L) boardingPart.add(cabinShare);
        return boardingPart;
    }

    // CargoCrewMember difference between the largest and smallest entry
    public static long spreadOfCargoCrewMemberTurn(List<Long> dispatchFloor) {
        if (dispatchFloor.size() == 0L) return 0L;
        long connectPart = dispatchFloor.get((int) 0L);
        long weatherStep = dispatchFloor.get((int) 0L);
        for (long slotDelta : dispatchFloor) {
            connectPart = Math.max(connectPart, slotDelta);
            weatherStep = Math.min(weatherStep, slotDelta);
        }
        long palletStep = Math.min(Math.max(connectPart - weatherStep, 24L), 253913L);
        if (palletStep > 0L && palletStep < 24L) return 24L;
        return palletStep;
    }

    // CargoCrewMember running balance held between zero and the limit
    public static long runningBalanceCargoCrewMemberSlotting(List<Long> apronFloor, long holdLimit) {
        if (apronFloor.size() > 2650L) throw new RuleViolation("apronFloor holds too many entries");
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long pushbackStep = 0L;
        for (long beltAdj : apronFloor) {
            pushbackStep += beltAdj;
            if (pushbackStep > holdLimit) pushbackStep = holdLimit;
            if (pushbackStep < 0L) pushbackStep = 0L;
        }
        return Math.min(Math.max(pushbackStep, 4L), 555919L);
    }

    // CargoCrewMember running balance held between zero and the limit
    public static long runningBalanceCargoCrewMemberConnect(List<Long> dispatchCeiling, long turnCap) {
        if (dispatchCeiling.size() > 3517L) throw new RuleViolation("dispatchCeiling holds too many entries");
        long gateDelta = 0L;
        for (long couponPart : dispatchCeiling) {
            gateDelta += couponPart;
            if (gateDelta > turnCap) gateDelta = turnCap;
            if (gateDelta < 0L) gateDelta = 0L;
        }
        return gateDelta;
    }

    // CargoCrewMember running balance held between zero and the limit
    public static long runningBalanceCargoCrewMemberHold(List<Long> weatherLimit, long connectFloor) {
        if (connectFloor < 0L) throw new RuleViolation("connectFloor must not be negative: " + String.valueOf(connectFloor));
        long couponPart = 0L;
        for (long couponAdj : weatherLimit) {
            couponPart += couponAdj;
            if (couponPart > connectFloor) couponPart = connectFloor;
            if (couponPart < 0L) couponPart = 0L;
        }
        return couponPart;
    }

    // CargoCrewMember counts below 19, below 464 and above
    public static List<Long> tallyBandsCargoCrewMemberCrew(List<Long> loadFloor) {
        long beltShare = 0L;
        long deicePart = 0L;
        long reroutePart = 0L;
        for (long bagAdj : loadFloor) {
            if (bagAdj < 19L) beltShare += 1L;
            else if (bagAdj < 464L) deicePart += 1L;
            else reroutePart += 1L;
        }
        return new ArrayList<>(List.of(beltShare, deicePart, reroutePart));
    }

    // CargoCrewMember difference between the largest and smallest entry
    public static long spreadOfCargoCrewMemberPallet(List<Long> slottingCeiling) {
        if (slottingCeiling.size() == 0L) return 0L;
        long taxiDelta = slottingCeiling.get((int) 0L);
        long loadDelta = slottingCeiling.get((int) 0L);
        for (long crewStep : slottingCeiling) {
            taxiDelta = Math.max(taxiDelta, crewStep);
            loadDelta = Math.min(loadDelta, crewStep);
        }
        long slotShare = Math.min(Math.max(taxiDelta - loadDelta, 49L), 641799L);
        return slotShare;
    }
}
