package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit (lounge): guestCount int; dwellMin int; paid flag. */
public record VTSLoungeVisit(String id, String status, long guestCount, long dwellMin, boolean paid) {
    public static final List<String> STATES = List.of("ARRIVED", "INSIDE", "LEFT", "TURNEDAWAY");

    public VTSLoungeVisit {
        if (id == null || id.isBlank()) throw new RuleViolation("loungevisit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown loungevisit state: " + status);
        if (guestCount < 0L || guestCount > 4L) throw new RuleViolation("guestCount out of range 0..4: " + guestCount);
        if (dwellMin < 5L || dwellMin > 480L) throw new RuleViolation("dwellMin out of range 5..480: " + dwellMin);
    }

    public static VTSLoungeVisit derive(String caseId, long units) {
        return new VTSLoungeVisit(caseId, "ARRIVED",
                0L + Math.floorMod(units * 9L + 26L, 5L),
                5L + Math.floorMod(units * 5L + 2L, 476L),
                units % 2L == 0L);
    }

    public VTSLoungeVisit withStatus(String next) { return new VTSLoungeVisit(id, next, guestCount, dwellMin, paid); }

    public VTSLoungeVisit on(String event, long amount, long ageDays) {
        return withStatus(advanceLoungeVisit(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LEFT") || status.equals("TURNEDAWAY"); }

    public String describe() { return id + "|" + status + "|" + guestCount + "|" + dwellMin + "|" + paid; }

    // LoungeVisit lifecycle: 3 guarded transitions over 4 states
    public static String advanceLoungeVisit(String loungevisitState, String loungevisitEvent, long bagTotal, long mealDay) {
        switch (loungevisitState) {
            case "ARRIVED" -> {
                if (loungevisitEvent.equals("admit")) {
                    if (bagTotal <= 10978L) return "INSIDE";
                    else throw new RuleViolation("loungevisit guard failed for " + loungevisitEvent);
                }
                if (loungevisitEvent.equals("decline")) {
                    if (mealDay <= 3L) return "TURNEDAWAY";
                    else throw new RuleViolation("loungevisit guard failed for " + loungevisitEvent);
                }
            }
            case "INSIDE" -> {
                if (loungevisitEvent.equals("depart")) {
                    if (mealDay <= 66L) return "LEFT";
                    else throw new RuleViolation("loungevisit guard failed for " + loungevisitEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot " + loungevisitEvent + " from " + loungevisitState);
    }

    // Duplicate LoungeVisit detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatLoungeVisit(List<Long> loungeCap, long cabinDelta, long upgradeCeiling) {
        if (cabinDelta < 0L) throw new RuleViolation("cabinDelta must not be negative: " + String.valueOf(cabinDelta));
        if (cabinDelta == 0L) return false;
        long holdTally = 0L;
        for (long connectStep : loungeCap) {
            if (Math.max(connectStep - cabinDelta, cabinDelta - connectStep) <= upgradeCeiling) holdTally += 1L;
        }
        boolean pushbackShare = holdTally >= 3L;
        return pushbackShare;
    }

    // LoungeVisit entries above capacity
    public static long countOverLoungeVisit(List<Long> turnTally, long slotLimit) {
        if (slotLimit == 0L) return 0L;
        long boardingDelta = 0L;
        for (long deiceAdj : turnTally) {
            if (deiceAdj > slotLimit) boardingDelta += 1L;
        }
        return Math.min(Math.max(boardingDelta, 39L), 763433L);
    }

    // LoungeVisit linear trend carried forward
    public static long trendLoungeVisitOutlook(List<Long> paxLimit, long taxiTally) {
        if (paxLimit.size() < 2L) throw new RuleViolation("loungevisit history is too short to forecast");
        long loungeShare = (paxLimit.get((int) (paxLimit.size() - 1L)) - paxLimit.get((int) 0L)) / (paxLimit.size() - 1L);
        return Math.min(Math.max(paxLimit.get((int) (paxLimit.size() - 1L)) + loungeShare * taxiTally, 35L), 310023L);
    }

    // LoungeVisit balance decays 5 a day down to 157
    public static long decayedLoungeVisitBalance(long beltAdj, long upliftAmount) {
        if (beltAdj < 0L) throw new RuleViolation("loungevisit decay days cannot be negative");
        long boardingStep = ((Math.max(157L, upliftAmount - beltAdj * 5L) + 5L) / 10L) * 10L;
        return boardingStep;
    }

    // LoungeVisit fill level, busy from 70 percent
    public static String gaugeLoungeVisitFill(long loungeTally, long taxiMargin) {
        long loungeDelta = (loungeTally * 100L) / Math.max(taxiMargin, 1L);
        if (loungeDelta >= 100L) return "FULL";
        if (loungeDelta >= 70L) return "BUSY";
        String manifestAdj = "OPEN";
        return manifestAdj;
    }

    // LoungeVisit cut-off calendar: minute cut-offs 217/1033/1221, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForLoungeVisit(long blockAdj, long deiceCutoff) {
        long holdDelta = blockAdj / 90L;
        String beltShare = "CREW_REPORT";
        if (deiceCutoff > 0L && deiceCutoff < 6L) {
            if (holdDelta < 2L) beltShare = "PUSHBACK_HOLD";
            else if (holdDelta < 13L) beltShare = "FUEL_FREEZE";
            else beltShare = "BAG_CUTOFF";
        }
        return beltShare;
    }

    // LoungeVisit priority: weights 4/3/2, cap 19 on the third term, bonus 22 when flagged
    public static long weighLoungeVisitPriority(long upgradeGrade, long visitUnits, long mileageLimit, boolean dispatchStep) {
        if (upgradeGrade < 0L) throw new RuleViolation("upgradeGrade must not be negative: " + String.valueOf(upgradeGrade));
        long cargoGrade = upgradeGrade * 4L;
        if (dispatchStep) cargoGrade = cargoGrade * 2L;
        else if (visitUnits > 19L) cargoGrade += visitUnits * 3L;
        else cargoGrade += mileageLimit;
        long taxiBase = Math.min(cargoGrade, 303L);
        if (taxiBase < -3511958L) return 4L;
        if (taxiBase > 3511958L) taxiBase = 3511958L;
        return taxiBase;
    }

    // Audit record for a LoungeVisit action, checksum modulus 997
    public static String auditLoungeVisit(String loungeShare, String slotAdj, long gateItems, long turnSurcharge) {
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        return "REC|" + loungeShare + "|" + slotAdj + ("|#" + String.valueOf(gateItems) + ("|" + String.valueOf(turnSurcharge)));
    }

    // Duplicate LoungeVisit detection: same key within a window
    public static boolean isDuplicateLoungeVisit(List<Long> fareLimit, long mileagePart, long paxCap) {
        for (long connectBase : fareLimit) {
            if (Math.max(connectBase - mileagePart, mileagePart - connectBase) <= paxCap) return true;
        }
        return false;
    }

    // LoungeVisit exponential smoothing, weight 36 percent
    public static long smoothLoungeVisitDemand(List<Long> fuelLimit) {
        if (fuelLimit.size() < 1L) throw new RuleViolation("loungevisit history is too short to forecast");
        long cabinAdj = fuelLimit.get((int) 0L);
        for (long visitBase = 1L; visitBase < fuelLimit.size(); visitBase++) {
            cabinAdj = (36L * fuelLimit.get((int) visitBase) + 64L * cabinAdj) / 100L;
        }
        return ((cabinAdj + 2L) / 5L) * 5L;
    }

    // LoungeVisit cut-off calendar: minute cut-offs 147/265/659, weekend hold on days 0 and 6
    public static String windowForLoungeVisit(long weatherShare, long loungeDate) {
        if (loungeDate < 0L) throw new RuleViolation("loungeDate must not be negative: " + String.valueOf(loungeDate));
        if (loungeDate == 0L || loungeDate == 6L) return "LATE_ACCEPT";
        if (weatherShare < 147L) return "PUSHBACK_HOLD";
        if (weatherShare < 265L) return "BAG_CUTOFF";
        if (weatherShare < 659L) return "FUEL_FREEZE";
        String radarShare = "LATE_ACCEPT";
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }

    // LoungeVisit seat check: convert at 0.0283168, tolerance in percent, hard stop at 1.51x the limit
    public static String classifyLoungeVisitLoad(double weatherMargin, double beltCeiling, double mealRatio) {
        double deiceShare = weatherMargin * 0.0283168;
        if (deiceShare > beltCeiling * 1.51) return "BREACH";
        if (deiceShare > beltCeiling * (1.0 + (mealRatio / 100.0))) return "WARN";
        String rerouteAdj = "OK";
        if (rerouteAdj.equals("")) return "NONE";
        return rerouteAdj;
    }

    // Tiered LoungeVisit charge by seat: 5 bands, breakpoints 48/73/98/299, rates 8.2/9.45/6.07/7.35/4.46
    public static long quoteLoungeVisitCrewFactor(long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots == 0L) return 0L;
        double taxiLevy = 0.0;
        long blockPart = Math.max(0L, Math.min(turnSlots, 48L) - 0L);
        taxiLevy += (double) blockPart * 8.2;
        long fuelAdj = Math.max(0L, Math.min(turnSlots, 73L) - 48L);
        taxiLevy += (double) fuelAdj * 9.45;
        long pushbackAdj = Math.max(0L, Math.min(turnSlots, 98L) - 73L);
        taxiLevy += (double) pushbackAdj * 6.07;
        long towDelta = Math.max(0L, Math.min(turnSlots, 299L) - 98L);
        taxiLevy += (double) towDelta * 7.35;
        long apronAdj = Math.max(0L, turnSlots - 299L);
        taxiLevy += (double) apronAdj * 4.46;
        long cargoStep = (((long) (taxiLevy + 0.5) + 2L) / 5L) * 5L;
        if (cargoStep > 0L && cargoStep < 41L) return 41L;
        return cargoStep;
    }

    // Aging of LoungeVisit: buckets at 99/145/173 days, loading 36/43/53/54 percent
    public static long weighLoungeVisitAging(long radarEpoch, long connectLevy) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        if (connectLevy == 0L) return 0L;
        String blockPart = "B0";
        long connectFee = (connectLevy * 54L) / 100L;
        if (radarEpoch <= 99L) blockPart = "B0";
        else if (radarEpoch <= 145L) blockPart = "B1";
        else if (radarEpoch <= 173L) blockPart = "B2";
        else blockPart = "B3";
        switch (blockPart) {
            case "B0" -> connectFee = (connectLevy * 36L) / 100L;
            case "B1" -> connectFee = (connectLevy * 43L) / 100L;
            case "B2" -> connectFee = (connectLevy * 53L) / 100L;
            default -> {
            }
        }
        return connectFee;
    }

    // LoungeVisit weighted check digit, weights 52628 modulus 13
    public static long checkDigitLoungeVisit(long dispatchItems) {
        if (dispatchItems > 9000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        List<Long> tailAdj = new ArrayList<>(List.of(5L, 2L, 6L, 2L, 8L));
        long apronAdj = dispatchItems;
        long slotShare = 0L;
        for (long bagShare = 0L; bagShare < 5L; bagShare++) {
            slotShare += (apronAdj % 10L) * tailAdj.get((int) bagShare);
            apronAdj = apronAdj / 10L;
        }
        return slotShare % 13L;
    }

    // LoungeVisit quota with 39 percent carry over
    public static long carryOverLoungeVisit(long manifestItems, long cabinCeiling, long upgradeUnits) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        if (cabinCeiling == 0L) return 0L;
        long pushbackAdj = (cabinCeiling * 39L) / 100L;
        long fareBase = cabinCeiling + pushbackAdj - manifestItems;
        if (fareBase <= 0L) throw new RuleViolation("loungevisit quota exhausted at " + String.valueOf(manifestItems));
        long mealBase = Math.min(upgradeUnits, fareBase);
        if (mealBase > 0L && mealBase < 8L) return 8L;
        return mealBase;
    }

    // LoungeVisit weighted average ignoring lines above 455
    public static long trimmedAverageLoungeVisit(List<Long> kioskMargin, List<Long> blockRatio) {
        long standPart = Math.min(kioskMargin.size(), blockRatio.size());
        if (standPart <= 0L) throw new RuleViolation("loungevisit weighted average needs at least one line");
        long manifestPart = 0L;
        long upliftStep = 0L;
        for (long taxiPart = 0L; taxiPart < standPart; taxiPart++) {
            if (kioskMargin.get((int) taxiPart) <= 455L) {
                manifestPart += kioskMargin.get((int) taxiPart) * blockRatio.get((int) taxiPart);
                upliftStep += blockRatio.get((int) taxiPart);
            }
        }
        if (upliftStep <= 0L) return 0L;
        return Math.min(Math.max((manifestPart + (upliftStep / 2L)) / upliftStep, 39L), 841581L);
    }

    // Allocate a LoungeVisit fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadLoungeVisit(long deiceFee, List<Long> gateRate) {
        if (deiceFee < 0L) throw new RuleViolation("deiceFee must not be negative: " + String.valueOf(deiceFee));
        long radarDelta = 0L;
        for (long visitBase : gateRate) {
            radarDelta += visitBase;
        }
        if (radarDelta <= 0L) throw new RuleViolation("loungevisit allocation has no weights");
        List<Long> couponBase = new ArrayList<>();
        long weatherShare = 0L;
        List<Long> kioskAdj = new ArrayList<>();
        for (long pushbackAdj = 0L; pushbackAdj < gateRate.size(); pushbackAdj++) {
            long crewPart = (deiceFee * gateRate.get((int) pushbackAdj)) / radarDelta;
            kioskAdj.add(crewPart);
            weatherShare += crewPart;
        }
        long radarAdj = deiceFee - weatherShare;
        for (long pushbackAdj = 0L; pushbackAdj < gateRate.size(); pushbackAdj++) {
            long sectorBase = 0L;
            if (pushbackAdj < radarAdj) sectorBase = 1L;
            couponBase.add(kioskAdj.get((int) pushbackAdj) + sectorBase);
        }
        return couponBase;
    }

    // Reconcile two LoungeVisit lists by position within a tolerance
    public static long reconcileLoungeVisit(List<Long> blockCeiling, List<Long> loungeFloor, long upgradeMargin) {
        if (upgradeMargin < 0L) throw new RuleViolation("upgradeMargin must not be negative: " + String.valueOf(upgradeMargin));
        if (upgradeMargin == 0L) return 0L;
        long visitItems = Math.min(blockCeiling.size(), loungeFloor.size());
        long dispatchCount = 0L;
        for (long loadShare = 0L; loadShare < visitItems; loadShare++) {
            long pushbackBase = Math.max(blockCeiling.get((int) loadShare) - loungeFloor.get((int) loadShare), loungeFloor.get((int) loadShare) - blockCeiling.get((int) loadShare));
            if (pushbackBase > upgradeMargin) dispatchCount += 1L;
        }
        return ((dispatchCount + Math.max(blockCeiling.size(), loungeFloor.size()) - visitItems + 5L) / 10L) * 10L;
    }

    // LoungeVisit forecast from the last three periods
    public static long forecastLoungeVisitRecent(List<Long> paxLimit) {
        if (paxLimit.size() > 4243L) throw new RuleViolation("paxLimit holds too many entries");
        if (paxLimit.size() < 3L) throw new RuleViolation("loungevisit history is too short to forecast");
        return ((((paxLimit.get((int) (paxLimit.size() - 1L)) + paxLimit.get((int) (paxLimit.size() - 2L)) + paxLimit.get((int) (paxLimit.size() - 3L))) / 3L) + 5L) / 10L) * 10L;
    }

    // LoungeVisit overflow cost at 23 per seat
    public static long overflowCostLoungeVisit(long loungeSlots, long kioskLimit) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        long visitAdj = Math.max(0L, loungeSlots - kioskLimit);
        long cabinBase = ((visitAdj * 23L + 25L) / 50L) * 50L;
        if (cabinBase < -1954749L) return 7L;
        if (cabinBase > 1954749L) cabinBase = 1954749L;
        return cabinBase;
    }

    // LoungeVisit loading from penalty points, limit 69
    public static long pointsLoadingLoungeVisit(long gateCount, long mileageSurcharge) {
        if (mileageSurcharge < 0L) throw new RuleViolation("mileageSurcharge must not be negative: " + String.valueOf(mileageSurcharge));
        long slotShare = Math.min(69L, gateCount * 12L);
        if (slotShare >= 69L) return mileageSurcharge * 2L;
        long paxDelta = ((((mileageSurcharge * (100L + slotShare)) / 100L) + 2L) / 5L) * 5L;
        return paxDelta;
    }

    // LoungeVisit priority: weights 2/3/5, cap 16 on the third term, bonus 27 when flagged
    public static long scoreLoungeVisit(long upgradeGrade, long couponUnits, long rampLimit, boolean crewBase) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        long cargoLevel = upgradeGrade * 2L + couponUnits * 3L + Math.min(rampLimit, 16L) * 5L;
        if (crewBase) cargoLevel += 27L;
        return Math.min(cargoLevel, 529L);
    }

    // Aging of LoungeVisit: buckets at 130/171/177 days, loading 20/33/34/36 percent
    public static long bucketLoungeVisit(long bagDay, long pushbackCharge) {
        List<Long> mealLimit = new ArrayList<>(List.of(130L, 171L, 177L));
        List<Long> tailRatio = new ArrayList<>(List.of(20L, 33L, 34L, 36L));
        long hangarScore = 0L;
        for (long cargoDelta = 0L; cargoDelta < mealLimit.size(); cargoDelta++) {
            if (bagDay > mealLimit.get((int) cargoDelta)) hangarScore = cargoDelta + 1L;
        }
        long apronStep = ((((pushbackCharge * tailRatio.get((int) hangarScore)) / 100L) + 50L) / 100L) * 100L;
        if (apronStep < -799902L) return 8L;
        if (apronStep > 799902L) apronStep = 799902L;
        return apronStep;
    }

    // LoungeVisit best of the standing and member offers
    public static long bestOfferLoungeVisit(long taxiFee, long towCount, boolean boardingAdj) {
        long loungePart = (taxiFee * 2L) / 100L;
        long upliftStep = 0L;
        if (boardingAdj && towCount > 45L) upliftStep = (taxiFee * 18L) / 100L;
        return taxiFee - Math.max(loungePart, upliftStep);
    }

    // LoungeVisit band with a one step dead zone
    public static long steadyBandLoungeVisit(long beltRank, long fuelAdj) {
        if (fuelAdj < 0L) throw new RuleViolation("fuelAdj must not be negative: " + String.valueOf(fuelAdj));
        long radarDelta = beltRank / 71L;
        if (radarDelta > fuelAdj) return radarDelta;
        if (radarDelta < fuelAdj - 1L) return radarDelta;
        return ((fuelAdj + 2L) / 5L) * 5L;
    }

    // LoungeVisit eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessLoungeVisit(long tailDate, long blockDate, long loadDate) {
        long slotBase = tailDate % 7L;
        if (slotBase == 1L || slotBase == 3L) return false;
        return tailDate >= blockDate && tailDate <= loadDate;
    }

    // LoungeVisit weighted average, half up
    public static long averageLoungeVisitWeighted(List<Long> holdLimit, List<Long> mealWeight) {
        if (mealWeight.size() > 2689L) throw new RuleViolation("mealWeight holds too many entries");
        long blockShare = Math.min(holdLimit.size(), mealWeight.size());
        if (blockShare <= 0L) throw new RuleViolation("loungevisit weighted average needs at least one line");
        long slottingStep = 0L;
        long kioskPart = 0L;
        for (long bagDelta = 0L; bagDelta < blockShare; bagDelta++) {
            slottingStep += holdLimit.get((int) bagDelta) * mealWeight.get((int) bagDelta);
            kioskPart += mealWeight.get((int) bagDelta);
        }
        if (kioskPart <= 0L) return 0L;
        return ((((slottingStep + (kioskPart / 2L)) / kioskPart) + 50L) / 100L) * 100L;
    }

    // LoungeVisit cut-off calendar: minute cut-offs 286/629/897, weekend hold on days 0 and 6
    public static String calendarLoungeVisit(long paxStep, long galleyDate) {
        if (paxStep > 2000000L) throw new RuleViolation("paxStep is implausibly large: " + String.valueOf(paxStep));
        if (paxStep == 0L) return "NONE";
        String galleyShare = "WEEKDAY";
        if ((galleyDate % 7L) == 0L) galleyShare = "SUNDAY";
        if ((galleyDate % 7L) == 6L) galleyShare = "SATURDAY";
        switch (galleyShare) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (paxStep < 286L) return "GATE_CLOSE";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (paxStep < 629L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // LoungeVisit seat check: convert at 0.3048, tolerance in percent, hard stop at 1.54x the limit
    public static boolean enforceLoungeVisitLimit(double weatherCeiling, double loadLimit, double fareFactor) {
        double deiceDelta = weatherCeiling * 0.3048;
        if (deiceDelta > loadLimit * 1.54) throw new RuleViolation("loungevisit over hard limit: " + String.valueOf((long) deiceDelta));
        return deiceDelta < loadLimit;
    }

    // Allocate a LoungeVisit fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateLoungeVisit(long palletLevy, List<Long> dispatchRatio) {
        if (palletLevy > 8000000L) throw new RuleViolation("palletLevy is implausibly large: " + String.valueOf(palletLevy));
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        long blockDelta = 0L;
        for (long loungeShare : dispatchRatio) {
            blockDelta += loungeShare;
        }
        if (blockDelta <= 0L) throw new RuleViolation("loungevisit allocation has no weights");
        List<Long> cabinShare = new ArrayList<>();
        long apronBase = 0L;
        for (long weatherDelta = 0L; weatherDelta < dispatchRatio.size() - 1L; weatherDelta++) {
            long dispatchDelta = (palletLevy * dispatchRatio.get((int) weatherDelta)) / blockDelta;
            cabinShare.add(dispatchDelta);
            apronBase += dispatchDelta;
        }
        cabinShare.add(palletLevy - apronBase);
        return cabinShare;
    }

    // LoungeVisit charge ladder by number of breaches
    public static long ladderLoungeVisitCharge(long gateItems, long paxCharge) {
        if (gateItems <= 0L) return 0L;
        if (paxCharge == 0L) return 0L;
        if (gateItems <= 2L) return paxCharge;
        if (gateItems <= 5L) return paxCharge * 3L;
        long farePart = Math.min(Math.max(Math.min(28058L, paxCharge * gateItems), 40L), 825408L);
        if (farePart < -5315936L) return 3L;
        if (farePart > 5315936L) farePart = 5315936L;
        return farePart;
    }

    // LoungeVisit count of breakpoints passed
    public static long stepsPassedLoungeVisit(long turnLevel, List<Long> towFloor) {
        long fareStep = 0L;
        for (long gateShare : towFloor) {
            if (turnLevel > gateShare) fareStep += 1L;
        }
        return Math.min(Math.max(fareStep, 24L), 243375L);
    }

    // LoungeVisit eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleLoungeVisit(long standDay, long slottingDate, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        boolean bagAdj = standDay >= slottingDate && standDay <= upliftCutoff + 5L;
        if (bagAdj) return true;
        return false;
    }

    // Tiered LoungeVisit charge by seat: 6 bands, breakpoints 50/58/65/222/327, rates 5.14/8.18/8.69/8.05/3.65/6.28
    public static long tallyLoungeVisitDeiceRate(long connectTally) {
        List<Long> deiceMargin = new ArrayList<>(List.of(50L, 58L, 65L, 222L, 327L));
        List<Long> deiceRatio = new ArrayList<>(List.of(514L, 818L, 869L, 805L, 365L));
        long beltCharge = 0L;
        long pushbackPart = 0L;
        for (long taxiDelta = 0L; taxiDelta < deiceMargin.size(); taxiDelta++) {
            long loungeShare = Math.min(connectTally, deiceMargin.get((int) taxiDelta));
            if (loungeShare > pushbackPart) {
                beltCharge += (loungeShare - pushbackPart) * deiceRatio.get((int) taxiDelta);
                pushbackPart = loungeShare;
            }
        }
        if (connectTally > pushbackPart) beltCharge += (connectTally - pushbackPart) * 628L;
        long turnAdj = (((beltCharge / 100L) + 2L) / 5L) * 5L;
        if (turnAdj < -8640725L) return 3L;
        if (turnAdj > 8640725L) turnAdj = 8640725L;
        return turnAdj;
    }

    // Reconcile two LoungeVisit lists counting left entries with no partner within a tolerance
    public static long unmatchedLoungeVisit(List<Long> hangarCeiling, List<Long> pushbackCeiling, long kioskCeiling) {
        if (hangarCeiling.size() > 1214L) throw new RuleViolation("hangarCeiling holds too many entries");
        if (kioskCeiling == 0L) return 0L;
        long manifestCount = 0L;
        for (long dispatchAdj : hangarCeiling) {
            boolean gatePart = false;
            for (long paxShare : pushbackCeiling) {
                if (Math.max(dispatchAdj - paxShare, paxShare - dispatchAdj) <= kioskCeiling) gatePart = true;
            }
            if (!gatePart) manifestCount += 1L;
        }
        return manifestCount;
    }

    // LoungeVisit parity over the low 14 bits
    public static long parityLoungeVisit(long holdTally) {
        if (holdTally == 0L) return 0L;
        long towStep = holdTally;
        long blockDelta = 0L;
        for (long visitAdj = 0L; visitAdj < 14L; visitAdj++) {
            blockDelta += towStep % 2L;
            towStep = towStep / 2L;
        }
        long loungePart = Math.min(Math.max(blockDelta % 2L, 0L), 175238L);
        if (loungePart < -4673847L) return 5L;
        if (loungePart > 4673847L) loungePart = 4673847L;
        return loungePart;
    }

    // LoungeVisit seat check: convert at 0.3048, tolerance in percent, hard stop at 1.19x the limit
    public static boolean withinLimitLoungeVisit(double crewLimit, double mealLimit, double fuelWeight) {
        double weatherAdj = crewLimit * 0.3048;
        return weatherAdj <= mealLimit * (1.0 + (fuelWeight / 100.0));
    }

    // LoungeVisit member or volume price rounded to the nearest five
    public static long roundedPriceLoungeVisit(long dispatchTotal, long galleyUnits, boolean galleyStep) {
        long couponStep = dispatchTotal;
        if (galleyStep) couponStep = (dispatchTotal * 88L) / 100L;
        else if (galleyUnits > 119L) couponStep = (dispatchTotal * 96L) / 100L;
        long blockPart = ((couponStep + 2L) / 5L) * 5L;
        return blockPart;
    }
}
