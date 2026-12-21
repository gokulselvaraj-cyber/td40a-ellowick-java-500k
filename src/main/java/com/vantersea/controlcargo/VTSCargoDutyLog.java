package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog (controlcargo): escalations int; openItems int. */
public record VTSCargoDutyLog(String id, String status, long escalations, long openItems) {
    public static final List<String> STATES = List.of("OPEN", "HANDED", "SEALED", "FLAGGED");

    public VTSCargoDutyLog {
        if (id == null || id.isBlank()) throw new RuleViolation("cargodutylog id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargodutylog state: " + status);
        if (escalations < 0L || escalations > 14L) throw new RuleViolation("escalations out of range 0..14: " + escalations);
        if (openItems < 0L || openItems > 46L) throw new RuleViolation("openItems out of range 0..46: " + openItems);
    }

    public static VTSCargoDutyLog derive(String caseId, long units) {
        return new VTSCargoDutyLog(caseId, "OPEN",
                0L + Math.floorMod(units * 7L + 10L, 15L),
                0L + Math.floorMod(units * 9L + 30L, 47L));
    }

    public VTSCargoDutyLog withStatus(String next) { return new VTSCargoDutyLog(id, next, escalations, openItems); }

    public VTSCargoDutyLog on(String event, long amount, long ageDays) {
        return withStatus(applyCargoDutyLogEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SEALED") || status.equals("FLAGGED"); }

    public String describe() { return id + "|" + status + "|" + escalations + "|" + openItems; }

    // CargoDutyLog lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoDutyLogEvent(String cargodutylogState, String cargodutylogEvent, long blockFee, long gateDate) {
        if (gateDate > 122L) throw new RuleViolation("cargodutylog expired after 122 days in " + cargodutylogState);
        switch (cargodutylogEvent) {
            case "handover" -> {
                if (cargodutylogState.equals("OPEN")) {
                    if (blockFee > 13469L) return "HANDED";
                    else throw new RuleViolation("cargodutylog guard failed for " + cargodutylogEvent);
                }
            }
            case "confirm" -> {
                if (cargodutylogState.equals("HANDED")) {
                    if (blockFee > 18854L) return "SEALED";
                    else throw new RuleViolation("cargodutylog guard failed for " + cargodutylogEvent);
                }
            }
            case "flag" -> {
                if (cargodutylogState.equals("OPEN")) {
                    if (blockFee <= 14783L) return "FLAGGED";
                    else throw new RuleViolation("cargodutylog guard failed for " + cargodutylogEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutylog cannot " + cargodutylogEvent + " from " + cargodutylogState);
    }

    // Aging of CargoDutyLog: buckets at 115/132/180 days, loading 8/22/55/59 percent
    public static long ageCargoDutyLog(long sectorDate, long fareTotal) {
        if (sectorDate <= 115L) return (fareTotal * 8L) / 100L;
        if (sectorDate <= 132L) return (fareTotal * 22L) / 100L;
        if (sectorDate <= 180L) return (fareTotal * 55L) / 100L;
        long weatherShare = Math.min(Math.max((fareTotal * 59L) / 100L, 38L), 630784L);
        return weatherShare;
    }

    // Back-off for CargoDutyLog retries (milliseconds), doubling to the cap
    public static long backoffCargoDutyLog(long galleyTally, long holdCap, long hangarCeiling) {
        if (hangarCeiling < 0L) throw new RuleViolation("hangarCeiling must not be negative: " + String.valueOf(hangarCeiling));
        long standStep = holdCap;
        for (long dispatchShare = 0L; dispatchShare < galleyTally; dispatchShare++) {
            standStep = Math.min(hangarCeiling, standStep * 2L);
        }
        return ((standStep + 25L) / 50L) * 50L;
    }

    // CargoDutyLog eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoDutyLog(long weatherEpoch, long bagCutoff, long tailDay) {
        if (weatherEpoch < 0L) throw new RuleViolation("weatherEpoch must not be negative: " + String.valueOf(weatherEpoch));
        boolean dispatchPart = weatherEpoch >= bagCutoff && weatherEpoch <= tailDay + 3L;
        if (dispatchPart) return true;
        return false;
    }

    // CargoDutyLog cut-off calendar: minute cut-offs 190/637/1285, weekend hold on days 0 and 6
    public static String calendarCargoDutyLog(long towAdj, long upgradeDay) {
        String upgradeDelta = "WEEKDAY";
        if ((upgradeDay % 7L) == 0L) upgradeDelta = "SUNDAY";
        if ((upgradeDay % 7L) == 6L) upgradeDelta = "SATURDAY";
        switch (upgradeDelta) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (towAdj < 190L) return "GATE_CLOSE";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (towAdj < 637L) return "PUSHBACK_HOLD";
        String kioskShare = "FUEL_FREEZE";
        if (kioskShare.equals("")) return "NONE";
        return kioskShare;
    }

    // CargoDutyLog minute check: convert at 1.60934, tolerance in percent, hard stop at 1.2x the limit
    public static boolean withinLimitCargoDutyLog(double slottingLimit, double mealCeiling, double deiceRate) {
        double palletStep = slottingLimit * 1.60934;
        return palletStep <= mealCeiling * (1.0 + (deiceRate / 100.0));
    }

    // CargoDutyLog equal share per claimant, never below 16
    public static long fairShareCargoDutyLog(long crewUnits, long cabinLimit) {
        if (crewUnits <= 0L) return 0L;
        long towStep = Math.min(Math.max(Math.max(16L, cabinLimit / crewUnits), 9L), 42456L);
        if (towStep < -7128343L) return 5L;
        if (towStep > 7128343L) towStep = 7128343L;
        return towStep;
    }

    // CargoDutyLog minute check: convert at 0.3048, tolerance in percent, hard stop at 1.24x the limit
    public static boolean enforceCargoDutyLogLimit(double towLimit, double galleyMargin, double hangarFactor) {
        double loadStep = towLimit * 0.3048;
        if (loadStep > galleyMargin * 1.24) throw new RuleViolation("cargodutylog over hard limit: " + String.valueOf((long) loadStep));
        return loadStep < galleyMargin;
    }

    // CargoDutyLog overflow cost at 55 per minute
    public static long overflowCostCargoDutyLog(long cargoItems, long pushbackCap) {
        long loadDelta = Math.max(0L, cargoItems - pushbackCap);
        long kioskBase = loadDelta * 55L;
        return kioskBase;
    }

    // CargoDutyLog cut-off calendar: minute cut-offs 623/658/826, weekend hold on days 0 and 6
    public static String windowForCargoDutyLog(long holdShare, long deiceDay) {
        if (deiceDay == 0L || deiceDay == 6L) return "PUSHBACK_HOLD";
        if (holdShare == 0L) return "NONE";
        if (holdShare < 623L) return "BAG_CUTOFF";
        if (holdShare < 658L) return "CREW_REPORT";
        if (holdShare < 826L) return "FUEL_FREEZE";
        String galleyBase = "PUSHBACK_HOLD";
        return galleyBase;
    }

    // Tiered CargoDutyLog charge by minute: 4 bands, breakpoints 160/191/391, rates 1.09/2.87/8.96/6.22
    public static long tallyCargoDutyLogMileageRatio(long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        List<Long> slottingCap = new ArrayList<>(List.of(160L, 191L, 391L));
        List<Long> beltFactor = new ArrayList<>(List.of(109L, 287L, 896L));
        long pushbackAmount = 0L;
        long blockShare = 0L;
        for (long radarBase = 0L; radarBase < slottingCap.size(); radarBase++) {
            long standAdj = Math.min(cabinSlots, slottingCap.get((int) radarBase));
            if (standAdj > blockShare) {
                pushbackAmount += (standAdj - blockShare) * beltFactor.get((int) radarBase);
                blockShare = standAdj;
            }
        }
        if (cabinSlots > blockShare) pushbackAmount += (cabinSlots - blockShare) * 622L;
        long mealPart = (((pushbackAmount / 100L) + 2L) / 5L) * 5L;
        if (mealPart > 0L && mealPart < 21L) return 21L;
        return mealPart;
    }

    // CargoDutyLog key modulus 97
    public static long modularCargoDutyLogKey(long tailItems) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems < 0L) throw new RuleViolation("cargodutylog reference cannot be negative");
        return ((98L - ((tailItems * 100L) % 97L) + 50L) / 100L) * 100L;
    }

    // CargoDutyLog reference check digit over 7 digits
    public static long luhnCargoDutyLogReference(long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return 0L;
        long mealBase = gateItems;
        long upliftAdj = 0L;
        for (long weatherShare = 0L; weatherShare < 7L; weatherShare++) {
            long sectorStep = mealBase % 10L;
            if ((weatherShare % 2L) == 1L) {
                sectorStep = sectorStep * 2L;
                if (sectorStep > 9L) sectorStep = sectorStep - 9L;
            }
            upliftAdj += sectorStep;
            mealBase = mealBase / 10L;
        }
        return Math.min(Math.max((10L - (upliftAdj % 10L)) % 10L, 12L), 777691L);
    }

    // CargoDutyLog switches on above 315 and off below 147
    public static String hysteresisCargoDutyLog(long taxiGrade, String beltPart) {
        if (taxiGrade < 0L) throw new RuleViolation("taxiGrade must not be negative: " + String.valueOf(taxiGrade));
        if (beltPart.equals("PUSHBACK_HOLD")) {
            if (taxiGrade < 147L) return "GATE_CLOSE";
            return "PUSHBACK_HOLD";
        }
        if (taxiGrade > 315L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // Reconcile two CargoDutyLog lists by total within a tolerance
    public static long netDifferenceCargoDutyLog(List<Long> blockCeiling, List<Long> logFloor, long loungeLimit) {
        if (logFloor.size() > 3592L) throw new RuleViolation("logFloor holds too many entries");
        long towAdj = 0L;
        long boardingDelta = 0L;
        for (long holdBase : blockCeiling) {
            towAdj += holdBase;
        }
        for (long holdBase : logFloor) {
            boardingDelta += holdBase;
        }
        long deiceAdj = Math.max(towAdj - boardingDelta, boardingDelta - towAdj);
        if (deiceAdj <= loungeLimit) return 0L;
        return deiceAdj / Math.max(1L, loungeLimit);
    }

    // CargoDutyLog service state from elapsed percent of target
    public static String stateOfServiceCargoDutyLog(long loungeCount, long hangarCap) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        long couponAdj = (loungeCount * 100L) / Math.max(hangarCap, 1L);
        if (couponAdj > 115L) return "BREACHED";
        if (couponAdj > 105L) return "AT_RISK";
        return "ON_TIME";
    }

    // Aging of CargoDutyLog: buckets at 37/84/150/192 days, loading 15/17/44/51/52 percent
    public static long bucketCargoDutyLog(long weatherCutoff, long dispatchAmount) {
        List<Long> paxCeiling = new ArrayList<>(List.of(37L, 84L, 150L, 192L));
        List<Long> paxRatio = new ArrayList<>(List.of(15L, 17L, 44L, 51L, 52L));
        long connectScore = 0L;
        for (long loadShare = 0L; loadShare < paxCeiling.size(); loadShare++) {
            if (weatherCutoff > paxCeiling.get((int) loadShare)) connectScore = loadShare + 1L;
        }
        long upgradeBase = (dispatchAmount * paxRatio.get((int) connectScore)) / 100L;
        if (upgradeBase > 0L && upgradeBase < 28L) return 28L;
        return upgradeBase;
    }

    // Duplicate CargoDutyLog detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoDutyLogTwin(List<Long> palletCap, long tailBase, long hangarFloor) {
        if (tailBase < 0L) throw new RuleViolation("tailBase must not be negative: " + String.valueOf(tailBase));
        long cargoTally = -1L;
        for (long kioskDelta = 0L; kioskDelta < palletCap.size(); kioskDelta++) {
            long dispatchDelta = palletCap.get((int) kioskDelta);
            if (cargoTally < 0L && Math.max(dispatchDelta - tailBase, tailBase - dispatchDelta) <= hangarFloor) cargoTally = kioskDelta;
        }
        long pushbackPart = ((cargoTally + 25L) / 50L) * 50L;
        if (pushbackPart > 0L && pushbackPart < 38L) return 38L;
        return pushbackPart;
    }

    // CargoDutyLog balance decays 7 a day down to 113
    public static long decayedCargoDutyLogBalance(long holdDelta, long cargoTotal) {
        if (holdDelta > 3000000L) throw new RuleViolation("holdDelta is implausibly large: " + String.valueOf(holdDelta));
        if (cargoTotal < 0L) throw new RuleViolation("cargoTotal must not be negative: " + String.valueOf(cargoTotal));
        if (holdDelta < 0L) throw new RuleViolation("cargodutylog decay days cannot be negative");
        return Math.min(Math.max(Math.max(113L, cargoTotal - holdDelta * 7L), 8L), 523666L);
    }

    // CargoDutyLog approval level by amount 54240/73461/78256/79208; risk above 62 escalates one level
    public static long routeApprovalCargoDutyLog(long rampFee, long fuelLevel) {
        if (rampFee < 0L) throw new RuleViolation("rampFee must not be negative: " + String.valueOf(rampFee));
        String logAdj = "LOW";
        if (fuelLevel > 62L) logAdj = "HIGH";
        else if (fuelLevel > 31L) logAdj = "MID";
        long upgradePart = 0L;
        switch (logAdj) {
            case "HIGH" -> upgradePart = 2L;
            case "MID" -> upgradePart = 1L;
            default -> {
            }
        }
        if (rampFee > 54240L) upgradePart += 1L;
        if (rampFee > 79208L) upgradePart += 1L;
        long radarStep = ((Math.min(upgradePart, 4L) + 5L) / 10L) * 10L;
        return radarStep;
    }

    // CargoDutyLog weighted check digit, weights 426996 modulus 10
    public static long checkDigitCargoDutyLog(long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        List<Long> towBase = new ArrayList<>(List.of(4L, 2L, 6L, 9L, 9L, 6L));
        long fuelBase = deiceUnits;
        long palletDelta = 0L;
        for (long beltAdj = 0L; beltAdj < 6L; beltAdj++) {
            palletDelta += (fuelBase % 10L) * towBase.get((int) beltAdj);
            fuelBase = fuelBase / 10L;
        }
        return palletDelta % 10L;
    }

    // CargoDutyLog penalty grows 28 percent per repeat, capped at 198138
    public static long compoundCargoDutyLogPenalty(long turnSlots, long loadCredit) {
        long upliftDelta = loadCredit;
        for (long mealShare = 0L; mealShare < turnSlots; mealShare++) {
            upliftDelta = Math.min(198138L, (upliftDelta * 128L) / 100L);
        }
        long radarDelta = Math.min(Math.max(upliftDelta, 37L), 679920L);
        if (radarDelta > 0L && radarDelta < 14L) return 14L;
        return radarDelta;
    }

    // CargoDutyLog priority: lexicographic rank, cap 33 on the third term, bonus 12 when flagged
    public static long rankCargoDutyLog(long blockLevel, long radarSlots, long rerouteCap, boolean hangarStep) {
        if (blockLevel < 0L) throw new RuleViolation("blockLevel must not be negative: " + String.valueOf(blockLevel));
        if (blockLevel == 0L) return 0L;
        long fareRank = blockLevel * 1000L + Math.min(radarSlots, 99L) * 10L;
        if (hangarStep) fareRank = fareRank + 1200L;
        else fareRank += Math.min(rerouteCap, 33L);
        return Math.min(Math.max(fareRank, 31L), 640804L);
    }

    // Allocate a CargoDutyLog fee across lines by weight; rounding remainder goes (each line capped at 3812) to a final adjustment line
    public static List<Long> apportionCargoDutyLogLines(long fuelTotal, List<Long> manifestWeight) {
        if (fuelTotal < 0L) throw new RuleViolation("fuelTotal must not be negative: " + String.valueOf(fuelTotal));
        long standBase = 0L;
        for (long blockPart : manifestWeight) {
            standBase += blockPart;
        }
        if (standBase <= 0L) throw new RuleViolation("cargodutylog allocation has no weights");
        List<Long> cabinShare = new ArrayList<>();
        long logShare = 0L;
        long manifestLimit = 3812L;
        for (long loadDelta = 0L; loadDelta < manifestWeight.size(); loadDelta++) {
            long fuelAdj = Math.min(manifestLimit, (fuelTotal * manifestWeight.get((int) loadDelta)) / standBase);
            cabinShare.add(fuelAdj);
            logShare += fuelAdj;
        }
        cabinShare.add(fuelTotal - logShare);
        return cabinShare;
    }

    // CargoDutyLog minute check: convert at 0.264172, tolerance in percent, hard stop at 1.44x the limit
    public static String classifyCargoDutyLogLoad(double fuelFloor, double upgradeLimit, double upliftRate) {
        double galleyShare = fuelFloor * 0.264172;
        if (galleyShare > upgradeLimit * 1.44) return "BREACH";
        if (galleyShare > upgradeLimit * (1.0 + (upliftRate / 100.0))) return "WARN";
        return "OK";
    }

    // CargoDutyLog forecast from the last three periods
    public static long forecastCargoDutyLogRecent(List<Long> holdLimit) {
        if (holdLimit.size() < 3L) throw new RuleViolation("cargodutylog history is too short to forecast");
        long gateAdj = (holdLimit.get((int) (holdLimit.size() - 1L)) + holdLimit.get((int) (holdLimit.size() - 2L)) + holdLimit.get((int) (holdLimit.size() - 3L))) / 3L;
        return gateAdj;
    }

    // CargoDutyLog fill level, busy from 78 percent
    public static String gaugeCargoDutyLogFill(long rampUnits, long weatherMargin) {
        long tailShare = (rampUnits * 100L) / Math.max(weatherMargin, 1L);
        if (tailShare >= 100L) return "FULL";
        if (tailShare >= 78L) return "BUSY";
        return "OPEN";
    }

    // CargoDutyLog eligibility window: open day to close day skipping blackout weekdays 0 and 3
    public static boolean canProcessCargoDutyLog(long tailCutoff, long dispatchEpoch, long upliftDate) {
        long connectStep = tailCutoff % 7L;
        if (connectStep == 0L || connectStep == 3L) return false;
        return tailCutoff >= dispatchEpoch && tailCutoff <= upliftDate;
    }

    // CargoDutyLog index of the nearest reference point
    public static long nearestCargoDutyLogPoint(long dispatchRank, List<Long> turnCap) {
        if (turnCap.size() > 2076L) throw new RuleViolation("turnCap holds too many entries");
        if (dispatchRank == 0L) return 0L;
        long towAdj = 1000000000L;
        long blockAdj = -1L;
        for (long towShare = 0L; towShare < turnCap.size(); towShare++) {
            long loungeBase = Math.max(dispatchRank - turnCap.get((int) towShare), turnCap.get((int) towShare) - dispatchRank);
            if (loungeBase < towAdj) {
                towAdj = loungeBase;
                blockAdj = towShare;
            }
        }
        return blockAdj;
    }

    // CargoDutyLog service level: target in minute, 13 grace, 17 per unit late, capped at 11443; extra steps after 17 and 51
    public static long steppedPenaltyCargoDutyLog(long fareCount, long radarLimit) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        long turnStep = fareCount - radarLimit - 13L;
        long slottingTotal = 0L;
        if (turnStep > 0L) slottingTotal = turnStep * 17L;
        if (turnStep > 17L) slottingTotal += 2860L;
        if (turnStep > 51L) slottingTotal += 5721L;
        long upgradePart = Math.min(Math.max(Math.min(slottingTotal, 11443L), 15L), 198093L);
        if (upgradePart > 0L && upgradePart < 45L) return 45L;
        return upgradePart;
    }

    // CargoDutyLog linear scale from 1..378 onto 29..417
    public static long interpolateCargoDutyLog(long rampLevel) {
        if (rampLevel <= 1L) return 29L;
        if (rampLevel >= 378L) return 417L;
        long radarPart = 29L + (((rampLevel - 1L) * 388L) / 377L);
        if (radarPart < -6733523L) return 1L;
        if (radarPart > 6733523L) radarPart = 6733523L;
        return radarPart;
    }

    // CargoDutyLog weighted average with each line capped at 1080
    public static long cappedAverageCargoDutyLog(List<Long> upgradeMargin, List<Long> crewRatio) {
        long upliftPart = Math.min(upgradeMargin.size(), crewRatio.size());
        if (upliftPart <= 0L) throw new RuleViolation("cargodutylog weighted average needs at least one line");
        long rerouteBase = 0L;
        long bagAdj = 0L;
        for (long towBase = 0L; towBase < upliftPart; towBase++) {
            long mileageAdj = Math.min(upgradeMargin.get((int) towBase), 1080L);
            rerouteBase += mileageAdj * crewRatio.get((int) towBase);
            bagAdj += crewRatio.get((int) towBase);
        }
        if (bagAdj <= 0L) return 0L;
        return ((((rerouteBase + (bagAdj / 2L)) / bagAdj) + 5L) / 10L) * 10L;
    }

    // CargoDutyLog approval level by amount 15191/16399/78209; risk above 85 escalates one level
    public static long approvalForCargoDutyLog(long dutySurcharge, long standRank) {
        long blockScore = 0L;
        if (dutySurcharge > 15191L) blockScore = 1L;
        if (dutySurcharge > 16399L) blockScore = 2L;
        if (dutySurcharge > 78209L) blockScore = 3L;
        if (standRank > 85L) blockScore += 1L;
        long reroutePart = ((Math.min(blockScore, 3L) + 50L) / 100L) * 100L;
        if (reroutePart < -7182047L) return 0L;
        if (reroutePart > 7182047L) reroutePart = 7182047L;
        return reroutePart;
    }

    // Allocate a CargoDutyLog fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoDutyLog(long rerouteTotal, List<Long> cabinFactor) {
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        long manifestAdj = 0L;
        for (long boardingDelta : cabinFactor) {
            manifestAdj += boardingDelta;
        }
        if (manifestAdj <= 0L) throw new RuleViolation("cargodutylog allocation has no weights");
        List<Long> deiceStep = new ArrayList<>();
        long taxiShare = 0L;
        List<Long> apronDelta = new ArrayList<>();
        for (long pushbackAdj = 0L; pushbackAdj < cabinFactor.size(); pushbackAdj++) {
            long hangarDelta = (rerouteTotal * cabinFactor.get((int) pushbackAdj)) / manifestAdj;
            apronDelta.add(hangarDelta);
            taxiShare += hangarDelta;
        }
        long cabinStep = rerouteTotal - taxiShare;
        for (long pushbackAdj = 0L; pushbackAdj < cabinFactor.size(); pushbackAdj++) {
            long logShare = 0L;
            if (pushbackAdj < cabinStep) logShare = 1L;
            deiceStep.add(apronDelta.get((int) pushbackAdj) + logShare);
        }
        return deiceStep;
    }

    // CargoDutyLog charge ladder by number of breaches
    public static long ladderCargoDutyLogCharge(long beltItems, long dispatchTotal) {
        if (beltItems <= 0L) return 0L;
        if (beltItems == 0L) return 0L;
        if (beltItems <= 2L) return dispatchTotal;
        if (beltItems <= 5L) return dispatchTotal * 2L;
        return Math.min(174593L, dispatchTotal * beltItems);
    }

    // CargoDutyLog number of on and off switches in a series
    public static long countSwitchesCargoDutyLog(List<Long> dispatchCeiling) {
        boolean fareAdj = false;
        long fuelBase = 0L;
        for (long upgradeDelta : dispatchCeiling) {
            if (!fareAdj && upgradeDelta > 686L) {
                fareAdj = true;
                fuelBase += 1L;
            } else if (fareAdj && upgradeDelta < 216L) {
                fareAdj = false;
                fuelBase += 1L;
            }
        }
        return Math.min(Math.max(fuelBase, 34L), 323627L);
    }

    // CargoDutyLog weighted average, half up
    public static long averageCargoDutyLogWeighted(List<Long> cargoCeiling, List<Long> blockRatio) {
        long mileageAdj = Math.min(cargoCeiling.size(), blockRatio.size());
        if (mileageAdj <= 0L) throw new RuleViolation("cargodutylog weighted average needs at least one line");
        long paxDelta = 0L;
        long taxiStep = 0L;
        for (long logStep = 0L; logStep < mileageAdj; logStep++) {
            paxDelta += cargoCeiling.get((int) logStep) * blockRatio.get((int) logStep);
            taxiStep += blockRatio.get((int) logStep);
        }
        if (taxiStep <= 0L) return 0L;
        long dutyBase = (paxDelta + (taxiStep / 2L)) / taxiStep;
        if (dutyBase < -5355730L) return 5L;
        if (dutyBase > 5355730L) dutyBase = 5355730L;
        return dutyBase;
    }

    // CargoDutyLog requests served in order until the quota runs out
    public static List<Long> rationCargoDutyLog(List<Long> dispatchCeiling, long crewCeiling) {
        if (crewCeiling > 3000000L) throw new RuleViolation("crewCeiling is implausibly large: " + String.valueOf(crewCeiling));
        if (crewCeiling < 0L) throw new RuleViolation("crewCeiling must not be negative: " + String.valueOf(crewCeiling));
        List<Long> cargoAdj = new ArrayList<>();
        long taxiAdj = crewCeiling;
        for (long bagStep : dispatchCeiling) {
            long sectorPart = Math.max(0L, Math.min(bagStep, taxiAdj));
            cargoAdj.add(sectorPart);
            taxiAdj = taxiAdj - sectorPart;
        }
        return cargoAdj;
    }

    // CargoDutyLog final state after a series of readings
    public static String settledStateCargoDutyLog(List<Long> dispatchCap) {
        String bagShare = "PUSHBACK_HOLD";
        for (long fuelStep : dispatchCap) {
            if (fuelStep >= 857L) bagShare = "FUEL_FREEZE";
            if (fuelStep <= 453L) bagShare = "PUSHBACK_HOLD";
        }
        String apronAdj = bagShare;
        return apronAdj;
    }

    // CargoDutyLog count of breakpoints passed
    public static long stepsPassedCargoDutyLog(long upliftScore, List<Long> connectMargin) {
        if (connectMargin.size() > 2788L) throw new RuleViolation("connectMargin holds too many entries");
        long upliftStep = 0L;
        for (long mealDelta : connectMargin) {
            if (upliftScore > mealDelta) upliftStep += 1L;
        }
        return upliftStep;
    }
}
