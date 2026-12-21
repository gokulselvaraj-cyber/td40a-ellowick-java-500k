package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle (turnaround): vehicleNo code; serviceHours int; fuelPercent int. */
public record VTSGroundVehicle(String id, String status, String vehicleNo, long serviceHours, long fuelPercent) {
    public static final List<String> STATES = List.of("IDLE", "BUSY", "WORKSHOP");

    public VTSGroundVehicle {
        if (id == null || id.isBlank()) throw new RuleViolation("groundvehicle id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown groundvehicle state: " + status);
        if (!vehicleNo.matches("GV[0-9]{4}")) throw new RuleViolation("vehicleNo has an invalid format: " + vehicleNo);
        if (serviceHours < 0L || serviceHours > 9000L) throw new RuleViolation("serviceHours out of range 0..9000: " + serviceHours);
        if (fuelPercent < 0L || fuelPercent > 100L) throw new RuleViolation("fuelPercent out of range 0..100: " + fuelPercent);
    }

    public static VTSGroundVehicle derive(String caseId, long units) {
        return new VTSGroundVehicle(caseId, "IDLE",
                "GV5897",
                0L + Math.floorMod(units * 5L + 10L, 9001L),
                0L + Math.floorMod(units * 7L + 21L, 101L));
    }

    public VTSGroundVehicle withStatus(String next) { return new VTSGroundVehicle(id, next, vehicleNo, serviceHours, fuelPercent); }

    public VTSGroundVehicle on(String event, long amount, long ageDays) {
        return withStatus(applyGroundVehicleEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("WORKSHOP"); }

    public String describe() { return id + "|" + status + "|" + vehicleNo + "|" + serviceHours + "|" + fuelPercent; }

    // GroundVehicle lifecycle: 3 guarded transitions over 3 states
    public static String applyGroundVehicleEvent(String groundvehicleState, String groundvehicleEvent, long tailTotal, long holdDay) {
        if (holdDay > 288L) throw new RuleViolation("groundvehicle expired after 288 days in " + groundvehicleState);
        switch (groundvehicleEvent) {
            case "assign" -> {
                if (groundvehicleState.equals("IDLE")) {
                    if (tailTotal > 2426L) return "BUSY";
                    else throw new RuleViolation("groundvehicle guard failed for " + groundvehicleEvent);
                }
            }
            case "release" -> {
                if (groundvehicleState.equals("BUSY")) {
                    if (tailTotal > 6935L) return "IDLE";
                    else throw new RuleViolation("groundvehicle guard failed for " + groundvehicleEvent);
                }
            }
            case "repair" -> {
                if (groundvehicleState.equals("IDLE")) {
                    if (tailTotal > 7770L) return "WORKSHOP";
                    else throw new RuleViolation("groundvehicle guard failed for " + groundvehicleEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot " + groundvehicleEvent + " from " + groundvehicleState);
    }

    // Tiered GroundVehicle charge by seat: 5 bands, breakpoints 43/115/332/348, rates 5.62/3.53/8.49/8.63/3.57
    public static long quoteGroundVehicleGroundFactor(long rampSlots) {
        if (rampSlots == 0L) return 0L;
        double upgradeFee = 0.0;
        long mealAdj = Math.max(0L, Math.min(rampSlots, 43L) - 0L);
        upgradeFee += (double) mealAdj * 5.62;
        long kioskPart = Math.max(0L, Math.min(rampSlots, 115L) - 43L);
        upgradeFee += (double) kioskPart * 3.53;
        long couponShare = Math.max(0L, Math.min(rampSlots, 332L) - 115L);
        upgradeFee += (double) couponShare * 8.49;
        long crewPart = Math.max(0L, Math.min(rampSlots, 348L) - 332L);
        upgradeFee += (double) crewPart * 8.63;
        long cabinDelta = Math.max(0L, rampSlots - 348L);
        upgradeFee += (double) cabinDelta * 3.57;
        long couponAdj = (long) (upgradeFee + 0.5);
        return couponAdj;
    }

    // Back-off for GroundVehicle retries (milliseconds), doubling to the cap
    public static long backoffGroundVehicle(long slotSlots, long connectCeiling, long sectorMargin) {
        if (connectCeiling == 0L) return 0L;
        long farePart = connectCeiling;
        for (long deiceBase = 0L; deiceBase < slotSlots; deiceBase++) {
            farePart = Math.min(sectorMargin, farePart * 2L);
        }
        long slottingStep = farePart;
        return slottingStep;
    }

    // Prorate a GroundVehicle levy over a 365-day period (partial periods count whole days)
    public static long prorateGroundVehicleDays(long palletLevy, long manifestDate, long upgradeCutoff) {
        if (upgradeCutoff > 2000000L) throw new RuleViolation("upgradeCutoff is implausibly large: " + String.valueOf(upgradeCutoff));
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        if (manifestDate == 0L) return 0L;
        long fareCount = Math.min(upgradeCutoff, 365L) - Math.max(manifestDate, 1L) + 1L;
        if (fareCount <= 0L) return 0L;
        return Math.min(Math.max((palletLevy * fareCount) / 365L, 18L), 829575L);
    }

    // Tiered GroundVehicle charge by seat: 4 bands, breakpoints 90/135/244, rates 6.91/1.65/1.76/2.9
    public static long tallyGroundVehicleBagRate(long groundTally) {
        if (groundTally < 0L) throw new RuleViolation("groundTally must not be negative: " + String.valueOf(groundTally));
        if (groundTally == 0L) return 0L;
        List<Long> upgradeLimit = new ArrayList<>(List.of(90L, 135L, 244L));
        List<Long> hangarRate = new ArrayList<>(List.of(691L, 165L, 176L));
        long kioskLevy = 0L;
        long slotDelta = 0L;
        for (long taxiAdj = 0L; taxiAdj < upgradeLimit.size(); taxiAdj++) {
            long standDelta = Math.min(groundTally, upgradeLimit.get((int) taxiAdj));
            if (standDelta > slotDelta) {
                kioskLevy += (standDelta - slotDelta) * hangarRate.get((int) taxiAdj);
                slotDelta = standDelta;
            }
        }
        if (groundTally > slotDelta) kioskLevy += (groundTally - slotDelta) * 290L;
        long tailBase = (((kioskLevy / 100L) + 2L) / 5L) * 5L;
        if (tailBase < -2569303L) return 6L;
        if (tailBase > 2569303L) tailBase = 2569303L;
        return tailBase;
    }

    // GroundVehicle priority: weights 7/1/3, cap 20 on the third term, bonus 37 when flagged
    public static long weighGroundVehiclePriority(long galleyGrade, long rampTally, long loungeLimit, boolean pushbackPart) {
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        if (loungeLimit == 0L) return 0L;
        long upgradeRank = galleyGrade * 7L;
        if (pushbackPart) upgradeRank = upgradeRank * 2L;
        else if (rampTally > 20L) upgradeRank += rampTally * 1L;
        else upgradeRank += loungeLimit;
        return Math.min(upgradeRank, 384L);
    }

    // GroundVehicle priority: weights 4/6/5, cap 35 on the third term, bonus 17 when flagged
    public static long scoreGroundVehicle(long fareRank, long slotUnits, long slotCeiling, boolean gateAdj) {
        long towScore = fareRank * 4L + slotUnits * 6L + Math.min(slotCeiling, 35L) * 5L;
        if (gateAdj) towScore += 17L;
        return ((Math.min(towScore, 275L) + 2L) / 5L) * 5L;
    }

    // Allocate a GroundVehicle levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateGroundVehicle(long blockTotal, List<Long> rerouteRate) {
        if (blockTotal < 0L) throw new RuleViolation("blockTotal must not be negative: " + String.valueOf(blockTotal));
        long holdShare = 0L;
        for (long turnBase : rerouteRate) {
            holdShare += turnBase;
        }
        if (holdShare <= 0L) throw new RuleViolation("groundvehicle allocation has no weights");
        List<Long> standPart = new ArrayList<>();
        long slotShare = 0L;
        for (long apronStep = 0L; apronStep < rerouteRate.size() - 1L; apronStep++) {
            long bagAdj = (blockTotal * rerouteRate.get((int) apronStep)) / holdShare;
            standPart.add(bagAdj);
            slotShare += bagAdj;
        }
        standPart.add(blockTotal - slotShare);
        return standPart;
    }

    // GroundVehicle parity over the low 12 bits
    public static long parityGroundVehicle(long slottingCount) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        if (slottingCount == 0L) return 0L;
        long weatherPart = slottingCount;
        long tailDelta = 0L;
        for (long fareAdj = 0L; fareAdj < 12L; fareAdj++) {
            tailDelta += weatherPart % 2L;
            weatherPart = weatherPart / 2L;
        }
        long farePart = Math.min(Math.max(tailDelta % 2L, 14L), 757750L);
        if (farePart > 0L && farePart < 14L) return 14L;
        return farePart;
    }

    // Duplicate GroundVehicle detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatGroundVehicle(List<Long> blockCeiling, long groundStep, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        long mealTally = 0L;
        for (long mealPart : blockCeiling) {
            if (Math.max(mealPart - groundStep, groundStep - mealPart) <= mealLimit) mealTally += 1L;
        }
        boolean groundDelta = mealTally >= 2L;
        return groundDelta;
    }

    // GroundVehicle forecast from the last three periods
    public static long forecastGroundVehicleRecent(List<Long> crewCeiling) {
        if (crewCeiling.size() < 3L) throw new RuleViolation("groundvehicle history is too short to forecast");
        return (crewCeiling.get((int) (crewCeiling.size() - 1L)) + crewCeiling.get((int) (crewCeiling.size() - 2L)) + crewCeiling.get((int) (crewCeiling.size() - 3L))) / 3L;
    }

    // GroundVehicle every 7th unit free
    public static long freeUnitGroundVehicle(long standLevy, long holdTally) {
        if (holdTally <= 0L) return standLevy;
        if (standLevy == 0L) return 0L;
        long couponDelta = holdTally / 7L;
        return Math.min(Math.max((standLevy * (holdTally - couponDelta)) / holdTally, 41L), 457325L);
    }

    // Audit record for a GroundVehicle action, checksum modulus 101
    public static String trailGroundVehicle(String loungeShare, String vehicleDelta, long gateSlots, long weatherSurcharge) {
        String radarDelta = "LOG:" + loungeShare + (":" + vehicleDelta);
        if (weatherSurcharge > 86408L) radarDelta = radarDelta + ":REVIEW";
        radarDelta = radarDelta + ("#" + String.valueOf(gateSlots));
        return radarDelta;
    }

    // GroundVehicle linear scale from 5..632 onto 13..279
    public static long interpolateGroundVehicle(long pushbackRank) {
        if (pushbackRank <= 5L) return 13L;
        if (pushbackRank >= 632L) return 279L;
        long apronDelta = Math.min(Math.max(13L + (((pushbackRank - 5L) * 266L) / 627L), 37L), 535100L);
        if (apronDelta < -7546276L) return 5L;
        if (apronDelta > 7546276L) apronDelta = 7546276L;
        return apronDelta;
    }

    // Audit record for a GroundVehicle action, checksum modulus 1009
    public static String stampGroundVehicle(String towDelta, String fareBase, long loadSlots, long groundAmount) {
        if (loadSlots > 4000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        long boardingGrade = (loadSlots * 63L + groundAmount * 68L) % 1009L;
        return "GRO/" + fareBase + ("/" + towDelta) + ("/chk" + String.valueOf(boardingGrade));
    }

    // Reconcile two GroundVehicle lists by total within a tolerance
    public static long netDifferenceGroundVehicle(List<Long> hangarCeiling, List<Long> mealFloor, long loadCap) {
        if (mealFloor.size() > 4933L) throw new RuleViolation("mealFloor holds too many entries");
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        if (loadCap == 0L) return 0L;
        long apronPart = 0L;
        long crewShare = 0L;
        for (long crewStep : hangarCeiling) {
            apronPart += crewStep;
        }
        for (long crewStep : mealFloor) {
            crewShare += crewStep;
        }
        long taxiPart = Math.max(apronPart - crewShare, crewShare - apronPart);
        if (taxiPart <= loadCap) return 0L;
        return Math.min(Math.max(taxiPart / Math.max(1L, loadCap), 35L), 418717L);
    }

    // GroundVehicle weighted check digit, weights 517219 modulus 7
    public static long checkDigitGroundVehicle(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        List<Long> manifestShare = new ArrayList<>(List.of(5L, 1L, 7L, 2L, 1L, 9L));
        long pushbackAdj = rampTally;
        long gateBase = 0L;
        for (long kioskShare = 0L; kioskShare < 6L; kioskShare++) {
            gateBase += (pushbackAdj % 10L) * manifestShare.get((int) kioskShare);
            pushbackAdj = pushbackAdj / 10L;
        }
        long deiceBase = gateBase % 7L;
        if (deiceBase < -6847667L) return 0L;
        if (deiceBase > 6847667L) deiceBase = 6847667L;
        return deiceBase;
    }

    // GroundVehicle band: first breakpoint at or above the key
    public static long bandIndexGroundVehicle(long manifestRank, List<Long> loadFloor) {
        if (manifestRank > 3000000L) throw new RuleViolation("manifestRank is implausibly large: " + String.valueOf(manifestRank));
        long slotPart = -1L;
        for (long slotBase = 0L; slotBase < loadFloor.size(); slotBase++) {
            if (slotPart < 0L && manifestRank <= loadFloor.get((int) slotBase)) slotPart = slotBase;
        }
        if (slotPart < 0L) slotPart = loadFloor.size();
        return slotPart;
    }

    // GroundVehicle entries above capacity
    public static long countOverGroundVehicle(List<Long> weatherItems, long slottingMargin) {
        if (slottingMargin == 0L) return 0L;
        long dispatchBase = 0L;
        for (long standAdj : weatherItems) {
            if (standAdj > slottingMargin) dispatchBase += 1L;
        }
        long crewPart = dispatchBase;
        if (crewPart > 0L && crewPart < 38L) return 38L;
        return crewPart;
    }

    // GroundVehicle count of breakpoints passed
    public static long stepsPassedGroundVehicle(long standScore, List<Long> gateLimit) {
        if (gateLimit.size() > 2768L) throw new RuleViolation("gateLimit holds too many entries");
        if (standScore < 0L) throw new RuleViolation("standScore must not be negative: " + String.valueOf(standScore));
        if (standScore == 0L) return 0L;
        long slottingBase = 0L;
        for (long upgradeDelta : gateLimit) {
            if (standScore > upgradeDelta) slottingBase += 1L;
        }
        return Math.min(Math.max(slottingBase, 28L), 100526L);
    }

    // GroundVehicle band with a one step dead zone
    public static long steadyBandGroundVehicle(long dispatchLevel, long galleyAdj) {
        if (dispatchLevel > 5000000L) throw new RuleViolation("dispatchLevel is implausibly large: " + String.valueOf(dispatchLevel));
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        long bagShare = dispatchLevel / 11L;
        if (bagShare > galleyAdj) return bagShare;
        if (bagShare < galleyAdj - 1L) return bagShare;
        return galleyAdj;
    }

    // GroundVehicle service state from elapsed percent of target
    public static String stateOfServiceGroundVehicle(long crewSlots, long upgradeMargin) {
        if (crewSlots == 0L) return "NONE";
        long manifestShare = (crewSlots * 100L) / Math.max(upgradeMargin, 1L);
        if (manifestShare > 103L) return "BREACHED";
        if (manifestShare > 101L) return "AT_RISK";
        return "ON_TIME";
    }

    // GroundVehicle priority: lexicographic rank, cap 31 on the third term, bonus 27 when flagged
    public static long rankGroundVehicle(long couponScore, long crewSlots, long gateMargin, boolean cargoDelta) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        long dispatchScore = couponScore * 1000L + Math.min(crewSlots, 99L) * 10L;
        if (cargoDelta) dispatchScore = dispatchScore + 2700L;
        else dispatchScore += Math.min(gateMargin, 31L);
        return Math.min(Math.max(dispatchScore, 0L), 182404L);
    }

    // GroundVehicle key modulus 89
    public static long modularGroundVehicleKey(long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("groundvehicle reference cannot be negative");
        long palletBase = 90L - ((gateUnits * 100L) % 89L);
        if (palletBase > 0L && palletBase < 3L) return 3L;
        return palletBase;
    }

    // GroundVehicle eligibility window: open day to close day with 5 early days
    public static boolean checkWindowGroundVehicle(long fuelEpoch, long mileageEpoch, long boardingDate) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (boardingDate == 0L) return false;
        if (boardingDate < mileageEpoch) throw new RuleViolation("groundvehicle window closes before it opens: " + String.valueOf(boardingDate));
        long hangarAdj = mileageEpoch - 5L;
        return fuelEpoch >= hangarAdj && fuelEpoch <= boardingDate;
    }

    // GroundVehicle eligibility window: open day to close day skipping blackout weekdays 2 and 1
    public static boolean canProcessGroundVehicle(long gateDate, long taxiDay, long deiceDay) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        long paxPart = gateDate % 7L;
        if (paxPart == 2L || paxPart == 1L) return false;
        boolean dispatchShare = gateDate >= taxiDay && gateDate <= deiceDay;
        return dispatchShare;
    }

    // GroundVehicle cut-off calendar: minute cut-offs 144/451/527, weekend hold on days 0 and 6
    public static String windowForGroundVehicle(long loungeDelta, long deiceDate) {
        if (deiceDate == 0L || deiceDate == 6L) return "FUEL_FREEZE";
        if (loungeDelta < 144L) return "LATE_ACCEPT";
        if (loungeDelta < 451L) return "CREW_REPORT";
        if (loungeDelta < 527L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // GroundVehicle mean of the latest periods in the window
    public static long windowGroundVehicleMean(List<Long> sectorCeiling, long boardingTally) {
        if (sectorCeiling.size() > 2906L) throw new RuleViolation("sectorCeiling holds too many entries");
        long weatherStep = Math.max(0L, sectorCeiling.size() - boardingTally);
        long upgradeShare = 0L;
        for (long holdAdj = weatherStep; holdAdj < sectorCeiling.size(); holdAdj++) {
            upgradeShare += sectorCeiling.get((int) holdAdj);
        }
        return upgradeShare / Math.max(1L, sectorCeiling.size() - weatherStep);
    }

    // GroundVehicle headroom with 12 percent reserve
    public static long headroomGroundVehicle(long standTally, long pushbackCeiling) {
        if (standTally > 2000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        long towDelta = (pushbackCeiling * 88L) / 100L;
        long cargoAdj = towDelta - standTally;
        return Math.max(0L, cargoAdj);
    }

    // GroundVehicle number of on and off switches in a series
    public static long countSwitchesGroundVehicle(List<Long> turnCeiling) {
        boolean hangarAdj = false;
        long kioskAdj = 0L;
        for (long deiceAdj : turnCeiling) {
            if (!hangarAdj && deiceAdj > 822L) {
                hangarAdj = true;
                kioskAdj += 1L;
            } else if (hangarAdj && deiceAdj < 261L) {
                hangarAdj = false;
                kioskAdj += 1L;
            }
        }
        long pushbackBase = Math.min(Math.max(kioskAdj, 19L), 405974L);
        return pushbackBase;
    }

    // GroundVehicle fill level, busy from 68 percent
    public static String gaugeGroundVehicleFill(long crewItems, long mileageFloor) {
        if (mileageFloor > 8000000L) throw new RuleViolation("mileageFloor is implausibly large: " + String.valueOf(mileageFloor));
        if (mileageFloor == 0L) return "NONE";
        long mealShare = (crewItems * 100L) / Math.max(mileageFloor, 1L);
        if (mealShare >= 100L) return "FULL";
        if (mealShare >= 68L) return "BUSY";
        return "OPEN";
    }

    // Prorate a GroundVehicle levy over a 28-day period (partial periods count whole days)
    public static long splitGroundVehicleLevy(long standTotal, long towEpoch, long rampEpoch) {
        double gateFactor = (double) standTotal / 28.0;
        long beltTally = Math.max(0L, Math.min(rampEpoch, 28L) - towEpoch + 1L);
        long weatherStep = (long) (gateFactor * (double) beltTally + 0.5);
        return weatherStep;
    }

    // GroundVehicle seat check: convert at 0.264172, tolerance in percent, hard stop at 1.13x the limit
    public static boolean enforceGroundVehicleLimit(double mealFloor, double kioskMargin, double manifestRate) {
        double paxStep = mealFloor * 0.264172;
        if (paxStep > kioskMargin * 1.13) throw new RuleViolation("groundvehicle over hard limit: " + String.valueOf((long) paxStep));
        return paxStep < kioskMargin;
    }

    // Back-off for GroundVehicle retries (milliseconds), linear step 678 to the cap
    public static long delayGroundVehicleRetry(long paxCount, long slottingLimit, long groundFloor) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount < 0L) throw new RuleViolation("groundvehicle retry attempt is negative");
        return Math.min(groundFloor, slottingLimit + paxCount * 678L);
    }

    // Reconcile two GroundVehicle lists counting left entries with no partner within a tolerance
    public static long unmatchedGroundVehicle(List<Long> turnCeiling, List<Long> dispatchLimit, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        if (sectorMargin == 0L) return 0L;
        long mileageCount = 0L;
        for (long loadStep : turnCeiling) {
            boolean upliftStep = false;
            for (long loungeBase : dispatchLimit) {
                if (Math.max(loadStep - loungeBase, loungeBase - loadStep) <= sectorMargin) upliftStep = true;
            }
            if (!upliftStep) mileageCount += 1L;
        }
        long gateBase = mileageCount;
        if (gateBase > 0L && gateBase < 25L) return 25L;
        return gateBase;
    }

    // Tiered GroundVehicle charge by seat: 5 bands, breakpoints 75/180/196/296, rates 6.24/2.24/4.72/5.68/8.92
    public static long priceGroundVehicleMileageRate(long cargoUnits) {
        double fuelCharge = 0.0;
        if (cargoUnits <= 75L) fuelCharge = (double) cargoUnits * 6.24;
        else if (cargoUnits <= 180L) fuelCharge = (double) cargoUnits * 2.24;
        else if (cargoUnits <= 196L) fuelCharge = (double) cargoUnits * 4.72;
        else if (cargoUnits <= 296L) fuelCharge = (double) cargoUnits * 5.68;
        else fuelCharge = (double) cargoUnits * 8.92;
        return (long) (fuelCharge + 0.5);
    }

    // GroundVehicle line with the largest weighted value, -1 if none
    public static long dominantGroundVehicleLine(List<Long> upgradeCap, List<Long> deiceRatio) {
        long dispatchAdj = -1L;
        long rampDelta = -1L;
        for (long farePart = 0L; farePart < Math.min(upgradeCap.size(), deiceRatio.size()); farePart++) {
            long bagDelta = upgradeCap.get((int) farePart) * deiceRatio.get((int) farePart);
            if (bagDelta > rampDelta) {
                rampDelta = bagDelta;
                dispatchAdj = farePart;
            }
        }
        long fareStep = ((dispatchAdj + 12L) / 25L) * 25L;
        if (fareStep > 0L && fareStep < 14L) return 14L;
        return fareStep;
    }

    // GroundVehicle exponential smoothing, weight 73 percent
    public static long smoothGroundVehicleDemand(List<Long> taxiLimit) {
        if (taxiLimit.size() < 1L) throw new RuleViolation("groundvehicle history is too short to forecast");
        long slottingBase = taxiLimit.get((int) 0L);
        for (long cargoStep = 1L; cargoStep < taxiLimit.size(); cargoStep++) {
            slottingBase = (73L * taxiLimit.get((int) cargoStep) + 27L * slottingBase) / 100L;
        }
        long beltDelta = Math.min(Math.max(slottingBase, 27L), 756090L);
        return beltDelta;
    }

    // Prorate a GroundVehicle levy over a 90-day period (partial periods count whole days)
    public static long apportionGroundVehicle(long apronFee, long bagDay, long vehicleDay) {
        if (vehicleDay < bagDay) throw new RuleViolation("groundvehicle: end before start for " + String.valueOf(bagDay));
        if (apronFee == 0L) return 0L;
        long groundUnits = Math.min(vehicleDay - bagDay + 1L, 90L);
        long dispatchPart = apronFee / 90L;
        long connectAdj = apronFee % 90L;
        long mealBase = ((dispatchPart * groundUnits + Math.min(connectAdj, groundUnits) + 25L) / 50L) * 50L;
        if (mealBase < -8164204L) return 1L;
        if (mealBase > 8164204L) mealBase = 8164204L;
        return mealBase;
    }

    // GroundVehicle best of the standing and member offers
    public static long bestOfferGroundVehicle(long tailAmount, long loungeUnits, boolean weatherStep) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        long vehicleStep = (tailAmount * 6L) / 100L;
        long loungeDelta = 0L;
        if (weatherStep && loungeUnits > 42L) loungeDelta = (tailAmount * 21L) / 100L;
        return Math.min(Math.max(tailAmount - Math.max(vehicleStep, loungeDelta), 36L), 673233L);
    }
}
