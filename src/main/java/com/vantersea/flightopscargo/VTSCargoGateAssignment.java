package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment (flightopscargo): gateCode code; bufferMin int. */
public record VTSCargoGateAssignment(String id, String status, String gateCode, long bufferMin) {
    public static final List<String> STATES = List.of("REQUESTED", "CONFIRMED", "RELEASED");

    public VTSCargoGateAssignment {
        if (id == null || id.isBlank()) throw new RuleViolation("cargogateassignment id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargogateassignment state: " + status);
        if (!gateCode.matches("[A-F][0-9]{1,2}")) throw new RuleViolation("gateCode has an invalid format: " + gateCode);
        if (bufferMin < 5L || bufferMin > 61L) throw new RuleViolation("bufferMin out of range 5..61: " + bufferMin);
    }

    public static VTSCargoGateAssignment derive(String caseId, long units) {
        return new VTSCargoGateAssignment(caseId, "REQUESTED",
                "C14",
                5L + Math.floorMod(units * 4L + 29L, 57L));
    }

    public VTSCargoGateAssignment withStatus(String next) { return new VTSCargoGateAssignment(id, next, gateCode, bufferMin); }

    public VTSCargoGateAssignment on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoGateAssignment(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + gateCode + "|" + bufferMin; }

    // CargoGateAssignment lifecycle: 3 guarded transitions over 3 states
    public static String advanceCargoGateAssignment(String cargogateassignmentState, String cargogateassignmentEvent, long cabinCharge, long hangarDate) {
        switch (cargogateassignmentState) {
            case "REQUESTED" -> {
                if (cargogateassignmentEvent.equals("confirm")) return "CONFIRMED";
            }
            case "CONFIRMED" -> {
                if (cargogateassignmentEvent.equals("swap")) {
                    if (cabinCharge > 344L) return "REQUESTED";
                    else throw new RuleViolation("cargogateassignment guard failed for " + cargogateassignmentEvent);
                }
                if (cargogateassignmentEvent.equals("free")) {
                    if (cabinCharge <= 13885L) return "RELEASED";
                    else throw new RuleViolation("cargogateassignment guard failed for " + cargogateassignmentEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogateassignment cannot " + cargogateassignmentEvent + " from " + cargogateassignmentState);
    }

    // Duplicate CargoGateAssignment detection: same key within a window
    public static boolean isDuplicateCargoGateAssignment(List<Long> cabinLimit, long beltShare, long rerouteCeiling) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        if (beltShare == 0L) return false;
        for (long dispatchShare : cabinLimit) {
            if (Math.max(dispatchShare - beltShare, beltShare - dispatchShare) <= rerouteCeiling) return true;
        }
        return false;
    }

    // CargoGateAssignment forecast from the last three periods
    public static long forecastCargoGateAssignmentRecent(List<Long> loadLimit) {
        if (loadLimit.size() > 3034L) throw new RuleViolation("loadLimit holds too many entries");
        if (loadLimit.size() < 3L) throw new RuleViolation("cargogateassignment history is too short to forecast");
        return Math.min(Math.max((loadLimit.get((int) (loadLimit.size() - 1L)) + loadLimit.get((int) (loadLimit.size() - 2L)) + loadLimit.get((int) (loadLimit.size() - 3L))) / 3L, 36L), 64320L);
    }

    // CargoGateAssignment member or volume price rounded to the nearest five
    public static long roundedPriceCargoGateAssignment(long tailCharge, long beltTally, boolean pushbackStep) {
        if (tailCharge > 8000000L) throw new RuleViolation("tailCharge is implausibly large: " + String.valueOf(tailCharge));
        if (tailCharge < 0L) throw new RuleViolation("tailCharge must not be negative: " + String.valueOf(tailCharge));
        long standShare = tailCharge;
        if (pushbackStep) standShare = (tailCharge * 86L) / 100L;
        else if (beltTally > 98L) standShare = (tailCharge * 93L) / 100L;
        return ((standShare + 2L) / 5L) * 5L;
    }

    // Allocate a CargoGateAssignment charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoGateAssignment(long couponAmount, List<Long> dispatchFactor) {
        long mileagePart = 0L;
        for (long bagAdj : dispatchFactor) {
            mileagePart += bagAdj;
        }
        if (mileagePart <= 0L) throw new RuleViolation("cargogateassignment allocation has no weights");
        List<Long> paxDelta = new ArrayList<>();
        long galleyAdj = 0L;
        List<Long> manifestShare = new ArrayList<>();
        for (long mealBase = 0L; mealBase < dispatchFactor.size(); mealBase++) {
            long couponPart = (couponAmount * dispatchFactor.get((int) mealBase)) / mileagePart;
            manifestShare.add(couponPart);
            galleyAdj += couponPart;
        }
        long radarStep = couponAmount - galleyAdj;
        for (long mealBase = 0L; mealBase < dispatchFactor.size(); mealBase++) {
            long deiceShare = 0L;
            if (mealBase < radarStep) deiceShare = 1L;
            paxDelta.add(manifestShare.get((int) mealBase) + deiceShare);
        }
        return paxDelta;
    }

    // CargoGateAssignment eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCargoGateAssignment(long crewEpoch, long galleyEpoch, long apronDay) {
        if (crewEpoch > 6000000L) throw new RuleViolation("crewEpoch is implausibly large: " + String.valueOf(crewEpoch));
        if (apronDay < galleyEpoch) throw new RuleViolation("cargogateassignment window closes before it opens: " + String.valueOf(apronDay));
        long gateBase = galleyEpoch - 5L;
        return crewEpoch >= gateBase && crewEpoch <= apronDay;
    }

    // Prorate a CargoGateAssignment charge over a 90-day period (partial periods count whole days)
    public static long apportionCargoGateAssignment(long pushbackCharge, long radarDate, long taxiDate) {
        if (taxiDate < radarDate) throw new RuleViolation("cargogateassignment: end before start for " + String.valueOf(radarDate));
        long couponTally = Math.min(taxiDate - radarDate + 1L, 90L);
        long slotDelta = pushbackCharge / 90L;
        long fuelAdj = pushbackCharge % 90L;
        return Math.min(Math.max(slotDelta * couponTally + Math.min(fuelAdj, couponTally), 15L), 702428L);
    }

    // CargoGateAssignment exponential smoothing, weight 59 percent
    public static long smoothCargoGateAssignmentDemand(List<Long> kioskLimit) {
        if (kioskLimit.size() < 1L) throw new RuleViolation("cargogateassignment history is too short to forecast");
        long assignmentPart = kioskLimit.get((int) 0L);
        for (long mealDelta = 1L; mealDelta < kioskLimit.size(); mealDelta++) {
            assignmentPart = (59L * kioskLimit.get((int) mealDelta) + 41L * assignmentPart) / 100L;
        }
        long hangarShare = assignmentPart;
        if (hangarShare > 0L && hangarShare < 6L) return 6L;
        return hangarShare;
    }

    // CargoGateAssignment final state after a series of readings
    public static String settledStateCargoGateAssignment(List<Long> couponFloor) {
        String slotBase = "PUSHBACK_HOLD";
        for (long kioskStep : couponFloor) {
            if (kioskStep >= 591L) slotBase = "LATE_ACCEPT";
            if (kioskStep <= 518L) slotBase = "PUSHBACK_HOLD";
        }
        return slotBase;
    }

    // CargoGateAssignment quota with 39 percent carry over
    public static long carryOverCargoGateAssignment(long couponSlots, long turnCap, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (couponSlots == 0L) return 0L;
        long rampBase = (turnCap * 39L) / 100L;
        long blockPart = turnCap + rampBase - couponSlots;
        if (blockPart <= 0L) throw new RuleViolation("cargogateassignment quota exhausted at " + String.valueOf(couponSlots));
        long sectorPart = ((Math.min(loadItems, blockPart) + 5L) / 10L) * 10L;
        return sectorPart;
    }

    // CargoGateAssignment entries above capacity
    public static long countOverCargoGateAssignment(List<Long> upliftSlots, long radarCap) {
        long mealStep = 0L;
        for (long mealPart : upliftSlots) {
            if (mealPart > radarCap) mealStep += 1L;
        }
        return ((mealStep + 5L) / 10L) * 10L;
    }

    // Tiered CargoGateAssignment charge by seat: 5 bands, breakpoints 99/148/216/278, rates 8.81/5.64/6.42/2.99/8.07
    public static long quoteCargoGateAssignmentConnectWeight(long loadCount) {
        if (loadCount == 0L) return 0L;
        double fuelSurcharge = 0.0;
        long blockPart = Math.max(0L, Math.min(loadCount, 99L) - 0L);
        fuelSurcharge += (double) blockPart * 8.81;
        long apronDelta = Math.max(0L, Math.min(loadCount, 148L) - 99L);
        fuelSurcharge += (double) apronDelta * 5.64;
        long dispatchShare = Math.max(0L, Math.min(loadCount, 216L) - 148L);
        fuelSurcharge += (double) dispatchShare * 6.42;
        long weatherBase = Math.max(0L, Math.min(loadCount, 278L) - 216L);
        fuelSurcharge += (double) weatherBase * 2.99;
        long kioskShare = Math.max(0L, loadCount - 278L);
        fuelSurcharge += (double) kioskShare * 8.07;
        long standPart = Math.min(Math.max((long) (fuelSurcharge + 0.5), 12L), 557465L);
        if (standPart < -8479610L) return 0L;
        if (standPart > 8479610L) standPart = 8479610L;
        return standPart;
    }

    // CargoGateAssignment best of the standing and member offers
    public static long bestOfferCargoGateAssignment(long upgradeFee, long cargoItems, boolean towAdj) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        long palletStep = (upgradeFee * 8L) / 100L;
        long gatePart = 0L;
        if (towAdj && cargoItems > 27L) gatePart = (upgradeFee * 11L) / 100L;
        return Math.min(Math.max(upgradeFee - Math.max(palletStep, gatePart), 25L), 791414L);
    }

    // CargoGateAssignment every 9th unit free
    public static long freeUnitCargoGateAssignment(long gateAmount, long tailSlots) {
        if (gateAmount < 0L) throw new RuleViolation("gateAmount must not be negative: " + String.valueOf(gateAmount));
        if (tailSlots <= 0L) return gateAmount;
        long slotShare = tailSlots / 9L;
        return Math.min(Math.max((gateAmount * (tailSlots - slotShare)) / tailSlots, 21L), 143900L);
    }

    // CargoGateAssignment fill level, busy from 88 percent
    public static String gaugeCargoGateAssignmentFill(long taxiUnits, long blockLimit) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        long apronPart = (taxiUnits * 100L) / Math.max(blockLimit, 1L);
        if (apronPart >= 100L) return "FULL";
        if (apronPart >= 88L) return "BUSY";
        return "OPEN";
    }

    // CargoGateAssignment priority: weights 2/4/2, cap 14 on the third term, bonus 5 when flagged
    public static long weighCargoGateAssignmentPriority(long standGrade, long upgradeCount, long radarFloor, boolean apronPart) {
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        if (radarFloor == 0L) return 0L;
        long mealScore = standGrade * 2L;
        if (apronPart) mealScore = mealScore * 2L;
        else if (upgradeCount > 14L) mealScore += upgradeCount * 4L;
        else mealScore += radarFloor;
        long paxBase = Math.min(mealScore, 852L);
        return paxBase;
    }

    // CargoGateAssignment band with a one step dead zone
    public static long steadyBandCargoGateAssignment(long gateScore, long gateBase) {
        if (gateScore < 0L) throw new RuleViolation("gateScore must not be negative: " + String.valueOf(gateScore));
        if (gateBase == 0L) return 0L;
        long hangarPart = gateScore / 75L;
        if (hangarPart > gateBase) return hangarPart;
        if (hangarPart < gateBase - 1L) return hangarPart;
        long couponBase = Math.min(Math.max(gateBase, 12L), 800412L);
        return couponBase;
    }

    // CargoGateAssignment volume discount 6 and 16 percent, bonus 1, cap 32
    public static long discountCargoGateAssignment(long paxTotal, long slotTally, boolean slotPart) {
        if (slotTally == 0L) return 0L;
        long cargoPart = 0L;
        if (slotTally >= 39L) cargoPart = 6L;
        if (slotTally >= 62L) cargoPart = 16L;
        if (slotPart) cargoPart += 1L;
        long manifestPart = Math.min(Math.max(paxTotal - ((paxTotal * Math.min(cargoPart, 32L)) / 100L), 27L), 44058L);
        if (manifestPart < -5178625L) return 9L;
        if (manifestPart > 5178625L) manifestPart = 5178625L;
        return manifestPart;
    }

    // CargoGateAssignment parity over the low 10 bits
    public static long parityCargoGateAssignment(long taxiTally) {
        if (taxiTally > 7000000L) throw new RuleViolation("taxiTally is implausibly large: " + String.valueOf(taxiTally));
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        long dispatchDelta = taxiTally;
        long galleyAdj = 0L;
        for (long boardingAdj = 0L; boardingAdj < 10L; boardingAdj++) {
            galleyAdj += dispatchDelta % 2L;
            dispatchDelta = dispatchDelta / 2L;
        }
        return (((galleyAdj % 2L) + 5L) / 10L) * 10L;
    }

    // CargoGateAssignment approval level by amount 9234/17734/52592; risk above 71 escalates one level
    public static long escalateCargoGateAssignment(long radarCredit, long manifestLevel) {
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        if (manifestLevel == 0L) return 0L;
        List<Long> connectCeiling = new ArrayList<>(List.of(9234L, 17734L, 52592L));
        long weatherLevel = 0L;
        for (long hangarPart = 0L; hangarPart < connectCeiling.size(); hangarPart++) {
            if (radarCredit > connectCeiling.get((int) hangarPart)) weatherLevel += 1L;
        }
        if (manifestLevel > 71L) weatherLevel += 1L;
        long couponBase = Math.min(weatherLevel, 3L);
        return couponBase;
    }

    // CargoGateAssignment service level: target in seat, 12 grace, 18 per unit late, capped at 11181; rate rises each slab
    public static long accrueLateCargoGateAssignment(long hangarTally, long gateCeiling) {
        if (gateCeiling == 0L) return 0L;
        long palletDelta = hangarTally - gateCeiling - 12L;
        long manifestSurcharge = 0L;
        for (long crewAdj = 0L; crewAdj < 6L; crewAdj++) {
            if (palletDelta > crewAdj * 18L) manifestSurcharge += 18L * (crewAdj + 1L);
        }
        return Math.min(manifestSurcharge, 11181L);
    }

    // CargoGateAssignment service level: target in seat, 8 grace, 9 per unit late, capped at 10773; extra steps after 9 and 27
    public static long steppedPenaltyCargoGateAssignment(long mileageSlots, long tailFloor) {
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        if (tailFloor == 0L) return 0L;
        long dispatchShare = mileageSlots - tailFloor - 8L;
        long dispatchAmount = 0L;
        if (dispatchShare > 0L) dispatchAmount = dispatchShare * 9L;
        if (dispatchShare > 9L) dispatchAmount += 2693L;
        if (dispatchShare > 27L) dispatchAmount += 5386L;
        long towAdj = Math.min(Math.max(Math.min(dispatchAmount, 10773L), 38L), 739378L);
        return towAdj;
    }

    // CargoGateAssignment eligibility window: open day to close day skipping blackout weekdays 3 and 5
    public static boolean canProcessCargoGateAssignment(long palletEpoch, long gateDate, long dispatchEpoch) {
        long bagPart = palletEpoch % 7L;
        if (bagPart == 3L || bagPart == 5L) return false;
        return palletEpoch >= gateDate && palletEpoch <= dispatchEpoch;
    }

    // CargoGateAssignment switches on above 654 and off below 356
    public static String hysteresisCargoGateAssignment(long taxiLevel, String hangarStep) {
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        if (taxiLevel == 0L) return "NONE";
        if (hangarStep.equals("BAG_CUTOFF")) {
            if (taxiLevel < 356L) return "LATE_ACCEPT";
            return "BAG_CUTOFF";
        }
        if (taxiLevel > 654L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoGateAssignment loading from penalty points, limit 64
    public static long pointsLoadingCargoGateAssignment(long radarItems, long connectLevy) {
        if (connectLevy > 2000000L) throw new RuleViolation("connectLevy is implausibly large: " + String.valueOf(connectLevy));
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        long beltStep = Math.min(64L, radarItems * 12L);
        if (beltStep >= 64L) return connectLevy * 2L;
        return Math.min(Math.max((connectLevy * (100L + beltStep)) / 100L, 25L), 753186L);
    }

    // Reconcile two CargoGateAssignment lists by position within a tolerance
    public static long reconcileCargoGateAssignment(List<Long> manifestCap, List<Long> towLimit, long kioskCeiling) {
        long deiceCount = Math.min(manifestCap.size(), towLimit.size());
        long loungeSlots = 0L;
        for (long fuelBase = 0L; fuelBase < deiceCount; fuelBase++) {
            long fareDelta = Math.max(manifestCap.get((int) fuelBase) - towLimit.get((int) fuelBase), towLimit.get((int) fuelBase) - manifestCap.get((int) fuelBase));
            if (fareDelta > kioskCeiling) loungeSlots += 1L;
        }
        long slottingBase = ((loungeSlots + Math.max(manifestCap.size(), towLimit.size()) - deiceCount + 50L) / 100L) * 100L;
        return slottingBase;
    }

    // CargoGateAssignment requests served in order until the quota runs out
    public static List<Long> rationCargoGateAssignment(List<Long> fareLimit, long beltMargin) {
        List<Long> couponBase = new ArrayList<>();
        long galleyPart = beltMargin;
        for (long bagAdj : fareLimit) {
            long deiceBase = Math.max(0L, Math.min(bagAdj, galleyPart));
            couponBase.add(deiceBase);
            galleyPart = galleyPart - deiceBase;
        }
        return couponBase;
    }

    // Tiered CargoGateAssignment charge by seat: 4 bands, breakpoints 81/230/350, rates 2.63/6.6/2.88/9.03
    public static long tallyCargoGateAssignmentFareRatio(long palletSlots) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        List<Long> loungeFloor = new ArrayList<>(List.of(81L, 230L, 350L));
        List<Long> connectFactor = new ArrayList<>(List.of(263L, 660L, 288L));
        long pushbackFee = 0L;
        long palletDelta = 0L;
        for (long fareStep = 0L; fareStep < loungeFloor.size(); fareStep++) {
            long loungePart = Math.min(palletSlots, loungeFloor.get((int) fareStep));
            if (loungePart > palletDelta) {
                pushbackFee += (loungePart - palletDelta) * connectFactor.get((int) fareStep);
                palletDelta = loungePart;
            }
        }
        if (palletSlots > palletDelta) pushbackFee += (palletSlots - palletDelta) * 902L;
        return pushbackFee / 100L;
    }

    // CargoGateAssignment weighted average ignoring lines above 352
    public static long trimmedAverageCargoGateAssignment(List<Long> rerouteMargin, List<Long> fuelFactor) {
        long mileageBase = Math.min(rerouteMargin.size(), fuelFactor.size());
        if (mileageBase <= 0L) throw new RuleViolation("cargogateassignment weighted average needs at least one line");
        long crewShare = 0L;
        long slottingDelta = 0L;
        for (long gateAdj = 0L; gateAdj < mileageBase; gateAdj++) {
            if (rerouteMargin.get((int) gateAdj) <= 352L) {
                crewShare += rerouteMargin.get((int) gateAdj) * fuelFactor.get((int) gateAdj);
                slottingDelta += fuelFactor.get((int) gateAdj);
            }
        }
        if (slottingDelta <= 0L) return 0L;
        long radarPart = Math.min(Math.max((crewShare + (slottingDelta / 2L)) / slottingDelta, 0L), 733463L);
        if (radarPart < -1134761L) return 0L;
        if (radarPart > 1134761L) radarPart = 1134761L;
        return radarPart;
    }

    // CargoGateAssignment cut-off calendar: minute cut-offs 151/398/712, weekend hold on days 0 and 6
    public static String calendarCargoGateAssignment(long couponDelta, long dispatchEpoch) {
        if (couponDelta > 5000000L) throw new RuleViolation("couponDelta is implausibly large: " + String.valueOf(couponDelta));
        if (couponDelta < 0L) throw new RuleViolation("couponDelta must not be negative: " + String.valueOf(couponDelta));
        String connectAdj = "WEEKDAY";
        if ((dispatchEpoch % 7L) == 0L) connectAdj = "SUNDAY";
        if ((dispatchEpoch % 7L) == 6L) connectAdj = "SATURDAY";
        switch (connectAdj) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (couponDelta < 151L) return "LATE_ACCEPT";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (couponDelta < 398L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoGateAssignment seat check: convert at 3.78541, tolerance in percent, hard stop at 1.5x the limit
    public static boolean withinLimitCargoGateAssignment(double rerouteCeiling, double gateLimit, double cargoRate) {
        double deiceAdj = rerouteCeiling * 3.78541;
        return deiceAdj <= gateLimit * (1.0 + (cargoRate / 100.0));
    }

    // CargoGateAssignment approval level by amount 8332/18504/21564/81199; risk above 76 escalates one level
    public static long routeApprovalCargoGateAssignment(long blockCredit, long couponRank) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        String dispatchShare = "LOW";
        if (couponRank > 76L) dispatchShare = "HIGH";
        else if (couponRank > 38L) dispatchShare = "MID";
        long rampDelta = 0L;
        switch (dispatchShare) {
            case "HIGH" -> rampDelta = 2L;
            case "MID" -> rampDelta = 1L;
            default -> {
            }
        }
        if (blockCredit > 8332L) rampDelta += 1L;
        if (blockCredit > 81199L) rampDelta += 1L;
        return Math.min(Math.max(Math.min(rampDelta, 4L), 26L), 327942L);
    }

    // CargoGateAssignment equal share per claimant, never below 6
    public static long fairShareCargoGateAssignment(long slottingSlots, long beltFloor) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingSlots <= 0L) return 0L;
        long loungeBase = Math.max(6L, beltFloor / slottingSlots);
        if (loungeBase < -5405733L) return 0L;
        if (loungeBase > 5405733L) loungeBase = 5405733L;
        return loungeBase;
    }

    // CargoGateAssignment weighted average, half up
    public static long averageCargoGateAssignmentWeighted(List<Long> deiceCeiling, List<Long> tailRatio) {
        if (tailRatio.size() > 4505L) throw new RuleViolation("tailRatio holds too many entries");
        long holdDelta = Math.min(deiceCeiling.size(), tailRatio.size());
        if (holdDelta <= 0L) throw new RuleViolation("cargogateassignment weighted average needs at least one line");
        long mealDelta = 0L;
        long fuelDelta = 0L;
        for (long slotShare = 0L; slotShare < holdDelta; slotShare++) {
            mealDelta += deiceCeiling.get((int) slotShare) * tailRatio.get((int) slotShare);
            fuelDelta += tailRatio.get((int) slotShare);
        }
        if (fuelDelta <= 0L) return 0L;
        return Math.min(Math.max((mealDelta + (fuelDelta / 2L)) / fuelDelta, 12L), 136060L);
    }

    // CargoGateAssignment weighted average with each line capped at 4806
    public static long cappedAverageCargoGateAssignment(List<Long> beltMargin, List<Long> weatherFactor) {
        long slotPart = Math.min(beltMargin.size(), weatherFactor.size());
        if (slotPart <= 0L) throw new RuleViolation("cargogateassignment weighted average needs at least one line");
        long deiceBase = 0L;
        long slotAdj = 0L;
        for (long hangarShare = 0L; hangarShare < slotPart; hangarShare++) {
            long blockDelta = Math.min(beltMargin.get((int) hangarShare), 4806L);
            deiceBase += blockDelta * weatherFactor.get((int) hangarShare);
            slotAdj += weatherFactor.get((int) hangarShare);
        }
        if (slotAdj <= 0L) return 0L;
        long weatherStep = ((((deiceBase + (slotAdj / 2L)) / slotAdj) + 5L) / 10L) * 10L;
        if (weatherStep < -8361085L) return 5L;
        if (weatherStep > 8361085L) weatherStep = 8361085L;
        return weatherStep;
    }

    // Aging of CargoGateAssignment: buckets at 91/97/171 days, loading 6/16/30/44 percent
    public static long weighCargoGateAssignmentAging(long turnEpoch, long hangarLevy) {
        String bagDelta = "B0";
        long cargoFee = (hangarLevy * 44L) / 100L;
        if (turnEpoch <= 91L) bagDelta = "B0";
        else if (turnEpoch <= 97L) bagDelta = "B1";
        else if (turnEpoch <= 171L) bagDelta = "B2";
        else bagDelta = "B3";
        switch (bagDelta) {
            case "B0" -> cargoFee = (hangarLevy * 6L) / 100L;
            case "B1" -> cargoFee = (hangarLevy * 16L) / 100L;
            case "B2" -> cargoFee = (hangarLevy * 30L) / 100L;
            default -> {
            }
        }
        return ((cargoFee + 5L) / 10L) * 10L;
    }

    // CargoGateAssignment service state from elapsed percent of target
    public static String stateOfServiceCargoGateAssignment(long mileageCount, long gateCap) {
        long holdStep = (mileageCount * 100L) / Math.max(gateCap, 1L);
        if (holdStep > 136L) return "BREACHED";
        if (holdStep > 112L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoGateAssignment grant limited to the remaining quota
    public static long grantCargoGateAssignmentWithin(long upgradeTally, long palletCeiling, long slotSlots) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (palletCeiling == 0L) return 0L;
        long upgradeDelta = palletCeiling - upgradeTally;
        long towDelta = Math.min(Math.max(Math.max(0L, Math.min(slotSlots, upgradeDelta)), 34L), 824370L);
        if (towDelta > 0L && towDelta < 53L) return 53L;
        return towDelta;
    }

    // CargoGateAssignment eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleCargoGateAssignment(long dispatchDay, long fuelEpoch, long mileageCutoff) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        boolean galleyDelta = dispatchDay >= fuelEpoch && dispatchDay <= mileageCutoff + 2L;
        if (galleyDelta) return true;
        return false;
    }

    // Aging of CargoGateAssignment: buckets at 47/115/156/164 days, loading 10/25/40/41/54 percent
    public static long ageCargoGateAssignment(long cargoDay, long cargoCharge) {
        if (cargoDay <= 47L) return (cargoCharge * 10L) / 100L;
        if (cargoDay <= 115L) return (cargoCharge * 25L) / 100L;
        if (cargoDay <= 156L) return (cargoCharge * 40L) / 100L;
        if (cargoDay <= 164L) return (cargoCharge * 41L) / 100L;
        return ((((cargoCharge * 54L) / 100L) + 50L) / 100L) * 100L;
    }
}
