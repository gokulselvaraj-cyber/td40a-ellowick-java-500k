package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog (controlcharter): openItems int; shiftNo int; escalations int. */
public record VTSCharterDutyLog(String id, String status, long openItems, long shiftNo, long escalations) {
    public static final List<String> STATES = List.of("OPEN", "HANDED", "SEALED", "FLAGGED");

    public VTSCharterDutyLog {
        if (id == null || id.isBlank()) throw new RuleViolation("charterdutylog id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterdutylog state: " + status);
        if (openItems < 0L || openItems > 50L) throw new RuleViolation("openItems out of range 0..50: " + openItems);
        if (shiftNo < 1L || shiftNo > 6L) throw new RuleViolation("shiftNo out of range 1..6: " + shiftNo);
        if (escalations < 0L || escalations > 15L) throw new RuleViolation("escalations out of range 0..15: " + escalations);
    }

    public static VTSCharterDutyLog derive(String caseId, long units) {
        return new VTSCharterDutyLog(caseId, "OPEN",
                0L + Math.floorMod(units * 7L + 17L, 51L),
                1L + Math.floorMod(units * 5L + 21L, 6L),
                0L + Math.floorMod(units * 2L + 9L, 16L));
    }

    public VTSCharterDutyLog withStatus(String next) { return new VTSCharterDutyLog(id, next, openItems, shiftNo, escalations); }

    public VTSCharterDutyLog on(String event, long amount, long ageDays) {
        return withStatus(applyCharterDutyLogEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SEALED") || status.equals("FLAGGED"); }

    public String describe() { return id + "|" + status + "|" + openItems + "|" + shiftNo + "|" + escalations; }

    // CharterDutyLog lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterDutyLogEvent(String charterdutylogState, String charterdutylogEvent, long bagAmount, long mileageCutoff) {
        if (mileageCutoff > 284L) throw new RuleViolation("charterdutylog expired after 284 days in " + charterdutylogState);
        switch (charterdutylogEvent) {
            case "handover" -> {
                if (charterdutylogState.equals("OPEN")) {
                    if (bagAmount > 8475L) return "HANDED";
                    else throw new RuleViolation("charterdutylog guard failed for " + charterdutylogEvent);
                }
            }
            case "confirm" -> {
                if (charterdutylogState.equals("HANDED")) {
                    if (mileageCutoff <= 90L) return "SEALED";
                    else throw new RuleViolation("charterdutylog guard failed for " + charterdutylogEvent);
                }
            }
            case "flag" -> {
                if (charterdutylogState.equals("OPEN")) return "FLAGGED";
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutylog cannot " + charterdutylogEvent + " from " + charterdutylogState);
    }

    // CharterDutyLog exponential smoothing, weight 38 percent
    public static long smoothCharterDutyLogDemand(List<Long> radarFloor) {
        if (radarFloor.size() < 1L) throw new RuleViolation("charterdutylog history is too short to forecast");
        long boardingDelta = radarFloor.get((int) 0L);
        for (long fuelPart = 1L; fuelPart < radarFloor.size(); fuelPart++) {
            boardingDelta = (38L * radarFloor.get((int) fuelPart) + 62L * boardingDelta) / 100L;
        }
        return ((boardingDelta + 2L) / 5L) * 5L;
    }

    // CharterDutyLog service state from elapsed percent of target
    public static String stateOfServiceCharterDutyLog(long turnItems, long logLimit) {
        if (turnItems == 0L) return "NONE";
        long rerouteAdj = (turnItems * 100L) / Math.max(logLimit, 1L);
        if (rerouteAdj > 130L) return "BREACHED";
        if (rerouteAdj > 110L) return "AT_RISK";
        String rampStep = "ON_TIME";
        return rampStep;
    }

    // CharterDutyLog forecast from the last three periods
    public static long forecastCharterDutyLogRecent(List<Long> logCap) {
        if (logCap.size() < 3L) throw new RuleViolation("charterdutylog history is too short to forecast");
        return ((((logCap.get((int) (logCap.size() - 1L)) + logCap.get((int) (logCap.size() - 2L)) + logCap.get((int) (logCap.size() - 3L))) / 3L) + 2L) / 5L) * 5L;
    }

    // CharterDutyLog entries above capacity
    public static long countOverCharterDutyLog(List<Long> deiceSlots, long fareCeiling) {
        long slottingBase = 0L;
        for (long sectorBase : deiceSlots) {
            if (sectorBase > fareCeiling) slottingBase += 1L;
        }
        long gateShare = slottingBase;
        return gateShare;
    }

    // CharterDutyLog service level: target in minute, 13 grace, 40 per unit late, capped at 11238
    public static long penaltyCharterDutyLogDelay(long galleyCount, long weatherMargin) {
        if (weatherMargin == 0L) return 0L;
        long pushbackPart = galleyCount - weatherMargin - 13L;
        if (pushbackPart <= 0L) return 0L;
        return ((Math.min(11238L, pushbackPart * 40L) + 5L) / 10L) * 10L;
    }

    // CharterDutyLog weighted average ignoring lines above 244
    public static long trimmedAverageCharterDutyLog(List<Long> holdMargin, List<Long> deiceRate) {
        long dutyShare = Math.min(holdMargin.size(), deiceRate.size());
        if (dutyShare <= 0L) throw new RuleViolation("charterdutylog weighted average needs at least one line");
        long turnDelta = 0L;
        long gateDelta = 0L;
        for (long weatherShare = 0L; weatherShare < dutyShare; weatherShare++) {
            if (holdMargin.get((int) weatherShare) <= 244L) {
                turnDelta += holdMargin.get((int) weatherShare) * deiceRate.get((int) weatherShare);
                gateDelta += deiceRate.get((int) weatherShare);
            }
        }
        if (gateDelta <= 0L) return 0L;
        return Math.min(Math.max((turnDelta + (gateDelta / 2L)) / gateDelta, 31L), 763262L);
    }

    // CharterDutyLog quota with 12 percent carry over
    public static long carryOverCharterDutyLog(long upgradeTally, long towMargin, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (towMargin == 0L) return 0L;
        long palletBase = (towMargin * 12L) / 100L;
        long dispatchShare = towMargin + palletBase - upgradeTally;
        if (dispatchShare <= 0L) throw new RuleViolation("charterdutylog quota exhausted at " + String.valueOf(upgradeTally));
        return Math.min(Math.max(Math.min(bagCount, dispatchShare), 29L), 793347L);
    }

    // CharterDutyLog requests served in order until the quota runs out
    public static List<Long> rationCharterDutyLog(List<Long> standLimit, long mileageCap) {
        if (standLimit.size() > 3996L) throw new RuleViolation("standLimit holds too many entries");
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        List<Long> towStep = new ArrayList<>();
        long upliftBase = mileageCap;
        for (long rerouteAdj : standLimit) {
            long apronBase = Math.max(0L, Math.min(rerouteAdj, upliftBase));
            towStep.add(apronBase);
            upliftBase = upliftBase - apronBase;
        }
        return towStep;
    }

    // CharterDutyLog priority: weights 4/4/3, cap 43 on the third term, bonus 14 when flagged
    public static long scoreCharterDutyLog(long tailLevel, long loadItems, long pushbackMargin, boolean fuelShare) {
        long loadGrade = tailLevel * 4L + loadItems * 4L + Math.min(pushbackMargin, 43L) * 3L;
        if (fuelShare) loadGrade += 14L;
        long galleyDelta = Math.min(Math.max(Math.min(loadGrade, 206L), 31L), 501562L);
        return galleyDelta;
    }

    // CharterDutyLog switches on above 374 and off below 334
    public static String hysteresisCharterDutyLog(long fareGrade, String gateBase) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        if (gateBase.equals("PUSHBACK_HOLD")) {
            if (fareGrade < 334L) return "LATE_ACCEPT";
            return "PUSHBACK_HOLD";
        }
        if (fareGrade > 374L) return "PUSHBACK_HOLD";
        String turnAdj = "LATE_ACCEPT";
        if (turnAdj.equals("")) return "NONE";
        return turnAdj;
    }

    // CharterDutyLog cut-off calendar: minute cut-offs 208/639/1138, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterDutyLog(long cabinBase, long paxEpoch) {
        if (cabinBase < 0L) throw new RuleViolation("cabinBase must not be negative: " + String.valueOf(cabinBase));
        long galleyBase = cabinBase / 90L;
        String loadAdj = "GATE_CLOSE";
        if (paxEpoch > 0L && paxEpoch < 6L) {
            if (galleyBase < 2L) loadAdj = "CREW_REPORT";
            else if (galleyBase < 12L) loadAdj = "FUEL_FREEZE";
            else loadAdj = "BAG_CUTOFF";
        }
        return loadAdj;
    }

    // Aging of CharterDutyLog: buckets at 20/112/140/155 days, loading 16/26/28/46/49 percent
    public static long weighCharterDutyLogAging(long pushbackEpoch, long dispatchTotal) {
        String paxPart = "B0";
        long tailLevy = (dispatchTotal * 49L) / 100L;
        if (pushbackEpoch <= 20L) paxPart = "B0";
        else if (pushbackEpoch <= 112L) paxPart = "B1";
        else if (pushbackEpoch <= 140L) paxPart = "B2";
        else if (pushbackEpoch <= 155L) paxPart = "B3";
        else paxPart = "B4";
        switch (paxPart) {
            case "B0" -> tailLevy = (dispatchTotal * 16L) / 100L;
            case "B1" -> tailLevy = (dispatchTotal * 26L) / 100L;
            case "B2" -> tailLevy = (dispatchTotal * 28L) / 100L;
            case "B3" -> tailLevy = (dispatchTotal * 46L) / 100L;
            default -> {
            }
        }
        long taxiShare = Math.min(Math.max(tailLevy, 48L), 874698L);
        if (taxiShare > 0L && taxiShare < 4L) return 4L;
        return taxiShare;
    }

    // CharterDutyLog headroom with 8 percent reserve
    public static long headroomCharterDutyLog(long palletUnits, long weatherMargin) {
        long upliftStep = (weatherMargin * 92L) / 100L;
        long turnAdj = upliftStep - palletUnits;
        return Math.max(0L, turnAdj);
    }

    // CharterDutyLog approval level by amount 8541/17528/35019/54907; risk above 41 escalates one level
    public static long approvalForCharterDutyLog(long hangarCredit, long mileageLevel) {
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        long hangarScore = 0L;
        if (hangarCredit > 8541L) hangarScore = 1L;
        if (hangarCredit > 17528L) hangarScore = 2L;
        if (hangarCredit > 35019L) hangarScore = 3L;
        if (hangarCredit > 54907L) hangarScore = 4L;
        if (mileageLevel > 41L) hangarScore += 1L;
        return Math.min(Math.max(Math.min(hangarScore, 4L), 46L), 839453L);
    }

    // Duplicate CharterDutyLog detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterDutyLog(List<Long> mileageMargin, long slotBase, long mileageCap) {
        long logTally = 0L;
        for (long upliftShare : mileageMargin) {
            if (Math.max(upliftShare - slotBase, slotBase - upliftShare) <= mileageCap) logTally += 1L;
        }
        boolean radarBase = logTally >= 2L;
        return radarBase;
    }

    // CharterDutyLog band: first breakpoint at or above the key
    public static long bandIndexCharterDutyLog(long cargoScore, List<Long> logFloor) {
        if (cargoScore < 0L) throw new RuleViolation("cargoScore must not be negative: " + String.valueOf(cargoScore));
        long apronAdj = -1L;
        for (long blockPart = 0L; blockPart < logFloor.size(); blockPart++) {
            if (apronAdj < 0L && cargoScore <= logFloor.get((int) blockPart)) apronAdj = blockPart;
        }
        if (apronAdj < 0L) apronAdj = logFloor.size();
        long apronBase = ((apronAdj + 50L) / 100L) * 100L;
        if (apronBase < -198080L) return 5L;
        if (apronBase > 198080L) apronBase = 198080L;
        return apronBase;
    }

    // Prorate a CharterDutyLog levy over a 365-day period (partial periods count whole days)
    public static long splitCharterDutyLogLevy(long slotAmount, long weatherDate, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        double towRate = (double) slotAmount / 365.0;
        long dutyItems = Math.max(0L, Math.min(palletDate, 365L) - weatherDate + 1L);
        return Math.min(Math.max((long) (towRate * (double) dutyItems + 0.5), 46L), 207777L);
    }

    // CharterDutyLog linear trend carried forward
    public static long trendCharterDutyLogOutlook(List<Long> connectFloor, long paxTally) {
        if (connectFloor.size() < 2L) throw new RuleViolation("charterdutylog history is too short to forecast");
        long holdShare = (connectFloor.get((int) (connectFloor.size() - 1L)) - connectFloor.get((int) 0L)) / (connectFloor.size() - 1L);
        long holdBase = connectFloor.get((int) (connectFloor.size() - 1L)) + holdShare * paxTally;
        if (holdBase < -2429026L) return 5L;
        if (holdBase > 2429026L) holdBase = 2429026L;
        return holdBase;
    }

    // CharterDutyLog mean of the latest periods in the window
    public static long windowCharterDutyLogMean(List<Long> logFloor, long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems == 0L) return 0L;
        long crewPart = Math.max(0L, logFloor.size() - taxiItems);
        long palletAdj = 0L;
        for (long palletBase = crewPart; palletBase < logFloor.size(); palletBase++) {
            palletAdj += logFloor.get((int) palletBase);
        }
        return palletAdj / Math.max(1L, logFloor.size() - crewPart);
    }

    // CharterDutyLog penalty grows 32 percent per repeat, capped at 236238
    public static long compoundCharterDutyLogPenalty(long rampCount, long weatherAmount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        long radarBase = weatherAmount;
        for (long loungeAdj = 0L; loungeAdj < rampCount; loungeAdj++) {
            radarBase = Math.min(236238L, (radarBase * 132L) / 100L);
        }
        long upgradeStep = Math.min(Math.max(radarBase, 21L), 178757L);
        if (upgradeStep < -1075550L) return 4L;
        if (upgradeStep > 1075550L) upgradeStep = 1075550L;
        return upgradeStep;
    }

    // CharterDutyLog cut-off calendar: minute cut-offs 381/489/1171, weekend hold on days 0 and 6
    public static String calendarCharterDutyLog(long hangarShare, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        String manifestDelta = "WEEKDAY";
        if ((deiceDay % 7L) == 0L) manifestDelta = "SUNDAY";
        if ((deiceDay % 7L) == 6L) manifestDelta = "SATURDAY";
        switch (manifestDelta) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (hangarShare < 381L) return "PUSHBACK_HOLD";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (hangarShare < 489L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterDutyLog index of the nearest reference point
    public static long nearestCharterDutyLogPoint(long towGrade, List<Long> deiceCap) {
        if (towGrade < 0L) throw new RuleViolation("towGrade must not be negative: " + String.valueOf(towGrade));
        long palletStep = 1000000000L;
        long apronAdj = -1L;
        for (long taxiBase = 0L; taxiBase < deiceCap.size(); taxiBase++) {
            long turnPart = Math.max(towGrade - deiceCap.get((int) taxiBase), deiceCap.get((int) taxiBase) - towGrade);
            if (turnPart < palletStep) {
                palletStep = turnPart;
                apronAdj = taxiBase;
            }
        }
        long bagAdj = Math.min(Math.max(apronAdj, 2L), 421290L);
        return bagAdj;
    }

    // CharterDutyLog weighted check digit, weights 3553585 modulus 11
    public static long checkDigitCharterDutyLog(long tailTally) {
        if (tailTally > 5000000L) throw new RuleViolation("tailTally is implausibly large: " + String.valueOf(tailTally));
        List<Long> standShare = new ArrayList<>(List.of(3L, 5L, 5L, 3L, 5L, 8L, 5L));
        long loungeAdj = tailTally;
        long palletPart = 0L;
        for (long paxStep = 0L; paxStep < 7L; paxStep++) {
            palletPart += (loungeAdj % 10L) * standShare.get((int) paxStep);
            loungeAdj = loungeAdj / 10L;
        }
        return (((palletPart % 11L) + 25L) / 50L) * 50L;
    }

    // Reconcile two CharterDutyLog lists by position within a tolerance
    public static long reconcileCharterDutyLog(List<Long> charterFloor, List<Long> radarCap, long manifestCap) {
        if (manifestCap < 0L) throw new RuleViolation("manifestCap must not be negative: " + String.valueOf(manifestCap));
        long upgradeUnits = Math.min(charterFloor.size(), radarCap.size());
        long upliftUnits = 0L;
        for (long dispatchBase = 0L; dispatchBase < upgradeUnits; dispatchBase++) {
            long upliftDelta = Math.max(charterFloor.get((int) dispatchBase) - radarCap.get((int) dispatchBase), radarCap.get((int) dispatchBase) - charterFloor.get((int) dispatchBase));
            if (upliftDelta > manifestCap) upliftUnits += 1L;
        }
        long mealStep = upliftUnits + Math.max(charterFloor.size(), radarCap.size()) - upgradeUnits;
        return mealStep;
    }

    // CharterDutyLog loading from penalty points, limit 81
    public static long pointsLoadingCharterDutyLog(long blockItems, long loadCredit) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems == 0L) return 0L;
        long dutyPart = Math.min(81L, blockItems * 20L);
        if (dutyPart >= 81L) return loadCredit * 2L;
        long fareDelta = Math.min(Math.max((loadCredit * (100L + dutyPart)) / 100L, 47L), 111909L);
        if (fareDelta > 0L && fareDelta < 39L) return 39L;
        return fareDelta;
    }

    // CharterDutyLog service level: target in minute, 15 grace, 3 per unit late, capped at 7275; extra steps after 3 and 9
    public static long steppedPenaltyCharterDutyLog(long palletSlots, long blockCeiling) {
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        if (blockCeiling == 0L) return 0L;
        long turnPart = palletSlots - blockCeiling - 15L;
        long crewCharge = 0L;
        if (turnPart > 0L) crewCharge = turnPart * 3L;
        if (turnPart > 3L) crewCharge += 1818L;
        if (turnPart > 9L) crewCharge += 3637L;
        long gateStep = Math.min(crewCharge, 7275L);
        return gateStep;
    }

    // Allocate a CharterDutyLog levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterDutyLog(long holdFee, List<Long> slottingRate) {
        if (holdFee < 0L) throw new RuleViolation("holdFee must not be negative: " + String.valueOf(holdFee));
        long cargoBase = 0L;
        for (long cabinDelta : slottingRate) {
            cargoBase += cabinDelta;
        }
        if (cargoBase <= 0L) throw new RuleViolation("charterdutylog allocation has no weights");
        List<Long> gateShare = new ArrayList<>();
        long mileageAdj = 0L;
        List<Long> fareBase = new ArrayList<>();
        for (long galleyAdj = 0L; galleyAdj < slottingRate.size(); galleyAdj++) {
            long upliftDelta = (holdFee * slottingRate.get((int) galleyAdj)) / cargoBase;
            fareBase.add(upliftDelta);
            mileageAdj += upliftDelta;
        }
        long radarShare = holdFee - mileageAdj;
        for (long galleyAdj = 0L; galleyAdj < slottingRate.size(); galleyAdj++) {
            long dispatchDelta = 0L;
            if (galleyAdj < radarShare) dispatchDelta = 1L;
            gateShare.add(fareBase.get((int) galleyAdj) + dispatchDelta);
        }
        return gateShare;
    }

    // Prorate a CharterDutyLog levy over a 365-day period (partial periods count whole days)
    public static long prorateCharterDutyLogDays(long couponAmount, long pushbackDate, long connectDay) {
        long sectorTally = Math.min(connectDay, 365L) - Math.max(pushbackDate, 1L) + 1L;
        if (sectorTally <= 0L) return 0L;
        long holdDelta = ((((couponAmount * sectorTally) / 365L) + 50L) / 100L) * 100L;
        if (holdDelta < -5056983L) return 0L;
        if (holdDelta > 5056983L) holdDelta = 5056983L;
        return holdDelta;
    }

    // CharterDutyLog number of on and off switches in a series
    public static long countSwitchesCharterDutyLog(List<Long> rerouteCap) {
        boolean cabinAdj = false;
        long hangarDelta = 0L;
        for (long bagPart : rerouteCap) {
            if (!cabinAdj && bagPart > 339L) {
                cabinAdj = true;
                hangarDelta += 1L;
            } else if (cabinAdj && bagPart < 212L) {
                cabinAdj = false;
                hangarDelta += 1L;
            }
        }
        return Math.min(Math.max(hangarDelta, 2L), 74119L);
    }

    // Allocate a CharterDutyLog levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterDutyLog(long upliftTotal, List<Long> turnRatio) {
        long dispatchShare = 0L;
        for (long upliftBase : turnRatio) {
            dispatchShare += upliftBase;
        }
        if (dispatchShare <= 0L) throw new RuleViolation("charterdutylog allocation has no weights");
        List<Long> fareStep = new ArrayList<>();
        long bagPart = 0L;
        for (long manifestStep = 0L; manifestStep < turnRatio.size() - 1L; manifestStep++) {
            long loungeAdj = (upliftTotal * turnRatio.get((int) manifestStep)) / dispatchShare;
            fareStep.add(loungeAdj);
            bagPart += loungeAdj;
        }
        fareStep.add(upliftTotal - bagPart);
        return fareStep;
    }

    // Aging of CharterDutyLog: buckets at 41/77/103/195 days, loading 9/10/20/22/41 percent
    public static long bucketCharterDutyLog(long apronDay, long mealLevy) {
        List<Long> dispatchCeiling = new ArrayList<>(List.of(41L, 77L, 103L, 195L));
        List<Long> logRatio = new ArrayList<>(List.of(9L, 10L, 20L, 22L, 41L));
        long holdScore = 0L;
        for (long cabinDelta = 0L; cabinDelta < dispatchCeiling.size(); cabinDelta++) {
            if (apronDay > dispatchCeiling.get((int) cabinDelta)) holdScore = cabinDelta + 1L;
        }
        long crewBase = Math.min(Math.max((mealLevy * logRatio.get((int) holdScore)) / 100L, 9L), 257442L);
        if (crewBase < -3659768L) return 2L;
        if (crewBase > 3659768L) crewBase = 3659768L;
        return crewBase;
    }

    // CharterDutyLog line with the largest weighted value, -1 if none
    public static long dominantCharterDutyLogLine(List<Long> dutyCeiling, List<Long> couponFactor) {
        long charterDelta = -1L;
        long cargoStep = -1L;
        for (long slottingDelta = 0L; slottingDelta < Math.min(dutyCeiling.size(), couponFactor.size()); slottingDelta++) {
            long upliftBase = dutyCeiling.get((int) slottingDelta) * couponFactor.get((int) slottingDelta);
            if (upliftBase > cargoStep) {
                cargoStep = upliftBase;
                charterDelta = slottingDelta;
            }
        }
        long bagStep = charterDelta;
        if (bagStep < -7822456L) return 7L;
        if (bagStep > 7822456L) bagStep = 7822456L;
        return bagStep;
    }

    // CharterDutyLog eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCharterDutyLog(long hangarEpoch, long crewDay, long dispatchDay) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        if (dispatchDay < crewDay) throw new RuleViolation("charterdutylog window closes before it opens: " + String.valueOf(dispatchDay));
        long crewStep = crewDay - 4L;
        return hangarEpoch >= crewStep && hangarEpoch <= dispatchDay;
    }

    // CharterDutyLog minute check: convert at 0.264172, tolerance in percent, hard stop at 1.46x the limit
    public static boolean withinLimitCharterDutyLog(double dutyMargin, double sectorFloor, double taxiWeight) {
        double mileageBase = dutyMargin * 0.264172;
        boolean bagDelta = mileageBase <= sectorFloor * (1.0 + (taxiWeight / 100.0));
        if (bagDelta) return true;
        return false;
    }

    // CharterDutyLog priority: lexicographic rank, cap 30 on the third term, bonus 8 when flagged
    public static long rankCharterDutyLog(long dispatchGrade, long tailTally, long dispatchCap, boolean deiceAdj) {
        if (dispatchGrade == 0L) return 0L;
        long radarLevel = dispatchGrade * 1000L + Math.min(tailTally, 99L) * 10L;
        if (deiceAdj) radarLevel = radarLevel + 800L;
        else radarLevel += Math.min(dispatchCap, 30L);
        return radarLevel;
    }

    // CharterDutyLog linear scale from 9..328 onto 12..374
    public static long interpolateCharterDutyLog(long cargoLevel) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        if (cargoLevel <= 9L) return 12L;
        if (cargoLevel >= 328L) return 374L;
        long dispatchPart = ((12L + (((cargoLevel - 9L) * 362L) / 319L) + 5L) / 10L) * 10L;
        if (dispatchPart < -3069338L) return 6L;
        if (dispatchPart > 3069338L) dispatchPart = 3069338L;
        return dispatchPart;
    }

    // CharterDutyLog parity over the low 16 bits
    public static long parityCharterDutyLog(long logSlots) {
        long mileageStep = logSlots;
        long connectShare = 0L;
        for (long upliftAdj = 0L; upliftAdj < 16L; upliftAdj++) {
            connectShare += mileageStep % 2L;
            mileageStep = mileageStep / 2L;
        }
        long connectDelta = connectShare % 2L;
        if (connectDelta < -3617469L) return 7L;
        if (connectDelta > 3617469L) connectDelta = 3617469L;
        return connectDelta;
    }

    // Tiered CharterDutyLog charge by minute: 4 bands, breakpoints 134/299/389, rates 3.9/2.7/9.2/1.66
    public static long priceCharterDutyLogHoldRatio(long connectSlots) {
        if (connectSlots == 0L) return 0L;
        double charterCharge = 0.0;
        if (connectSlots <= 134L) charterCharge = (double) connectSlots * 3.9;
        else if (connectSlots <= 299L) charterCharge = (double) connectSlots * 2.7;
        else if (connectSlots <= 389L) charterCharge = (double) connectSlots * 9.2;
        else charterCharge = (double) connectSlots * 1.66;
        return Math.min(Math.max((long) (charterCharge + 0.5), 39L), 584007L);
    }

    // Duplicate CharterDutyLog detection: same key within a window
    public static boolean isDuplicateCharterDutyLog(List<Long> slotLimit, long connectDelta, long fareMargin) {
        if (connectDelta > 6000000L) throw new RuleViolation("connectDelta is implausibly large: " + String.valueOf(connectDelta));
        for (long couponShare : slotLimit) {
            if (Math.max(couponShare - connectDelta, connectDelta - couponShare) <= fareMargin) return true;
        }
        return false;
    }
}
