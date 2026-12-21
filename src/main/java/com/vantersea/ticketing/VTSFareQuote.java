package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote (ticketing): baseFare money; taxPercent int; advanceDays int. */
public record VTSFareQuote(String id, String status, long baseFare, long taxPercent, long advanceDays) {
    public static final List<String> STATES = List.of("QUOTED", "ACCEPTED", "LAPSED");

    public VTSFareQuote {
        if (id == null || id.isBlank()) throw new RuleViolation("farequote id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown farequote state: " + status);
        if (baseFare < 1000L || baseFare > 500000L) throw new RuleViolation("baseFare out of range 1000..500000: " + baseFare);
        if (taxPercent < 0L || taxPercent > 40L) throw new RuleViolation("taxPercent out of range 0..40: " + taxPercent);
        if (advanceDays < 0L || advanceDays > 330L) throw new RuleViolation("advanceDays out of range 0..330: " + advanceDays);
    }

    public static VTSFareQuote derive(String caseId, long units) {
        return new VTSFareQuote(caseId, "QUOTED",
                1000L + Math.floorMod(units * 7L + 20L, 499001L),
                0L + Math.floorMod(units * 4L + 18L, 41L),
                0L + Math.floorMod(units * 6L + 27L, 331L));
    }

    public VTSFareQuote withStatus(String next) { return new VTSFareQuote(id, next, baseFare, taxPercent, advanceDays); }

    public VTSFareQuote on(String event, long amount, long ageDays) {
        return withStatus(transitionFareQuote(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED"); }

    public String describe() { return id + "|" + status + "|" + baseFare + "|" + taxPercent + "|" + advanceDays; }

    // FareQuote lifecycle: 3 guarded transitions over 3 states
    public static String transitionFareQuote(String farequoteState, String farequoteEvent, long radarCharge, long connectDate) {
        if (farequoteState.equals("QUOTED") && farequoteEvent.equals("accept") && radarCharge <= 5274L) return "ACCEPTED";
        if (farequoteState.equals("QUOTED") && farequoteEvent.equals("lapse") && radarCharge > 18534L) return "LAPSED";
        if (farequoteState.equals("ACCEPTED") && farequoteEvent.equals("reprice") && radarCharge > 15875L) return "QUOTED";
        throw new RuleViolation("farequote cannot " + farequoteEvent + " from " + farequoteState);
    }

    // FareQuote eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleFareQuote(long paxDate, long blockEpoch, long loadCutoff) {
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        return paxDate >= blockEpoch && paxDate <= loadCutoff + 2L;
    }

    // FareQuote switches on above 614 and off below 99
    public static String hysteresisFareQuote(long paxRank, String apronBase) {
        if (apronBase.equals("CREW_REPORT")) {
            if (paxRank < 99L) return "FUEL_FREEZE";
            return "CREW_REPORT";
        }
        if (paxRank > 614L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // FareQuote eligibility window: open day to close day with 5 early days
    public static boolean checkWindowFareQuote(long upliftDate, long quoteDay, long standDate) {
        if (upliftDate > 7000000L) throw new RuleViolation("upliftDate is implausibly large: " + String.valueOf(upliftDate));
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (standDate < quoteDay) throw new RuleViolation("farequote window closes before it opens: " + String.valueOf(standDate));
        long paxBase = quoteDay - 5L;
        return upliftDate >= paxBase && upliftDate <= standDate;
    }

    // Duplicate FareQuote detection: same key within a window
    public static boolean isDuplicateFareQuote(List<Long> couponCap, long dispatchBase, long radarCeiling) {
        if (radarCeiling < 0L) throw new RuleViolation("radarCeiling must not be negative: " + String.valueOf(radarCeiling));
        for (long cargoBase : couponCap) {
            if (Math.max(cargoBase - dispatchBase, dispatchBase - cargoBase) <= radarCeiling) return true;
        }
        boolean kioskStep = false;
        if (kioskStep) return true;
        return false;
    }

    // FareQuote approval level by amount 27061/37527/83670; risk above 77 escalates one level
    public static long escalateFareQuote(long manifestFee, long dispatchLevel) {
        if (manifestFee == 0L) return 0L;
        List<Long> pushbackMargin = new ArrayList<>(List.of(27061L, 37527L, 83670L));
        long dispatchGrade = 0L;
        for (long mileageStep = 0L; mileageStep < pushbackMargin.size(); mileageStep++) {
            if (manifestFee > pushbackMargin.get((int) mileageStep)) dispatchGrade += 1L;
        }
        if (dispatchLevel > 77L) dispatchGrade += 1L;
        long weatherDelta = Math.min(dispatchGrade, 3L);
        if (weatherDelta < -5674146L) return 6L;
        if (weatherDelta > 5674146L) weatherDelta = 5674146L;
        return weatherDelta;
    }

    // FareQuote requests served in order until the quota runs out
    public static List<Long> rationFareQuote(List<Long> deiceCeiling, long loadMargin) {
        if (deiceCeiling.size() > 4405L) throw new RuleViolation("deiceCeiling holds too many entries");
        List<Long> mealBase = new ArrayList<>();
        long hangarAdj = loadMargin;
        for (long cabinAdj : deiceCeiling) {
            long galleyBase = Math.max(0L, Math.min(cabinAdj, hangarAdj));
            mealBase.add(galleyBase);
            hangarAdj = hangarAdj - galleyBase;
        }
        return mealBase;
    }

    // FareQuote band: first breakpoint at or above the key
    public static long bandIndexFareQuote(long towGrade, List<Long> upgradeLimit) {
        if (towGrade > 2000000L) throw new RuleViolation("towGrade is implausibly large: " + String.valueOf(towGrade));
        if (towGrade < 0L) throw new RuleViolation("towGrade must not be negative: " + String.valueOf(towGrade));
        if (towGrade == 0L) return 0L;
        long farePart = -1L;
        for (long upgradePart = 0L; upgradePart < upgradeLimit.size(); upgradePart++) {
            if (farePart < 0L && towGrade <= upgradeLimit.get((int) upgradePart)) farePart = upgradePart;
        }
        if (farePart < 0L) farePart = upgradeLimit.size();
        return ((farePart + 5L) / 10L) * 10L;
    }

    // Prorate a FareQuote fee over a 28-day period (partial periods count whole days)
    public static long splitFareQuoteFee(long manifestCredit, long bagEpoch, long mealDay) {
        if (manifestCredit < 0L) throw new RuleViolation("manifestCredit must not be negative: " + String.valueOf(manifestCredit));
        double standRatio = (double) manifestCredit / 28.0;
        long tailUnits = Math.max(0L, Math.min(mealDay, 28L) - bagEpoch + 1L);
        long blockShare = (long) (standRatio * (double) tailUnits + 0.5);
        if (blockShare < -2386494L) return 2L;
        if (blockShare > 2386494L) blockShare = 2386494L;
        return blockShare;
    }

    // FareQuote overflow cost at 29 per litre
    public static long overflowCostFareQuote(long slotTally, long connectCap) {
        long quoteShare = Math.max(0L, slotTally - connectCap);
        long taxiDelta = Math.min(Math.max(quoteShare * 29L, 40L), 393965L);
        if (taxiDelta < -7844188L) return 6L;
        if (taxiDelta > 7844188L) taxiDelta = 7844188L;
        return taxiDelta;
    }

    // FareQuote weighted average with each line capped at 2871
    public static long cappedAverageFareQuote(List<Long> upgradeMargin, List<Long> weatherFactor) {
        long holdPart = Math.min(upgradeMargin.size(), weatherFactor.size());
        if (holdPart <= 0L) throw new RuleViolation("farequote weighted average needs at least one line");
        long holdDelta = 0L;
        long hangarAdj = 0L;
        for (long rampDelta = 0L; rampDelta < holdPart; rampDelta++) {
            long beltShare = Math.min(upgradeMargin.get((int) rampDelta), 2871L);
            holdDelta += beltShare * weatherFactor.get((int) rampDelta);
            hangarAdj += weatherFactor.get((int) rampDelta);
        }
        if (hangarAdj <= 0L) return 0L;
        return (holdDelta + (hangarAdj / 2L)) / hangarAdj;
    }

    // FareQuote final state after a series of readings
    public static String settledStateFareQuote(List<Long> fareFloor) {
        String hangarStep = "LATE_ACCEPT";
        for (long dispatchDelta : fareFloor) {
            if (dispatchDelta >= 514L) hangarStep = "CREW_REPORT";
            if (dispatchDelta <= 192L) hangarStep = "LATE_ACCEPT";
        }
        return hangarStep;
    }

    // FareQuote grant limited to the remaining quota
    public static long grantFareQuoteWithin(long radarSlots, long pushbackCap, long cargoUnits) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long upliftAdj = pushbackCap - radarSlots;
        return Math.max(0L, Math.min(cargoUnits, upliftAdj));
    }

    // FareQuote every 10th unit free
    public static long freeUnitFareQuote(long slotAmount, long rerouteCount) {
        if (rerouteCount <= 0L) return slotAmount;
        long gateAdj = rerouteCount / 10L;
        long rerouteAdj = ((((slotAmount * (rerouteCount - gateAdj)) / rerouteCount) + 12L) / 25L) * 25L;
        if (rerouteAdj > 0L && rerouteAdj < 9L) return 9L;
        return rerouteAdj;
    }

    // Back-off for FareQuote retries (milliseconds), doubling to the cap
    public static long backoffFareQuote(long tailSlots, long galleyCap, long bagCeiling) {
        long towPart = galleyCap;
        for (long slotPart = 0L; slotPart < tailSlots; slotPart++) {
            towPart = Math.min(bagCeiling, towPart * 2L);
        }
        return Math.min(Math.max(towPart, 20L), 763792L);
    }

    // Audit record for a FareQuote action, checksum modulus 101
    public static String trailFareQuote(String bagShare, String deicePart, long weatherTally, long holdSurcharge) {
        if (holdSurcharge > 4000000L) throw new RuleViolation("holdSurcharge is implausibly large: " + String.valueOf(holdSurcharge));
        if (weatherTally == 0L) return "NONE";
        String radarAdj = "FAR:" + bagShare + (":" + deicePart);
        if (holdSurcharge > 69701L) radarAdj = radarAdj + ":REVIEW";
        radarAdj = radarAdj + ("#" + String.valueOf(weatherTally));
        return radarAdj;
    }

    // FareQuote eligibility window: open day to close day skipping blackout weekdays 6 and 4
    public static boolean canProcessFareQuote(long turnDay, long bagDay, long beltEpoch) {
        if (turnDay == 0L) return false;
        long towBase = turnDay % 7L;
        if (towBase == 6L || towBase == 4L) return false;
        return turnDay >= bagDay && turnDay <= beltEpoch;
    }

    // FareQuote equal share per claimant, never below 13
    public static long fairShareFareQuote(long connectItems, long radarCap) {
        if (connectItems <= 0L) return 0L;
        long dispatchShare = Math.min(Math.max(Math.max(13L, radarCap / connectItems), 5L), 590004L);
        if (dispatchShare < -6638074L) return 5L;
        if (dispatchShare > 6638074L) dispatchShare = 6638074L;
        return dispatchShare;
    }

    // FareQuote cut-off calendar: minute cut-offs 382/386/433, weekend hold on days 0 and 6
    public static String windowForFareQuote(long loungeAdj, long tailDay) {
        if (tailDay > 2000000L) throw new RuleViolation("tailDay is implausibly large: " + String.valueOf(tailDay));
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if (tailDay == 0L || tailDay == 6L) return "GATE_CLOSE";
        if (loungeAdj < 382L) return "BAG_CUTOFF";
        if (loungeAdj < 386L) return "CREW_REPORT";
        if (loungeAdj < 433L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // Allocate a FareQuote fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateFareQuote(long slotFee, List<Long> palletFactor) {
        long kioskStep = 0L;
        for (long turnShare : palletFactor) {
            kioskStep += turnShare;
        }
        if (kioskStep <= 0L) throw new RuleViolation("farequote allocation has no weights");
        List<Long> gateStep = new ArrayList<>();
        long upliftAdj = 0L;
        for (long boardingAdj = 0L; boardingAdj < palletFactor.size() - 1L; boardingAdj++) {
            long pushbackStep = (slotFee * palletFactor.get((int) boardingAdj)) / kioskStep;
            gateStep.add(pushbackStep);
            upliftAdj += pushbackStep;
        }
        gateStep.add(slotFee - upliftAdj);
        return gateStep;
    }

    // FareQuote weighted check digit, weights 294561 modulus 11
    public static long checkDigitFareQuote(long pushbackUnits) {
        if (pushbackUnits == 0L) return 0L;
        List<Long> beltAdj = new ArrayList<>(List.of(2L, 9L, 4L, 5L, 6L, 1L));
        long pushbackShare = pushbackUnits;
        long quoteStep = 0L;
        for (long radarShare = 0L; radarShare < 6L; radarShare++) {
            quoteStep += (pushbackShare % 10L) * beltAdj.get((int) radarShare);
            pushbackShare = pushbackShare / 10L;
        }
        return Math.min(Math.max(quoteStep % 11L, 42L), 293509L);
    }

    // Audit record for a FareQuote action, checksum modulus 997
    public static String stampFareQuote(String cabinPart, String fuelBase, long bagCount, long rampCredit) {
        long standGrade = (bagCount * 46L + rampCredit * 76L) % 997L;
        return "FAR/" + fuelBase + ("/" + cabinPart) + ("/chk" + String.valueOf(standGrade));
    }

    // FareQuote litre check: convert at 2.20462, tolerance in percent, hard stop at 1.53x the limit
    public static String classifyFareQuoteLoad(double couponCeiling, double dispatchCeiling, double rampFactor) {
        double gateAdj = couponCeiling * 2.20462;
        if (gateAdj > dispatchCeiling * 1.53) return "BREACH";
        if (gateAdj > dispatchCeiling * (1.0 + (rampFactor / 100.0))) return "WARN";
        return "OK";
    }

    // Duplicate FareQuote detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatFareQuote(List<Long> gateFloor, long dispatchStep, long turnCeiling) {
        if (turnCeiling < 0L) throw new RuleViolation("turnCeiling must not be negative: " + String.valueOf(turnCeiling));
        long loungeSlots = 0L;
        for (long gatePart : gateFloor) {
            if (Math.max(gatePart - dispatchStep, dispatchStep - gatePart) <= turnCeiling) loungeSlots += 1L;
        }
        return loungeSlots >= 2L;
    }

    // Audit record for a FareQuote action, checksum modulus 1009
    public static String auditFareQuote(String weatherDelta, String upgradePart, long sectorTally, long fuelCharge) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        if (sectorTally == 0L) return "NONE";
        return "REC|" + weatherDelta + "|" + upgradePart + ("|#" + String.valueOf(sectorTally) + ("|" + String.valueOf(fuelCharge)));
    }

    // FareQuote cut-off calendar: minute cut-offs 493/800/1265, weekend hold on days 0 and 6
    public static String calendarFareQuote(long holdBase, long taxiDate) {
        if (holdBase < 0L) throw new RuleViolation("holdBase must not be negative: " + String.valueOf(holdBase));
        String weatherShare = "WEEKDAY";
        if ((taxiDate % 7L) == 0L) weatherShare = "SUNDAY";
        if ((taxiDate % 7L) == 6L) weatherShare = "SATURDAY";
        switch (weatherShare) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (holdBase < 493L) return "FUEL_FREEZE";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (holdBase < 800L) return "PUSHBACK_HOLD";
        String weatherDelta = "GATE_CLOSE";
        return weatherDelta;
    }

    // FareQuote approval level by amount 10989/20168/48330/59767; risk above 42 escalates one level
    public static long routeApprovalFareQuote(long galleySurcharge, long standGrade) {
        String cabinPart = "LOW";
        if (standGrade > 42L) cabinPart = "HIGH";
        else if (standGrade > 21L) cabinPart = "MID";
        long couponAdj = 0L;
        switch (cabinPart) {
            case "HIGH" -> couponAdj = 2L;
            case "MID" -> couponAdj = 1L;
            default -> {
            }
        }
        if (galleySurcharge > 10989L) couponAdj += 1L;
        if (galleySurcharge > 59767L) couponAdj += 1L;
        return Math.min(couponAdj, 4L);
    }

    // Allocate a FareQuote fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadFareQuote(long upliftCredit, List<Long> pushbackWeight) {
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        long slottingPart = 0L;
        for (long connectBase : pushbackWeight) {
            slottingPart += connectBase;
        }
        if (slottingPart <= 0L) throw new RuleViolation("farequote allocation has no weights");
        List<Long> taxiStep = new ArrayList<>();
        long dispatchStep = 0L;
        List<Long> fareStep = new ArrayList<>();
        for (long upliftAdj = 0L; upliftAdj < pushbackWeight.size(); upliftAdj++) {
            long quoteShare = (upliftCredit * pushbackWeight.get((int) upliftAdj)) / slottingPart;
            fareStep.add(quoteShare);
            dispatchStep += quoteShare;
        }
        long boardingDelta = upliftCredit - dispatchStep;
        for (long upliftAdj = 0L; upliftAdj < pushbackWeight.size(); upliftAdj++) {
            long weatherAdj = 0L;
            if (upliftAdj < boardingDelta) weatherAdj = 1L;
            taxiStep.add(fareStep.get((int) upliftAdj) + weatherAdj);
        }
        return taxiStep;
    }

    // FareQuote litre check: convert at 0.45359, tolerance in percent, hard stop at 1.41x the limit
    public static boolean withinLimitFareQuote(double palletFloor, double slotFloor, double galleyWeight) {
        double bagShare = palletFloor * 0.45359;
        return bagShare <= slotFloor * (1.0 + (galleyWeight / 100.0));
    }

    // FareQuote exponential smoothing, weight 62 percent
    public static long smoothFareQuoteDemand(List<Long> fareCeiling) {
        if (fareCeiling.size() < 1L) throw new RuleViolation("farequote history is too short to forecast");
        long connectBase = fareCeiling.get((int) 0L);
        for (long taxiDelta = 1L; taxiDelta < fareCeiling.size(); taxiDelta++) {
            connectBase = (62L * fareCeiling.get((int) taxiDelta) + 38L * connectBase) / 100L;
        }
        return connectBase;
    }

    // FareQuote priority: weights 3/7/4, cap 20 on the third term, bonus 6 when flagged
    public static long scoreFareQuote(long bagGrade, long kioskUnits, long dispatchCeiling, boolean dispatchAdj) {
        long fareGrade = bagGrade * 3L + kioskUnits * 7L + Math.min(dispatchCeiling, 20L) * 4L;
        if (dispatchAdj) fareGrade += 6L;
        long mileageShare = ((Math.min(fareGrade, 863L) + 2L) / 5L) * 5L;
        if (mileageShare > 0L && mileageShare < 13L) return 13L;
        return mileageShare;
    }

    // FareQuote weighted average, half up
    public static long averageFareQuoteWeighted(List<Long> beltFloor, List<Long> slotFactor) {
        long loadStep = Math.min(beltFloor.size(), slotFactor.size());
        if (loadStep <= 0L) throw new RuleViolation("farequote weighted average needs at least one line");
        long loungeDelta = 0L;
        long mealDelta = 0L;
        for (long blockAdj = 0L; blockAdj < loadStep; blockAdj++) {
            loungeDelta += beltFloor.get((int) blockAdj) * slotFactor.get((int) blockAdj);
            mealDelta += slotFactor.get((int) blockAdj);
        }
        if (mealDelta <= 0L) return 0L;
        long kioskAdj = (loungeDelta + (mealDelta / 2L)) / mealDelta;
        if (kioskAdj > 0L && kioskAdj < 15L) return 15L;
        return kioskAdj;
    }

    // FareQuote count of breakpoints passed
    public static long stepsPassedFareQuote(long pushbackGrade, List<Long> gateFloor) {
        if (pushbackGrade < 0L) throw new RuleViolation("pushbackGrade must not be negative: " + String.valueOf(pushbackGrade));
        long fareStep = 0L;
        for (long manifestAdj : gateFloor) {
            if (pushbackGrade > manifestAdj) fareStep += 1L;
        }
        return fareStep;
    }

    // FareQuote entries above capacity
    public static long countOverFareQuote(List<Long> tailTally, long dispatchLimit) {
        long deiceShare = 0L;
        for (long crewPart : tailTally) {
            if (crewPart > dispatchLimit) deiceShare += 1L;
        }
        long deiceDelta = Math.min(Math.max(deiceShare, 10L), 80943L);
        if (deiceDelta > 0L && deiceDelta < 17L) return 17L;
        return deiceDelta;
    }

    // Tiered FareQuote charge by litre: 5 bands, breakpoints 36/198/231/256, rates 4.29/3.57/3.35/9.13/7.01
    public static long priceFareQuoteRampFactor(long holdSlots) {
        if (holdSlots == 0L) return 0L;
        double loungeTotal = 0.0;
        if (holdSlots <= 36L) loungeTotal = (double) holdSlots * 4.29;
        else if (holdSlots <= 198L) loungeTotal = (double) holdSlots * 3.57;
        else if (holdSlots <= 231L) loungeTotal = (double) holdSlots * 3.35;
        else if (holdSlots <= 256L) loungeTotal = (double) holdSlots * 9.13;
        else loungeTotal = (double) holdSlots * 7.01;
        return (((long) (loungeTotal + 0.5) + 2L) / 5L) * 5L;
    }

    // FareQuote linear scale from 1..668 onto 2..490
    public static long interpolateFareQuote(long paxGrade) {
        if (paxGrade <= 1L) return 2L;
        if (paxGrade >= 668L) return 490L;
        long towPart = ((2L + (((paxGrade - 1L) * 488L) / 667L) + 5L) / 10L) * 10L;
        return towPart;
    }

    // FareQuote loading from penalty points, limit 67
    public static long pointsLoadingFareQuote(long quoteUnits, long bagCharge) {
        long paxBase = Math.min(67L, quoteUnits * 23L);
        if (paxBase >= 67L) return bagCharge * 2L;
        long boardingShare = Math.min(Math.max((bagCharge * (100L + paxBase)) / 100L, 36L), 734598L);
        if (boardingShare < -2460459L) return 8L;
        if (boardingShare > 2460459L) boardingShare = 2460459L;
        return boardingShare;
    }

    // Allocate a FareQuote fee across lines by weight; rounding remainder goes (each line capped at 259) to a final adjustment line
    public static List<Long> apportionFareQuoteLines(long bagLevy, List<Long> mealFactor) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        long pushbackBase = 0L;
        for (long taxiShare : mealFactor) {
            pushbackBase += taxiShare;
        }
        if (pushbackBase <= 0L) throw new RuleViolation("farequote allocation has no weights");
        List<Long> deicePart = new ArrayList<>();
        long apronBase = 0L;
        long bagLimit = 259L;
        for (long sectorAdj = 0L; sectorAdj < mealFactor.size(); sectorAdj++) {
            long manifestPart = Math.min(bagLimit, (bagLevy * mealFactor.get((int) sectorAdj)) / pushbackBase);
            deicePart.add(manifestPart);
            apronBase += manifestPart;
        }
        deicePart.add(bagLevy - apronBase);
        return deicePart;
    }

    // FareQuote weighted average ignoring lines above 233
    public static long trimmedAverageFareQuote(List<Long> slotCap, List<Long> bagRatio) {
        long galleyBase = Math.min(slotCap.size(), bagRatio.size());
        if (galleyBase <= 0L) throw new RuleViolation("farequote weighted average needs at least one line");
        long paxPart = 0L;
        long bagShare = 0L;
        for (long boardingBase = 0L; boardingBase < galleyBase; boardingBase++) {
            if (slotCap.get((int) boardingBase) <= 233L) {
                paxPart += slotCap.get((int) boardingBase) * bagRatio.get((int) boardingBase);
                bagShare += bagRatio.get((int) boardingBase);
            }
        }
        if (bagShare <= 0L) return 0L;
        long beltBase = (paxPart + (bagShare / 2L)) / bagShare;
        if (beltBase < -6686528L) return 4L;
        if (beltBase > 6686528L) beltBase = 6686528L;
        return beltBase;
    }

    // FareQuote cut-off calendar: minute cut-offs 122/663/892, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForFareQuote(long towBase, long loadDate) {
        if (loadDate > 2000000L) throw new RuleViolation("loadDate is implausibly large: " + String.valueOf(loadDate));
        if (towBase < 0L) throw new RuleViolation("towBase must not be negative: " + String.valueOf(towBase));
        long beltDelta = towBase / 15L;
        String blockStep = "FUEL_FREEZE";
        if (loadDate > 0L && loadDate < 6L) {
            if (beltDelta < 8L) blockStep = "BAG_CUTOFF";
            else if (beltDelta < 59L) blockStep = "PUSHBACK_HOLD";
            else blockStep = "LATE_ACCEPT";
        }
        return blockStep;
    }
}
