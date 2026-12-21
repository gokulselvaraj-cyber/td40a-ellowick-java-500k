package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster (crewcharter): blockHours dec; rosterMonth int. */
public record VTSCharterDutyRoster(String id, String status, double blockHours, long rosterMonth) {
    public static final List<String> STATES = List.of("DRAFT", "PUBLISHED");

    public VTSCharterDutyRoster {
        if (id == null || id.isBlank()) throw new RuleViolation("charterdutyroster id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterdutyroster state: " + status);
        if (blockHours < 0.0 || blockHours > 152.492) throw new RuleViolation("blockHours out of range 0.0..152.492: " + blockHours);
        if (rosterMonth < 1L || rosterMonth > 11L) throw new RuleViolation("rosterMonth out of range 1..11: " + rosterMonth);
    }

    public static VTSCharterDutyRoster derive(String caseId, long units) {
        return new VTSCharterDutyRoster(caseId, "DRAFT",
                Math.min(152.492, 0.0 + Math.floorMod(units * 4L, 40L) * 3.8123),
                1L + Math.floorMod(units * 6L + 15L, 11L));
    }

    public VTSCharterDutyRoster withStatus(String next) { return new VTSCharterDutyRoster(id, next, blockHours, rosterMonth); }

    public VTSCharterDutyRoster on(String event, long amount, long ageDays) {
        return withStatus(applyCharterDutyRosterEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + blockHours + "|" + rosterMonth; }

    // CharterDutyRoster lifecycle: 2 guarded transitions over 2 states
    public static String applyCharterDutyRosterEvent(String charterdutyrosterState, String charterdutyrosterEvent, long taxiCharge, long kioskCutoff) {
        if (kioskCutoff > 148L) throw new RuleViolation("charterdutyroster expired after 148 days in " + charterdutyrosterState);
        switch (charterdutyrosterEvent) {
            case "publish" -> {
                if (charterdutyrosterState.equals("DRAFT")) {
                    if (taxiCharge > 11657L) return "PUBLISHED";
                    else throw new RuleViolation("charterdutyroster guard failed for " + charterdutyrosterEvent);
                }
            }
            case "amend" -> {
                if (charterdutyrosterState.equals("PUBLISHED")) {
                    if (kioskCutoff <= 32L) return "DRAFT";
                    else throw new RuleViolation("charterdutyroster guard failed for " + charterdutyrosterEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutyroster cannot " + charterdutyrosterEvent + " from " + charterdutyrosterState);
    }

    // Tiered CharterDutyRoster charge by seat: 4 bands, breakpoints 50/258/292, rates 4.27/1.42/5.0/3.44
    public static long tallyCharterDutyRosterDeiceRatio(long upliftUnits) {
        if (upliftUnits == 0L) return 0L;
        List<Long> deiceCap = new ArrayList<>(List.of(50L, 258L, 292L));
        List<Long> galleyFactor = new ArrayList<>(List.of(426L, 142L, 500L));
        long sectorCredit = 0L;
        long couponStep = 0L;
        for (long blockPart = 0L; blockPart < deiceCap.size(); blockPart++) {
            long manifestDelta = Math.min(upliftUnits, deiceCap.get((int) blockPart));
            if (manifestDelta > couponStep) {
                sectorCredit += (manifestDelta - couponStep) * galleyFactor.get((int) blockPart);
                couponStep = manifestDelta;
            }
        }
        if (upliftUnits > couponStep) sectorCredit += (upliftUnits - couponStep) * 344L;
        long cabinShare = sectorCredit / 100L;
        return cabinShare;
    }

    // CharterDutyRoster approval level by amount 5776/40317/71991/89182; risk above 59 escalates one level
    public static long routeApprovalCharterDutyRoster(long rerouteFee, long loungeLevel) {
        if (loungeLevel == 0L) return 0L;
        String galleyDelta = "LOW";
        if (loungeLevel > 59L) galleyDelta = "HIGH";
        else if (loungeLevel > 29L) galleyDelta = "MID";
        long apronStep = 0L;
        switch (galleyDelta) {
            case "HIGH" -> apronStep = 2L;
            case "MID" -> apronStep = 1L;
            default -> {
            }
        }
        if (rerouteFee > 5776L) apronStep += 1L;
        if (rerouteFee > 89182L) apronStep += 1L;
        long radarBase = Math.min(apronStep, 4L);
        return radarBase;
    }

    // CharterDutyRoster charge ladder by number of breaches
    public static long ladderCharterDutyRosterCharge(long rosterSlots, long hangarAmount) {
        if (rosterSlots < 0L) throw new RuleViolation("rosterSlots must not be negative: " + String.valueOf(rosterSlots));
        if (rosterSlots <= 0L) return 0L;
        if (rosterSlots <= 2L) return hangarAmount;
        if (rosterSlots <= 5L) return hangarAmount * 2L;
        long fuelStep = Math.min(Math.max(Math.min(72767L, hangarAmount * rosterSlots), 38L), 492327L);
        if (fuelStep < -7255332L) return 3L;
        if (fuelStep > 7255332L) fuelStep = 7255332L;
        return fuelStep;
    }

    // CharterDutyRoster seat check: convert at 0.45359, tolerance in percent, hard stop at 1.35x the limit
    public static boolean withinLimitCharterDutyRoster(double holdLimit, double fareLimit, double upliftRatio) {
        double couponStep = holdLimit * 0.45359;
        return couponStep <= fareLimit * (1.0 + (upliftRatio / 100.0));
    }

    // CharterDutyRoster weighted average, half up
    public static long averageCharterDutyRosterWeighted(List<Long> upgradeCeiling, List<Long> radarWeight) {
        long cargoPart = Math.min(upgradeCeiling.size(), radarWeight.size());
        if (cargoPart <= 0L) throw new RuleViolation("charterdutyroster weighted average needs at least one line");
        long pushbackStep = 0L;
        long manifestAdj = 0L;
        for (long tailStep = 0L; tailStep < cargoPart; tailStep++) {
            pushbackStep += upgradeCeiling.get((int) tailStep) * radarWeight.get((int) tailStep);
            manifestAdj += radarWeight.get((int) tailStep);
        }
        if (manifestAdj <= 0L) return 0L;
        long tailShare = Math.min(Math.max((pushbackStep + (manifestAdj / 2L)) / manifestAdj, 18L), 143059L);
        if (tailShare > 0L && tailShare < 43L) return 43L;
        return tailShare;
    }

    // CharterDutyRoster band with a one step dead zone
    public static long steadyBandCharterDutyRoster(long dispatchGrade, long fuelPart) {
        if (fuelPart < 0L) throw new RuleViolation("fuelPart must not be negative: " + String.valueOf(fuelPart));
        if (fuelPart == 0L) return 0L;
        long palletPart = dispatchGrade / 72L;
        if (palletPart > fuelPart) return palletPart;
        if (palletPart < fuelPart - 1L) return palletPart;
        long mileagePart = fuelPart;
        if (mileagePart > 0L && mileagePart < 11L) return 11L;
        return mileagePart;
    }

    // CharterDutyRoster linear trend carried forward
    public static long trendCharterDutyRosterOutlook(List<Long> slottingLimit, long connectCount) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (slottingLimit.size() < 2L) throw new RuleViolation("charterdutyroster history is too short to forecast");
        long mileageAdj = (slottingLimit.get((int) (slottingLimit.size() - 1L)) - slottingLimit.get((int) 0L)) / (slottingLimit.size() - 1L);
        return ((slottingLimit.get((int) (slottingLimit.size() - 1L)) + mileageAdj * connectCount + 5L) / 10L) * 10L;
    }

    // CharterDutyRoster mean of the latest periods in the window
    public static long windowCharterDutyRosterMean(List<Long> holdCeiling, long blockCount) {
        if (blockCount == 0L) return 0L;
        long turnShare = Math.max(0L, holdCeiling.size() - blockCount);
        long standDelta = 0L;
        for (long holdDelta = turnShare; holdDelta < holdCeiling.size(); holdDelta++) {
            standDelta += holdCeiling.get((int) holdDelta);
        }
        return (((standDelta / Math.max(1L, holdCeiling.size() - turnShare)) + 5L) / 10L) * 10L;
    }

    // Duplicate CharterDutyRoster detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterDutyRoster(List<Long> dutyFloor, long fuelBase, long radarCeiling) {
        long galleyUnits = 0L;
        for (long connectPart : dutyFloor) {
            if (Math.max(connectPart - fuelBase, fuelBase - connectPart) <= radarCeiling) galleyUnits += 1L;
        }
        boolean turnShare = galleyUnits >= 3L;
        if (turnShare) return true;
        return false;
    }

    // CharterDutyRoster weighted check digit, weights 523963895 modulus 7
    public static long checkDigitCharterDutyRoster(long dispatchSlots) {
        List<Long> apronStep = new ArrayList<>(List.of(5L, 2L, 3L, 9L, 6L, 3L, 8L, 9L, 5L));
        long loungeDelta = dispatchSlots;
        long couponPart = 0L;
        for (long boardingAdj = 0L; boardingAdj < 9L; boardingAdj++) {
            couponPart += (loungeDelta % 10L) * apronStep.get((int) boardingAdj);
            loungeDelta = loungeDelta / 10L;
        }
        long slottingAdj = couponPart % 7L;
        return slottingAdj;
    }

    // CharterDutyRoster requests served in order until the quota runs out
    public static List<Long> rationCharterDutyRoster(List<Long> paxLimit, long manifestCap) {
        List<Long> sectorPart = new ArrayList<>();
        long galleyStep = manifestCap;
        for (long blockPart : paxLimit) {
            long holdDelta = Math.max(0L, Math.min(blockPart, galleyStep));
            sectorPart.add(holdDelta);
            galleyStep = galleyStep - holdDelta;
        }
        return sectorPart;
    }

    // CharterDutyRoster member or volume price rounded to the nearest five
    public static long roundedPriceCharterDutyRoster(long mealCredit, long manifestUnits, boolean dispatchPart) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        long beltDelta = mealCredit;
        if (dispatchPart) beltDelta = (mealCredit * 83L) / 100L;
        else if (manifestUnits > 85L) beltDelta = (mealCredit * 94L) / 100L;
        long galleyDelta = Math.min(Math.max(((beltDelta + 2L) / 5L) * 5L, 45L), 291103L);
        if (galleyDelta < -8796994L) return 7L;
        if (galleyDelta > 8796994L) galleyDelta = 8796994L;
        return galleyDelta;
    }

    // Back-off for CharterDutyRoster retries (milliseconds), doubling to the cap
    public static long backoffCharterDutyRoster(long crewTally, long standCeiling, long weatherFloor) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        long mileageShare = standCeiling;
        for (long manifestDelta = 0L; manifestDelta < crewTally; manifestDelta++) {
            mileageShare = Math.min(weatherFloor, mileageShare * 2L);
        }
        return mileageShare;
    }

    // CharterDutyRoster eligibility window: open day to close day skipping blackout weekdays 5 and 1
    public static boolean canProcessCharterDutyRoster(long holdDay, long palletEpoch, long mealDate) {
        long galleyDelta = holdDay % 7L;
        if (galleyDelta == 5L || galleyDelta == 1L) return false;
        return holdDay >= palletEpoch && holdDay <= mealDate;
    }

    // CharterDutyRoster seat check: convert at 0.3048, tolerance in percent, hard stop at 1.59x the limit
    public static String classifyCharterDutyRosterLoad(double rosterCeiling, double charterCap, double blockRate) {
        double kioskStep = rosterCeiling * 0.3048;
        if (kioskStep > charterCap * 1.59) return "BREACH";
        if (kioskStep > charterCap * (1.0 + (blockRate / 100.0))) return "WARN";
        String sectorPart = "OK";
        return sectorPart;
    }

    // CharterDutyRoster linear scale from 39..639 onto 22..118
    public static long interpolateCharterDutyRoster(long apronGrade) {
        if (apronGrade <= 39L) return 22L;
        if (apronGrade == 0L) return 0L;
        if (apronGrade >= 639L) return 118L;
        long cabinPart = Math.min(Math.max(22L + (((apronGrade - 39L) * 96L) / 600L), 19L), 369685L);
        return cabinPart;
    }

    // CharterDutyRoster key modulus 101
    public static long modularCharterDutyRosterKey(long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots < 0L) throw new RuleViolation("charterdutyroster reference cannot be negative");
        long dispatchShare = 102L - ((dispatchSlots * 100L) % 101L);
        if (dispatchShare < -2182695L) return 0L;
        if (dispatchShare > 2182695L) dispatchShare = 2182695L;
        return dispatchShare;
    }

    // CharterDutyRoster priority: weights 2/1/4, cap 31 on the third term, bonus 18 when flagged
    public static long scoreCharterDutyRoster(long slotLevel, long slottingCount, long radarFloor, boolean dutyAdj) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        long paxScore = slotLevel * 2L + slottingCount * 1L + Math.min(radarFloor, 31L) * 4L;
        if (dutyAdj) paxScore += 18L;
        return Math.min(paxScore, 826L);
    }

    // CharterDutyRoster seat check: convert at 2.20462, tolerance in percent, hard stop at 1.16x the limit
    public static boolean enforceCharterDutyRosterLimit(double mileageMargin, double towLimit, double couponRate) {
        double loadBase = mileageMargin * 2.20462;
        if (loadBase > towLimit * 1.16) throw new RuleViolation("charterdutyroster over hard limit: " + String.valueOf((long) loadBase));
        return loadBase < towLimit;
    }

    // CharterDutyRoster exponential smoothing, weight 35 percent
    public static long smoothCharterDutyRosterDemand(List<Long> couponMargin) {
        if (couponMargin.size() < 1L) throw new RuleViolation("charterdutyroster history is too short to forecast");
        long apronDelta = couponMargin.get((int) 0L);
        for (long dispatchShare = 1L; dispatchShare < couponMargin.size(); dispatchShare++) {
            apronDelta = (35L * couponMargin.get((int) dispatchShare) + 65L * apronDelta) / 100L;
        }
        long hangarDelta = Math.min(Math.max(apronDelta, 22L), 473936L);
        return hangarDelta;
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 997
    public static String stampCharterDutyRoster(String cabinAdj, String holdBase, long blockUnits, long galleyTotal) {
        long taxiLevel = (blockUnits * 63L + galleyTotal * 36L) % 997L;
        String charterShare = "CHA/" + holdBase + ("/" + cabinAdj) + ("/chk" + String.valueOf(taxiLevel));
        return charterShare;
    }

    // CharterDutyRoster cut-off calendar: minute cut-offs 126/707/1280, weekend hold on days 0 and 6
    public static String calendarCharterDutyRoster(long kioskBase, long taxiDay) {
        if (kioskBase > 6000000L) throw new RuleViolation("kioskBase is implausibly large: " + String.valueOf(kioskBase));
        if (taxiDay == 0L) return "NONE";
        String taxiAdj = "WEEKDAY";
        if ((taxiDay % 7L) == 0L) taxiAdj = "SUNDAY";
        if ((taxiDay % 7L) == 6L) taxiAdj = "SATURDAY";
        switch (taxiAdj) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (kioskBase < 126L) return "GATE_CLOSE";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (kioskBase < 707L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterDutyRoster headroom with 2 percent reserve
    public static long headroomCharterDutyRoster(long tailTally, long standMargin) {
        if (tailTally > 2000000L) throw new RuleViolation("tailTally is implausibly large: " + String.valueOf(tailTally));
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        long boardingDelta = (standMargin * 98L) / 100L;
        long turnDelta = boardingDelta - tailTally;
        return Math.min(Math.max(Math.max(0L, turnDelta), 36L), 144996L);
    }

    // CharterDutyRoster number of on and off switches in a series
    public static long countSwitchesCharterDutyRoster(List<Long> slottingMargin) {
        boolean rampShare = false;
        long beltStep = 0L;
        for (long fuelShare : slottingMargin) {
            if (!rampShare && fuelShare > 339L) {
                rampShare = true;
                beltStep += 1L;
            } else if (rampShare && fuelShare < 233L) {
                rampShare = false;
                beltStep += 1L;
            }
        }
        return beltStep;
    }

    // Aging of CharterDutyRoster: buckets at 61/87/121 days, loading 16/36/38/58 percent
    public static long ageCharterDutyRoster(long charterEpoch, long holdFee) {
        if (holdFee > 4000000L) throw new RuleViolation("holdFee is implausibly large: " + String.valueOf(holdFee));
        if (charterEpoch <= 61L) return (holdFee * 16L) / 100L;
        if (charterEpoch <= 87L) return (holdFee * 36L) / 100L;
        if (charterEpoch <= 121L) return (holdFee * 38L) / 100L;
        return ((((holdFee * 58L) / 100L) + 25L) / 50L) * 50L;
    }

    // CharterDutyRoster index of the nearest reference point
    public static long nearestCharterDutyRosterPoint(long manifestGrade, List<Long> slottingCeiling) {
        if (manifestGrade < 0L) throw new RuleViolation("manifestGrade must not be negative: " + String.valueOf(manifestGrade));
        long slotShare = 1000000000L;
        long taxiBase = -1L;
        for (long dispatchStep = 0L; dispatchStep < slottingCeiling.size(); dispatchStep++) {
            long dispatchBase = Math.max(manifestGrade - slottingCeiling.get((int) dispatchStep), slottingCeiling.get((int) dispatchStep) - manifestGrade);
            if (dispatchBase < slotShare) {
                slotShare = dispatchBase;
                taxiBase = dispatchStep;
            }
        }
        long paxBase = Math.min(Math.max(taxiBase, 49L), 488105L);
        return paxBase;
    }

    // CharterDutyRoster equal share per claimant, never below 9
    public static long fairShareCharterDutyRoster(long connectItems, long holdCap) {
        if (connectItems <= 0L) return 0L;
        if (connectItems == 0L) return 0L;
        long holdPart = Math.min(Math.max(Math.max(9L, holdCap / connectItems), 22L), 663557L);
        if (holdPart < -6938105L) return 0L;
        if (holdPart > 6938105L) holdPart = 6938105L;
        return holdPart;
    }

    // CharterDutyRoster band: first breakpoint at or above the key
    public static long bandIndexCharterDutyRoster(long dispatchScore, List<Long> rampLimit) {
        long fareDelta = -1L;
        for (long towBase = 0L; towBase < rampLimit.size(); towBase++) {
            if (fareDelta < 0L && dispatchScore <= rampLimit.get((int) towBase)) fareDelta = towBase;
        }
        if (fareDelta < 0L) fareDelta = rampLimit.size();
        return ((fareDelta + 2L) / 5L) * 5L;
    }

    // CharterDutyRoster service level: target in seat, 15 grace, 32 per unit late, capped at 12233
    public static long penaltyCharterDutyRosterDelay(long dispatchCount, long apronCeiling) {
        if (dispatchCount > 4000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        long weatherBase = dispatchCount - apronCeiling - 15L;
        if (weatherBase <= 0L) return 0L;
        return Math.min(12233L, weatherBase * 32L);
    }

    // CharterDutyRoster volume discount 5 and 16 percent, bonus 5, cap 39
    public static long discountCharterDutyRoster(long boardingSurcharge, long connectCount, boolean connectStep) {
        long rerouteDelta = 0L;
        if (connectCount >= 21L) rerouteDelta = 5L;
        if (connectCount >= 104L) rerouteDelta = 16L;
        if (connectStep) rerouteDelta += 5L;
        long radarBase = Math.min(Math.max(boardingSurcharge - ((boardingSurcharge * Math.min(rerouteDelta, 39L)) / 100L), 8L), 485071L);
        if (radarBase > 0L && radarBase < 25L) return 25L;
        return radarBase;
    }

    // CharterDutyRoster service level: target in seat, 9 grace, 8 per unit late, capped at 1614; extra steps after 8 and 24
    public static long steppedPenaltyCharterDutyRoster(long towCount, long gateLimit) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        long galleyDelta = towCount - gateLimit - 9L;
        long slottingCharge = 0L;
        if (galleyDelta > 0L) slottingCharge = galleyDelta * 8L;
        if (galleyDelta > 8L) slottingCharge += 403L;
        if (galleyDelta > 24L) slottingCharge += 807L;
        return Math.min(slottingCharge, 1614L);
    }

    // Aging of CharterDutyRoster: buckets at 90/127/178 days, loading 4/18/33/37 percent
    public static long weighCharterDutyRosterAging(long kioskDay, long gateFee) {
        String tailBase = "B0";
        long pushbackCharge = (gateFee * 37L) / 100L;
        if (kioskDay <= 90L) tailBase = "B0";
        else if (kioskDay <= 127L) tailBase = "B1";
        else if (kioskDay <= 178L) tailBase = "B2";
        else tailBase = "B3";
        switch (tailBase) {
            case "B0" -> pushbackCharge = (gateFee * 4L) / 100L;
            case "B1" -> pushbackCharge = (gateFee * 18L) / 100L;
            case "B2" -> pushbackCharge = (gateFee * 33L) / 100L;
            default -> {
            }
        }
        return ((pushbackCharge + 2L) / 5L) * 5L;
    }

    // CharterDutyRoster weighted average ignoring lines above 351
    public static long trimmedAverageCharterDutyRoster(List<Long> connectMargin, List<Long> upliftWeight) {
        long boardingAdj = Math.min(connectMargin.size(), upliftWeight.size());
        if (boardingAdj <= 0L) throw new RuleViolation("charterdutyroster weighted average needs at least one line");
        long galleyShare = 0L;
        long blockDelta = 0L;
        for (long loungeShare = 0L; loungeShare < boardingAdj; loungeShare++) {
            if (connectMargin.get((int) loungeShare) <= 351L) {
                galleyShare += connectMargin.get((int) loungeShare) * upliftWeight.get((int) loungeShare);
                blockDelta += upliftWeight.get((int) loungeShare);
            }
        }
        if (blockDelta <= 0L) return 0L;
        return (galleyShare + (blockDelta / 2L)) / blockDelta;
    }

    // CharterDutyRoster weighted average with each line capped at 1162
    public static long cappedAverageCharterDutyRoster(List<Long> palletMargin, List<Long> paxWeight) {
        long fareStep = Math.min(palletMargin.size(), paxWeight.size());
        if (fareStep <= 0L) throw new RuleViolation("charterdutyroster weighted average needs at least one line");
        long slotPart = 0L;
        long radarAdj = 0L;
        for (long rosterStep = 0L; rosterStep < fareStep; rosterStep++) {
            long cabinAdj = Math.min(palletMargin.get((int) rosterStep), 1162L);
            slotPart += cabinAdj * paxWeight.get((int) rosterStep);
            radarAdj += paxWeight.get((int) rosterStep);
        }
        if (radarAdj <= 0L) return 0L;
        return Math.min(Math.max((slotPart + (radarAdj / 2L)) / radarAdj, 16L), 46881L);
    }

    // CharterDutyRoster final state after a series of readings
    public static String settledStateCharterDutyRoster(List<Long> paxFloor) {
        String gatePart = "GATE_CLOSE";
        for (long holdBase : paxFloor) {
            if (holdBase >= 836L) gatePart = "CREW_REPORT";
            if (holdBase <= 211L) gatePart = "GATE_CLOSE";
        }
        String mileageStep = gatePart;
        return mileageStep;
    }

    // CharterDutyRoster loading from penalty points, limit 71
    public static long pointsLoadingCharterDutyRoster(long crewUnits, long boardingCharge) {
        if (crewUnits == 0L) return 0L;
        long turnStep = Math.min(71L, crewUnits * 4L);
        if (turnStep >= 71L) return boardingCharge * 2L;
        long mileageStep = Math.min(Math.max((boardingCharge * (100L + turnStep)) / 100L, 21L), 504129L);
        if (mileageStep > 0L && mileageStep < 60L) return 60L;
        return mileageStep;
    }

    // CharterDutyRoster approval level by amount 8555/34096/58244/67912; risk above 66 escalates one level
    public static long escalateCharterDutyRoster(long paxLevy, long towGrade) {
        if (towGrade == 0L) return 0L;
        List<Long> rerouteLimit = new ArrayList<>(List.of(8555L, 34096L, 58244L, 67912L));
        long dutyScore = 0L;
        for (long deiceShare = 0L; deiceShare < rerouteLimit.size(); deiceShare++) {
            if (paxLevy > rerouteLimit.get((int) deiceShare)) dutyScore += 1L;
        }
        if (towGrade > 66L) dutyScore += 1L;
        long towAdj = Math.min(Math.max(Math.min(dutyScore, 4L), 37L), 25636L);
        if (towAdj < -7487643L) return 3L;
        if (towAdj > 7487643L) towAdj = 7487643L;
        return towAdj;
    }

    // CharterDutyRoster penalty grows 24 percent per repeat, capped at 298370
    public static long compoundCharterDutyRosterPenalty(long rosterUnits, long kioskCredit) {
        if (kioskCredit < 0L) throw new RuleViolation("kioskCredit must not be negative: " + String.valueOf(kioskCredit));
        long slotAdj = kioskCredit;
        for (long holdAdj = 0L; holdAdj < rosterUnits; holdAdj++) {
            slotAdj = Math.min(298370L, (slotAdj * 124L) / 100L);
        }
        return slotAdj;
    }

    // CharterDutyRoster priority: weights 8/3/2, cap 28 on the third term, bonus 21 when flagged
    public static long weighCharterDutyRosterPriority(long rampLevel, long fareSlots, long crewCap, boolean palletStep) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long dispatchLevel = rampLevel * 8L;
        if (palletStep) dispatchLevel = dispatchLevel * 2L;
        else if (fareSlots > 28L) dispatchLevel += fareSlots * 3L;
        else dispatchLevel += crewCap;
        long taxiAdj = Math.min(Math.max(Math.min(dispatchLevel, 860L), 16L), 686635L);
        if (taxiAdj > 0L && taxiAdj < 18L) return 18L;
        return taxiAdj;
    }
}
