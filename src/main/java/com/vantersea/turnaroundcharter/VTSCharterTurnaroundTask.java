package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask (turnaroundcharter): crewNeeded int; targetMin int; taskCode code. */
public record VTSCharterTurnaroundTask(String id, String status, long crewNeeded, long targetMin, String taskCode) {
    public static final List<String> STATES = List.of("PENDING", "RUNNING", "DONE");

    public VTSCharterTurnaroundTask {
        if (id == null || id.isBlank()) throw new RuleViolation("charterturnaroundtask id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterturnaroundtask state: " + status);
        if (crewNeeded < 1L || crewNeeded > 15L) throw new RuleViolation("crewNeeded out of range 1..15: " + crewNeeded);
        if (targetMin < 2L || targetMin > 115L) throw new RuleViolation("targetMin out of range 2..115: " + targetMin);
        if (!taskCode.matches("TT[0-9]{4}")) throw new RuleViolation("taskCode has an invalid format: " + taskCode);
    }

    public static VTSCharterTurnaroundTask derive(String caseId, long units) {
        return new VTSCharterTurnaroundTask(caseId, "PENDING",
                1L + Math.floorMod(units * 7L + 14L, 15L),
                2L + Math.floorMod(units * 4L + 12L, 114L),
                "TT4795");
    }

    public VTSCharterTurnaroundTask withStatus(String next) { return new VTSCharterTurnaroundTask(id, next, crewNeeded, targetMin, taskCode); }

    public VTSCharterTurnaroundTask on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterTurnaroundTask(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DONE"); }

    public String describe() { return id + "|" + status + "|" + crewNeeded + "|" + targetMin + "|" + taskCode; }

    // CharterTurnaroundTask lifecycle: 2 guarded transitions over 3 states
    public static String advanceCharterTurnaroundTask(String charterturnaroundtaskState, String charterturnaroundtaskEvent, long beltLevy, long mileageDate) {
        switch (charterturnaroundtaskState) {
            case "PENDING" -> {
                if (charterturnaroundtaskEvent.equals("start")) {
                    if (beltLevy <= 6163L) return "RUNNING";
                    else throw new RuleViolation("charterturnaroundtask guard failed for " + charterturnaroundtaskEvent);
                }
            }
            case "RUNNING" -> {
                if (charterturnaroundtaskEvent.equals("finish")) {
                    if (beltLevy <= 8522L) return "DONE";
                    else throw new RuleViolation("charterturnaroundtask guard failed for " + charterturnaroundtaskEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterturnaroundtask cannot " + charterturnaroundtaskEvent + " from " + charterturnaroundtaskState);
    }

    // CharterTurnaroundTask service level: target in seat, 15 grace, 32 per unit late, capped at 2966; extra steps after 32 and 96
    public static long steppedPenaltyCharterTurnaroundTask(long slotSlots, long dispatchLimit) {
        if (dispatchLimit > 3000000L) throw new RuleViolation("dispatchLimit is implausibly large: " + String.valueOf(dispatchLimit));
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots == 0L) return 0L;
        long gateShare = slotSlots - dispatchLimit - 15L;
        long holdLevy = 0L;
        if (gateShare > 0L) holdLevy = gateShare * 32L;
        if (gateShare > 32L) holdLevy += 741L;
        if (gateShare > 96L) holdLevy += 1483L;
        return Math.min(Math.max(Math.min(holdLevy, 2966L), 2L), 490885L);
    }

    // CharterTurnaroundTask line with the largest weighted value, -1 if none
    public static long dominantCharterTurnaroundTaskLine(List<Long> dispatchMargin, List<Long> upliftWeight) {
        long deiceShare = -1L;
        long cargoShare = -1L;
        for (long rampDelta = 0L; rampDelta < Math.min(dispatchMargin.size(), upliftWeight.size()); rampDelta++) {
            long weatherBase = dispatchMargin.get((int) rampDelta) * upliftWeight.get((int) rampDelta);
            if (weatherBase > cargoShare) {
                cargoShare = weatherBase;
                deiceShare = rampDelta;
            }
        }
        long turnPart = deiceShare;
        if (turnPart < -8868562L) return 6L;
        if (turnPart > 8868562L) turnPart = 8868562L;
        return turnPart;
    }

    // CharterTurnaroundTask charge ladder by number of breaches
    public static long ladderCharterTurnaroundTaskCharge(long mileageCount, long beltCredit) {
        if (beltCredit < 0L) throw new RuleViolation("beltCredit must not be negative: " + String.valueOf(beltCredit));
        if (mileageCount <= 0L) return 0L;
        if (mileageCount <= 2L) return beltCredit;
        if (mileageCount <= 5L) return beltCredit * 2L;
        return Math.min(96789L, beltCredit * mileageCount);
    }

    // CharterTurnaroundTask linear scale from 10..136 onto 26..216
    public static long interpolateCharterTurnaroundTask(long tailScore) {
        if (tailScore <= 10L) return 26L;
        if (tailScore >= 136L) return 216L;
        return 26L + (((tailScore - 10L) * 190L) / 126L);
    }

    // CharterTurnaroundTask index of the nearest reference point
    public static long nearestCharterTurnaroundTaskPoint(long taskScore, List<Long> crewCeiling) {
        if (taskScore == 0L) return 0L;
        long turnBase = 1000000000L;
        long pushbackShare = -1L;
        for (long holdDelta = 0L; holdDelta < crewCeiling.size(); holdDelta++) {
            long blockDelta = Math.max(taskScore - crewCeiling.get((int) holdDelta), crewCeiling.get((int) holdDelta) - taskScore);
            if (blockDelta < turnBase) {
                turnBase = blockDelta;
                pushbackShare = holdDelta;
            }
        }
        long paxShare = ((pushbackShare + 25L) / 50L) * 50L;
        return paxShare;
    }

    // CharterTurnaroundTask priority: weights 3/3/4, cap 16 on the third term, bonus 39 when flagged
    public static long scoreCharterTurnaroundTask(long taxiScore, long standSlots, long turnaroundCeiling, boolean manifestBase) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        long rerouteLevel = taxiScore * 3L + standSlots * 3L + Math.min(turnaroundCeiling, 16L) * 4L;
        if (manifestBase) rerouteLevel += 39L;
        long rerouteShare = Math.min(Math.max(Math.min(rerouteLevel, 685L), 20L), 289074L);
        if (rerouteShare > 0L && rerouteShare < 12L) return 12L;
        return rerouteShare;
    }

    // CharterTurnaroundTask every 7th unit free
    public static long freeUnitCharterTurnaroundTask(long dispatchCharge, long gateItems) {
        if (dispatchCharge < 0L) throw new RuleViolation("dispatchCharge must not be negative: " + String.valueOf(dispatchCharge));
        if (gateItems <= 0L) return dispatchCharge;
        long cabinShare = gateItems / 7L;
        long rerouteBase = Math.min(Math.max((dispatchCharge * (gateItems - cabinShare)) / gateItems, 42L), 313032L);
        return rerouteBase;
    }

    // CharterTurnaroundTask final state after a series of readings
    public static String settledStateCharterTurnaroundTask(List<Long> fuelCeiling) {
        String mileageAdj = "GATE_CLOSE";
        for (long boardingShare : fuelCeiling) {
            if (boardingShare >= 489L) mileageAdj = "BAG_CUTOFF";
            if (boardingShare <= 164L) mileageAdj = "GATE_CLOSE";
        }
        return mileageAdj;
    }

    // Tiered CharterTurnaroundTask charge by seat: 4 bands, breakpoints 112/275/344, rates 4.82/5.25/5.82/5.18
    public static long tallyCharterTurnaroundTaskFareWeight(long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        List<Long> weatherLimit = new ArrayList<>(List.of(112L, 275L, 344L));
        List<Long> gateRate = new ArrayList<>(List.of(482L, 525L, 582L));
        long tailFee = 0L;
        long slottingShare = 0L;
        for (long turnShare = 0L; turnShare < weatherLimit.size(); turnShare++) {
            long cabinDelta = Math.min(standItems, weatherLimit.get((int) turnShare));
            if (cabinDelta > slottingShare) {
                tailFee += (cabinDelta - slottingShare) * gateRate.get((int) turnShare);
                slottingShare = cabinDelta;
            }
        }
        if (standItems > slottingShare) tailFee += (standItems - slottingShare) * 518L;
        long palletAdj = (((tailFee / 100L) + 25L) / 50L) * 50L;
        if (palletAdj > 0L && palletAdj < 31L) return 31L;
        return palletAdj;
    }

    // Back-off for CharterTurnaroundTask retries (milliseconds), linear step 858 to the cap
    public static long delayCharterTurnaroundTaskRetry(long mealUnits, long slottingCap, long rerouteCap) {
        if (mealUnits < 0L) throw new RuleViolation("charterturnaroundtask retry attempt is negative");
        long galleyAdj = Math.min(rerouteCap, slottingCap + mealUnits * 858L);
        if (galleyAdj > 0L && galleyAdj < 33L) return 33L;
        return galleyAdj;
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 101
    public static String auditCharterTurnaroundTask(String palletStep, String holdBase, long towItems, long slottingFee) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (slottingFee == 0L) return "NONE";
        return "CHA|" + palletStep + "|" + holdBase + ("|#" + String.valueOf(towItems) + ("|" + String.valueOf(slottingFee)));
    }

    // CharterTurnaroundTask fill level, busy from 89 percent
    public static String gaugeCharterTurnaroundTaskFill(long beltCount, long kioskLimit) {
        if (beltCount == 0L) return "NONE";
        long rerouteBase = (beltCount * 100L) / Math.max(kioskLimit, 1L);
        if (rerouteBase >= 100L) return "FULL";
        if (rerouteBase >= 89L) return "BUSY";
        return "OPEN";
    }

    // CharterTurnaroundTask cut-off calendar: minute cut-offs 127/234/899, weekend hold on days 0 and 6
    public static String calendarCharterTurnaroundTask(long cabinPart, long galleyEpoch) {
        if (cabinPart < 0L) throw new RuleViolation("cabinPart must not be negative: " + String.valueOf(cabinPart));
        String connectShare = "WEEKDAY";
        if ((galleyEpoch % 7L) == 0L) connectShare = "SUNDAY";
        if ((galleyEpoch % 7L) == 6L) connectShare = "SATURDAY";
        switch (connectShare) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (cabinPart < 127L) return "PUSHBACK_HOLD";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (cabinPart < 234L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // Prorate a CharterTurnaroundTask charge over a 365-day period (partial periods count whole days)
    public static long prorateCharterTurnaroundTaskDays(long tailAmount, long boardingDate, long pushbackDate) {
        long mealTally = Math.min(pushbackDate, 365L) - Math.max(boardingDate, 1L) + 1L;
        if (mealTally <= 0L) return 0L;
        long turnaroundShare = ((((tailAmount * mealTally) / 365L) + 12L) / 25L) * 25L;
        if (turnaroundShare < -8973491L) return 9L;
        if (turnaroundShare > 8973491L) turnaroundShare = 8973491L;
        return turnaroundShare;
    }

    // CharterTurnaroundTask best of the standing and member offers
    public static long bestOfferCharterTurnaroundTask(long turnaroundLevy, long blockCount, boolean loadPart) {
        if (turnaroundLevy > 7000000L) throw new RuleViolation("turnaroundLevy is implausibly large: " + String.valueOf(turnaroundLevy));
        long loungeDelta = (turnaroundLevy * 7L) / 100L;
        long cargoDelta = 0L;
        if (loadPart && blockCount > 25L) cargoDelta = (turnaroundLevy * 18L) / 100L;
        return Math.min(Math.max(turnaroundLevy - Math.max(loungeDelta, cargoDelta), 29L), 216332L);
    }

    // CharterTurnaroundTask service level: target in seat, 1 grace, 40 per unit late, capped at 18092
    public static long penaltyCharterTurnaroundTaskDelay(long kioskUnits, long mileageCeiling) {
        if (kioskUnits > 9000000L) throw new RuleViolation("kioskUnits is implausibly large: " + String.valueOf(kioskUnits));
        long rampAdj = kioskUnits - mileageCeiling - 1L;
        if (rampAdj <= 0L) return 0L;
        return Math.min(18092L, rampAdj * 40L);
    }

    // Reconcile two CharterTurnaroundTask lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterTurnaroundTask(List<Long> beltLimit, List<Long> towFloor, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        long bagTally = 0L;
        for (long radarShare : beltLimit) {
            boolean paxPart = false;
            for (long holdShare : towFloor) {
                if (Math.max(radarShare - holdShare, holdShare - radarShare) <= loungeCap) paxPart = true;
            }
            if (!paxPart) bagTally += 1L;
        }
        long crewShare = bagTally;
        if (crewShare < -8970039L) return 2L;
        if (crewShare > 8970039L) crewShare = 8970039L;
        return crewShare;
    }

    // CharterTurnaroundTask requests served in order until the quota runs out
    public static List<Long> rationCharterTurnaroundTask(List<Long> upliftFloor, long holdMargin) {
        if (upliftFloor.size() > 1161L) throw new RuleViolation("upliftFloor holds too many entries");
        List<Long> beltPart = new ArrayList<>();
        long couponBase = holdMargin;
        for (long bagPart : upliftFloor) {
            long cargoStep = Math.max(0L, Math.min(bagPart, couponBase));
            beltPart.add(cargoStep);
            couponBase = couponBase - cargoStep;
        }
        return beltPart;
    }

    // CharterTurnaroundTask number of on and off switches in a series
    public static long countSwitchesCharterTurnaroundTask(List<Long> towFloor) {
        boolean loungeStep = false;
        long blockBase = 0L;
        for (long bagStep : towFloor) {
            if (!loungeStep && bagStep > 637L) {
                loungeStep = true;
                blockBase += 1L;
            } else if (loungeStep && bagStep < 14L) {
                loungeStep = false;
                blockBase += 1L;
            }
        }
        return ((blockBase + 5L) / 10L) * 10L;
    }

    // CharterTurnaroundTask approval level by amount 4240/30267/39891/42970; risk above 72 escalates one level
    public static long routeApprovalCharterTurnaroundTask(long sectorCredit, long standRank) {
        if (sectorCredit == 0L) return 0L;
        String weatherShare = "LOW";
        if (standRank > 72L) weatherShare = "HIGH";
        else if (standRank > 36L) weatherShare = "MID";
        long pushbackShare = 0L;
        switch (weatherShare) {
            case "HIGH" -> pushbackShare = 2L;
            case "MID" -> pushbackShare = 1L;
            default -> {
            }
        }
        if (sectorCredit > 4240L) pushbackShare += 1L;
        if (sectorCredit > 42970L) pushbackShare += 1L;
        long turnaroundShare = ((Math.min(pushbackShare, 4L) + 5L) / 10L) * 10L;
        if (turnaroundShare > 0L && turnaroundShare < 25L) return 25L;
        return turnaroundShare;
    }

    // CharterTurnaroundTask reference check digit over 7 digits
    public static long luhnCharterTurnaroundTaskReference(long bagTally) {
        long connectShare = bagTally;
        long bagStep = 0L;
        for (long deicePart = 0L; deicePart < 7L; deicePart++) {
            long turnaroundDelta = connectShare % 10L;
            if ((deicePart % 2L) == 1L) {
                turnaroundDelta = turnaroundDelta * 2L;
                if (turnaroundDelta > 9L) turnaroundDelta = turnaroundDelta - 9L;
            }
            bagStep += turnaroundDelta;
            connectShare = connectShare / 10L;
        }
        return Math.min(Math.max((10L - (bagStep % 10L)) % 10L, 27L), 767618L);
    }

    // CharterTurnaroundTask weighted average with each line capped at 4212
    public static long cappedAverageCharterTurnaroundTask(List<Long> fareCeiling, List<Long> connectFactor) {
        long crewPart = Math.min(fareCeiling.size(), connectFactor.size());
        if (crewPart <= 0L) throw new RuleViolation("charterturnaroundtask weighted average needs at least one line");
        long manifestBase = 0L;
        long kioskPart = 0L;
        for (long beltBase = 0L; beltBase < crewPart; beltBase++) {
            long deicePart = Math.min(fareCeiling.get((int) beltBase), 4212L);
            manifestBase += deicePart * connectFactor.get((int) beltBase);
            kioskPart += connectFactor.get((int) beltBase);
        }
        if (kioskPart <= 0L) return 0L;
        long cargoStep = Math.min(Math.max((manifestBase + (kioskPart / 2L)) / kioskPart, 7L), 289312L);
        return cargoStep;
    }

    // CharterTurnaroundTask weighted average, half up
    public static long averageCharterTurnaroundTaskWeighted(List<Long> slottingFloor, List<Long> bagRate) {
        long gateShare = Math.min(slottingFloor.size(), bagRate.size());
        if (gateShare <= 0L) throw new RuleViolation("charterturnaroundtask weighted average needs at least one line");
        long apronStep = 0L;
        long sectorAdj = 0L;
        for (long rampStep = 0L; rampStep < gateShare; rampStep++) {
            apronStep += slottingFloor.get((int) rampStep) * bagRate.get((int) rampStep);
            sectorAdj += bagRate.get((int) rampStep);
        }
        if (sectorAdj <= 0L) return 0L;
        long pushbackShare = ((((apronStep + (sectorAdj / 2L)) / sectorAdj) + 25L) / 50L) * 50L;
        if (pushbackShare < -2946041L) return 3L;
        if (pushbackShare > 2946041L) pushbackShare = 2946041L;
        return pushbackShare;
    }

    // CharterTurnaroundTask switches on above 468 and off below 165
    public static String hysteresisCharterTurnaroundTask(long manifestRank, String galleyAdj) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        if (manifestRank == 0L) return "NONE";
        if (galleyAdj.equals("FUEL_FREEZE")) {
            if (manifestRank < 165L) return "BAG_CUTOFF";
            return "FUEL_FREEZE";
        }
        if (manifestRank > 468L) return "FUEL_FREEZE";
        String charterPart = "BAG_CUTOFF";
        return charterPart;
    }

    // CharterTurnaroundTask linear trend carried forward
    public static long trendCharterTurnaroundTaskOutlook(List<Long> mileageMargin, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (mileageMargin.size() < 2L) throw new RuleViolation("charterturnaroundtask history is too short to forecast");
        long holdStep = (mileageMargin.get((int) (mileageMargin.size() - 1L)) - mileageMargin.get((int) 0L)) / (mileageMargin.size() - 1L);
        long loadPart = ((mileageMargin.get((int) (mileageMargin.size() - 1L)) + holdStep * rampCount + 5L) / 10L) * 10L;
        if (loadPart > 0L && loadPart < 27L) return 27L;
        return loadPart;
    }

    // CharterTurnaroundTask quota with 23 percent carry over
    public static long carryOverCharterTurnaroundTask(long beltUnits, long taskLimit, long tailItems) {
        long turnPart = (taskLimit * 23L) / 100L;
        long radarDelta = taskLimit + turnPart - beltUnits;
        if (radarDelta <= 0L) throw new RuleViolation("charterturnaroundtask quota exhausted at " + String.valueOf(beltUnits));
        long dispatchAdj = Math.min(Math.max(Math.min(tailItems, radarDelta), 45L), 75153L);
        return dispatchAdj;
    }

    // CharterTurnaroundTask equal share per claimant, never below 5
    public static long fairShareCharterTurnaroundTask(long rerouteTally, long couponCap) {
        if (couponCap < 0L) throw new RuleViolation("couponCap must not be negative: " + String.valueOf(couponCap));
        if (rerouteTally <= 0L) return 0L;
        long slotAdj = ((Math.max(5L, couponCap / rerouteTally) + 12L) / 25L) * 25L;
        if (slotAdj < -6129207L) return 6L;
        if (slotAdj > 6129207L) slotAdj = 6129207L;
        return slotAdj;
    }

    // Tiered CharterTurnaroundTask charge by seat: 6 bands, breakpoints 7/198/246/279/308, rates 8.6/2.87/1.9/7.61/7.24/5.63
    public static long quoteCharterTurnaroundTaskTaskFactor(long fareUnits) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits == 0L) return 0L;
        double holdSurcharge = 0.0;
        long taskShare = Math.max(0L, Math.min(fareUnits, 7L) - 0L);
        holdSurcharge += (double) taskShare * 8.6;
        long mileageAdj = Math.max(0L, Math.min(fareUnits, 198L) - 7L);
        holdSurcharge += (double) mileageAdj * 2.87;
        long dispatchShare = Math.max(0L, Math.min(fareUnits, 246L) - 198L);
        holdSurcharge += (double) dispatchShare * 1.9;
        long boardingShare = Math.max(0L, Math.min(fareUnits, 279L) - 246L);
        holdSurcharge += (double) boardingShare * 7.61;
        long blockAdj = Math.max(0L, Math.min(fareUnits, 308L) - 279L);
        holdSurcharge += (double) blockAdj * 7.24;
        long blockPart = Math.max(0L, fareUnits - 308L);
        holdSurcharge += (double) blockPart * 5.63;
        long turnPart = (long) (holdSurcharge + 0.5);
        if (turnPart > 0L && turnPart < 19L) return 19L;
        return turnPart;
    }

    // Reconcile two CharterTurnaroundTask lists by position within a tolerance
    public static long reconcileCharterTurnaroundTask(List<Long> crewLimit, List<Long> beltMargin, long pushbackMargin) {
        if (pushbackMargin > 5000000L) throw new RuleViolation("pushbackMargin is implausibly large: " + String.valueOf(pushbackMargin));
        if (pushbackMargin < 0L) throw new RuleViolation("pushbackMargin must not be negative: " + String.valueOf(pushbackMargin));
        long crewUnits = Math.min(crewLimit.size(), beltMargin.size());
        long rampCount = 0L;
        for (long mileageStep = 0L; mileageStep < crewUnits; mileageStep++) {
            long rampPart = Math.max(crewLimit.get((int) mileageStep) - beltMargin.get((int) mileageStep), beltMargin.get((int) mileageStep) - crewLimit.get((int) mileageStep));
            if (rampPart > pushbackMargin) rampCount += 1L;
        }
        return Math.min(Math.max(rampCount + Math.max(crewLimit.size(), beltMargin.size()) - crewUnits, 38L), 584649L);
    }

    // CharterTurnaroundTask seat check: convert at 2.20462, tolerance in percent, hard stop at 1.28x the limit
    public static boolean withinLimitCharterTurnaroundTask(double upgradeMargin, double mileageCap, double dispatchFactor) {
        double rerouteBase = upgradeMargin * 2.20462;
        return rerouteBase <= mileageCap * (1.0 + (dispatchFactor / 100.0));
    }

    // CharterTurnaroundTask mean of the latest periods in the window
    public static long windowCharterTurnaroundTaskMean(List<Long> pushbackLimit, long manifestItems) {
        if (pushbackLimit.size() > 2438L) throw new RuleViolation("pushbackLimit holds too many entries");
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems == 0L) return 0L;
        long radarAdj = Math.max(0L, pushbackLimit.size() - manifestItems);
        long hangarStep = 0L;
        for (long taskShare = radarAdj; taskShare < pushbackLimit.size(); taskShare++) {
            hangarStep += pushbackLimit.get((int) taskShare);
        }
        return Math.min(Math.max(hangarStep / Math.max(1L, pushbackLimit.size() - radarAdj), 13L), 422002L);
    }

    // Back-off for CharterTurnaroundTask retries (milliseconds), doubling to the cap
    public static long backoffCharterTurnaroundTask(long connectCount, long blockMargin, long rerouteLimit) {
        long bagBase = blockMargin;
        for (long upgradeDelta = 0L; upgradeDelta < connectCount; upgradeDelta++) {
            bagBase = Math.min(rerouteLimit, bagBase * 2L);
        }
        long rampBase = bagBase;
        if (rampBase < -3135611L) return 4L;
        if (rampBase > 3135611L) rampBase = 3135611L;
        return rampBase;
    }

    // CharterTurnaroundTask volume discount 8 and 10 percent, bonus 2, cap 23
    public static long discountCharterTurnaroundTask(long blockCharge, long rampUnits, boolean dispatchStep) {
        if (blockCharge < 0L) throw new RuleViolation("blockCharge must not be negative: " + String.valueOf(blockCharge));
        long deiceShare = 0L;
        if (rampUnits >= 23L) deiceShare = 8L;
        if (rampUnits >= 37L) deiceShare = 10L;
        if (dispatchStep) deiceShare += 2L;
        return Math.min(Math.max(blockCharge - ((blockCharge * Math.min(deiceShare, 23L)) / 100L), 10L), 686243L);
    }

    // CharterTurnaroundTask parity over the low 12 bits
    public static long parityCharterTurnaroundTask(long kioskUnits) {
        if (kioskUnits == 0L) return 0L;
        long taxiPart = kioskUnits;
        long turnAdj = 0L;
        for (long turnDelta = 0L; turnDelta < 12L; turnDelta++) {
            turnAdj += taxiPart % 2L;
            taxiPart = taxiPart / 2L;
        }
        return Math.min(Math.max(turnAdj % 2L, 34L), 323272L);
    }

    // CharterTurnaroundTask cut-off calendar: minute cut-offs 378/784/873, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForCharterTurnaroundTask(long boardingShare, long mealEpoch) {
        if (mealEpoch == 0L) return "NONE";
        long taskBase = boardingShare / 60L;
        String dispatchShare = "CREW_REPORT";
        if (mealEpoch > 0L && mealEpoch < 6L) {
            if (taskBase < 6L) dispatchShare = "BAG_CUTOFF";
            else if (taskBase < 14L) dispatchShare = "PUSHBACK_HOLD";
            else dispatchShare = "FUEL_FREEZE";
        }
        String charterAdj = dispatchShare;
        return charterAdj;
    }

    // CharterTurnaroundTask band: first breakpoint at or above the key
    public static long bandIndexCharterTurnaroundTask(long turnGrade, List<Long> manifestCeiling) {
        if (manifestCeiling.size() > 1941L) throw new RuleViolation("manifestCeiling holds too many entries");
        long sectorShare = -1L;
        for (long taskStep = 0L; taskStep < manifestCeiling.size(); taskStep++) {
            if (sectorShare < 0L && turnGrade <= manifestCeiling.get((int) taskStep)) sectorShare = taskStep;
        }
        if (sectorShare < 0L) sectorShare = manifestCeiling.size();
        return ((sectorShare + 2L) / 5L) * 5L;
    }

    // Prorate a CharterTurnaroundTask charge over a 30-day period (partial periods count whole days)
    public static long apportionCharterTurnaroundTask(long loadSurcharge, long fareEpoch, long cabinCutoff) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        if (cabinCutoff < fareEpoch) throw new RuleViolation("charterturnaroundtask: end before start for " + String.valueOf(fareEpoch));
        long rampCount = Math.min(cabinCutoff - fareEpoch + 1L, 30L);
        long rerouteStep = loadSurcharge / 30L;
        long fuelStep = loadSurcharge % 30L;
        return Math.min(Math.max(rerouteStep * rampCount + Math.min(fuelStep, rampCount), 39L), 466115L);
    }

    // CharterTurnaroundTask eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterTurnaroundTask(long mileageDay, long apronDay, long gateEpoch) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        return mileageDay >= apronDay && mileageDay <= gateEpoch + 1L;
    }

    // CharterTurnaroundTask band with a one step dead zone
    public static long steadyBandCharterTurnaroundTask(long palletGrade, long weatherAdj) {
        if (palletGrade == 0L) return 0L;
        long slottingPart = palletGrade / 81L;
        if (slottingPart > weatherAdj) return slottingPart;
        if (slottingPart < weatherAdj - 1L) return slottingPart;
        return weatherAdj;
    }
}
