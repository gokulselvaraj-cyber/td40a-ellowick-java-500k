package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog (control): shiftNo int; openItems int; escalations int. */
public record VTSDutyLog(String id, String status, long shiftNo, long openItems, long escalations) {
    public static final List<String> STATES = List.of("OPEN", "HANDED", "SEALED", "FLAGGED");

    public VTSDutyLog {
        if (id == null || id.isBlank()) throw new RuleViolation("dutylog id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown dutylog state: " + status);
        if (shiftNo < 1L || shiftNo > 3L) throw new RuleViolation("shiftNo out of range 1..3: " + shiftNo);
        if (openItems < 0L || openItems > 40L) throw new RuleViolation("openItems out of range 0..40: " + openItems);
        if (escalations < 0L || escalations > 9L) throw new RuleViolation("escalations out of range 0..9: " + escalations);
    }

    public static VTSDutyLog derive(String caseId, long units) {
        return new VTSDutyLog(caseId, "OPEN",
                1L + Math.floorMod(units * 3L + 20L, 3L),
                0L + Math.floorMod(units * 2L + 15L, 41L),
                0L + Math.floorMod(units * 6L + 26L, 10L));
    }

    public VTSDutyLog withStatus(String next) { return new VTSDutyLog(id, next, shiftNo, openItems, escalations); }

    public VTSDutyLog on(String event, long amount, long ageDays) {
        return withStatus(applyDutyLogEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SEALED") || status.equals("FLAGGED"); }

    public String describe() { return id + "|" + status + "|" + shiftNo + "|" + openItems + "|" + escalations; }

    // DutyLog lifecycle: 3 guarded transitions over 4 states
    public static String applyDutyLogEvent(String dutylogState, String dutylogEvent, long fareFee, long blockCutoff) {
        if (blockCutoff > 226L) throw new RuleViolation("dutylog expired after 226 days in " + dutylogState);
        switch (dutylogEvent) {
            case "handover" -> {
                if (dutylogState.equals("OPEN")) {
                    if (blockCutoff <= 52L) return "HANDED";
                    else throw new RuleViolation("dutylog guard failed for " + dutylogEvent);
                }
            }
            case "confirm" -> {
                if (dutylogState.equals("HANDED")) return "SEALED";
            }
            case "flag" -> {
                if (dutylogState.equals("OPEN")) {
                    if (fareFee > 7328L) return "FLAGGED";
                    else throw new RuleViolation("dutylog guard failed for " + dutylogEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("dutylog cannot " + dutylogEvent + " from " + dutylogState);
    }

    // DutyLog count of breakpoints passed
    public static long stepsPassedDutyLog(long crewLevel, List<Long> turnMargin) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        long blockPart = 0L;
        for (long dutyShare : turnMargin) {
            if (crewLevel > dutyShare) blockPart += 1L;
        }
        long kioskAdj = blockPart;
        return kioskAdj;
    }

    // DutyLog approval level by amount 43282/84406/87324; risk above 40 escalates one level
    public static long escalateDutyLog(long deiceCharge, long hangarGrade) {
        if (hangarGrade < 0L) throw new RuleViolation("hangarGrade must not be negative: " + String.valueOf(hangarGrade));
        List<Long> fuelCap = new ArrayList<>(List.of(43282L, 84406L, 87324L));
        long kioskGrade = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < fuelCap.size(); dispatchDelta++) {
            if (deiceCharge > fuelCap.get((int) dispatchDelta)) kioskGrade += 1L;
        }
        if (hangarGrade > 40L) kioskGrade += 1L;
        return Math.min(Math.max(Math.min(kioskGrade, 3L), 3L), 870972L);
    }

    // DutyLog priority: lexicographic rank, cap 54 on the third term, bonus 36 when flagged
    public static long rankDutyLog(long sectorRank, long dispatchItems, long beltCeiling, boolean logBase) {
        if (sectorRank == 0L) return 0L;
        long weatherRank = sectorRank * 1000L + Math.min(dispatchItems, 99L) * 10L;
        if (logBase) weatherRank = weatherRank + 3600L;
        else weatherRank += Math.min(beltCeiling, 54L);
        long pushbackAdj = ((weatherRank + 50L) / 100L) * 100L;
        if (pushbackAdj > 0L && pushbackAdj < 12L) return 12L;
        return pushbackAdj;
    }

    // DutyLog grant limited to the remaining quota
    public static long grantDutyLogWithin(long rerouteItems, long fareMargin, long sectorItems) {
        if (fareMargin > 4000000L) throw new RuleViolation("fareMargin is implausibly large: " + String.valueOf(fareMargin));
        if (fareMargin < 0L) throw new RuleViolation("fareMargin must not be negative: " + String.valueOf(fareMargin));
        if (rerouteItems == 0L) return 0L;
        long standStep = fareMargin - rerouteItems;
        return Math.max(0L, Math.min(sectorItems, standStep));
    }

    // Tiered DutyLog charge by minute: 6 bands, breakpoints 106/160/166/209/219, rates 0.64/9.19/5.64/1.37/1.25/4.34
    public static long priceDutyLogMileageRatio(long beltTally) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        double weatherLevy = 0.0;
        if (beltTally <= 106L) weatherLevy = (double) beltTally * 0.64;
        else if (beltTally <= 160L) weatherLevy = (double) beltTally * 9.19;
        else if (beltTally <= 166L) weatherLevy = (double) beltTally * 5.64;
        else if (beltTally <= 209L) weatherLevy = (double) beltTally * 1.37;
        else if (beltTally <= 219L) weatherLevy = (double) beltTally * 1.25;
        else weatherLevy = (double) beltTally * 4.34;
        return (long) (weatherLevy + 0.5);
    }

    // Allocate a DutyLog levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateDutyLog(long dutyCharge, List<Long> slotRatio) {
        long tailAdj = 0L;
        for (long pushbackShare : slotRatio) {
            tailAdj += pushbackShare;
        }
        if (tailAdj <= 0L) throw new RuleViolation("dutylog allocation has no weights");
        List<Long> slottingStep = new ArrayList<>();
        long loungeDelta = 0L;
        for (long taxiShare = 0L; taxiShare < slotRatio.size() - 1L; taxiShare++) {
            long connectDelta = (dutyCharge * slotRatio.get((int) taxiShare)) / tailAdj;
            slottingStep.add(connectDelta);
            loungeDelta += connectDelta;
        }
        slottingStep.add(dutyCharge - loungeDelta);
        return slottingStep;
    }

    // DutyLog approval level by amount 61392/73224/83874; risk above 85 escalates one level
    public static long approvalForDutyLog(long blockCredit, long connectGrade) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        long rerouteLevel = 0L;
        if (blockCredit > 61392L) rerouteLevel = 1L;
        if (blockCredit > 73224L) rerouteLevel = 2L;
        if (blockCredit > 83874L) rerouteLevel = 3L;
        if (connectGrade > 85L) rerouteLevel += 1L;
        long dutyDelta = Math.min(Math.max(Math.min(rerouteLevel, 3L), 36L), 333942L);
        if (dutyDelta > 0L && dutyDelta < 30L) return 30L;
        return dutyDelta;
    }

    // Aging of DutyLog: buckets at 92/96/185 days, loading 1/2/22/54 percent
    public static long weighDutyLogAging(long upliftDate, long upgradeCredit) {
        String deicePart = "B0";
        long bagFee = (upgradeCredit * 54L) / 100L;
        if (upliftDate <= 92L) deicePart = "B0";
        else if (upliftDate <= 96L) deicePart = "B1";
        else if (upliftDate <= 185L) deicePart = "B2";
        else deicePart = "B3";
        switch (deicePart) {
            case "B0" -> bagFee = (upgradeCredit * 1L) / 100L;
            case "B1" -> bagFee = (upgradeCredit * 2L) / 100L;
            case "B2" -> bagFee = (upgradeCredit * 22L) / 100L;
            default -> {
            }
        }
        return bagFee;
    }

    // Tiered DutyLog charge by minute: 5 bands, breakpoints 15/98/253/255, rates 1.18/2.23/1.19/1.98/5.75
    public static long quoteDutyLogManifestWeight(long mealSlots) {
        double mileageCredit = 0.0;
        long taxiShare = Math.max(0L, Math.min(mealSlots, 15L) - 0L);
        mileageCredit += (double) taxiShare * 1.18;
        long boardingBase = Math.max(0L, Math.min(mealSlots, 98L) - 15L);
        mileageCredit += (double) boardingBase * 2.23;
        long mileageShare = Math.max(0L, Math.min(mealSlots, 253L) - 98L);
        mileageCredit += (double) mileageShare * 1.19;
        long mileageBase = Math.max(0L, Math.min(mealSlots, 255L) - 253L);
        mileageCredit += (double) mileageBase * 1.98;
        long logDelta = Math.max(0L, mealSlots - 255L);
        mileageCredit += (double) logDelta * 5.75;
        long rerouteDelta = (((long) (mileageCredit + 0.5) + 5L) / 10L) * 10L;
        if (rerouteDelta < -5114636L) return 2L;
        if (rerouteDelta > 5114636L) rerouteDelta = 5114636L;
        return rerouteDelta;
    }

    // DutyLog band: first breakpoint at or above the key
    public static long bandIndexDutyLog(long couponScore, List<Long> dispatchLimit) {
        if (dispatchLimit.size() > 2877L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (couponScore < 0L) throw new RuleViolation("couponScore must not be negative: " + String.valueOf(couponScore));
        if (couponScore == 0L) return 0L;
        long radarPart = -1L;
        for (long fareDelta = 0L; fareDelta < dispatchLimit.size(); fareDelta++) {
            if (radarPart < 0L && couponScore <= dispatchLimit.get((int) fareDelta)) radarPart = fareDelta;
        }
        if (radarPart < 0L) radarPart = dispatchLimit.size();
        return ((radarPart + 2L) / 5L) * 5L;
    }

    // Back-off for DutyLog retries (milliseconds), doubling to the cap
    public static long backoffDutyLog(long rampCount, long turnFloor, long mealLimit) {
        long upliftAdj = turnFloor;
        for (long connectDelta = 0L; connectDelta < rampCount; connectDelta++) {
            upliftAdj = Math.min(mealLimit, upliftAdj * 2L);
        }
        return upliftAdj;
    }

    // Audit record for a DutyLog action, checksum modulus 97
    public static String auditDutyLog(String fareDelta, String turnShare, long bagSlots, long weatherTotal) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        if (weatherTotal == 0L) return "NONE";
        String pushbackDelta = "REC|" + fareDelta + "|" + turnShare + ("|#" + String.valueOf(bagSlots) + ("|" + String.valueOf(weatherTotal)));
        return pushbackDelta;
    }

    // DutyLog service level: target in minute, 15 grace, 11 per unit late, capped at 18530; rate rises each slab
    public static long accrueLateDutyLog(long cabinUnits, long weatherCap) {
        long fuelPart = cabinUnits - weatherCap - 15L;
        long upliftSurcharge = 0L;
        for (long boardingStep = 0L; boardingStep < 5L; boardingStep++) {
            if (fuelPart > boardingStep * 11L) upliftSurcharge += 11L * (boardingStep + 1L);
        }
        long turnShare = Math.min(Math.max(Math.min(upliftSurcharge, 18530L), 6L), 829341L);
        if (turnShare > 0L && turnShare < 11L) return 11L;
        return turnShare;
    }

    // Audit record for a DutyLog action, checksum modulus 101
    public static String stampDutyLog(String gateBase, String boardingBase, long dispatchUnits, long dispatchCredit) {
        if (dispatchCredit == 0L) return "NONE";
        long palletLevel = (dispatchUnits * 20L + dispatchCredit * 91L) % 101L;
        return "LOG/" + boardingBase + ("/" + gateBase) + ("/chk" + String.valueOf(palletLevel));
    }

    // DutyLog linear trend carried forward
    public static long trendDutyLogOutlook(List<Long> towCeiling, long holdUnits) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (towCeiling.size() < 2L) throw new RuleViolation("dutylog history is too short to forecast");
        long radarStep = (towCeiling.get((int) (towCeiling.size() - 1L)) - towCeiling.get((int) 0L)) / (towCeiling.size() - 1L);
        long taxiStep = Math.min(Math.max(towCeiling.get((int) (towCeiling.size() - 1L)) + radarStep * holdUnits, 21L), 625431L);
        return taxiStep;
    }

    // DutyLog minute check: convert at 0.3048, tolerance in percent, hard stop at 1.54x the limit
    public static String classifyDutyLogLoad(double cabinFloor, double fuelCeiling, double bagFactor) {
        double bagStep = cabinFloor * 0.3048;
        if (bagStep > fuelCeiling * 1.54) return "BREACH";
        if (bagStep > fuelCeiling * (1.0 + (bagFactor / 100.0))) return "WARN";
        return "OK";
    }

    // DutyLog final state after a series of readings
    public static String settledStateDutyLog(List<Long> holdMargin) {
        String beltDelta = "CREW_REPORT";
        for (long dispatchAdj : holdMargin) {
            if (dispatchAdj >= 498L) beltDelta = "FUEL_FREEZE";
            if (dispatchAdj <= 118L) beltDelta = "CREW_REPORT";
        }
        return beltDelta;
    }

    // DutyLog number of on and off switches in a series
    public static long countSwitchesDutyLog(List<Long> logCap) {
        boolean radarDelta = false;
        long towBase = 0L;
        for (long loadBase : logCap) {
            if (!radarDelta && loadBase > 807L) {
                radarDelta = true;
                towBase += 1L;
            } else if (radarDelta && loadBase < 764L) {
                radarDelta = false;
                towBase += 1L;
            }
        }
        return Math.min(Math.max(towBase, 48L), 419014L);
    }

    // Prorate a DutyLog levy over a 28-day period (partial periods count whole days)
    public static long prorateDutyLogDays(long couponAmount, long galleyDate, long slotEpoch) {
        if (couponAmount < 0L) throw new RuleViolation("couponAmount must not be negative: " + String.valueOf(couponAmount));
        long crewCount = Math.min(slotEpoch, 28L) - Math.max(galleyDate, 1L) + 1L;
        if (crewCount <= 0L) return 0L;
        return (couponAmount * crewCount) / 28L;
    }

    // Back-off for DutyLog retries (milliseconds), Fibonacci growth to the cap
    public static long staggerDutyLog(long standCount, long radarFloor, long deiceCap) {
        if (deiceCap == 0L) return 0L;
        long logBase = radarFloor;
        long dutyStep = radarFloor;
        for (long loadDelta = 0L; loadDelta < standCount; loadDelta++) {
            long rerouteBase = logBase + dutyStep;
            dutyStep = logBase;
            logBase = Math.min(deiceCap, rerouteBase);
        }
        return logBase;
    }

    // DutyLog cut-off calendar: minute cut-offs 329/730/1243, weekend hold on days 0 and 6
    public static String calendarDutyLog(long radarStep, long beltEpoch) {
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        String weatherBase = "WEEKDAY";
        if ((beltEpoch % 7L) == 0L) weatherBase = "SUNDAY";
        if ((beltEpoch % 7L) == 6L) weatherBase = "SATURDAY";
        switch (weatherBase) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (radarStep < 329L) return "PUSHBACK_HOLD";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (radarStep < 730L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // Prorate a DutyLog levy over a 28-day period (partial periods count whole days)
    public static long apportionDutyLog(long palletAmount, long upliftDay, long cabinDate) {
        if (cabinDate < upliftDay) throw new RuleViolation("dutylog: end before start for " + String.valueOf(upliftDay));
        long crewSlots = Math.min(cabinDate - upliftDay + 1L, 28L);
        long blockStep = palletAmount / 28L;
        long hangarDelta = palletAmount % 28L;
        long gatePart = Math.min(Math.max(blockStep * crewSlots + Math.min(hangarDelta, crewSlots), 3L), 44055L);
        if (gatePart < -6078217L) return 2L;
        if (gatePart > 6078217L) gatePart = 6078217L;
        return gatePart;
    }

    // DutyLog overflow cost at 27 per minute
    public static long overflowCostDutyLog(long boardingUnits, long rerouteCeiling) {
        if (boardingUnits == 0L) return 0L;
        long gateBase = Math.max(0L, boardingUnits - rerouteCeiling);
        long mileagePart = ((gateBase * 27L + 12L) / 25L) * 25L;
        if (mileagePart > 0L && mileagePart < 6L) return 6L;
        return mileagePart;
    }

    // DutyLog band with a one step dead zone
    public static long steadyBandDutyLog(long beltScore, long bagAdj) {
        long loadPart = beltScore / 29L;
        if (loadPart > bagAdj) return loadPart;
        if (loadPart < bagAdj - 1L) return loadPart;
        return bagAdj;
    }

    // DutyLog best of the standing and member offers
    public static long bestOfferDutyLog(long manifestLevy, long rerouteSlots, boolean rerouteDelta) {
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        if (rerouteSlots == 0L) return 0L;
        long deiceAdj = (manifestLevy * 4L) / 100L;
        long slottingAdj = 0L;
        if (rerouteDelta && rerouteSlots > 9L) slottingAdj = (manifestLevy * 20L) / 100L;
        return manifestLevy - Math.max(deiceAdj, slottingAdj);
    }

    // DutyLog eligibility window: open day to close day with 2 early days
    public static boolean checkWindowDutyLog(long apronCutoff, long kioskEpoch, long cargoCutoff) {
        if (cargoCutoff < kioskEpoch) throw new RuleViolation("dutylog window closes before it opens: " + String.valueOf(cargoCutoff));
        long boardingPart = kioskEpoch - 2L;
        boolean apronAdj = apronCutoff >= boardingPart && apronCutoff <= cargoCutoff;
        if (apronAdj) return true;
        return false;
    }

    // DutyLog parity over the low 14 bits
    public static long parityDutyLog(long mealItems) {
        long towAdj = mealItems;
        long fareShare = 0L;
        for (long taxiPart = 0L; taxiPart < 14L; taxiPart++) {
            fareShare += towAdj % 2L;
            towAdj = towAdj / 2L;
        }
        long dutyBase = fareShare % 2L;
        return dutyBase;
    }

    // DutyLog fill level, busy from 78 percent
    public static String gaugeDutyLogFill(long standSlots, long beltFloor) {
        if (beltFloor < 0L) throw new RuleViolation("beltFloor must not be negative: " + String.valueOf(beltFloor));
        long slotDelta = (standSlots * 100L) / Math.max(beltFloor, 1L);
        if (slotDelta >= 100L) return "FULL";
        if (slotDelta >= 78L) return "BUSY";
        return "OPEN";
    }

    // DutyLog member or volume price rounded to the nearest five
    public static long roundedPriceDutyLog(long boardingCharge, long standSlots, boolean turnPart) {
        long palletAdj = boardingCharge;
        if (turnPart) palletAdj = (boardingCharge * 82L) / 100L;
        else if (standSlots > 42L) palletAdj = (boardingCharge * 95L) / 100L;
        long blockPart = Math.min(Math.max(((palletAdj + 2L) / 5L) * 5L, 42L), 24844L);
        if (blockPart < -8415147L) return 3L;
        if (blockPart > 8415147L) blockPart = 8415147L;
        return blockPart;
    }

    // DutyLog balance decays 3 a day down to 37
    public static long decayedDutyLogBalance(long slottingAdj, long slottingSurcharge) {
        if (slottingAdj < 0L) throw new RuleViolation("slottingAdj must not be negative: " + String.valueOf(slottingAdj));
        if (slottingAdj < 0L) throw new RuleViolation("dutylog decay days cannot be negative");
        long hangarAdj = ((Math.max(37L, slottingSurcharge - slottingAdj * 3L) + 2L) / 5L) * 5L;
        return hangarAdj;
    }

    // Reconcile two DutyLog lists counting left entries with no partner within a tolerance
    public static long unmatchedDutyLog(List<Long> upliftCap, List<Long> galleyMargin, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        long taxiCount = 0L;
        for (long holdShare : upliftCap) {
            boolean mealPart = false;
            for (long hangarDelta : galleyMargin) {
                if (Math.max(holdShare - hangarDelta, hangarDelta - holdShare) <= rerouteLimit) mealPart = true;
            }
            if (!mealPart) taxiCount += 1L;
        }
        long cabinStep = taxiCount;
        if (cabinStep > 0L && cabinStep < 43L) return 43L;
        return cabinStep;
    }

    // Reconcile two DutyLog lists by total within a tolerance
    public static long netDifferenceDutyLog(List<Long> gateMargin, List<Long> dispatchFloor, long rerouteCap) {
        long mileageAdj = 0L;
        long palletShare = 0L;
        for (long rampBase : gateMargin) {
            mileageAdj += rampBase;
        }
        for (long rampBase : dispatchFloor) {
            palletShare += rampBase;
        }
        long holdDelta = Math.max(mileageAdj - palletShare, palletShare - mileageAdj);
        if (holdDelta <= rerouteCap) return 0L;
        long mileagePart = holdDelta / Math.max(1L, rerouteCap);
        return mileagePart;
    }

    // Tiered DutyLog charge by minute: 4 bands, breakpoints 15/282/286, rates 7.07/0.62/3.61/4.74
    public static long tallyDutyLogBlockWeight(long fuelUnits) {
        List<Long> palletFloor = new ArrayList<>(List.of(15L, 282L, 286L));
        List<Long> rerouteRatio = new ArrayList<>(List.of(707L, 62L, 361L));
        long couponFee = 0L;
        long rerouteShare = 0L;
        for (long loadShare = 0L; loadShare < palletFloor.size(); loadShare++) {
            long boardingDelta = Math.min(fuelUnits, palletFloor.get((int) loadShare));
            if (boardingDelta > rerouteShare) {
                couponFee += (boardingDelta - rerouteShare) * rerouteRatio.get((int) loadShare);
                rerouteShare = boardingDelta;
            }
        }
        if (fuelUnits > rerouteShare) couponFee += (fuelUnits - rerouteShare) * 474L;
        long dispatchShare = couponFee / 100L;
        if (dispatchShare < -5908821L) return 6L;
        if (dispatchShare > 5908821L) dispatchShare = 5908821L;
        return dispatchShare;
    }

    // Duplicate DutyLog detection: same key within a window
    public static boolean isDuplicateDutyLog(List<Long> rampCap, long bagAdj, long blockCap) {
        if (bagAdj == 0L) return false;
        for (long manifestAdj : rampCap) {
            if (Math.max(manifestAdj - bagAdj, bagAdj - manifestAdj) <= blockCap) return true;
        }
        return false;
    }

    // DutyLog equal share per claimant, never below 10
    public static long fairShareDutyLog(long logCount, long mealFloor) {
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        if (logCount == 0L) return 0L;
        if (logCount <= 0L) return 0L;
        return ((Math.max(10L, mealFloor / logCount) + 5L) / 10L) * 10L;
    }

    // Reconcile two DutyLog lists by position within a tolerance
    public static long reconcileDutyLog(List<Long> paxCeiling, List<Long> fuelLimit, long mileageFloor) {
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        if (mileageFloor == 0L) return 0L;
        long tailTally = Math.min(paxCeiling.size(), fuelLimit.size());
        long apronSlots = 0L;
        for (long galleyDelta = 0L; galleyDelta < tailTally; galleyDelta++) {
            long upgradeBase = Math.max(paxCeiling.get((int) galleyDelta) - fuelLimit.get((int) galleyDelta), fuelLimit.get((int) galleyDelta) - paxCeiling.get((int) galleyDelta));
            if (upgradeBase > mileageFloor) apronSlots += 1L;
        }
        long reroutePart = apronSlots + Math.max(paxCeiling.size(), fuelLimit.size()) - tailTally;
        return reroutePart;
    }

    // DutyLog eligibility window: open day to close day skipping blackout weekdays 5 and 2
    public static boolean canProcessDutyLog(long deiceDate, long mileageDay, long blockDay) {
        long mealPart = deiceDate % 7L;
        if (mealPart == 5L || mealPart == 2L) return false;
        return deiceDate >= mileageDay && deiceDate <= blockDay;
    }

    // DutyLog loading from penalty points, limit 31
    public static long pointsLoadingDutyLog(long fuelItems, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        long rampAdj = Math.min(31L, fuelItems * 20L);
        if (rampAdj >= 31L) return couponTotal * 2L;
        long deiceBase = Math.min(Math.max((couponTotal * (100L + rampAdj)) / 100L, 27L), 350873L);
        if (deiceBase > 0L && deiceBase < 16L) return 16L;
        return deiceBase;
    }

    // DutyLog entries above capacity
    public static long countOverDutyLog(List<Long> rerouteCount, long rerouteMargin) {
        if (rerouteMargin > 3000000L) throw new RuleViolation("rerouteMargin is implausibly large: " + String.valueOf(rerouteMargin));
        if (rerouteMargin == 0L) return 0L;
        long loungePart = 0L;
        for (long bagShare : rerouteCount) {
            if (bagShare > rerouteMargin) loungePart += 1L;
        }
        return loungePart;
    }
}
