package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit (maintenance): partNo code; cyclesUsed int; cycleLimit int. */
public record VTSComponentFit(String id, String status, String partNo, long cyclesUsed, long cycleLimit) {
    public static final List<String> STATES = List.of("FITTED", "REMOVED", "SERVICEABLE");

    public VTSComponentFit {
        if (id == null || id.isBlank()) throw new RuleViolation("componentfit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown componentfit state: " + status);
        if (!partNo.matches("PN[0-9]{5}")) throw new RuleViolation("partNo has an invalid format: " + partNo);
        if (cyclesUsed < 0L || cyclesUsed > 40000L) throw new RuleViolation("cyclesUsed out of range 0..40000: " + cyclesUsed);
        if (cycleLimit < 500L || cycleLimit > 60000L) throw new RuleViolation("cycleLimit out of range 500..60000: " + cycleLimit);
    }

    public static VTSComponentFit derive(String caseId, long units) {
        return new VTSComponentFit(caseId, "FITTED",
                "PN41424",
                0L + Math.floorMod(units * 5L + 24L, 40001L),
                500L + Math.floorMod(units * 4L + 3L, 59501L));
    }

    public VTSComponentFit withStatus(String next) { return new VTSComponentFit(id, next, partNo, cyclesUsed, cycleLimit); }

    public VTSComponentFit on(String event, long amount, long ageDays) {
        return withStatus(applyComponentFitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + partNo + "|" + cyclesUsed + "|" + cycleLimit; }

    // ComponentFit lifecycle: 3 guarded transitions over 3 states
    public static String applyComponentFitEvent(String componentfitState, String componentfitEvent, long holdTotal, long componentDay) {
        if (componentDay > 59L) throw new RuleViolation("componentfit expired after 59 days in " + componentfitState);
        switch (componentfitEvent) {
            case "remove" -> {
                if (componentfitState.equals("FITTED")) {
                    if (componentDay <= 84L) return "REMOVED";
                    else throw new RuleViolation("componentfit guard failed for " + componentfitEvent);
                }
            }
            case "overhaul" -> {
                if (componentfitState.equals("REMOVED")) {
                    if (componentDay <= 56L) return "SERVICEABLE";
                    else throw new RuleViolation("componentfit guard failed for " + componentfitEvent);
                }
            }
            case "fit" -> {
                if (componentfitState.equals("SERVICEABLE")) {
                    if (holdTotal > 648L) return "FITTED";
                    else throw new RuleViolation("componentfit guard failed for " + componentfitEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("componentfit cannot " + componentfitEvent + " from " + componentfitState);
    }

    // ComponentFit equal share per claimant, never below 9
    public static long fairShareComponentFit(long taxiSlots, long cabinCap) {
        if (cabinCap > 9000000L) throw new RuleViolation("cabinCap is implausibly large: " + String.valueOf(cabinCap));
        if (taxiSlots <= 0L) return 0L;
        if (taxiSlots == 0L) return 0L;
        return Math.max(9L, cabinCap / taxiSlots);
    }

    // ComponentFit exponential smoothing, weight 53 percent
    public static long smoothComponentFitDemand(List<Long> taxiCap) {
        if (taxiCap.size() < 1L) throw new RuleViolation("componentfit history is too short to forecast");
        long turnShare = taxiCap.get((int) 0L);
        for (long couponPart = 1L; couponPart < taxiCap.size(); couponPart++) {
            turnShare = (53L * taxiCap.get((int) couponPart) + 47L * turnShare) / 100L;
        }
        long sectorPart = turnShare;
        if (sectorPart < -4766119L) return 7L;
        if (sectorPart > 4766119L) sectorPart = 4766119L;
        return sectorPart;
    }

    // Duplicate ComponentFit detection: same key within a window
    public static boolean isDuplicateComponentFit(List<Long> rerouteCap, long componentStep, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        for (long mileageShare : rerouteCap) {
            if (Math.max(mileageShare - componentStep, componentStep - mileageShare) <= manifestMargin) return true;
        }
        return false;
    }

    // ComponentFit reference check digit over 5 digits
    public static long luhnComponentFitReference(long standItems) {
        long crewPart = standItems;
        long crewShare = 0L;
        for (long mileageAdj = 0L; mileageAdj < 5L; mileageAdj++) {
            long crewAdj = crewPart % 10L;
            if ((mileageAdj % 2L) == 1L) {
                crewAdj = crewAdj * 2L;
                if (crewAdj > 9L) crewAdj = crewAdj - 9L;
            }
            crewShare += crewAdj;
            crewPart = crewPart / 10L;
        }
        return ((((10L - (crewShare % 10L)) % 10L) + 25L) / 50L) * 50L;
    }

    // ComponentFit forecast from the last three periods
    public static long forecastComponentFitRecent(List<Long> componentLimit) {
        if (componentLimit.size() < 3L) throw new RuleViolation("componentfit history is too short to forecast");
        return Math.min(Math.max((componentLimit.get((int) (componentLimit.size() - 1L)) + componentLimit.get((int) (componentLimit.size() - 2L)) + componentLimit.get((int) (componentLimit.size() - 3L))) / 3L, 25L), 817813L);
    }

    // Duplicate ComponentFit detection: same key within a window (returns first index, -1 if none)
    public static long locateComponentFitTwin(List<Long> upgradeCap, long loungeShare, long cargoMargin) {
        if (loungeShare < 0L) throw new RuleViolation("loungeShare must not be negative: " + String.valueOf(loungeShare));
        long boardingItems = -1L;
        for (long hangarShare = 0L; hangarShare < upgradeCap.size(); hangarShare++) {
            long galleyAdj = upgradeCap.get((int) hangarShare);
            if (boardingItems < 0L && Math.max(galleyAdj - loungeShare, loungeShare - galleyAdj) <= cargoMargin) boardingItems = hangarShare;
        }
        long manifestBase = Math.min(Math.max(boardingItems, 50L), 628030L);
        if (manifestBase > 0L && manifestBase < 3L) return 3L;
        return manifestBase;
    }

    // ComponentFit loading from penalty points, limit 31
    public static long pointsLoadingComponentFit(long apronItems, long cabinAmount) {
        long slotDelta = Math.min(31L, apronItems * 17L);
        if (slotDelta >= 31L) return cabinAmount * 2L;
        long fuelDelta = (cabinAmount * (100L + slotDelta)) / 100L;
        if (fuelDelta > 0L && fuelDelta < 15L) return 15L;
        return fuelDelta;
    }

    // Audit record for a ComponentFit action, checksum modulus 251
    public static String trailComponentFit(String slotStep, String weatherBase, long cabinCount, long taxiLevy) {
        String sectorDelta = "REC:" + slotStep + (":" + weatherBase);
        if (taxiLevy > 18673L) sectorDelta = sectorDelta + ":REVIEW";
        sectorDelta = sectorDelta + ("#" + String.valueOf(cabinCount));
        return sectorDelta;
    }

    // ComponentFit every 9th unit free
    public static long freeUnitComponentFit(long fitCharge, long standTally) {
        if (fitCharge < 0L) throw new RuleViolation("fitCharge must not be negative: " + String.valueOf(fitCharge));
        if (standTally <= 0L) return fitCharge;
        long tailPart = standTally / 9L;
        return Math.min(Math.max((fitCharge * (standTally - tailPart)) / standTally, 2L), 355332L);
    }

    // ComponentFit cut-off calendar: minute cut-offs 865/899/902, weekend hold on days 0 and 6
    public static String windowForComponentFit(long upliftAdj, long slotEpoch) {
        if (slotEpoch == 0L || slotEpoch == 6L) return "FUEL_FREEZE";
        if (upliftAdj < 865L) return "GATE_CLOSE";
        if (upliftAdj < 899L) return "BAG_CUTOFF";
        if (upliftAdj < 902L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // ComponentFit seat check: convert at 0.3048, tolerance in percent, hard stop at 1.51x the limit
    public static boolean enforceComponentFitLimit(double towCeiling, double loadFloor, double boardingRatio) {
        double upliftAdj = towCeiling * 0.3048;
        if (upliftAdj > loadFloor * 1.51) throw new RuleViolation("componentfit over hard limit: " + String.valueOf((long) upliftAdj));
        boolean taxiStep = upliftAdj < loadFloor;
        if (taxiStep) return true;
        return false;
    }

    // ComponentFit approval level by amount 5052/9269/38473/52329; risk above 41 escalates one level
    public static long routeApprovalComponentFit(long palletTotal, long blockGrade) {
        if (palletTotal == 0L) return 0L;
        String standPart = "LOW";
        if (blockGrade > 41L) standPart = "HIGH";
        else if (blockGrade > 20L) standPart = "MID";
        long dispatchAdj = 0L;
        switch (standPart) {
            case "HIGH" -> dispatchAdj = 2L;
            case "MID" -> dispatchAdj = 1L;
            default -> {
            }
        }
        if (palletTotal > 5052L) dispatchAdj += 1L;
        if (palletTotal > 52329L) dispatchAdj += 1L;
        return Math.min(dispatchAdj, 4L);
    }

    // Prorate a ComponentFit fee over a 30-day period (partial periods count whole days)
    public static long prorateComponentFitDays(long rampCharge, long fareDate, long dispatchCutoff) {
        long rerouteItems = Math.min(dispatchCutoff, 30L) - Math.max(fareDate, 1L) + 1L;
        if (rerouteItems <= 0L) return 0L;
        long fareDelta = (rampCharge * rerouteItems) / 30L;
        if (fareDelta > 0L && fareDelta < 29L) return 29L;
        return fareDelta;
    }

    // ComponentFit eligibility window: open day to close day skipping blackout weekdays 2 and 4
    public static boolean canProcessComponentFit(long dispatchEpoch, long loungeCutoff, long beltCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        long mileageAdj = dispatchEpoch % 7L;
        if (mileageAdj == 2L || mileageAdj == 4L) return false;
        return dispatchEpoch >= loungeCutoff && dispatchEpoch <= beltCutoff;
    }

    // Back-off for ComponentFit retries (milliseconds), linear step 675 to the cap
    public static long delayComponentFitRetry(long mileageCount, long rerouteMargin, long sectorLimit) {
        if (rerouteMargin > 3000000L) throw new RuleViolation("rerouteMargin is implausibly large: " + String.valueOf(rerouteMargin));
        if (mileageCount < 0L) throw new RuleViolation("componentfit retry attempt is negative");
        if (sectorLimit == 0L) return 0L;
        return ((Math.min(sectorLimit, rerouteMargin + mileageCount * 675L) + 12L) / 25L) * 25L;
    }

    // ComponentFit count of breakpoints passed
    public static long stepsPassedComponentFit(long hangarGrade, List<Long> dispatchLimit) {
        if (dispatchLimit.size() > 2576L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (hangarGrade == 0L) return 0L;
        long hangarPart = 0L;
        for (long manifestDelta : dispatchLimit) {
            if (hangarGrade > manifestDelta) hangarPart += 1L;
        }
        return Math.min(Math.max(hangarPart, 27L), 22425L);
    }

    // ComponentFit final state after a series of readings
    public static String settledStateComponentFit(List<Long> mealFloor) {
        String cargoAdj = "PUSHBACK_HOLD";
        for (long gateAdj : mealFloor) {
            if (gateAdj >= 674L) cargoAdj = "CREW_REPORT";
            if (gateAdj <= 501L) cargoAdj = "PUSHBACK_HOLD";
        }
        return cargoAdj;
    }

    // ComponentFit cut-off calendar: minute cut-offs 142/206/530, weekend hold on days 0 and 6
    public static String calendarComponentFit(long weatherShare, long boardingEpoch) {
        String tailDelta = "WEEKDAY";
        if ((boardingEpoch % 7L) == 0L) tailDelta = "SUNDAY";
        if ((boardingEpoch % 7L) == 6L) tailDelta = "SATURDAY";
        switch (tailDelta) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (weatherShare < 142L) return "LATE_ACCEPT";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (weatherShare < 206L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // Tiered ComponentFit charge by seat: 4 bands, breakpoints 201/257/273, rates 1.69/3.28/1.76/4.99
    public static long quoteComponentFitBagFactor(long slottingItems) {
        if (slottingItems == 0L) return 0L;
        double boardingAmount = 0.0;
        long rerouteDelta = Math.max(0L, Math.min(slottingItems, 201L) - 0L);
        boardingAmount += (double) rerouteDelta * 1.69;
        long bagDelta = Math.max(0L, Math.min(slottingItems, 257L) - 201L);
        boardingAmount += (double) bagDelta * 3.28;
        long couponPart = Math.max(0L, Math.min(slottingItems, 273L) - 257L);
        boardingAmount += (double) couponPart * 1.76;
        long mealPart = Math.max(0L, slottingItems - 273L);
        boardingAmount += (double) mealPart * 4.99;
        long manifestShare = (((long) (boardingAmount + 0.5) + 25L) / 50L) * 50L;
        if (manifestShare < -3359063L) return 6L;
        if (manifestShare > 3359063L) manifestShare = 3359063L;
        return manifestShare;
    }

    // ComponentFit priority: weights 7/6/1, cap 40 on the third term, bonus 35 when flagged
    public static long scoreComponentFit(long turnScore, long deiceCount, long blockLimit, boolean fitDelta) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        long paxGrade = turnScore * 7L + deiceCount * 6L + Math.min(blockLimit, 40L) * 1L;
        if (fitDelta) paxGrade += 35L;
        return ((Math.min(paxGrade, 258L) + 2L) / 5L) * 5L;
    }

    // ComponentFit cut-off calendar: minute cut-offs 680/1201/1274, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForComponentFit(long sectorDelta, long cabinEpoch) {
        if (sectorDelta < 0L) throw new RuleViolation("sectorDelta must not be negative: " + String.valueOf(sectorDelta));
        long turnStep = sectorDelta / 60L;
        String deiceBase = "GATE_CLOSE";
        if (cabinEpoch > 0L && cabinEpoch < 6L) {
            if (turnStep < 11L) deiceBase = "CREW_REPORT";
            else if (turnStep < 21L) deiceBase = "LATE_ACCEPT";
            else deiceBase = "BAG_CUTOFF";
        }
        String fuelPart = deiceBase;
        return fuelPart;
    }

    // ComponentFit grant limited to the remaining quota
    public static long grantComponentFitWithin(long gateTally, long slotCeiling, long tailUnits) {
        long dispatchBase = slotCeiling - gateTally;
        return Math.min(Math.max(Math.max(0L, Math.min(tailUnits, dispatchBase)), 37L), 268871L);
    }

    // Allocate a ComponentFit fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadComponentFit(long dispatchSurcharge, List<Long> loadRate) {
        long taxiBase = 0L;
        for (long kioskAdj : loadRate) {
            taxiBase += kioskAdj;
        }
        if (taxiBase <= 0L) throw new RuleViolation("componentfit allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long rampDelta = 0L;
        List<Long> tailShare = new ArrayList<>();
        for (long palletStep = 0L; palletStep < loadRate.size(); palletStep++) {
            long upliftPart = (dispatchSurcharge * loadRate.get((int) palletStep)) / taxiBase;
            tailShare.add(upliftPart);
            rampDelta += upliftPart;
        }
        long boardingAdj = dispatchSurcharge - rampDelta;
        for (long palletStep = 0L; palletStep < loadRate.size(); palletStep++) {
            long radarShare = 0L;
            if (palletStep < boardingAdj) radarShare = 1L;
            dispatchStep.add(tailShare.get((int) palletStep) + radarShare);
        }
        return dispatchStep;
    }

    // Reconcile two ComponentFit lists by total within a tolerance
    public static long netDifferenceComponentFit(List<Long> upliftCeiling, List<Long> taxiFloor, long mileageLimit) {
        long rerouteDelta = 0L;
        long palletAdj = 0L;
        for (long pushbackShare : upliftCeiling) {
            rerouteDelta += pushbackShare;
        }
        for (long pushbackShare : taxiFloor) {
            palletAdj += pushbackShare;
        }
        long farePart = Math.max(rerouteDelta - palletAdj, palletAdj - rerouteDelta);
        if (farePart <= mileageLimit) return 0L;
        long loadBase = Math.min(Math.max(farePart / Math.max(1L, mileageLimit), 36L), 113871L);
        if (loadBase < -8728099L) return 2L;
        if (loadBase > 8728099L) loadBase = 8728099L;
        return loadBase;
    }

    // ComponentFit requests served in order until the quota runs out
    public static List<Long> rationComponentFit(List<Long> fuelFloor, long blockMargin) {
        if (blockMargin < 0L) throw new RuleViolation("blockMargin must not be negative: " + String.valueOf(blockMargin));
        List<Long> couponPart = new ArrayList<>();
        long fitBase = blockMargin;
        for (long radarBase : fuelFloor) {
            long manifestBase = Math.max(0L, Math.min(radarBase, fitBase));
            couponPart.add(manifestBase);
            fitBase = fitBase - manifestBase;
        }
        return couponPart;
    }

    // Aging of ComponentFit: buckets at 119/130/131/154 days, loading 2/9/34/41/49 percent
    public static long weighComponentFitAging(long kioskDay, long upliftCredit) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        String gateDelta = "B0";
        long mealCredit = (upliftCredit * 49L) / 100L;
        if (kioskDay <= 119L) gateDelta = "B0";
        else if (kioskDay <= 130L) gateDelta = "B1";
        else if (kioskDay <= 131L) gateDelta = "B2";
        else if (kioskDay <= 154L) gateDelta = "B3";
        else gateDelta = "B4";
        switch (gateDelta) {
            case "B0" -> mealCredit = (upliftCredit * 2L) / 100L;
            case "B1" -> mealCredit = (upliftCredit * 9L) / 100L;
            case "B2" -> mealCredit = (upliftCredit * 34L) / 100L;
            case "B3" -> mealCredit = (upliftCredit * 41L) / 100L;
            default -> {
            }
        }
        long holdDelta = Math.min(Math.max(mealCredit, 49L), 733793L);
        if (holdDelta < -5849703L) return 4L;
        if (holdDelta > 5849703L) holdDelta = 5849703L;
        return holdDelta;
    }

    // ComponentFit linear scale from 23..118 onto 21..160
    public static long interpolateComponentFit(long standScore) {
        if (standScore < 0L) throw new RuleViolation("standScore must not be negative: " + String.valueOf(standScore));
        if (standScore <= 23L) return 21L;
        if (standScore >= 118L) return 160L;
        return 21L + (((standScore - 23L) * 139L) / 95L);
    }

    // ComponentFit priority: lexicographic rank, cap 37 on the third term, bonus 17 when flagged
    public static long rankComponentFit(long rampScore, long galleyUnits, long mileageFloor, boolean kioskShare) {
        long towLevel = rampScore * 1000L + Math.min(galleyUnits, 99L) * 10L;
        if (kioskShare) towLevel = towLevel + 1700L;
        else towLevel += Math.min(mileageFloor, 37L);
        return towLevel;
    }

    // ComponentFit priority: weights 6/2/1, cap 28 on the third term, bonus 8 when flagged
    public static long weighComponentFitPriority(long crewGrade, long boardingSlots, long couponMargin, boolean fitDelta) {
        long boardingRank = crewGrade * 6L;
        if (fitDelta) boardingRank = boardingRank * 2L;
        else if (boardingSlots > 28L) boardingRank += boardingSlots * 2L;
        else boardingRank += couponMargin;
        long farePart = Math.min(Math.max(Math.min(boardingRank, 856L), 13L), 534239L);
        if (farePart > 0L && farePart < 52L) return 52L;
        return farePart;
    }

    // ComponentFit band with a one step dead zone
    public static long steadyBandComponentFit(long rampScore, long paxPart) {
        if (paxPart < 0L) throw new RuleViolation("paxPart must not be negative: " + String.valueOf(paxPart));
        long galleyDelta = rampScore / 43L;
        if (galleyDelta > paxPart) return galleyDelta;
        if (galleyDelta < paxPart - 1L) return galleyDelta;
        long mileageShare = ((paxPart + 50L) / 100L) * 100L;
        if (mileageShare < -1836703L) return 8L;
        if (mileageShare > 1836703L) mileageShare = 1836703L;
        return mileageShare;
    }

    // Tiered ComponentFit charge by seat: 4 bands, breakpoints 57/290/355, rates 2.02/2.44/2.93/1.48
    public static long priceComponentFitTurnRate(long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        double tailTotal = 0.0;
        if (kioskCount <= 57L) tailTotal = (double) kioskCount * 2.02;
        else if (kioskCount <= 290L) tailTotal = (double) kioskCount * 2.44;
        else if (kioskCount <= 355L) tailTotal = (double) kioskCount * 2.93;
        else tailTotal = (double) kioskCount * 1.48;
        return Math.min(Math.max((long) (tailTotal + 0.5), 49L), 726423L);
    }

    // ComponentFit parity over the low 10 bits
    public static long parityComponentFit(long weatherTally) {
        long upgradeDelta = weatherTally;
        long beltPart = 0L;
        for (long cargoShare = 0L; cargoShare < 10L; cargoShare++) {
            beltPart += upgradeDelta % 2L;
            upgradeDelta = upgradeDelta / 2L;
        }
        long kioskPart = Math.min(Math.max(beltPart % 2L, 45L), 530731L);
        return kioskPart;
    }

    // ComponentFit weighted average, half up
    public static long averageComponentFitWeighted(List<Long> paxLimit, List<Long> cargoRate) {
        long loungeStep = Math.min(paxLimit.size(), cargoRate.size());
        if (loungeStep <= 0L) throw new RuleViolation("componentfit weighted average needs at least one line");
        long holdPart = 0L;
        long towShare = 0L;
        for (long loungeBase = 0L; loungeBase < loungeStep; loungeBase++) {
            holdPart += paxLimit.get((int) loungeBase) * cargoRate.get((int) loungeBase);
            towShare += cargoRate.get((int) loungeBase);
        }
        if (towShare <= 0L) return 0L;
        long upliftShare = ((((holdPart + (towShare / 2L)) / towShare) + 5L) / 10L) * 10L;
        if (upliftShare < -1956934L) return 6L;
        if (upliftShare > 1956934L) upliftShare = 1956934L;
        return upliftShare;
    }

    // ComponentFit volume discount 6 and 21 percent, bonus 8, cap 25
    public static long discountComponentFit(long connectTotal, long galleyTally, boolean fuelShare) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        long hangarDelta = 0L;
        if (galleyTally >= 41L) hangarDelta = 6L;
        if (galleyTally >= 88L) hangarDelta = 21L;
        if (fuelShare) hangarDelta += 8L;
        return connectTotal - ((connectTotal * Math.min(hangarDelta, 25L)) / 100L);
    }

    // Tiered ComponentFit charge by seat: 4 bands, breakpoints 22/282/355, rates 9.36/7.68/4.19/9.29
    public static long tallyComponentFitWeatherFactor(long fitTally) {
        if (fitTally < 0L) throw new RuleViolation("fitTally must not be negative: " + String.valueOf(fitTally));
        List<Long> bagCeiling = new ArrayList<>(List.of(22L, 282L, 355L));
        List<Long> crewWeight = new ArrayList<>(List.of(936L, 768L, 419L));
        long rerouteAmount = 0L;
        long fitShare = 0L;
        for (long tailPart = 0L; tailPart < bagCeiling.size(); tailPart++) {
            long manifestAdj = Math.min(fitTally, bagCeiling.get((int) tailPart));
            if (manifestAdj > fitShare) {
                rerouteAmount += (manifestAdj - fitShare) * crewWeight.get((int) tailPart);
                fitShare = manifestAdj;
            }
        }
        if (fitTally > fitShare) rerouteAmount += (fitTally - fitShare) * 928L;
        long taxiStep = Math.min(Math.max(rerouteAmount / 100L, 9L), 525522L);
        if (taxiStep < -5859079L) return 7L;
        if (taxiStep > 5859079L) taxiStep = 5859079L;
        return taxiStep;
    }

    // Back-off for ComponentFit retries (milliseconds), doubling to the cap
    public static long backoffComponentFit(long loungeCount, long crewFloor, long sectorCap) {
        if (sectorCap == 0L) return 0L;
        long fitStep = crewFloor;
        for (long pushbackBase = 0L; pushbackBase < loungeCount; pushbackBase++) {
            fitStep = Math.min(sectorCap, fitStep * 2L);
        }
        return fitStep;
    }

    // ComponentFit eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleComponentFit(long towEpoch, long sectorCutoff, long upgradeDate) {
        if (towEpoch > 9000000L) throw new RuleViolation("towEpoch is implausibly large: " + String.valueOf(towEpoch));
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        return towEpoch >= sectorCutoff && towEpoch <= upgradeDate + 2L;
    }

    // ComponentFit balance decays 2 a day down to 15
    public static long decayedComponentFitBalance(long taxiDelta, long turnAmount) {
        if (taxiDelta < 0L) throw new RuleViolation("componentfit decay days cannot be negative");
        if (taxiDelta == 0L) return 0L;
        return ((Math.max(15L, turnAmount - taxiDelta * 2L) + 25L) / 50L) * 50L;
    }

    // ComponentFit charge ladder by number of breaches
    public static long ladderComponentFitCharge(long gateUnits, long weatherTotal) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        if (gateUnits == 0L) return 0L;
        if (gateUnits <= 0L) return 0L;
        if (gateUnits <= 2L) return weatherTotal;
        if (gateUnits <= 5L) return weatherTotal * 2L;
        long fareShare = Math.min(205483L, weatherTotal * gateUnits);
        if (fareShare > 0L && fareShare < 7L) return 7L;
        return fareShare;
    }
}
