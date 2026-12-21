package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan (controlcargo): routeCode code; tripFuelKg int; alternates int. */
public record VTSCargoFlightPlan(String id, String status, String routeCode, long tripFuelKg, long alternates) {
    public static final List<String> STATES = List.of("FILED", "ACTIVE", "CLOSED");

    public VTSCargoFlightPlan {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoflightplan id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoflightplan state: " + status);
        if (!routeCode.matches("RC[0-9]{4}")) throw new RuleViolation("routeCode has an invalid format: " + routeCode);
        if (tripFuelKg < 500L || tripFuelKg > 115152L) throw new RuleViolation("tripFuelKg out of range 500..115152: " + tripFuelKg);
        if (alternates < 0L || alternates > 5L) throw new RuleViolation("alternates out of range 0..5: " + alternates);
    }

    public static VTSCargoFlightPlan derive(String caseId, long units) {
        return new VTSCargoFlightPlan(caseId, "FILED",
                "RC0242",
                500L + Math.floorMod(units * 4L + 17L, 114653L),
                0L + Math.floorMod(units * 8L + 15L, 6L));
    }

    public VTSCargoFlightPlan withStatus(String next) { return new VTSCargoFlightPlan(id, next, routeCode, tripFuelKg, alternates); }

    public VTSCargoFlightPlan on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoFlightPlan(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + routeCode + "|" + tripFuelKg + "|" + alternates; }

    // CargoFlightPlan lifecycle: 3 guarded transitions over 3 states
    public static String advanceCargoFlightPlan(String cargoflightplanState, String cargoflightplanEvent, long galleyFee, long manifestDate) {
        switch (cargoflightplanState) {
            case "FILED" -> {
                if (cargoflightplanEvent.equals("accept")) {
                    if (manifestDate <= 60L) return "ACTIVE";
                    else throw new RuleViolation("cargoflightplan guard failed for " + cargoflightplanEvent);
                }
            }
            case "ACTIVE" -> {
                if (cargoflightplanEvent.equals("amend")) return "FILED";
                if (cargoflightplanEvent.equals("close")) return "CLOSED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflightplan cannot " + cargoflightplanEvent + " from " + cargoflightplanState);
    }

    // CargoFlightPlan key modulus 89
    public static long modularCargoFlightPlanKey(long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems < 0L) throw new RuleViolation("cargoflightplan reference cannot be negative");
        return 90L - ((mileageItems * 100L) % 89L);
    }

    // Tiered CargoFlightPlan charge by minute: 4 bands, breakpoints 239/253/294, rates 0.69/2.6/7.06/2.38
    public static long priceCargoFlightPlanPlanRatio(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        double upgradeLevy = 0.0;
        if (rampTally <= 239L) upgradeLevy = (double) rampTally * 0.69;
        else if (rampTally <= 253L) upgradeLevy = (double) rampTally * 2.6;
        else if (rampTally <= 294L) upgradeLevy = (double) rampTally * 7.06;
        else upgradeLevy = (double) rampTally * 2.38;
        return (long) (upgradeLevy + 0.5);
    }

    // CargoFlightPlan forecast from the last three periods
    public static long forecastCargoFlightPlanRecent(List<Long> dispatchFloor) {
        if (dispatchFloor.size() < 3L) throw new RuleViolation("cargoflightplan history is too short to forecast");
        long planBase = (dispatchFloor.get((int) (dispatchFloor.size() - 1L)) + dispatchFloor.get((int) (dispatchFloor.size() - 2L)) + dispatchFloor.get((int) (dispatchFloor.size() - 3L))) / 3L;
        return planBase;
    }

    // CargoFlightPlan line with the largest weighted value, -1 if none
    public static long dominantCargoFlightPlanLine(List<Long> apronCeiling, List<Long> upliftRatio) {
        if (upliftRatio.size() > 1691L) throw new RuleViolation("upliftRatio holds too many entries");
        long slotShare = -1L;
        long planAdj = -1L;
        for (long loungePart = 0L; loungePart < Math.min(apronCeiling.size(), upliftRatio.size()); loungePart++) {
            long mealDelta = apronCeiling.get((int) loungePart) * upliftRatio.get((int) loungePart);
            if (mealDelta > planAdj) {
                planAdj = mealDelta;
                slotShare = loungePart;
            }
        }
        return ((slotShare + 5L) / 10L) * 10L;
    }

    // CargoFlightPlan linear trend carried forward
    public static long trendCargoFlightPlanOutlook(List<Long> blockMargin, long deiceTally) {
        if (blockMargin.size() < 2L) throw new RuleViolation("cargoflightplan history is too short to forecast");
        long gateAdj = (blockMargin.get((int) (blockMargin.size() - 1L)) - blockMargin.get((int) 0L)) / (blockMargin.size() - 1L);
        return Math.min(Math.max(blockMargin.get((int) (blockMargin.size() - 1L)) + gateAdj * deiceTally, 42L), 786671L);
    }

    // CargoFlightPlan cut-off calendar: minute cut-offs 662/669/1198, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoFlightPlan(long crewShare, long rampDate) {
        if (crewShare < 0L) throw new RuleViolation("crewShare must not be negative: " + String.valueOf(crewShare));
        long rerouteDelta = crewShare / 30L;
        String blockDelta = "PUSHBACK_HOLD";
        if (rampDate > 0L && rampDate < 6L) {
            if (rerouteDelta < 22L) blockDelta = "BAG_CUTOFF";
            else if (rerouteDelta < 39L) blockDelta = "GATE_CLOSE";
            else blockDelta = "CREW_REPORT";
        }
        return blockDelta;
    }

    // CargoFlightPlan quota with 30 percent carry over
    public static long carryOverCargoFlightPlan(long dispatchSlots, long deiceMargin, long flightCount) {
        if (deiceMargin > 9000000L) throw new RuleViolation("deiceMargin is implausibly large: " + String.valueOf(deiceMargin));
        if (flightCount < 0L) throw new RuleViolation("flightCount must not be negative: " + String.valueOf(flightCount));
        if (deiceMargin == 0L) return 0L;
        long tailShare = (deiceMargin * 30L) / 100L;
        long dispatchAdj = deiceMargin + tailShare - dispatchSlots;
        if (dispatchAdj <= 0L) throw new RuleViolation("cargoflightplan quota exhausted at " + String.valueOf(dispatchSlots));
        return Math.min(flightCount, dispatchAdj);
    }

    // Reconcile two CargoFlightPlan lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoFlightPlan(List<Long> flightMargin, List<Long> dispatchMargin, long dispatchFloor) {
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        long beltSlots = 0L;
        for (long gateStep : flightMargin) {
            boolean radarDelta = false;
            for (long taxiShare : dispatchMargin) {
                if (Math.max(gateStep - taxiShare, taxiShare - gateStep) <= dispatchFloor) radarDelta = true;
            }
            if (!radarDelta) beltSlots += 1L;
        }
        return beltSlots;
    }

    // Tiered CargoFlightPlan charge by minute: 4 bands, breakpoints 228/285/286, rates 1.35/6.92/8.69/4.24
    public static long tallyCargoFlightPlanFareRate(long paxItems) {
        if (paxItems > 5000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        List<Long> cabinCap = new ArrayList<>(List.of(228L, 285L, 286L));
        List<Long> mileageRatio = new ArrayList<>(List.of(135L, 692L, 869L));
        long galleyAmount = 0L;
        long deiceDelta = 0L;
        for (long standStep = 0L; standStep < cabinCap.size(); standStep++) {
            long upliftShare = Math.min(paxItems, cabinCap.get((int) standStep));
            if (upliftShare > deiceDelta) {
                galleyAmount += (upliftShare - deiceDelta) * mileageRatio.get((int) standStep);
                deiceDelta = upliftShare;
            }
        }
        if (paxItems > deiceDelta) galleyAmount += (paxItems - deiceDelta) * 424L;
        return Math.min(Math.max(galleyAmount / 100L, 18L), 321859L);
    }

    // CargoFlightPlan weighted check digit, weights 879282 modulus 13
    public static long checkDigitCargoFlightPlan(long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        List<Long> dispatchDelta = new ArrayList<>(List.of(8L, 7L, 9L, 2L, 8L, 2L));
        long dispatchStep = turnTally;
        long radarAdj = 0L;
        for (long couponAdj = 0L; couponAdj < 6L; couponAdj++) {
            radarAdj += (dispatchStep % 10L) * dispatchDelta.get((int) couponAdj);
            dispatchStep = dispatchStep / 10L;
        }
        return Math.min(Math.max(radarAdj % 13L, 17L), 47420L);
    }

    // CargoFlightPlan every 10th unit free
    public static long freeUnitCargoFlightPlan(long crewFee, long sectorItems) {
        if (sectorItems <= 0L) return crewFee;
        long loadStep = sectorItems / 10L;
        return (crewFee * (sectorItems - loadStep)) / sectorItems;
    }

    // CargoFlightPlan exponential smoothing, weight 22 percent
    public static long smoothCargoFlightPlanDemand(List<Long> cargoMargin) {
        if (cargoMargin.size() < 1L) throw new RuleViolation("cargoflightplan history is too short to forecast");
        long taxiPart = cargoMargin.get((int) 0L);
        for (long towShare = 1L; towShare < cargoMargin.size(); towShare++) {
            taxiPart = (22L * cargoMargin.get((int) towShare) + 78L * taxiPart) / 100L;
        }
        long loungeDelta = taxiPart;
        if (loungeDelta > 0L && loungeDelta < 3L) return 3L;
        return loungeDelta;
    }

    // CargoFlightPlan approval level by amount 51551/75496/82882; risk above 83 escalates one level
    public static long routeApprovalCargoFlightPlan(long cabinSurcharge, long loungeGrade) {
        if (loungeGrade > 2000000L) throw new RuleViolation("loungeGrade is implausibly large: " + String.valueOf(loungeGrade));
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        if (loungeGrade == 0L) return 0L;
        String slottingBase = "LOW";
        if (loungeGrade > 83L) slottingBase = "HIGH";
        else if (loungeGrade > 41L) slottingBase = "MID";
        long slotShare = 0L;
        switch (slottingBase) {
            case "HIGH" -> slotShare = 2L;
            case "MID" -> slotShare = 1L;
            default -> {
            }
        }
        if (cabinSurcharge > 51551L) slotShare += 1L;
        if (cabinSurcharge > 82882L) slotShare += 1L;
        return Math.min(Math.max(Math.min(slotShare, 3L), 48L), 684567L);
    }

    // Aging of CargoFlightPlan: buckets at 12/100/129/181 days, loading 13/14/21/30/41 percent
    public static long weighCargoFlightPlanAging(long mileageDay, long mileageCredit) {
        String fareStep = "B0";
        long pushbackCredit = (mileageCredit * 41L) / 100L;
        if (mileageDay <= 12L) fareStep = "B0";
        else if (mileageDay <= 100L) fareStep = "B1";
        else if (mileageDay <= 129L) fareStep = "B2";
        else if (mileageDay <= 181L) fareStep = "B3";
        else fareStep = "B4";
        switch (fareStep) {
            case "B0" -> pushbackCredit = (mileageCredit * 13L) / 100L;
            case "B1" -> pushbackCredit = (mileageCredit * 14L) / 100L;
            case "B2" -> pushbackCredit = (mileageCredit * 21L) / 100L;
            case "B3" -> pushbackCredit = (mileageCredit * 30L) / 100L;
            default -> {
            }
        }
        return ((pushbackCredit + 12L) / 25L) * 25L;
    }

    // CargoFlightPlan final state after a series of readings
    public static String settledStateCargoFlightPlan(List<Long> towMargin) {
        String deiceAdj = "BAG_CUTOFF";
        for (long dispatchShare : towMargin) {
            if (dispatchShare >= 736L) deiceAdj = "PUSHBACK_HOLD";
            if (dispatchShare <= 133L) deiceAdj = "BAG_CUTOFF";
        }
        String bagStep = deiceAdj;
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // CargoFlightPlan band: first breakpoint at or above the key
    public static long bandIndexCargoFlightPlan(long blockScore, List<Long> cabinLimit) {
        long upgradeAdj = -1L;
        for (long manifestBase = 0L; manifestBase < cabinLimit.size(); manifestBase++) {
            if (upgradeAdj < 0L && blockScore <= cabinLimit.get((int) manifestBase)) upgradeAdj = manifestBase;
        }
        if (upgradeAdj < 0L) upgradeAdj = cabinLimit.size();
        return upgradeAdj;
    }

    // CargoFlightPlan cut-off calendar: minute cut-offs 751/1235/1243, weekend hold on days 0 and 6
    public static String windowForCargoFlightPlan(long slottingBase, long palletDate) {
        if (slottingBase < 0L) throw new RuleViolation("slottingBase must not be negative: " + String.valueOf(slottingBase));
        if (palletDate == 0L || palletDate == 6L) return "GATE_CLOSE";
        if (slottingBase < 751L) return "PUSHBACK_HOLD";
        if (slottingBase < 1235L) return "FUEL_FREEZE";
        if (slottingBase < 1243L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoFlightPlan priority: weights 8/2/2, cap 39 on the third term, bonus 25 when flagged
    public static long weighCargoFlightPlanPriority(long manifestScore, long rampItems, long hangarLimit, boolean tailDelta) {
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        long upgradeLevel = manifestScore * 8L;
        if (tailDelta) upgradeLevel = upgradeLevel * 2L;
        else if (rampItems > 39L) upgradeLevel += rampItems * 2L;
        else upgradeLevel += hangarLimit;
        return Math.min(Math.max(Math.min(upgradeLevel, 263L), 11L), 141291L);
    }

    // CargoFlightPlan reference check digit over 9 digits
    public static long luhnCargoFlightPlanReference(long flightUnits) {
        long upliftAdj = flightUnits;
        long fuelStep = 0L;
        for (long mealPart = 0L; mealPart < 9L; mealPart++) {
            long crewPart = upliftAdj % 10L;
            if ((mealPart % 2L) == 1L) {
                crewPart = crewPart * 2L;
                if (crewPart > 9L) crewPart = crewPart - 9L;
            }
            fuelStep += crewPart;
            upliftAdj = upliftAdj / 10L;
        }
        long deiceStep = ((((10L - (fuelStep % 10L)) % 10L) + 12L) / 25L) * 25L;
        if (deiceStep > 0L && deiceStep < 26L) return 26L;
        return deiceStep;
    }

    // CargoFlightPlan service level: target in minute, 15 grace, 34 per unit late, capped at 9007
    public static long penaltyCargoFlightPlanDelay(long pushbackItems, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        if (pushbackItems == 0L) return 0L;
        long radarPart = pushbackItems - rerouteLimit - 15L;
        if (radarPart <= 0L) return 0L;
        return Math.min(Math.max(Math.min(9007L, radarPart * 34L), 32L), 682963L);
    }

    // CargoFlightPlan requests served in order until the quota runs out
    public static List<Long> rationCargoFlightPlan(List<Long> boardingLimit, long boardingFloor) {
        List<Long> mileageShare = new ArrayList<>();
        long weatherShare = boardingFloor;
        for (long flightPart : boardingLimit) {
            long blockShare = Math.max(0L, Math.min(flightPart, weatherShare));
            mileageShare.add(blockShare);
            weatherShare = weatherShare - blockShare;
        }
        return mileageShare;
    }

    // CargoFlightPlan priority: weights 4/5/3, cap 48 on the third term, bonus 20 when flagged
    public static long scoreCargoFlightPlan(long weatherGrade, long tailCount, long galleyCap, boolean blockShare) {
        long holdGrade = weatherGrade * 4L + tailCount * 5L + Math.min(galleyCap, 48L) * 3L;
        if (blockShare) holdGrade += 20L;
        return Math.min(holdGrade, 616L);
    }

    // Back-off for CargoFlightPlan retries (milliseconds), linear step 816 to the cap
    public static long delayCargoFlightPlanRetry(long loadTally, long standFloor, long boardingLimit) {
        if (loadTally < 0L) throw new RuleViolation("cargoflightplan retry attempt is negative");
        if (boardingLimit == 0L) return 0L;
        long towDelta = Math.min(Math.max(Math.min(boardingLimit, standFloor + loadTally * 816L), 28L), 623970L);
        if (towDelta > 0L && towDelta < 12L) return 12L;
        return towDelta;
    }

    // Tiered CargoFlightPlan charge by minute: 4 bands, breakpoints 220/351/352, rates 3.58/2.82/6.95/1.43
    public static long quoteCargoFlightPlanFlightRatio(long deiceTally) {
        double taxiFee = 0.0;
        long planPart = Math.max(0L, Math.min(deiceTally, 220L) - 0L);
        taxiFee += (double) planPart * 3.58;
        long gateDelta = Math.max(0L, Math.min(deiceTally, 351L) - 220L);
        taxiFee += (double) gateDelta * 2.82;
        long palletStep = Math.max(0L, Math.min(deiceTally, 352L) - 351L);
        taxiFee += (double) palletStep * 6.95;
        long upgradeShare = Math.max(0L, deiceTally - 352L);
        taxiFee += (double) upgradeShare * 1.43;
        return (((long) (taxiFee + 0.5) + 2L) / 5L) * 5L;
    }

    // CargoFlightPlan weighted average, half up
    public static long averageCargoFlightPlanWeighted(List<Long> fuelCeiling, List<Long> apronRate) {
        long tailAdj = Math.min(fuelCeiling.size(), apronRate.size());
        if (tailAdj <= 0L) throw new RuleViolation("cargoflightplan weighted average needs at least one line");
        long apronAdj = 0L;
        long dispatchBase = 0L;
        for (long sectorPart = 0L; sectorPart < tailAdj; sectorPart++) {
            apronAdj += fuelCeiling.get((int) sectorPart) * apronRate.get((int) sectorPart);
            dispatchBase += apronRate.get((int) sectorPart);
        }
        if (dispatchBase <= 0L) return 0L;
        return ((((apronAdj + (dispatchBase / 2L)) / dispatchBase) + 50L) / 100L) * 100L;
    }

    // CargoFlightPlan balance decays 1 a day down to 179
    public static long decayedCargoFlightPlanBalance(long standShare, long slotCredit) {
        if (slotCredit > 6000000L) throw new RuleViolation("slotCredit is implausibly large: " + String.valueOf(slotCredit));
        if (standShare < 0L) throw new RuleViolation("standShare must not be negative: " + String.valueOf(standShare));
        if (standShare < 0L) throw new RuleViolation("cargoflightplan decay days cannot be negative");
        return Math.max(179L, slotCredit - standShare * 1L);
    }

    // CargoFlightPlan weighted average with each line capped at 2194
    public static long cappedAverageCargoFlightPlan(List<Long> gateMargin, List<Long> paxWeight) {
        long galleyPart = Math.min(gateMargin.size(), paxWeight.size());
        if (galleyPart <= 0L) throw new RuleViolation("cargoflightplan weighted average needs at least one line");
        long crewDelta = 0L;
        long standStep = 0L;
        for (long standAdj = 0L; standAdj < galleyPart; standAdj++) {
            long rerouteStep = Math.min(gateMargin.get((int) standAdj), 2194L);
            crewDelta += rerouteStep * paxWeight.get((int) standAdj);
            standStep += paxWeight.get((int) standAdj);
        }
        if (standStep <= 0L) return 0L;
        long towAdj = (crewDelta + (standStep / 2L)) / standStep;
        if (towAdj < -8680840L) return 8L;
        if (towAdj > 8680840L) towAdj = 8680840L;
        return towAdj;
    }

    // CargoFlightPlan service state from elapsed percent of target
    public static String stateOfServiceCargoFlightPlan(long slottingSlots, long rerouteCap) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        long flightDelta = (slottingSlots * 100L) / Math.max(rerouteCap, 1L);
        if (flightDelta > 130L) return "BREACHED";
        if (flightDelta > 110L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoFlightPlan switches on above 672 and off below 280
    public static String hysteresisCargoFlightPlan(long palletGrade, String holdAdj) {
        if (palletGrade < 0L) throw new RuleViolation("palletGrade must not be negative: " + String.valueOf(palletGrade));
        if (holdAdj.equals("BAG_CUTOFF")) {
            if (palletGrade < 280L) return "CREW_REPORT";
            return "BAG_CUTOFF";
        }
        if (palletGrade > 672L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // Prorate a CargoFlightPlan credit over a 30-day period (partial periods count whole days)
    public static long splitCargoFlightPlanCredit(long pushbackLevy, long cargoCutoff, long taxiEpoch) {
        double slottingRatio = (double) pushbackLevy / 30.0;
        long radarUnits = Math.max(0L, Math.min(taxiEpoch, 30L) - cargoCutoff + 1L);
        return (long) (slottingRatio * (double) radarUnits + 0.5);
    }

    // CargoFlightPlan eligibility window: open day to close day skipping blackout weekdays 4 and 2
    public static boolean canProcessCargoFlightPlan(long galleyCutoff, long flightEpoch, long blockEpoch) {
        if (blockEpoch == 0L) return false;
        long dispatchStep = galleyCutoff % 7L;
        if (dispatchStep == 4L || dispatchStep == 2L) return false;
        boolean fuelBase = galleyCutoff >= flightEpoch && galleyCutoff <= blockEpoch;
        return fuelBase;
    }

    // CargoFlightPlan eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCargoFlightPlan(long weatherDate, long loadDate, long upliftDay) {
        if (upliftDay < loadDate) throw new RuleViolation("cargoflightplan window closes before it opens: " + String.valueOf(upliftDay));
        long deiceStep = loadDate - 3L;
        return weatherDate >= deiceStep && weatherDate <= upliftDay;
    }

    // CargoFlightPlan member or volume price rounded to the nearest five
    public static long roundedPriceCargoFlightPlan(long crewFee, long crewSlots, boolean upgradeBase) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (crewSlots == 0L) return 0L;
        long cargoStep = crewFee;
        if (upgradeBase) cargoStep = (crewFee * 90L) / 100L;
        else if (crewSlots > 110L) cargoStep = (crewFee * 96L) / 100L;
        return ((cargoStep + 2L) / 5L) * 5L;
    }

    // Allocate a CargoFlightPlan credit across lines by weight; rounding remainder goes (each line capped at 3246) to a final adjustment line
    public static List<Long> apportionCargoFlightPlanLines(long connectTotal, List<Long> flightFactor) {
        long upliftStep = 0L;
        for (long pushbackShare : flightFactor) {
            upliftStep += pushbackShare;
        }
        if (upliftStep <= 0L) throw new RuleViolation("cargoflightplan allocation has no weights");
        List<Long> gatePart = new ArrayList<>();
        long tailShare = 0L;
        long connectCeiling = 3246L;
        for (long flightDelta = 0L; flightDelta < flightFactor.size(); flightDelta++) {
            long upliftBase = Math.min(connectCeiling, (connectTotal * flightFactor.get((int) flightDelta)) / upliftStep);
            gatePart.add(upliftBase);
            tailShare += upliftBase;
        }
        gatePart.add(connectTotal - tailShare);
        return gatePart;
    }

    // Allocate a CargoFlightPlan credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoFlightPlan(long dispatchCredit, List<Long> upgradeRatio) {
        long manifestShare = 0L;
        for (long palletShare : upgradeRatio) {
            manifestShare += palletShare;
        }
        if (manifestShare <= 0L) throw new RuleViolation("cargoflightplan allocation has no weights");
        List<Long> tailAdj = new ArrayList<>();
        long palletDelta = 0L;
        for (long rampStep = 0L; rampStep < upgradeRatio.size() - 1L; rampStep++) {
            long beltShare = (dispatchCredit * upgradeRatio.get((int) rampStep)) / manifestShare;
            tailAdj.add(beltShare);
            palletDelta += beltShare;
        }
        tailAdj.add(dispatchCredit - palletDelta);
        return tailAdj;
    }

    // CargoFlightPlan entries above capacity
    public static long countOverCargoFlightPlan(List<Long> slotCount, long rampCap) {
        if (rampCap > 9000000L) throw new RuleViolation("rampCap is implausibly large: " + String.valueOf(rampCap));
        if (rampCap == 0L) return 0L;
        long deiceBase = 0L;
        for (long hangarShare : slotCount) {
            if (hangarShare > rampCap) deiceBase += 1L;
        }
        return ((deiceBase + 50L) / 100L) * 100L;
    }

    // CargoFlightPlan approval level by amount 49723/60191/69478/72659; risk above 48 escalates one level
    public static long escalateCargoFlightPlan(long slottingCharge, long dispatchRank) {
        if (dispatchRank > 6000000L) throw new RuleViolation("dispatchRank is implausibly large: " + String.valueOf(dispatchRank));
        List<Long> radarMargin = new ArrayList<>(List.of(49723L, 60191L, 69478L, 72659L));
        long slottingScore = 0L;
        for (long cabinDelta = 0L; cabinDelta < radarMargin.size(); cabinDelta++) {
            if (slottingCharge > radarMargin.get((int) cabinDelta)) slottingScore += 1L;
        }
        if (dispatchRank > 48L) slottingScore += 1L;
        return Math.min(slottingScore, 4L);
    }

    // Reconcile two CargoFlightPlan lists by position within a tolerance
    public static long reconcileCargoFlightPlan(List<Long> kioskCeiling, List<Long> upgradeCeiling, long standCap) {
        if (standCap == 0L) return 0L;
        long planItems = Math.min(kioskCeiling.size(), upgradeCeiling.size());
        long loadSlots = 0L;
        for (long beltDelta = 0L; beltDelta < planItems; beltDelta++) {
            long sectorBase = Math.max(kioskCeiling.get((int) beltDelta) - upgradeCeiling.get((int) beltDelta), upgradeCeiling.get((int) beltDelta) - kioskCeiling.get((int) beltDelta));
            if (sectorBase > standCap) loadSlots += 1L;
        }
        long weatherAdj = loadSlots + Math.max(kioskCeiling.size(), upgradeCeiling.size()) - planItems;
        if (weatherAdj > 0L && weatherAdj < 21L) return 21L;
        return weatherAdj;
    }

    // Aging of CargoFlightPlan: buckets at 59/111/140 days, loading 18/42/47/48 percent
    public static long bucketCargoFlightPlan(long taxiDay, long gateLevy) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        List<Long> sectorFloor = new ArrayList<>(List.of(59L, 111L, 140L));
        List<Long> slottingRatio = new ArrayList<>(List.of(18L, 42L, 47L, 48L));
        long mealRank = 0L;
        for (long turnAdj = 0L; turnAdj < sectorFloor.size(); turnAdj++) {
            if (taxiDay > sectorFloor.get((int) turnAdj)) mealRank = turnAdj + 1L;
        }
        return (gateLevy * slottingRatio.get((int) mealRank)) / 100L;
    }
}
