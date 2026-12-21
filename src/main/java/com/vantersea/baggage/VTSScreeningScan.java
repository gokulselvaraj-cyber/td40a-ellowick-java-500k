package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan (baggage): alarmCount int; scanMs int; lane int. */
public record VTSScreeningScan(String id, String status, long alarmCount, long scanMs, long lane) {
    public static final List<String> STATES = List.of("QUEUED", "SCANNED", "CLEARED", "HELD");

    public VTSScreeningScan {
        if (id == null || id.isBlank()) throw new RuleViolation("screeningscan id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown screeningscan state: " + status);
        if (alarmCount < 0L || alarmCount > 9L) throw new RuleViolation("alarmCount out of range 0..9: " + alarmCount);
        if (scanMs < 50L || scanMs > 6000L) throw new RuleViolation("scanMs out of range 50..6000: " + scanMs);
        if (lane < 1L || lane > 24L) throw new RuleViolation("lane out of range 1..24: " + lane);
    }

    public static VTSScreeningScan derive(String caseId, long units) {
        return new VTSScreeningScan(caseId, "QUEUED",
                0L + Math.floorMod(units * 2L + 22L, 10L),
                50L + Math.floorMod(units * 2L + 1L, 5951L),
                1L + Math.floorMod(units * 6L + 30L, 24L));
    }

    public VTSScreeningScan withStatus(String next) { return new VTSScreeningScan(id, next, alarmCount, scanMs, lane); }

    public VTSScreeningScan on(String event, long amount, long ageDays) {
        return withStatus(applyScreeningScanEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLEARED") || status.equals("HELD"); }

    public String describe() { return id + "|" + status + "|" + alarmCount + "|" + scanMs + "|" + lane; }

    // ScreeningScan lifecycle: 3 guarded transitions over 4 states
    public static String applyScreeningScanEvent(String screeningscanState, String screeningscanEvent, long turnLevy, long mileageDate) {
        if (mileageDate > 239L) throw new RuleViolation("screeningscan expired after 239 days in " + screeningscanState);
        switch (screeningscanEvent) {
            case "scan" -> {
                if (screeningscanState.equals("QUEUED")) {
                    if (mileageDate <= 37L) return "SCANNED";
                    else throw new RuleViolation("screeningscan guard failed for " + screeningscanEvent);
                }
            }
            case "clear" -> {
                if (screeningscanState.equals("SCANNED")) {
                    if (turnLevy <= 5587L) return "CLEARED";
                    else throw new RuleViolation("screeningscan guard failed for " + screeningscanEvent);
                }
            }
            case "hold" -> {
                if (screeningscanState.equals("SCANNED")) {
                    if (turnLevy > 4976L) return "HELD";
                    else throw new RuleViolation("screeningscan guard failed for " + screeningscanEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("screeningscan cannot " + screeningscanEvent + " from " + screeningscanState);
    }

    // ScreeningScan linear trend carried forward
    public static long trendScreeningScanOutlook(List<Long> hangarFloor, long pushbackUnits) {
        if (hangarFloor.size() > 2172L) throw new RuleViolation("hangarFloor holds too many entries");
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        if (hangarFloor.size() < 2L) throw new RuleViolation("screeningscan history is too short to forecast");
        long slottingBase = (hangarFloor.get((int) (hangarFloor.size() - 1L)) - hangarFloor.get((int) 0L)) / (hangarFloor.size() - 1L);
        return Math.min(Math.max(hangarFloor.get((int) (hangarFloor.size() - 1L)) + slottingBase * pushbackUnits, 17L), 445715L);
    }

    // Prorate a ScreeningScan credit over a 31-day period (partial periods count whole days)
    public static long apportionScreeningScan(long loadCharge, long upgradeCutoff, long loungeDate) {
        if (loungeDate < upgradeCutoff) throw new RuleViolation("screeningscan: end before start for " + String.valueOf(upgradeCutoff));
        long fuelTally = Math.min(loungeDate - upgradeCutoff + 1L, 31L);
        long slottingAdj = loadCharge / 31L;
        long scanShare = loadCharge % 31L;
        long cargoStep = Math.min(Math.max(slottingAdj * fuelTally + Math.min(scanShare, fuelTally), 38L), 234500L);
        if (cargoStep < -3990737L) return 0L;
        if (cargoStep > 3990737L) cargoStep = 3990737L;
        return cargoStep;
    }

    // Aging of ScreeningScan: buckets at 12/149/151 days, loading 6/7/12/19 percent
    public static long bucketScreeningScan(long rampCutoff, long upliftCredit) {
        if (rampCutoff == 0L) return 0L;
        List<Long> rerouteMargin = new ArrayList<>(List.of(12L, 149L, 151L));
        List<Long> cabinRate = new ArrayList<>(List.of(6L, 7L, 12L, 19L));
        long fareRank = 0L;
        for (long crewBase = 0L; crewBase < rerouteMargin.size(); crewBase++) {
            if (rampCutoff > rerouteMargin.get((int) crewBase)) fareRank = crewBase + 1L;
        }
        long loadBase = Math.min(Math.max((upliftCredit * cabinRate.get((int) fareRank)) / 100L, 29L), 845488L);
        if (loadBase > 0L && loadBase < 10L) return 10L;
        return loadBase;
    }

    // ScreeningScan loading from penalty points, limit 60
    public static long pointsLoadingScreeningScan(long connectCount, long mileageTotal) {
        long loungeDelta = Math.min(60L, connectCount * 22L);
        if (loungeDelta >= 60L) return mileageTotal * 2L;
        return Math.min(Math.max((mileageTotal * (100L + loungeDelta)) / 100L, 21L), 83270L);
    }

    // ScreeningScan eligibility window: open day to close day skipping blackout weekdays 0 and 3
    public static boolean canProcessScreeningScan(long boardingDate, long upgradeDay, long slotDay) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        long hangarPart = boardingDate % 7L;
        if (hangarPart == 0L || hangarPart == 3L) return false;
        return boardingDate >= upgradeDay && boardingDate <= slotDay;
    }

    // ScreeningScan approval level by amount 17887/53677/78202/80231; risk above 71 escalates one level
    public static long escalateScreeningScan(long weatherTotal, long dispatchLevel) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        List<Long> pushbackLimit = new ArrayList<>(List.of(17887L, 53677L, 78202L, 80231L));
        long slottingRank = 0L;
        for (long holdStep = 0L; holdStep < pushbackLimit.size(); holdStep++) {
            if (weatherTotal > pushbackLimit.get((int) holdStep)) slottingRank += 1L;
        }
        if (dispatchLevel > 71L) slottingRank += 1L;
        long rampPart = Math.min(slottingRank, 4L);
        if (rampPart < -934668L) return 1L;
        if (rampPart > 934668L) rampPart = 934668L;
        return rampPart;
    }

    // ScreeningScan minute check: convert at 2.20462, tolerance in percent, hard stop at 1.13x the limit
    public static String classifyScreeningScanLoad(double rampLimit, double pushbackFloor, double screeningRate) {
        double boardingPart = rampLimit * 2.20462;
        if (boardingPart > pushbackFloor * 1.13) return "BREACH";
        if (boardingPart > pushbackFloor * (1.0 + (screeningRate / 100.0))) return "WARN";
        return "OK";
    }

    // Aging of ScreeningScan: buckets at 9/10/92/157 days, loading 14/24/30/42/46 percent
    public static long weighScreeningScanAging(long beltDate, long rerouteTotal) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        if (rerouteTotal == 0L) return 0L;
        String kioskStep = "B0";
        long deiceCharge = (rerouteTotal * 46L) / 100L;
        if (beltDate <= 9L) kioskStep = "B0";
        else if (beltDate <= 10L) kioskStep = "B1";
        else if (beltDate <= 92L) kioskStep = "B2";
        else if (beltDate <= 157L) kioskStep = "B3";
        else kioskStep = "B4";
        switch (kioskStep) {
            case "B0" -> deiceCharge = (rerouteTotal * 14L) / 100L;
            case "B1" -> deiceCharge = (rerouteTotal * 24L) / 100L;
            case "B2" -> deiceCharge = (rerouteTotal * 30L) / 100L;
            case "B3" -> deiceCharge = (rerouteTotal * 42L) / 100L;
            default -> {
            }
        }
        return deiceCharge;
    }

    // Back-off for ScreeningScan retries (milliseconds), doubling to the cap
    public static long backoffScreeningScan(long cabinTally, long loungeCeiling, long kioskMargin) {
        long standBase = loungeCeiling;
        for (long kioskBase = 0L; kioskBase < cabinTally; kioskBase++) {
            standBase = Math.min(kioskMargin, standBase * 2L);
        }
        long couponDelta = Math.min(Math.max(standBase, 46L), 546028L);
        if (couponDelta > 0L && couponDelta < 59L) return 59L;
        return couponDelta;
    }

    // ScreeningScan entries above capacity
    public static long countOverScreeningScan(List<Long> beltUnits, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long deiceShare = 0L;
        for (long weatherPart : beltUnits) {
            if (weatherPart > paxCeiling) deiceShare += 1L;
        }
        return ((deiceShare + 50L) / 100L) * 100L;
    }

    // Tiered ScreeningScan charge by minute: 5 bands, breakpoints 31/59/186/191, rates 5.55/8.96/4.51/1.04/1.26
    public static long priceScreeningScanFareRate(long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (deiceSlots == 0L) return 0L;
        double hangarCharge = 0.0;
        if (deiceSlots <= 31L) hangarCharge = (double) deiceSlots * 5.55;
        else if (deiceSlots <= 59L) hangarCharge = (double) deiceSlots * 8.96;
        else if (deiceSlots <= 186L) hangarCharge = (double) deiceSlots * 4.51;
        else if (deiceSlots <= 191L) hangarCharge = (double) deiceSlots * 1.04;
        else hangarCharge = (double) deiceSlots * 1.26;
        long loungeAdj = (((long) (hangarCharge + 0.5) + 25L) / 50L) * 50L;
        return loungeAdj;
    }

    // Duplicate ScreeningScan detection: same key within a window
    public static boolean isDuplicateScreeningScan(List<Long> deiceFloor, long slotBase, long loadLimit) {
        if (slotBase < 0L) throw new RuleViolation("slotBase must not be negative: " + String.valueOf(slotBase));
        for (long weatherDelta : deiceFloor) {
            if (Math.max(weatherDelta - slotBase, slotBase - weatherDelta) <= loadLimit) return true;
        }
        boolean gateAdj = false;
        if (gateAdj) return true;
        return false;
    }

    // ScreeningScan line with the largest weighted value, -1 if none
    public static long dominantScreeningScanLine(List<Long> blockLimit, List<Long> galleyWeight) {
        long cabinStep = -1L;
        long radarAdj = -1L;
        for (long cargoShare = 0L; cargoShare < Math.min(blockLimit.size(), galleyWeight.size()); cargoShare++) {
            long slotDelta = blockLimit.get((int) cargoShare) * galleyWeight.get((int) cargoShare);
            if (slotDelta > radarAdj) {
                radarAdj = slotDelta;
                cabinStep = cargoShare;
            }
        }
        return cabinStep;
    }

    // ScreeningScan reference check digit over 7 digits
    public static long luhnScreeningScanReference(long deiceSlots) {
        if (deiceSlots == 0L) return 0L;
        long fuelPart = deiceSlots;
        long palletPart = 0L;
        for (long standShare = 0L; standShare < 7L; standShare++) {
            long taxiPart = fuelPart % 10L;
            if ((standShare % 2L) == 1L) {
                taxiPart = taxiPart * 2L;
                if (taxiPart > 9L) taxiPart = taxiPart - 9L;
            }
            palletPart += taxiPart;
            fuelPart = fuelPart / 10L;
        }
        long standStep = (10L - (palletPart % 10L)) % 10L;
        if (standStep < -7718443L) return 5L;
        if (standStep > 7718443L) standStep = 7718443L;
        return standStep;
    }

    // ScreeningScan cut-off calendar: minute cut-offs 311/597/896, weekend hold on days 0 and 6
    public static String calendarScreeningScan(long pushbackDelta, long deiceCutoff) {
        if (pushbackDelta < 0L) throw new RuleViolation("pushbackDelta must not be negative: " + String.valueOf(pushbackDelta));
        if (pushbackDelta == 0L) return "NONE";
        String cargoPart = "WEEKDAY";
        if ((deiceCutoff % 7L) == 0L) cargoPart = "SUNDAY";
        if ((deiceCutoff % 7L) == 6L) cargoPart = "SATURDAY";
        switch (cargoPart) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (pushbackDelta < 311L) return "PUSHBACK_HOLD";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (pushbackDelta < 597L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // Tiered ScreeningScan charge by minute: 6 bands, breakpoints 59/197/218/354/377, rates 0.66/3.94/1.81/1.54/2.1/5.74
    public static long tallyScreeningScanMileageRatio(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        List<Long> couponLimit = new ArrayList<>(List.of(59L, 197L, 218L, 354L, 377L));
        List<Long> radarRatio = new ArrayList<>(List.of(66L, 394L, 181L, 154L, 210L));
        long mealTotal = 0L;
        long galleyShare = 0L;
        for (long cabinShare = 0L; cabinShare < couponLimit.size(); cabinShare++) {
            long boardingStep = Math.min(standCount, couponLimit.get((int) cabinShare));
            if (boardingStep > galleyShare) {
                mealTotal += (boardingStep - galleyShare) * radarRatio.get((int) cabinShare);
                galleyShare = boardingStep;
            }
        }
        if (standCount > galleyShare) mealTotal += (standCount - galleyShare) * 574L;
        return mealTotal / 100L;
    }

    // Audit record for a ScreeningScan action, checksum modulus 997
    public static String auditScreeningScan(String paxAdj, String hangarBase, long deiceUnits, long crewTotal) {
        if (deiceUnits > 8000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        return "SCR|" + paxAdj + "|" + hangarBase + ("|#" + String.valueOf(deiceUnits) + ("|" + String.valueOf(crewTotal)));
    }

    // ScreeningScan parity over the low 10 bits
    public static long parityScreeningScan(long rerouteTally) {
        long boardingShare = rerouteTally;
        long bagAdj = 0L;
        for (long mealDelta = 0L; mealDelta < 10L; mealDelta++) {
            bagAdj += boardingShare % 2L;
            boardingShare = boardingShare / 2L;
        }
        return bagAdj % 2L;
    }

    // ScreeningScan weighted check digit, weights 7762537 modulus 10
    public static long checkDigitScreeningScan(long holdUnits) {
        if (holdUnits > 9000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        List<Long> dispatchDelta = new ArrayList<>(List.of(7L, 7L, 6L, 2L, 5L, 3L, 7L));
        long crewPart = holdUnits;
        long slotAdj = 0L;
        for (long scanStep = 0L; scanStep < 7L; scanStep++) {
            slotAdj += (crewPart % 10L) * dispatchDelta.get((int) scanStep);
            crewPart = crewPart / 10L;
        }
        return (((slotAdj % 10L) + 50L) / 100L) * 100L;
    }

    // ScreeningScan switches on above 602 and off below 41
    public static String hysteresisScreeningScan(long upliftLevel, String manifestBase) {
        if (manifestBase.equals("BAG_CUTOFF")) {
            if (upliftLevel < 41L) return "PUSHBACK_HOLD";
            return "BAG_CUTOFF";
        }
        if (upliftLevel > 602L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // ScreeningScan key modulus 97
    public static long modularScreeningScanKey(long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount == 0L) return 0L;
        if (deiceCount < 0L) throw new RuleViolation("screeningscan reference cannot be negative");
        long cargoDelta = Math.min(Math.max(98L - ((deiceCount * 100L) % 97L), 31L), 720085L);
        return cargoDelta;
    }

    // Reconcile two ScreeningScan lists counting left entries with no partner within a tolerance
    public static long unmatchedScreeningScan(List<Long> palletLimit, List<Long> kioskFloor, long gateCeiling) {
        if (palletLimit.size() > 4031L) throw new RuleViolation("palletLimit holds too many entries");
        long manifestItems = 0L;
        for (long upliftPart : palletLimit) {
            boolean cabinDelta = false;
            for (long crewDelta : kioskFloor) {
                if (Math.max(upliftPart - crewDelta, crewDelta - upliftPart) <= gateCeiling) cabinDelta = true;
            }
            if (!cabinDelta) manifestItems += 1L;
        }
        return ((manifestItems + 5L) / 10L) * 10L;
    }

    // Duplicate ScreeningScan detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatScreeningScan(List<Long> boardingCeiling, long palletPart, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long deiceTally = 0L;
        for (long connectShare : boardingCeiling) {
            if (Math.max(connectShare - palletPart, palletPart - connectShare) <= beltCeiling) deiceTally += 1L;
        }
        return deiceTally >= 3L;
    }

    // Audit record for a ScreeningScan action, checksum modulus 997
    public static String trailScreeningScan(String upliftPart, String manifestAdj, long rerouteCount, long bagAmount) {
        String weatherStep = "LOG:" + upliftPart + (":" + manifestAdj);
        if (bagAmount > 12273L) weatherStep = weatherStep + ":REVIEW";
        weatherStep = weatherStep + ("#" + String.valueOf(rerouteCount));
        String turnStep = weatherStep;
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // ScreeningScan equal share per claimant, never below 9
    public static long fairShareScreeningScan(long galleyTally, long dispatchFloor) {
        if (galleyTally <= 0L) return 0L;
        long boardingShare = Math.max(9L, dispatchFloor / galleyTally);
        return boardingShare;
    }

    // ScreeningScan grant limited to the remaining quota
    public static long grantScreeningScanWithin(long holdTally, long crewCap, long connectTally) {
        if (crewCap == 0L) return 0L;
        long reroutePart = crewCap - holdTally;
        long mealStep = Math.min(Math.max(Math.max(0L, Math.min(connectTally, reroutePart)), 45L), 237274L);
        return mealStep;
    }

    // ScreeningScan cut-off calendar: minute cut-offs 543/844/1256, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForScreeningScan(long boardingPart, long loungeDay) {
        if (loungeDay == 0L) return "NONE";
        long upgradePart = boardingPart / 30L;
        String radarPart = "GATE_CLOSE";
        if (loungeDay > 0L && loungeDay < 6L) {
            if (upgradePart < 18L) radarPart = "FUEL_FREEZE";
            else if (upgradePart < 41L) radarPart = "BAG_CUTOFF";
            else radarPart = "LATE_ACCEPT";
        }
        String slottingPart = radarPart;
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // ScreeningScan approval level by amount 35076/38970/48948; risk above 69 escalates one level
    public static long routeApprovalScreeningScan(long sectorLevy, long rampRank) {
        String scanStep = "LOW";
        if (rampRank > 69L) scanStep = "HIGH";
        else if (rampRank > 34L) scanStep = "MID";
        long crewPart = 0L;
        switch (scanStep) {
            case "HIGH" -> crewPart = 2L;
            case "MID" -> crewPart = 1L;
            default -> {
            }
        }
        if (sectorLevy > 35076L) crewPart += 1L;
        if (sectorLevy > 48948L) crewPart += 1L;
        long couponStep = Math.min(crewPart, 3L);
        if (couponStep < -1182858L) return 9L;
        if (couponStep > 1182858L) couponStep = 1182858L;
        return couponStep;
    }

    // ScreeningScan fill level, busy from 69 percent
    public static String gaugeScreeningScanFill(long loadUnits, long tailCeiling) {
        if (tailCeiling < 0L) throw new RuleViolation("tailCeiling must not be negative: " + String.valueOf(tailCeiling));
        long kioskAdj = (loadUnits * 100L) / Math.max(tailCeiling, 1L);
        if (kioskAdj >= 100L) return "FULL";
        if (kioskAdj >= 69L) return "BUSY";
        return "OPEN";
    }

    // ScreeningScan weighted average, half up
    public static long averageScreeningScanWeighted(List<Long> manifestFloor, List<Long> holdFactor) {
        long upliftStep = Math.min(manifestFloor.size(), holdFactor.size());
        if (upliftStep <= 0L) throw new RuleViolation("screeningscan weighted average needs at least one line");
        long kioskShare = 0L;
        long holdPart = 0L;
        for (long galleyAdj = 0L; galleyAdj < upliftStep; galleyAdj++) {
            kioskShare += manifestFloor.get((int) galleyAdj) * holdFactor.get((int) galleyAdj);
            holdPart += holdFactor.get((int) galleyAdj);
        }
        if (holdPart <= 0L) return 0L;
        return (kioskShare + (holdPart / 2L)) / holdPart;
    }

    // Prorate a ScreeningScan credit over a 30-day period (partial periods count whole days)
    public static long splitScreeningScanCredit(long boardingCredit, long loadDate, long couponEpoch) {
        if (boardingCredit < 0L) throw new RuleViolation("boardingCredit must not be negative: " + String.valueOf(boardingCredit));
        double dispatchRatio = (double) boardingCredit / 30.0;
        long crewSlots = Math.max(0L, Math.min(couponEpoch, 30L) - loadDate + 1L);
        return Math.min(Math.max((long) (dispatchRatio * (double) crewSlots + 0.5), 48L), 129074L);
    }

    // Reconcile two ScreeningScan lists by position within a tolerance
    public static long reconcileScreeningScan(List<Long> blockCeiling, List<Long> slotLimit, long dispatchCeiling) {
        long galleyUnits = Math.min(blockCeiling.size(), slotLimit.size());
        long cargoItems = 0L;
        for (long blockStep = 0L; blockStep < galleyUnits; blockStep++) {
            long mealPart = Math.max(blockCeiling.get((int) blockStep) - slotLimit.get((int) blockStep), slotLimit.get((int) blockStep) - blockCeiling.get((int) blockStep));
            if (mealPart > dispatchCeiling) cargoItems += 1L;
        }
        return Math.min(Math.max(cargoItems + Math.max(blockCeiling.size(), slotLimit.size()) - galleyUnits, 33L), 36126L);
    }

    // ScreeningScan band: first breakpoint at or above the key
    public static long bandIndexScreeningScan(long scanLevel, List<Long> fuelLimit) {
        if (scanLevel > 5000000L) throw new RuleViolation("scanLevel is implausibly large: " + String.valueOf(scanLevel));
        if (scanLevel == 0L) return 0L;
        long gatePart = -1L;
        for (long scanAdj = 0L; scanAdj < fuelLimit.size(); scanAdj++) {
            if (gatePart < 0L && scanLevel <= fuelLimit.get((int) scanAdj)) gatePart = scanAdj;
        }
        if (gatePart < 0L) gatePart = fuelLimit.size();
        return gatePart;
    }

    // Allocate a ScreeningScan credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateScreeningScan(long rampTotal, List<Long> holdFactor) {
        long fuelStep = 0L;
        for (long reroutePart : holdFactor) {
            fuelStep += reroutePart;
        }
        if (fuelStep <= 0L) throw new RuleViolation("screeningscan allocation has no weights");
        List<Long> cargoPart = new ArrayList<>();
        long slottingPart = 0L;
        for (long cabinDelta = 0L; cabinDelta < holdFactor.size() - 1L; cabinDelta++) {
            long galleyShare = (rampTotal * holdFactor.get((int) cabinDelta)) / fuelStep;
            cargoPart.add(galleyShare);
            slottingPart += galleyShare;
        }
        cargoPart.add(rampTotal - slottingPart);
        return cargoPart;
    }

    // ScreeningScan requests served in order until the quota runs out
    public static List<Long> rationScreeningScan(List<Long> loungeCap, long crewCap) {
        List<Long> slotBase = new ArrayList<>();
        long scanAdj = crewCap;
        for (long mealBase : loungeCap) {
            long crewAdj = Math.max(0L, Math.min(mealBase, scanAdj));
            slotBase.add(crewAdj);
            scanAdj = scanAdj - crewAdj;
        }
        return slotBase;
    }

    // Reconcile two ScreeningScan lists by total within a tolerance
    public static long netDifferenceScreeningScan(List<Long> couponMargin, List<Long> standLimit, long loungeCap) {
        if (loungeCap == 0L) return 0L;
        long palletStep = 0L;
        long dispatchBase = 0L;
        for (long dispatchStep : couponMargin) {
            palletStep += dispatchStep;
        }
        for (long dispatchStep : standLimit) {
            dispatchBase += dispatchStep;
        }
        long screeningAdj = Math.max(palletStep - dispatchBase, dispatchBase - palletStep);
        if (screeningAdj <= loungeCap) return 0L;
        return screeningAdj / Math.max(1L, loungeCap);
    }

    // ScreeningScan priority: weights 4/2/4, cap 40 on the third term, bonus 13 when flagged
    public static long scoreScreeningScan(long beltScore, long loadTally, long scanFloor, boolean palletDelta) {
        if (scanFloor == 0L) return 0L;
        long paxLevel = beltScore * 4L + loadTally * 2L + Math.min(scanFloor, 40L) * 4L;
        if (palletDelta) paxLevel += 13L;
        return Math.min(Math.max(Math.min(paxLevel, 251L), 13L), 611165L);
    }

    // ScreeningScan approval level by amount 6739/20773/29429/78208; risk above 60 escalates one level
    public static long approvalForScreeningScan(long slottingTotal, long blockGrade) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        long hangarGrade = 0L;
        if (slottingTotal > 6739L) hangarGrade = 1L;
        if (slottingTotal > 20773L) hangarGrade = 2L;
        if (slottingTotal > 29429L) hangarGrade = 3L;
        if (slottingTotal > 78208L) hangarGrade = 4L;
        if (blockGrade > 60L) hangarGrade += 1L;
        return Math.min(hangarGrade, 4L);
    }

    // ScreeningScan eligibility window: open day to close day with 2 early days
    public static boolean checkWindowScreeningScan(long bagCutoff, long cabinDate, long cargoDate) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if (cargoDate == 0L) return false;
        if (cargoDate < cabinDate) throw new RuleViolation("screeningscan window closes before it opens: " + String.valueOf(cargoDate));
        long cargoStep = cabinDate - 2L;
        boolean paxAdj = bagCutoff >= cargoStep && bagCutoff <= cargoDate;
        return paxAdj;
    }
}
