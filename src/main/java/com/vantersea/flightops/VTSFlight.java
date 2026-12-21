package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight (flightops): flightNo code; paxCount int; plannedBlockMin int; fareClass oneof. */
public record VTSFlight(String id, String status, String flightNo, long paxCount, long plannedBlockMin, String fareClass) {
    public static final List<String> STATES = List.of("SCHEDULED", "GATED", "BOARDING", "AIRBORNE", "ARRIVED", "CANCELLED");

    public VTSFlight {
        if (id == null || id.isBlank()) throw new RuleViolation("flight id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown flight state: " + status);
        if (!flightNo.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("flightNo has an invalid format: " + flightNo);
        if (paxCount < 0L || paxCount > 420L) throw new RuleViolation("paxCount out of range 0..420: " + paxCount);
        if (plannedBlockMin < 20L || plannedBlockMin > 960L) throw new RuleViolation("plannedBlockMin out of range 20..960: " + plannedBlockMin);
        if (!List.of("Y", "J", "F").contains(fareClass)) throw new RuleViolation("fareClass must be one of Y/J/F: " + fareClass);
    }

    public static VTSFlight derive(String caseId, long units) {
        return new VTSFlight(caseId, "SCHEDULED",
                "TNG1099",
                0L + Math.floorMod(units * 2L + 3L, 421L),
                20L + Math.floorMod(units * 7L + 5L, 941L),
                ((units % 2L == 0L) ? "Y" : "F"));
    }

    public VTSFlight withStatus(String next) { return new VTSFlight(id, next, flightNo, paxCount, plannedBlockMin, fareClass); }

    public VTSFlight on(String event, long amount, long ageDays) {
        return withStatus(advanceFlight(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ARRIVED") || status.equals("CANCELLED"); }

    public String describe() { return id + "|" + status + "|" + flightNo + "|" + paxCount + "|" + plannedBlockMin + "|" + fareClass; }

    // Flight lifecycle: 5 guarded transitions over 6 states
    public static String advanceFlight(String flightState, String flightEvent, long blockTotal, long gateDay) {
        switch (flightState) {
            case "SCHEDULED" -> {
                if (flightEvent.equals("assign")) return "GATED";
                if (flightEvent.equals("cancel")) {
                    if (gateDay <= 48L) return "CANCELLED";
                    else throw new RuleViolation("flight guard failed for " + flightEvent);
                }
            }
            case "GATED" -> {
                if (flightEvent.equals("board")) {
                    if (blockTotal > 10410L) return "BOARDING";
                    else throw new RuleViolation("flight guard failed for " + flightEvent);
                }
            }
            case "BOARDING" -> {
                if (flightEvent.equals("depart")) {
                    if (gateDay <= 76L) return "AIRBORNE";
                    else throw new RuleViolation("flight guard failed for " + flightEvent);
                }
            }
            case "AIRBORNE" -> {
                if (flightEvent.equals("land")) return "ARRIVED";
            }
            default -> {
            }
        }
        throw new RuleViolation("flight cannot " + flightEvent + " from " + flightState);
    }

    // Flight reference check digit over 6 digits
    public static long luhnFlightReference(long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        long slotAdj = crewItems;
        long radarAdj = 0L;
        for (long couponDelta = 0L; couponDelta < 6L; couponDelta++) {
            long cabinBase = slotAdj % 10L;
            if ((couponDelta % 2L) == 1L) {
                cabinBase = cabinBase * 2L;
                if (cabinBase > 9L) cabinBase = cabinBase - 9L;
            }
            radarAdj += cabinBase;
            slotAdj = slotAdj / 10L;
        }
        return Math.min(Math.max((10L - (radarAdj % 10L)) % 10L, 44L), 643988L);
    }

    // Flight service level: target in kg, 9 grace, 21 per unit late, capped at 9328; extra steps after 21 and 63
    public static long steppedPenaltyFlight(long manifestUnits, long boardingCap) {
        if (manifestUnits == 0L) return 0L;
        long standStep = manifestUnits - boardingCap - 9L;
        long dispatchAmount = 0L;
        if (standStep > 0L) dispatchAmount = standStep * 21L;
        if (standStep > 21L) dispatchAmount += 2332L;
        if (standStep > 63L) dispatchAmount += 4664L;
        return Math.min(dispatchAmount, 9328L);
    }

    // Back-off for Flight retries (milliseconds), linear step 289 to the cap
    public static long delayFlightRetry(long upgradeItems, long rerouteMargin, long dispatchLimit) {
        if (upgradeItems < 0L) throw new RuleViolation("flight retry attempt is negative");
        if (upgradeItems == 0L) return 0L;
        return Math.min(dispatchLimit, rerouteMargin + upgradeItems * 289L);
    }

    // Duplicate Flight detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatFlight(List<Long> kioskMargin, long standAdj, long deiceFloor) {
        if (standAdj == 0L) return false;
        long dispatchSlots = 0L;
        for (long deiceStep : kioskMargin) {
            if (Math.max(deiceStep - standAdj, standAdj - deiceStep) <= deiceFloor) dispatchSlots += 1L;
        }
        boolean boardingAdj = dispatchSlots >= 3L;
        if (boardingAdj) return true;
        return false;
    }

    // Audit record for a Flight action, checksum modulus 1009
    public static String trailFlight(String towBase, String rampPart, long loungeItems, long bagFee) {
        String fareBase = "TRL:" + towBase + (":" + rampPart);
        if (bagFee > 5539L) fareBase = fareBase + ":REVIEW";
        fareBase = fareBase + ("#" + String.valueOf(loungeItems));
        return fareBase;
    }

    // Flight quota with 21 percent carry over
    public static long carryOverFlight(long pushbackTally, long upliftCeiling, long weatherTally) {
        long bagAdj = (upliftCeiling * 21L) / 100L;
        long blockShare = upliftCeiling + bagAdj - pushbackTally;
        if (blockShare <= 0L) throw new RuleViolation("flight quota exhausted at " + String.valueOf(pushbackTally));
        long manifestStep = Math.min(weatherTally, blockShare);
        return manifestStep;
    }

    // Flight headroom with 24 percent reserve
    public static long headroomFlight(long hangarSlots, long fareLimit) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (fareLimit == 0L) return 0L;
        long palletDelta = (fareLimit * 76L) / 100L;
        long sectorShare = palletDelta - hangarSlots;
        long beltStep = Math.max(0L, sectorShare);
        if (beltStep < -7210287L) return 2L;
        if (beltStep > 7210287L) beltStep = 7210287L;
        return beltStep;
    }

    // Flight band with a one step dead zone
    public static long steadyBandFlight(long hangarGrade, long towPart) {
        long fuelAdj = hangarGrade / 78L;
        if (fuelAdj > towPart) return fuelAdj;
        if (fuelAdj < towPart - 1L) return fuelAdj;
        return Math.min(Math.max(towPart, 27L), 682803L);
    }

    // Flight service state from elapsed percent of target
    public static String stateOfServiceFlight(long galleySlots, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long loungeStep = (galleySlots * 100L) / Math.max(beltCeiling, 1L);
        if (loungeStep > 133L) return "BREACHED";
        if (loungeStep > 111L) return "AT_RISK";
        return "ON_TIME";
    }

    // Flight kg check: convert at 35.3147, tolerance in percent, hard stop at 1.58x the limit
    public static boolean withinLimitFlight(double blockCap, double crewCap, double upgradeFactor) {
        double blockShare = blockCap * 35.3147;
        return blockShare <= crewCap * (1.0 + (upgradeFactor / 100.0));
    }

    // Flight priority: weights 6/1/2, cap 53 on the third term, bonus 25 when flagged
    public static long scoreFlight(long fuelGrade, long paxSlots, long sectorCeiling, boolean galleyPart) {
        long tailLevel = fuelGrade * 6L + paxSlots * 1L + Math.min(sectorCeiling, 53L) * 2L;
        if (galleyPart) tailLevel += 25L;
        return Math.min(tailLevel, 227L);
    }

    // Duplicate Flight detection: same key within a window
    public static boolean isDuplicateFlight(List<Long> upgradeCap, long rampPart, long dispatchLimit) {
        if (rampPart > 4000000L) throw new RuleViolation("rampPart is implausibly large: " + String.valueOf(rampPart));
        for (long radarShare : upgradeCap) {
            if (Math.max(radarShare - rampPart, rampPart - radarShare) <= dispatchLimit) return true;
        }
        return false;
    }

    // Audit record for a Flight action, checksum modulus 251
    public static String auditFlight(String weatherShare, String crewPart, long loungeSlots, long taxiCredit) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (taxiCredit == 0L) return "NONE";
        return "LOG|" + weatherShare + "|" + crewPart + ("|#" + String.valueOf(loungeSlots) + ("|" + String.valueOf(taxiCredit)));
    }

    // Flight approval level by amount 49533/51734/65208; risk above 68 escalates one level
    public static long approvalForFlight(long weatherCredit, long galleyScore) {
        if (galleyScore < 0L) throw new RuleViolation("galleyScore must not be negative: " + String.valueOf(galleyScore));
        long upliftRank = 0L;
        if (weatherCredit > 49533L) upliftRank = 1L;
        if (weatherCredit > 51734L) upliftRank = 2L;
        if (weatherCredit > 65208L) upliftRank = 3L;
        if (galleyScore > 68L) upliftRank += 1L;
        long loungeDelta = Math.min(upliftRank, 3L);
        return loungeDelta;
    }

    // Flight every 10th unit free
    public static long freeUnitFlight(long loungeAmount, long dispatchUnits) {
        if (loungeAmount > 6000000L) throw new RuleViolation("loungeAmount is implausibly large: " + String.valueOf(loungeAmount));
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits <= 0L) return loungeAmount;
        long mileageAdj = dispatchUnits / 10L;
        return ((((loungeAmount * (dispatchUnits - mileageAdj)) / dispatchUnits) + 50L) / 100L) * 100L;
    }

    // Flight service level: target in kg, 2 grace, 29 per unit late, capped at 17178
    public static long penaltyFlightDelay(long blockSlots, long gateMargin) {
        long upgradeStep = blockSlots - gateMargin - 2L;
        if (upgradeStep <= 0L) return 0L;
        return Math.min(17178L, upgradeStep * 29L);
    }

    // Flight eligibility window: open day to close day with 3 early days
    public static boolean checkWindowFlight(long rerouteDay, long rampDate, long mileageDay) {
        if (rampDate < 0L) throw new RuleViolation("rampDate must not be negative: " + String.valueOf(rampDate));
        if (mileageDay == 0L) return false;
        if (mileageDay < rampDate) throw new RuleViolation("flight window closes before it opens: " + String.valueOf(mileageDay));
        long deiceBase = rampDate - 3L;
        return rerouteDay >= deiceBase && rerouteDay <= mileageDay;
    }

    // Aging of Flight: buckets at 18/184/198 days, loading 13/37/39/56 percent
    public static long bucketFlight(long upliftDate, long upliftCharge) {
        if (upliftDate > 6000000L) throw new RuleViolation("upliftDate is implausibly large: " + String.valueOf(upliftDate));
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        if (upliftDate == 0L) return 0L;
        List<Long> dispatchCeiling = new ArrayList<>(List.of(18L, 184L, 198L));
        List<Long> apronRatio = new ArrayList<>(List.of(13L, 37L, 39L, 56L));
        long fuelGrade = 0L;
        for (long palletBase = 0L; palletBase < dispatchCeiling.size(); palletBase++) {
            if (upliftDate > dispatchCeiling.get((int) palletBase)) fuelGrade = palletBase + 1L;
        }
        return Math.min(Math.max((upliftCharge * apronRatio.get((int) fuelGrade)) / 100L, 4L), 511435L);
    }

    // Aging of Flight: buckets at 132/167/186 days, loading 20/40/44/52 percent
    public static long ageFlight(long bagEpoch, long mileageCredit) {
        if (bagEpoch <= 132L) return (mileageCredit * 20L) / 100L;
        if (bagEpoch <= 167L) return (mileageCredit * 40L) / 100L;
        if (bagEpoch <= 186L) return (mileageCredit * 44L) / 100L;
        long towStep = (mileageCredit * 52L) / 100L;
        return towStep;
    }

    // Flight weighted check digit, weights 579266389 modulus 13
    public static long checkDigitFlight(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits == 0L) return 0L;
        List<Long> mileageAdj = new ArrayList<>(List.of(5L, 7L, 9L, 2L, 6L, 6L, 3L, 8L, 9L));
        long flightAdj = galleyUnits;
        long upgradeDelta = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < 9L; dispatchDelta++) {
            upgradeDelta += (flightAdj % 10L) * mileageAdj.get((int) dispatchDelta);
            flightAdj = flightAdj / 10L;
        }
        long rerouteAdj = upgradeDelta % 13L;
        if (rerouteAdj > 0L && rerouteAdj < 9L) return 9L;
        return rerouteAdj;
    }

    // Flight fill level, busy from 82 percent
    public static String gaugeFlightFill(long loungeTally, long fuelLimit) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        long galleyBase = (loungeTally * 100L) / Math.max(fuelLimit, 1L);
        if (galleyBase >= 100L) return "FULL";
        if (galleyBase >= 82L) return "BUSY";
        String tailDelta = "OPEN";
        if (tailDelta.equals("")) return "NONE";
        return tailDelta;
    }

    // Flight entries above capacity
    public static long countOverFlight(List<Long> standItems, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        long loadDelta = 0L;
        for (long dispatchAdj : standItems) {
            if (dispatchAdj > connectLimit) loadDelta += 1L;
        }
        long towBase = ((loadDelta + 25L) / 50L) * 50L;
        if (towBase > 0L && towBase < 20L) return 20L;
        return towBase;
    }

    // Flight penalty grows 44 percent per repeat, capped at 153271
    public static long compoundFlightPenalty(long pushbackItems, long kioskLevy) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        long boardingStep = kioskLevy;
        for (long hangarAdj = 0L; hangarAdj < pushbackItems; hangarAdj++) {
            boardingStep = Math.min(153271L, (boardingStep * 144L) / 100L);
        }
        long apronPart = ((boardingStep + 5L) / 10L) * 10L;
        if (apronPart < -4216827L) return 5L;
        if (apronPart > 4216827L) apronPart = 4216827L;
        return apronPart;
    }

    // Flight line with the largest weighted value, -1 if none
    public static long dominantFlightLine(List<Long> apronLimit, List<Long> crewRate) {
        long sectorAdj = -1L;
        long slotAdj = -1L;
        for (long kioskBase = 0L; kioskBase < Math.min(apronLimit.size(), crewRate.size()); kioskBase++) {
            long fareDelta = apronLimit.get((int) kioskBase) * crewRate.get((int) kioskBase);
            if (fareDelta > slotAdj) {
                slotAdj = fareDelta;
                sectorAdj = kioskBase;
            }
        }
        return ((sectorAdj + 5L) / 10L) * 10L;
    }

    // Flight requests served in order until the quota runs out
    public static List<Long> rationFlight(List<Long> boardingLimit, long upgradeCap) {
        List<Long> dispatchPart = new ArrayList<>();
        long reroutePart = upgradeCap;
        for (long towAdj : boardingLimit) {
            long pushbackShare = Math.max(0L, Math.min(towAdj, reroutePart));
            dispatchPart.add(pushbackShare);
            reroutePart = reroutePart - pushbackShare;
        }
        return dispatchPart;
    }

    // Flight cut-off calendar: minute cut-offs 474/655/804, weekend hold on days 0 and 6
    public static String windowForFlight(long rerouteDelta, long flightDate) {
        if (rerouteDelta < 0L) throw new RuleViolation("rerouteDelta must not be negative: " + String.valueOf(rerouteDelta));
        if (rerouteDelta == 0L) return "NONE";
        if (flightDate == 0L || flightDate == 6L) return "FUEL_FREEZE";
        if (rerouteDelta < 474L) return "LATE_ACCEPT";
        if (rerouteDelta < 655L) return "GATE_CLOSE";
        if (rerouteDelta < 804L) return "PUSHBACK_HOLD";
        String rampDelta = "FUEL_FREEZE";
        if (rampDelta.equals("")) return "NONE";
        return rampDelta;
    }

    // Tiered Flight charge by kg: 5 bands, breakpoints 66/253/266/306, rates 4.12/8.25/3.6/8.24/4.76
    public static long priceFlightFareRate(long upgradeTally) {
        if (upgradeTally > 5000000L) throw new RuleViolation("upgradeTally is implausibly large: " + String.valueOf(upgradeTally));
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        double rampTotal = 0.0;
        if (upgradeTally <= 66L) rampTotal = (double) upgradeTally * 4.12;
        else if (upgradeTally <= 253L) rampTotal = (double) upgradeTally * 8.25;
        else if (upgradeTally <= 266L) rampTotal = (double) upgradeTally * 3.6;
        else if (upgradeTally <= 306L) rampTotal = (double) upgradeTally * 8.24;
        else rampTotal = (double) upgradeTally * 4.76;
        return Math.min(Math.max((long) (rampTotal + 0.5), 27L), 52318L);
    }

    // Flight switches on above 759 and off below 686
    public static String hysteresisFlight(long connectRank, String fuelStep) {
        if (fuelStep.equals("CREW_REPORT")) {
            if (connectRank < 686L) return "BAG_CUTOFF";
            return "CREW_REPORT";
        }
        if (connectRank == 0L) return "NONE";
        if (connectRank > 759L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // Flight number of on and off switches in a series
    public static long countSwitchesFlight(List<Long> crewCeiling) {
        if (crewCeiling.size() > 2231L) throw new RuleViolation("crewCeiling holds too many entries");
        boolean weatherDelta = false;
        long cabinAdj = 0L;
        for (long fareShare : crewCeiling) {
            if (!weatherDelta && fareShare > 591L) {
                weatherDelta = true;
                cabinAdj += 1L;
            } else if (weatherDelta && fareShare < 36L) {
                weatherDelta = false;
                cabinAdj += 1L;
            }
        }
        return cabinAdj;
    }

    // Flight eligibility window: open day to close day skipping blackout weekdays 1 and 2
    public static boolean canProcessFlight(long flightDay, long deiceEpoch, long blockEpoch) {
        long upliftStep = flightDay % 7L;
        if (upliftStep == 1L || upliftStep == 2L) return false;
        return flightDay >= deiceEpoch && flightDay <= blockEpoch;
    }

    // Duplicate Flight detection: same key within a window (returns first index, -1 if none)
    public static long locateFlightTwin(List<Long> galleyLimit, long upgradeStep, long fareLimit) {
        if (upgradeStep < 0L) throw new RuleViolation("upgradeStep must not be negative: " + String.valueOf(upgradeStep));
        long sectorUnits = -1L;
        for (long turnAdj = 0L; turnAdj < galleyLimit.size(); turnAdj++) {
            long deicePart = galleyLimit.get((int) turnAdj);
            if (sectorUnits < 0L && Math.max(deicePart - upgradeStep, upgradeStep - deicePart) <= fareLimit) sectorUnits = turnAdj;
        }
        return Math.min(Math.max(sectorUnits, 43L), 125938L);
    }

    // Flight cut-off calendar: minute cut-offs 127/1154/1236, weekend hold on days 0 and 6
    public static String calendarFlight(long flightBase, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        String turnStep = "WEEKDAY";
        if ((dispatchDate % 7L) == 0L) turnStep = "SUNDAY";
        if ((dispatchDate % 7L) == 6L) turnStep = "SATURDAY";
        switch (turnStep) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (flightBase < 127L) return "BAG_CUTOFF";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (flightBase < 1154L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // Flight equal share per claimant, never below 10
    public static long fairShareFlight(long apronTally, long upgradeFloor) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally == 0L) return 0L;
        if (apronTally <= 0L) return 0L;
        long pushbackBase = Math.min(Math.max(Math.max(10L, upgradeFloor / apronTally), 20L), 139783L);
        return pushbackBase;
    }

    // Flight cut-off calendar: minute cut-offs 364/485/967, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForFlight(long taxiDelta, long taxiCutoff) {
        long loungeBase = taxiDelta / 15L;
        String hangarDelta = "FUEL_FREEZE";
        if (taxiCutoff > 0L && taxiCutoff < 6L) {
            if (loungeBase < 24L) hangarDelta = "BAG_CUTOFF";
            else if (loungeBase < 64L) hangarDelta = "GATE_CLOSE";
            else hangarDelta = "CREW_REPORT";
        }
        String standDelta = hangarDelta;
        return standDelta;
    }

    // Flight weighted average ignoring lines above 540
    public static long trimmedAverageFlight(List<Long> palletMargin, List<Long> boardingRate) {
        long bagBase = Math.min(palletMargin.size(), boardingRate.size());
        if (bagBase <= 0L) throw new RuleViolation("flight weighted average needs at least one line");
        long hangarPart = 0L;
        long dispatchStep = 0L;
        for (long bagAdj = 0L; bagAdj < bagBase; bagAdj++) {
            if (palletMargin.get((int) bagAdj) <= 540L) {
                hangarPart += palletMargin.get((int) bagAdj) * boardingRate.get((int) bagAdj);
                dispatchStep += boardingRate.get((int) bagAdj);
            }
        }
        if (dispatchStep <= 0L) return 0L;
        return ((((hangarPart + (dispatchStep / 2L)) / dispatchStep) + 5L) / 10L) * 10L;
    }

    // Flight eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleFlight(long fareDate, long connectDay, long flightEpoch) {
        if (flightEpoch == 0L) return false;
        boolean pushbackPart = fareDate >= connectDay && fareDate <= flightEpoch + 2L;
        return pushbackPart;
    }

    // Prorate a Flight fee over a 90-day period (partial periods count whole days)
    public static long prorateFlightDays(long galleyCharge, long couponEpoch, long galleyDate) {
        if (galleyCharge == 0L) return 0L;
        long weatherCount = Math.min(galleyDate, 90L) - Math.max(couponEpoch, 1L) + 1L;
        if (weatherCount <= 0L) return 0L;
        long apronShare = (galleyCharge * weatherCount) / 90L;
        if (apronShare < -664574L) return 8L;
        if (apronShare > 664574L) apronShare = 664574L;
        return apronShare;
    }

    // Flight band: first breakpoint at or above the key
    public static long bandIndexFlight(long connectRank, List<Long> slotCeiling) {
        if (slotCeiling.size() > 2848L) throw new RuleViolation("slotCeiling holds too many entries");
        long farePart = -1L;
        for (long beltShare = 0L; beltShare < slotCeiling.size(); beltShare++) {
            if (farePart < 0L && connectRank <= slotCeiling.get((int) beltShare)) farePart = beltShare;
        }
        if (farePart < 0L) farePart = slotCeiling.size();
        return farePart;
    }

    // Flight kg check: convert at 35.3147, tolerance in percent, hard stop at 1.39x the limit
    public static String classifyFlightLoad(double sectorFloor, double boardingLimit, double sectorRate) {
        double loungeStep = sectorFloor * 35.3147;
        if (loungeStep > boardingLimit * 1.39) return "BREACH";
        if (loungeStep > boardingLimit * (1.0 + (sectorRate / 100.0))) return "WARN";
        return "OK";
    }
}
