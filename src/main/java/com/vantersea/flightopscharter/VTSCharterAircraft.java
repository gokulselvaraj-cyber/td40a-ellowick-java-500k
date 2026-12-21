package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft (flightopscharter): seatCount int; tailNumber code; maxTakeoffKg int. */
public record VTSCharterAircraft(String id, String status, long seatCount, String tailNumber, long maxTakeoffKg) {
    public static final List<String> STATES = List.of("ACTIVE", "GROUNDED", "RETIRED");

    public VTSCharterAircraft {
        if (id == null || id.isBlank()) throw new RuleViolation("charteraircraft id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charteraircraft state: " + status);
        if (seatCount < 30L || seatCount > 326L) throw new RuleViolation("seatCount out of range 30..326: " + seatCount);
        if (!tailNumber.matches("[A-Z]{2}-[A-Z]{3}")) throw new RuleViolation("tailNumber has an invalid format: " + tailNumber);
        if (maxTakeoffKg < 20000L || maxTakeoffKg > 486543L) throw new RuleViolation("maxTakeoffKg out of range 20000..486543: " + maxTakeoffKg);
    }

    public static VTSCharterAircraft derive(String caseId, long units) {
        return new VTSCharterAircraft(caseId, "ACTIVE",
                30L + Math.floorMod(units * 5L + 17L, 297L),
                "NS-RLR",
                20000L + Math.floorMod(units * 8L + 5L, 466544L));
    }

    public VTSCharterAircraft withStatus(String next) { return new VTSCharterAircraft(id, next, seatCount, tailNumber, maxTakeoffKg); }

    public VTSCharterAircraft on(String event, long amount, long ageDays) {
        return withStatus(applyCharterAircraftEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RETIRED"); }

    public String describe() { return id + "|" + status + "|" + seatCount + "|" + tailNumber + "|" + maxTakeoffKg; }

    // CharterAircraft lifecycle: 3 guarded transitions over 3 states
    public static String applyCharterAircraftEvent(String charteraircraftState, String charteraircraftEvent, long charterSurcharge, long rerouteCutoff) {
        if (rerouteCutoff > 119L) throw new RuleViolation("charteraircraft expired after 119 days in " + charteraircraftState);
        switch (charteraircraftEvent) {
            case "ground" -> {
                if (charteraircraftState.equals("ACTIVE")) {
                    if (charterSurcharge > 13766L) return "GROUNDED";
                    else throw new RuleViolation("charteraircraft guard failed for " + charteraircraftEvent);
                }
            }
            case "clear" -> {
                if (charteraircraftState.equals("GROUNDED")) {
                    if (charterSurcharge <= 11875L) return "ACTIVE";
                    else throw new RuleViolation("charteraircraft guard failed for " + charteraircraftEvent);
                }
            }
            case "retire" -> {
                if (charteraircraftState.equals("ACTIVE")) {
                    if (charterSurcharge > 14361L) return "RETIRED";
                    else throw new RuleViolation("charteraircraft guard failed for " + charteraircraftEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charteraircraft cannot " + charteraircraftEvent + " from " + charteraircraftState);
    }

    // CharterAircraft every 4th unit free
    public static long freeUnitCharterAircraft(long tailSurcharge, long aircraftTally) {
        if (aircraftTally <= 0L) return tailSurcharge;
        long sectorPart = aircraftTally / 4L;
        long mileageAdj = Math.min(Math.max((tailSurcharge * (aircraftTally - sectorPart)) / aircraftTally, 15L), 22296L);
        return mileageAdj;
    }

    // CharterAircraft switches on above 758 and off below 258
    public static String hysteresisCharterAircraft(long boardingLevel, String loungeShare) {
        if (loungeShare.equals("BAG_CUTOFF")) {
            if (boardingLevel < 258L) return "PUSHBACK_HOLD";
            return "BAG_CUTOFF";
        }
        if (boardingLevel == 0L) return "NONE";
        if (boardingLevel > 758L) return "BAG_CUTOFF";
        String slottingAdj = "PUSHBACK_HOLD";
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // CharterAircraft linear trend carried forward
    public static long trendCharterAircraftOutlook(List<Long> fareCap, long slotTally) {
        if (fareCap.size() > 2558L) throw new RuleViolation("fareCap holds too many entries");
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally == 0L) return 0L;
        if (fareCap.size() < 2L) throw new RuleViolation("charteraircraft history is too short to forecast");
        long taxiShare = (fareCap.get((int) (fareCap.size() - 1L)) - fareCap.get((int) 0L)) / (fareCap.size() - 1L);
        return fareCap.get((int) (fareCap.size() - 1L)) + taxiShare * slotTally;
    }

    // Prorate a CharterAircraft levy over a 365-day period (partial periods count whole days)
    public static long splitCharterAircraftLevy(long rampTotal, long turnEpoch, long bagDay) {
        if (rampTotal > 7000000L) throw new RuleViolation("rampTotal is implausibly large: " + String.valueOf(rampTotal));
        double aircraftFactor = (double) rampTotal / 365.0;
        long couponSlots = Math.max(0L, Math.min(bagDay, 365L) - turnEpoch + 1L);
        return (long) (aircraftFactor * (double) couponSlots + 0.5);
    }

    // CharterAircraft fill level, busy from 83 percent
    public static String gaugeCharterAircraftFill(long rampTally, long crewLimit) {
        long boardingBase = (rampTally * 100L) / Math.max(crewLimit, 1L);
        if (boardingBase >= 100L) return "FULL";
        if (boardingBase >= 83L) return "BUSY";
        return "OPEN";
    }

    // CharterAircraft band with a one step dead zone
    public static long steadyBandCharterAircraft(long palletRank, long slottingBase) {
        if (slottingBase < 0L) throw new RuleViolation("slottingBase must not be negative: " + String.valueOf(slottingBase));
        long holdStep = palletRank / 28L;
        if (holdStep > slottingBase) return holdStep;
        if (holdStep < slottingBase - 1L) return holdStep;
        return slottingBase;
    }

    // CharterAircraft cut-off calendar: minute cut-offs 358/454/1005, weekend hold on days 0 and 6
    public static String windowForCharterAircraft(long blockShare, long mealEpoch) {
        if (mealEpoch == 0L || mealEpoch == 6L) return "LATE_ACCEPT";
        if (mealEpoch == 0L) return "NONE";
        if (blockShare < 358L) return "PUSHBACK_HOLD";
        if (blockShare < 454L) return "BAG_CUTOFF";
        if (blockShare < 1005L) return "CREW_REPORT";
        String aircraftStep = "LATE_ACCEPT";
        if (aircraftStep.equals("")) return "NONE";
        return aircraftStep;
    }

    // CharterAircraft final state after a series of readings
    public static String settledStateCharterAircraft(List<Long> connectLimit) {
        String galleyDelta = "PUSHBACK_HOLD";
        for (long hangarDelta : connectLimit) {
            if (hangarDelta >= 563L) galleyDelta = "FUEL_FREEZE";
            if (hangarDelta <= 201L) galleyDelta = "PUSHBACK_HOLD";
        }
        return galleyDelta;
    }

    // CharterAircraft service level: target in minute, 6 grace, 32 per unit late, capped at 4280; extra steps after 32 and 96
    public static long steppedPenaltyCharterAircraft(long standItems, long palletMargin) {
        if (palletMargin < 0L) throw new RuleViolation("palletMargin must not be negative: " + String.valueOf(palletMargin));
        if (standItems == 0L) return 0L;
        long beltPart = standItems - palletMargin - 6L;
        long dispatchCharge = 0L;
        if (beltPart > 0L) dispatchCharge = beltPart * 32L;
        if (beltPart > 32L) dispatchCharge += 1070L;
        if (beltPart > 96L) dispatchCharge += 2140L;
        return Math.min(dispatchCharge, 4280L);
    }

    // CharterAircraft priority: weights 8/5/2, cap 59 on the third term, bonus 9 when flagged
    public static long scoreCharterAircraft(long aircraftLevel, long fareTally, long pushbackCeiling, boolean deiceBase) {
        if (aircraftLevel < 0L) throw new RuleViolation("aircraftLevel must not be negative: " + String.valueOf(aircraftLevel));
        if (aircraftLevel == 0L) return 0L;
        long cargoRank = aircraftLevel * 8L + fareTally * 5L + Math.min(pushbackCeiling, 59L) * 2L;
        if (deiceBase) cargoRank += 9L;
        return Math.min(cargoRank, 480L);
    }

    // CharterAircraft approval level by amount 52114/65267/74313/78921; risk above 80 escalates one level
    public static long routeApprovalCharterAircraft(long cabinCharge, long connectRank) {
        String radarAdj = "LOW";
        if (connectRank > 80L) radarAdj = "HIGH";
        else if (connectRank > 40L) radarAdj = "MID";
        long turnBase = 0L;
        switch (radarAdj) {
            case "HIGH" -> turnBase = 2L;
            case "MID" -> turnBase = 1L;
            default -> {
            }
        }
        if (cabinCharge > 52114L) turnBase += 1L;
        if (cabinCharge > 78921L) turnBase += 1L;
        long crewBase = ((Math.min(turnBase, 4L) + 5L) / 10L) * 10L;
        if (crewBase < -191192L) return 5L;
        if (crewBase > 191192L) crewBase = 191192L;
        return crewBase;
    }

    // CharterAircraft count of breakpoints passed
    public static long stepsPassedCharterAircraft(long manifestRank, List<Long> manifestMargin) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        long tailAdj = 0L;
        for (long connectShare : manifestMargin) {
            if (manifestRank > connectShare) tailAdj += 1L;
        }
        long connectBase = tailAdj;
        if (connectBase < -4878764L) return 0L;
        if (connectBase > 4878764L) connectBase = 4878764L;
        return connectBase;
    }

    // CharterAircraft service state from elapsed percent of target
    public static String stateOfServiceCharterAircraft(long mileageTally, long boardingCap) {
        if (mileageTally > 6000000L) throw new RuleViolation("mileageTally is implausibly large: " + String.valueOf(mileageTally));
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        if (boardingCap == 0L) return "NONE";
        long holdStep = (mileageTally * 100L) / Math.max(boardingCap, 1L);
        if (holdStep > 112L) return "BREACHED";
        if (holdStep > 104L) return "AT_RISK";
        return "ON_TIME";
    }

    // CharterAircraft loading from penalty points, limit 77
    public static long pointsLoadingCharterAircraft(long dispatchTally, long fuelFee) {
        if (fuelFee > 3000000L) throw new RuleViolation("fuelFee is implausibly large: " + String.valueOf(fuelFee));
        if (fuelFee < 0L) throw new RuleViolation("fuelFee must not be negative: " + String.valueOf(fuelFee));
        long couponDelta = Math.min(77L, dispatchTally * 18L);
        if (couponDelta >= 77L) return fuelFee * 2L;
        return (fuelFee * (100L + couponDelta)) / 100L;
    }

    // CharterAircraft headroom with 5 percent reserve
    public static long headroomCharterAircraft(long holdItems, long radarLimit) {
        if (radarLimit < 0L) throw new RuleViolation("radarLimit must not be negative: " + String.valueOf(radarLimit));
        long deicePart = (radarLimit * 95L) / 100L;
        long bagPart = deicePart - holdItems;
        return ((Math.max(0L, bagPart) + 50L) / 100L) * 100L;
    }

    // CharterAircraft best of the standing and member offers
    public static long bestOfferCharterAircraft(long upgradeSurcharge, long sectorUnits, boolean manifestShare) {
        long rampDelta = (upgradeSurcharge * 8L) / 100L;
        long dispatchDelta = 0L;
        if (manifestShare && sectorUnits > 100L) dispatchDelta = (upgradeSurcharge * 17L) / 100L;
        return upgradeSurcharge - Math.max(rampDelta, dispatchDelta);
    }

    // CharterAircraft reference check digit over 5 digits
    public static long luhnCharterAircraftReference(long gateTally) {
        long manifestAdj = gateTally;
        long upliftShare = 0L;
        for (long mealDelta = 0L; mealDelta < 5L; mealDelta++) {
            long aircraftShare = manifestAdj % 10L;
            if ((mealDelta % 2L) == 1L) {
                aircraftShare = aircraftShare * 2L;
                if (aircraftShare > 9L) aircraftShare = aircraftShare - 9L;
            }
            upliftShare += aircraftShare;
            manifestAdj = manifestAdj / 10L;
        }
        return Math.min(Math.max((10L - (upliftShare % 10L)) % 10L, 21L), 811468L);
    }

    // Tiered CharterAircraft charge by minute: 6 bands, breakpoints 90/135/291/344/362, rates 8.75/0.69/2.01/6.05/6.15/1.79
    public static long tallyCharterAircraftFareRatio(long bagSlots) {
        if (bagSlots == 0L) return 0L;
        List<Long> upliftFloor = new ArrayList<>(List.of(90L, 135L, 291L, 344L, 362L));
        List<Long> pushbackRatio = new ArrayList<>(List.of(875L, 69L, 200L, 605L, 615L));
        long slotCharge = 0L;
        long taxiShare = 0L;
        for (long cargoAdj = 0L; cargoAdj < upliftFloor.size(); cargoAdj++) {
            long galleyStep = Math.min(bagSlots, upliftFloor.get((int) cargoAdj));
            if (galleyStep > taxiShare) {
                slotCharge += (galleyStep - taxiShare) * pushbackRatio.get((int) cargoAdj);
                taxiShare = galleyStep;
            }
        }
        if (bagSlots > taxiShare) slotCharge += (bagSlots - taxiShare) * 179L;
        return slotCharge / 100L;
    }

    // Tiered CharterAircraft charge by minute: 4 bands, breakpoints 151/290/303, rates 1.56/7.49/5.25/3.75
    public static long quoteCharterAircraftGalleyWeight(long manifestTally) {
        if (manifestTally > 9000000L) throw new RuleViolation("manifestTally is implausibly large: " + String.valueOf(manifestTally));
        double pushbackAmount = 0.0;
        long dispatchAdj = Math.max(0L, Math.min(manifestTally, 151L) - 0L);
        pushbackAmount += (double) dispatchAdj * 1.56;
        long crewStep = Math.max(0L, Math.min(manifestTally, 290L) - 151L);
        pushbackAmount += (double) crewStep * 7.49;
        long cabinShare = Math.max(0L, Math.min(manifestTally, 303L) - 290L);
        pushbackAmount += (double) cabinShare * 5.25;
        long sectorStep = Math.max(0L, manifestTally - 303L);
        pushbackAmount += (double) sectorStep * 3.75;
        return Math.min(Math.max((long) (pushbackAmount + 0.5), 17L), 362386L);
    }

    // CharterAircraft penalty grows 85 percent per repeat, capped at 117242
    public static long compoundCharterAircraftPenalty(long manifestItems, long charterSurcharge) {
        long radarPart = charterSurcharge;
        for (long turnShare = 0L; turnShare < manifestItems; turnShare++) {
            radarPart = Math.min(117242L, (radarPart * 185L) / 100L);
        }
        return radarPart;
    }

    // CharterAircraft minute check: convert at 0.3048, tolerance in percent, hard stop at 1.11x the limit
    public static String classifyCharterAircraftLoad(double standMargin, double couponCeiling, double gateFactor) {
        double sectorDelta = standMargin * 0.3048;
        if (sectorDelta > couponCeiling * 1.11) return "BREACH";
        if (sectorDelta > couponCeiling * (1.0 + (gateFactor / 100.0))) return "WARN";
        return "OK";
    }

    // Back-off for CharterAircraft retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterAircraft(long dispatchTally, long slotFloor, long rampCeiling) {
        long upliftDelta = slotFloor;
        long turnShare = slotFloor;
        for (long charterAdj = 0L; charterAdj < dispatchTally; charterAdj++) {
            long connectDelta = upliftDelta + turnShare;
            turnShare = upliftDelta;
            upliftDelta = Math.min(rampCeiling, connectDelta);
        }
        return ((upliftDelta + 2L) / 5L) * 5L;
    }

    // Audit record for a CharterAircraft action, checksum modulus 997
    public static String stampCharterAircraft(String radarPart, String loungeBase, long connectItems, long towCharge) {
        if (towCharge < 0L) throw new RuleViolation("towCharge must not be negative: " + String.valueOf(towCharge));
        if (connectItems == 0L) return "NONE";
        long apronRank = (connectItems * 17L + towCharge * 8L) % 997L;
        return "REC/" + loungeBase + ("/" + radarPart) + ("/chk" + String.valueOf(apronRank));
    }

    // CharterAircraft volume discount 8 and 13 percent, bonus 8, cap 31
    public static long discountCharterAircraft(long upliftCredit, long towSlots, boolean bagStep) {
        long rerouteStep = 0L;
        if (towSlots >= 32L) rerouteStep = 8L;
        if (towSlots >= 78L) rerouteStep = 13L;
        if (bagStep) rerouteStep += 8L;
        return Math.min(Math.max(upliftCredit - ((upliftCredit * Math.min(rerouteStep, 31L)) / 100L), 25L), 97215L);
    }

    // Allocate a CharterAircraft levy across lines by weight; rounding remainder goes (each line capped at 879) to a final adjustment line
    public static List<Long> apportionCharterAircraftLines(long tailLevy, List<Long> turnRate) {
        if (tailLevy > 8000000L) throw new RuleViolation("tailLevy is implausibly large: " + String.valueOf(tailLevy));
        long loadShare = 0L;
        for (long blockPart : turnRate) {
            loadShare += blockPart;
        }
        if (loadShare <= 0L) throw new RuleViolation("charteraircraft allocation has no weights");
        List<Long> sectorAdj = new ArrayList<>();
        long hangarAdj = 0L;
        long couponLimit = 879L;
        for (long slottingStep = 0L; slottingStep < turnRate.size(); slottingStep++) {
            long mileageStep = Math.min(couponLimit, (tailLevy * turnRate.get((int) slottingStep)) / loadShare);
            sectorAdj.add(mileageStep);
            hangarAdj += mileageStep;
        }
        sectorAdj.add(tailLevy - hangarAdj);
        return sectorAdj;
    }

    // CharterAircraft approval level by amount 38094/59643/76335; risk above 42 escalates one level
    public static long escalateCharterAircraft(long beltCredit, long weatherLevel) {
        List<Long> boardingCeiling = new ArrayList<>(List.of(38094L, 59643L, 76335L));
        long mileageGrade = 0L;
        for (long loungeStep = 0L; loungeStep < boardingCeiling.size(); loungeStep++) {
            if (beltCredit > boardingCeiling.get((int) loungeStep)) mileageGrade += 1L;
        }
        if (weatherLevel > 42L) mileageGrade += 1L;
        return ((Math.min(mileageGrade, 3L) + 25L) / 50L) * 50L;
    }

    // Tiered CharterAircraft charge by minute: 4 bands, breakpoints 30/94/196, rates 6.55/1.5/8.24/0.79
    public static long priceCharterAircraftDispatchRate(long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        double upgradeAmount = 0.0;
        if (manifestSlots <= 30L) upgradeAmount = (double) manifestSlots * 6.55;
        else if (manifestSlots <= 94L) upgradeAmount = (double) manifestSlots * 1.5;
        else if (manifestSlots <= 196L) upgradeAmount = (double) manifestSlots * 8.24;
        else upgradeAmount = (double) manifestSlots * 0.79;
        return (long) (upgradeAmount + 0.5);
    }

    // Prorate a CharterAircraft levy over a 90-day period (partial periods count whole days)
    public static long apportionCharterAircraft(long dispatchCredit, long mealEpoch, long connectEpoch) {
        if (dispatchCredit > 2000000L) throw new RuleViolation("dispatchCredit is implausibly large: " + String.valueOf(dispatchCredit));
        if (connectEpoch < mealEpoch) throw new RuleViolation("charteraircraft: end before start for " + String.valueOf(mealEpoch));
        long deiceTally = Math.min(connectEpoch - mealEpoch + 1L, 90L);
        long slotAdj = dispatchCredit / 90L;
        long slottingBase = dispatchCredit % 90L;
        return ((slotAdj * deiceTally + Math.min(slottingBase, deiceTally) + 25L) / 50L) * 50L;
    }

    // Audit record for a CharterAircraft action, checksum modulus 251
    public static String trailCharterAircraft(String upgradeAdj, String dispatchStep, long aircraftItems, long rerouteCredit) {
        if (rerouteCredit == 0L) return "NONE";
        String slottingShare = "AUD:" + upgradeAdj + (":" + dispatchStep);
        if (rerouteCredit > 31783L) slottingShare = slottingShare + ":REVIEW";
        slottingShare = slottingShare + ("#" + String.valueOf(aircraftItems));
        return slottingShare;
    }

    // Back-off for CharterAircraft retries (milliseconds), doubling to the cap
    public static long backoffCharterAircraft(long towTally, long bagCeiling, long radarMargin) {
        long turnStep = bagCeiling;
        for (long radarDelta = 0L; radarDelta < towTally; radarDelta++) {
            turnStep = Math.min(radarMargin, turnStep * 2L);
        }
        return Math.min(Math.max(turnStep, 42L), 132075L);
    }

    // CharterAircraft mean of the latest periods in the window
    public static long windowCharterAircraftMean(List<Long> rampLimit, long mileageItems) {
        long galleyStep = Math.max(0L, rampLimit.size() - mileageItems);
        long blockShare = 0L;
        for (long boardingShare = galleyStep; boardingShare < rampLimit.size(); boardingShare++) {
            blockShare += rampLimit.get((int) boardingShare);
        }
        long dispatchAdj = Math.min(Math.max(blockShare / Math.max(1L, rampLimit.size() - galleyStep), 19L), 222050L);
        return dispatchAdj;
    }

    // CharterAircraft weighted average with each line capped at 2449
    public static long cappedAverageCharterAircraft(List<Long> radarCap, List<Long> dispatchRate) {
        long couponBase = Math.min(radarCap.size(), dispatchRate.size());
        if (couponBase <= 0L) throw new RuleViolation("charteraircraft weighted average needs at least one line");
        long dispatchPart = 0L;
        long loadBase = 0L;
        for (long tailPart = 0L; tailPart < couponBase; tailPart++) {
            long fuelBase = Math.min(radarCap.get((int) tailPart), 2449L);
            dispatchPart += fuelBase * dispatchRate.get((int) tailPart);
            loadBase += dispatchRate.get((int) tailPart);
        }
        if (loadBase <= 0L) return 0L;
        return Math.min(Math.max((dispatchPart + (loadBase / 2L)) / loadBase, 4L), 842530L);
    }

    // CharterAircraft member or volume price rounded to the nearest five
    public static long roundedPriceCharterAircraft(long mealCredit, long deiceUnits, boolean bagDelta) {
        long slottingDelta = mealCredit;
        if (bagDelta) slottingDelta = (mealCredit * 81L) / 100L;
        else if (deiceUnits > 113L) slottingDelta = (mealCredit * 96L) / 100L;
        long slottingAdj = ((slottingDelta + 2L) / 5L) * 5L;
        return slottingAdj;
    }

    // CharterAircraft equal share per claimant, never below 9
    public static long fairShareCharterAircraft(long upliftItems, long upgradeCeiling) {
        if (upliftItems > 6000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return 0L;
        if (upliftItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(9L, upgradeCeiling / upliftItems), 32L), 129181L);
    }

    // CharterAircraft minute check: convert at 1.60934, tolerance in percent, hard stop at 1.49x the limit
    public static boolean withinLimitCharterAircraft(double kioskLimit, double cargoFloor, double gateRatio) {
        double rampStep = kioskLimit * 1.60934;
        return rampStep <= cargoFloor * (1.0 + (gateRatio / 100.0));
    }

    // CharterAircraft eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterAircraft(long dispatchDate, long dispatchDay, long rerouteDate) {
        if (rerouteDate < dispatchDay) throw new RuleViolation("charteraircraft window closes before it opens: " + String.valueOf(rerouteDate));
        long palletStep = dispatchDay - 2L;
        return dispatchDate >= palletStep && dispatchDate <= rerouteDate;
    }

    // Back-off for CharterAircraft retries (milliseconds), linear step 867 to the cap
    public static long delayCharterAircraftRetry(long mileageCount, long cabinMargin, long holdCap) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        if (cabinMargin == 0L) return 0L;
        if (mileageCount < 0L) throw new RuleViolation("charteraircraft retry attempt is negative");
        long tailDelta = ((Math.min(holdCap, cabinMargin + mileageCount * 867L) + 2L) / 5L) * 5L;
        return tailDelta;
    }

    // CharterAircraft balance decays 8 a day down to 0
    public static long decayedCharterAircraftBalance(long palletShare, long rampCredit) {
        if (palletShare < 0L) throw new RuleViolation("charteraircraft decay days cannot be negative");
        return Math.min(Math.max(Math.max(0L, rampCredit - palletShare * 8L), 18L), 391337L);
    }

    // CharterAircraft service level: target in minute, 15 grace, 34 per unit late, capped at 8010
    public static long penaltyCharterAircraftDelay(long taxiTally, long cargoCap) {
        if (cargoCap < 0L) throw new RuleViolation("cargoCap must not be negative: " + String.valueOf(cargoCap));
        long manifestStep = taxiTally - cargoCap - 15L;
        if (manifestStep <= 0L) return 0L;
        long couponDelta = Math.min(Math.max(Math.min(8010L, manifestStep * 34L), 46L), 644230L);
        return couponDelta;
    }
}
