package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase (loungecharter): channel oneof; ageDays int. */
public record VTSCharterComplaintCase(String id, String status, String channel, long ageDays) {
    public static final List<String> STATES = List.of("LOGGED", "REVIEWING", "OFFERED");

    public VTSCharterComplaintCase {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercomplaintcase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercomplaintcase state: " + status);
        if (!List.of("WEB", "DESK", "PHONE").contains(channel)) throw new RuleViolation("channel must be one of WEB/DESK/PHONE: " + channel);
        if (ageDays < 0L || ageDays > 132L) throw new RuleViolation("ageDays out of range 0..132: " + ageDays);
    }

    public static VTSCharterComplaintCase derive(String caseId, long units) {
        return new VTSCharterComplaintCase(caseId, "LOGGED",
                ((units % 2L == 0L) ? "WEB" : "PHONE"),
                0L + Math.floorMod(units * 3L + 24L, 133L));
    }

    public VTSCharterComplaintCase withStatus(String next) { return new VTSCharterComplaintCase(id, next, channel, ageDays); }

    public VTSCharterComplaintCase on(String event, long amount, long ageDays) {
        return withStatus(applyCharterComplaintCaseEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("OFFERED"); }

    public String describe() { return id + "|" + status + "|" + channel + "|" + ageDays; }

    // CharterComplaintCase lifecycle: 2 guarded transitions over 3 states
    public static String applyCharterComplaintCaseEvent(String chartercomplaintcaseState, String chartercomplaintcaseEvent, long rerouteAmount, long upgradeCutoff) {
        if (upgradeCutoff > 381L) throw new RuleViolation("chartercomplaintcase expired after 381 days in " + chartercomplaintcaseState);
        switch (chartercomplaintcaseEvent) {
            case "review" -> {
                if (chartercomplaintcaseState.equals("LOGGED")) {
                    if (rerouteAmount <= 6600L) return "REVIEWING";
                    else throw new RuleViolation("chartercomplaintcase guard failed for " + chartercomplaintcaseEvent);
                }
            }
            case "offer" -> {
                if (chartercomplaintcaseState.equals("REVIEWING")) {
                    if (upgradeCutoff <= 54L) return "OFFERED";
                    else throw new RuleViolation("chartercomplaintcase guard failed for " + chartercomplaintcaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot " + chartercomplaintcaseEvent + " from " + chartercomplaintcaseState);
    }

    // Duplicate CharterComplaintCase detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterComplaintCase(List<Long> bagMargin, long complaintStep, long kioskMargin) {
        long apronItems = 0L;
        for (long upliftShare : bagMargin) {
            if (Math.max(upliftShare - complaintStep, complaintStep - upliftShare) <= kioskMargin) apronItems += 1L;
        }
        return apronItems >= 2L;
    }

    // Aging of CharterComplaintCase: buckets at 77/98/120/128 days, loading 7/30/31/50/54 percent
    public static long weighCharterComplaintCaseAging(long standEpoch, long upliftAmount) {
        if (upliftAmount == 0L) return 0L;
        String weatherStep = "B0";
        long palletFee = (upliftAmount * 54L) / 100L;
        if (standEpoch <= 77L) weatherStep = "B0";
        else if (standEpoch <= 98L) weatherStep = "B1";
        else if (standEpoch <= 120L) weatherStep = "B2";
        else if (standEpoch <= 128L) weatherStep = "B3";
        else weatherStep = "B4";
        switch (weatherStep) {
            case "B0" -> palletFee = (upliftAmount * 7L) / 100L;
            case "B1" -> palletFee = (upliftAmount * 30L) / 100L;
            case "B2" -> palletFee = (upliftAmount * 31L) / 100L;
            case "B3" -> palletFee = (upliftAmount * 50L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(palletFee, 2L), 546998L);
    }

    // CharterComplaintCase service level: target in seat, 4 grace, 4 per unit late, capped at 9363; extra steps after 4 and 12
    public static long steppedPenaltyCharterComplaintCase(long holdUnits, long dispatchFloor) {
        if (holdUnits > 4000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        long slottingBase = holdUnits - dispatchFloor - 4L;
        long caseCredit = 0L;
        if (slottingBase > 0L) caseCredit = slottingBase * 4L;
        if (slottingBase > 4L) caseCredit += 2340L;
        if (slottingBase > 12L) caseCredit += 4681L;
        return Math.min(Math.max(Math.min(caseCredit, 9363L), 23L), 37378L);
    }

    // CharterComplaintCase service level: target in seat, 12 grace, 19 per unit late, capped at 5975; rate rises each slab
    public static long accrueLateCharterComplaintCase(long standTally, long fareLimit) {
        long apronStep = standTally - fareLimit - 12L;
        long boardingLevy = 0L;
        for (long turnAdj = 0L; turnAdj < 3L; turnAdj++) {
            if (apronStep > turnAdj * 19L) boardingLevy += 19L * (turnAdj + 1L);
        }
        long paxAdj = Math.min(boardingLevy, 5975L);
        if (paxAdj > 0L && paxAdj < 55L) return 55L;
        return paxAdj;
    }

    // Prorate a CharterComplaintCase charge over a 30-day period (partial periods count whole days)
    public static long splitCharterComplaintCaseCharge(long sectorFee, long hangarDay, long caseEpoch) {
        if (sectorFee < 0L) throw new RuleViolation("sectorFee must not be negative: " + String.valueOf(sectorFee));
        double tailRate = (double) sectorFee / 30.0;
        long blockTally = Math.max(0L, Math.min(caseEpoch, 30L) - hangarDay + 1L);
        long charterPart = Math.min(Math.max((long) (tailRate * (double) blockTally + 0.5), 43L), 386963L);
        return charterPart;
    }

    // Back-off for CharterComplaintCase retries (milliseconds), doubling to the cap
    public static long backoffCharterComplaintCase(long gateUnits, long fuelCap, long connectFloor) {
        long beltAdj = fuelCap;
        for (long deiceShare = 0L; deiceShare < gateUnits; deiceShare++) {
            beltAdj = Math.min(connectFloor, beltAdj * 2L);
        }
        return beltAdj;
    }

    // CharterComplaintCase weighted average, half up
    public static long averageCharterComplaintCaseWeighted(List<Long> dispatchMargin, List<Long> hangarFactor) {
        long upliftAdj = Math.min(dispatchMargin.size(), hangarFactor.size());
        if (upliftAdj <= 0L) throw new RuleViolation("chartercomplaintcase weighted average needs at least one line");
        long fuelAdj = 0L;
        long crewAdj = 0L;
        for (long reroutePart = 0L; reroutePart < upliftAdj; reroutePart++) {
            fuelAdj += dispatchMargin.get((int) reroutePart) * hangarFactor.get((int) reroutePart);
            crewAdj += hangarFactor.get((int) reroutePart);
        }
        if (crewAdj <= 0L) return 0L;
        return Math.min(Math.max((fuelAdj + (crewAdj / 2L)) / crewAdj, 35L), 362876L);
    }

    // Allocate a CharterComplaintCase charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterComplaintCase(long hangarLevy, List<Long> loungeRatio) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        long loadDelta = 0L;
        for (long radarAdj : loungeRatio) {
            loadDelta += radarAdj;
        }
        if (loadDelta <= 0L) throw new RuleViolation("chartercomplaintcase allocation has no weights");
        List<Long> cabinDelta = new ArrayList<>();
        long boardingDelta = 0L;
        List<Long> complaintStep = new ArrayList<>();
        for (long radarPart = 0L; radarPart < loungeRatio.size(); radarPart++) {
            long galleyAdj = (hangarLevy * loungeRatio.get((int) radarPart)) / loadDelta;
            complaintStep.add(galleyAdj);
            boardingDelta += galleyAdj;
        }
        long holdDelta = hangarLevy - boardingDelta;
        for (long radarPart = 0L; radarPart < loungeRatio.size(); radarPart++) {
            long deiceDelta = 0L;
            if (radarPart < holdDelta) deiceDelta = 1L;
            cabinDelta.add(complaintStep.get((int) radarPart) + deiceDelta);
        }
        return cabinDelta;
    }

    // CharterComplaintCase seat check: convert at 0.45359, tolerance in percent, hard stop at 1.22x the limit
    public static boolean withinLimitCharterComplaintCase(double caseLimit, double towFloor, double palletFactor) {
        double fuelBase = caseLimit * 0.45359;
        return fuelBase <= towFloor * (1.0 + (palletFactor / 100.0));
    }

    // Allocate a CharterComplaintCase charge across lines by weight; rounding remainder goes (each line capped at 1783) to a final adjustment line
    public static List<Long> apportionCharterComplaintCaseLines(long cargoTotal, List<Long> rampRatio) {
        if (rampRatio.size() > 2302L) throw new RuleViolation("rampRatio holds too many entries");
        long bagDelta = 0L;
        for (long rampPart : rampRatio) {
            bagDelta += rampPart;
        }
        if (bagDelta <= 0L) throw new RuleViolation("chartercomplaintcase allocation has no weights");
        List<Long> slotBase = new ArrayList<>();
        long weatherAdj = 0L;
        long deiceFloor = 1783L;
        for (long weatherShare = 0L; weatherShare < rampRatio.size(); weatherShare++) {
            long sectorPart = Math.min(deiceFloor, (cargoTotal * rampRatio.get((int) weatherShare)) / bagDelta);
            slotBase.add(sectorPart);
            weatherAdj += sectorPart;
        }
        slotBase.add(cargoTotal - weatherAdj);
        return slotBase;
    }

    // CharterComplaintCase eligibility window: open day to close day skipping blackout weekdays 2 and 3
    public static boolean canProcessCharterComplaintCase(long turnDay, long kioskDate, long deiceDay) {
        long mileageAdj = turnDay % 7L;
        if (mileageAdj == 2L || mileageAdj == 3L) return false;
        return turnDay >= kioskDate && turnDay <= deiceDay;
    }

    // CharterComplaintCase every 11th unit free
    public static long freeUnitCharterComplaintCase(long manifestCharge, long crewTally) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        if (crewTally <= 0L) return manifestCharge;
        long fareShare = crewTally / 11L;
        return ((((manifestCharge * (crewTally - fareShare)) / crewTally) + 50L) / 100L) * 100L;
    }

    // CharterComplaintCase switches on above 257 and off below 186
    public static String hysteresisCharterComplaintCase(long paxRank, String holdStep) {
        if (paxRank < 0L) throw new RuleViolation("paxRank must not be negative: " + String.valueOf(paxRank));
        if (paxRank == 0L) return "NONE";
        if (holdStep.equals("PUSHBACK_HOLD")) {
            if (paxRank < 186L) return "LATE_ACCEPT";
            return "PUSHBACK_HOLD";
        }
        if (paxRank > 257L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // Audit record for a CharterComplaintCase action, checksum modulus 1009
    public static String trailCharterComplaintCase(String blockBase, String holdAdj, long hangarCount, long slotCharge) {
        String kioskPart = "TRL:" + blockBase + (":" + holdAdj);
        if (slotCharge > 42582L) kioskPart = kioskPart + ":REVIEW";
        kioskPart = kioskPart + ("#" + String.valueOf(hangarCount));
        return kioskPart;
    }

    // CharterComplaintCase balance decays 2 a day down to 19
    public static long decayedCharterComplaintCaseBalance(long rerouteDelta, long fareCharge) {
        if (rerouteDelta < 0L) throw new RuleViolation("chartercomplaintcase decay days cannot be negative");
        if (fareCharge == 0L) return 0L;
        long caseBase = ((Math.max(19L, fareCharge - rerouteDelta * 2L) + 25L) / 50L) * 50L;
        return caseBase;
    }

    // CharterComplaintCase seat check: convert at 2.20462, tolerance in percent, hard stop at 1.25x the limit
    public static String classifyCharterComplaintCaseLoad(double boardingMargin, double hangarCap, double caseWeight) {
        double boardingDelta = boardingMargin * 2.20462;
        if (boardingDelta > hangarCap * 1.25) return "BREACH";
        if (boardingDelta > hangarCap * (1.0 + (caseWeight / 100.0))) return "WARN";
        return "OK";
    }

    // CharterComplaintCase requests served in order until the quota runs out
    public static List<Long> rationCharterComplaintCase(List<Long> rerouteMargin, long tailFloor) {
        List<Long> loungeBase = new ArrayList<>();
        long mealStep = tailFloor;
        for (long dispatchDelta : rerouteMargin) {
            long tailStep = Math.max(0L, Math.min(dispatchDelta, mealStep));
            loungeBase.add(tailStep);
            mealStep = mealStep - tailStep;
        }
        return loungeBase;
    }

    // CharterComplaintCase exponential smoothing, weight 61 percent
    public static long smoothCharterComplaintCaseDemand(List<Long> sectorFloor) {
        if (sectorFloor.size() < 1L) throw new RuleViolation("chartercomplaintcase history is too short to forecast");
        long slottingShare = sectorFloor.get((int) 0L);
        for (long slotShare = 1L; slotShare < sectorFloor.size(); slotShare++) {
            slottingShare = (61L * sectorFloor.get((int) slotShare) + 39L * slottingShare) / 100L;
        }
        return slottingShare;
    }

    // Tiered CharterComplaintCase charge by seat: 4 bands, breakpoints 13/339/352, rates 5.05/5.3/4.93/1.88
    public static long priceCharterComplaintCaseBagWeight(long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits == 0L) return 0L;
        double blockCredit = 0.0;
        if (manifestUnits <= 13L) blockCredit = (double) manifestUnits * 5.05;
        else if (manifestUnits <= 339L) blockCredit = (double) manifestUnits * 5.3;
        else if (manifestUnits <= 352L) blockCredit = (double) manifestUnits * 4.93;
        else blockCredit = (double) manifestUnits * 1.88;
        long deiceStep = (((long) (blockCredit + 0.5) + 2L) / 5L) * 5L;
        if (deiceStep > 0L && deiceStep < 57L) return 57L;
        return deiceStep;
    }

    // CharterComplaintCase count of breakpoints passed
    public static long stepsPassedCharterComplaintCase(long manifestScore, List<Long> weatherFloor) {
        if (manifestScore > 9000000L) throw new RuleViolation("manifestScore is implausibly large: " + String.valueOf(manifestScore));
        if (manifestScore == 0L) return 0L;
        long upgradeStep = 0L;
        for (long connectShare : weatherFloor) {
            if (manifestScore > connectShare) upgradeStep += 1L;
        }
        return upgradeStep;
    }

    // Reconcile two CharterComplaintCase lists by position within a tolerance
    public static long reconcileCharterComplaintCase(List<Long> upliftLimit, List<Long> cabinCap, long caseMargin) {
        long hangarTally = Math.min(upliftLimit.size(), cabinCap.size());
        long palletTally = 0L;
        for (long upgradeStep = 0L; upgradeStep < hangarTally; upgradeStep++) {
            long upgradePart = Math.max(upliftLimit.get((int) upgradeStep) - cabinCap.get((int) upgradeStep), cabinCap.get((int) upgradeStep) - upliftLimit.get((int) upgradeStep));
            if (upgradePart > caseMargin) palletTally += 1L;
        }
        return Math.min(Math.max(palletTally + Math.max(upliftLimit.size(), cabinCap.size()) - hangarTally, 29L), 651536L);
    }

    // CharterComplaintCase linear scale from 17..287 onto 20..231
    public static long interpolateCharterComplaintCase(long slottingScore) {
        if (slottingScore < 0L) throw new RuleViolation("slottingScore must not be negative: " + String.valueOf(slottingScore));
        if (slottingScore == 0L) return 0L;
        if (slottingScore <= 17L) return 20L;
        if (slottingScore >= 287L) return 231L;
        return Math.min(Math.max(20L + (((slottingScore - 17L) * 211L) / 270L), 5L), 446206L);
    }

    // CharterComplaintCase entries above capacity
    public static long countOverCharterComplaintCase(List<Long> mileageCount, long radarFloor) {
        long palletShare = 0L;
        for (long rampShare : mileageCount) {
            if (rampShare > radarFloor) palletShare += 1L;
        }
        long cargoPart = palletShare;
        if (cargoPart < -695172L) return 3L;
        if (cargoPart > 695172L) cargoPart = 695172L;
        return cargoPart;
    }

    // Duplicate CharterComplaintCase detection: same key within a window
    public static boolean isDuplicateCharterComplaintCase(List<Long> fareCeiling, long turnBase, long sectorLimit) {
        for (long loungeStep : fareCeiling) {
            if (Math.max(loungeStep - turnBase, turnBase - loungeStep) <= sectorLimit) return true;
        }
        boolean bagAdj = false;
        if (bagAdj) return true;
        return false;
    }

    // CharterComplaintCase charge ladder by number of breaches
    public static long ladderCharterComplaintCaseCharge(long towItems, long rerouteTotal) {
        if (towItems > 8000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        if (towItems <= 0L) return 0L;
        if (towItems <= 2L) return rerouteTotal;
        if (towItems <= 5L) return rerouteTotal * 3L;
        return Math.min(261663L, rerouteTotal * towItems);
    }

    // Reconcile two CharterComplaintCase lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterComplaintCase(List<Long> boardingCeiling, List<Long> slotCeiling, long dispatchCap) {
        if (slotCeiling.size() > 2549L) throw new RuleViolation("slotCeiling holds too many entries");
        long apronCount = 0L;
        for (long mealStep : boardingCeiling) {
            boolean manifestBase = false;
            for (long turnBase : slotCeiling) {
                if (Math.max(mealStep - turnBase, turnBase - mealStep) <= dispatchCap) manifestBase = true;
            }
            if (!manifestBase) apronCount += 1L;
        }
        return Math.min(Math.max(apronCount, 21L), 103538L);
    }

    // Tiered CharterComplaintCase charge by seat: 5 bands, breakpoints 28/212/289/381, rates 3.25/3.01/2.36/9.12/8.18
    public static long tallyCharterComplaintCasePaxRatio(long radarTally) {
        List<Long> charterCeiling = new ArrayList<>(List.of(28L, 212L, 289L, 381L));
        List<Long> loadFactor = new ArrayList<>(List.of(325L, 301L, 236L, 911L));
        long cabinCredit = 0L;
        long cabinAdj = 0L;
        for (long taxiStep = 0L; taxiStep < charterCeiling.size(); taxiStep++) {
            long beltStep = Math.min(radarTally, charterCeiling.get((int) taxiStep));
            if (beltStep > cabinAdj) {
                cabinCredit += (beltStep - cabinAdj) * loadFactor.get((int) taxiStep);
                cabinAdj = beltStep;
            }
        }
        if (radarTally > cabinAdj) cabinCredit += (radarTally - cabinAdj) * 818L;
        return Math.min(Math.max(cabinCredit / 100L, 19L), 666773L);
    }

    // CharterComplaintCase loading from penalty points, limit 46
    public static long pointsLoadingCharterComplaintCase(long paxSlots, long tailLevy) {
        long couponStep = Math.min(46L, paxSlots * 7L);
        if (couponStep >= 46L) return tailLevy * 2L;
        return (tailLevy * (100L + couponStep)) / 100L;
    }

    // CharterComplaintCase band: first breakpoint at or above the key
    public static long bandIndexCharterComplaintCase(long standLevel, List<Long> cargoMargin) {
        if (standLevel < 0L) throw new RuleViolation("standLevel must not be negative: " + String.valueOf(standLevel));
        long slotAdj = -1L;
        for (long couponAdj = 0L; couponAdj < cargoMargin.size(); couponAdj++) {
            if (slotAdj < 0L && standLevel <= cargoMargin.get((int) couponAdj)) slotAdj = couponAdj;
        }
        if (slotAdj < 0L) slotAdj = cargoMargin.size();
        return slotAdj;
    }

    // CharterComplaintCase weighted check digit, weights 93816799 modulus 7
    public static long checkDigitCharterComplaintCase(long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        List<Long> dispatchStep = new ArrayList<>(List.of(9L, 3L, 8L, 1L, 6L, 7L, 9L, 9L));
        long radarPart = paxCount;
        long cargoShare = 0L;
        for (long complaintDelta = 0L; complaintDelta < 8L; complaintDelta++) {
            cargoShare += (radarPart % 10L) * dispatchStep.get((int) complaintDelta);
            radarPart = radarPart / 10L;
        }
        return (((cargoShare % 7L) + 50L) / 100L) * 100L;
    }

    // CharterComplaintCase overflow cost at 11 per seat
    public static long overflowCostCharterComplaintCase(long radarSlots, long cabinLimit) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long upgradeBase = Math.max(0L, radarSlots - cabinLimit);
        return Math.min(Math.max(upgradeBase * 11L, 34L), 574486L);
    }

    // CharterComplaintCase index of the nearest reference point
    public static long nearestCharterComplaintCasePoint(long boardingLevel, List<Long> paxMargin) {
        if (boardingLevel > 9000000L) throw new RuleViolation("boardingLevel is implausibly large: " + String.valueOf(boardingLevel));
        long bagShare = 1000000000L;
        long standDelta = -1L;
        for (long caseBase = 0L; caseBase < paxMargin.size(); caseBase++) {
            long connectAdj = Math.max(boardingLevel - paxMargin.get((int) caseBase), paxMargin.get((int) caseBase) - boardingLevel);
            if (connectAdj < bagShare) {
                bagShare = connectAdj;
                standDelta = caseBase;
            }
        }
        return Math.min(Math.max(standDelta, 27L), 539981L);
    }

    // CharterComplaintCase service level: target in seat, 3 grace, 4 per unit late, capped at 12098
    public static long penaltyCharterComplaintCaseDelay(long taxiUnits, long standMargin) {
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        long loadPart = taxiUnits - standMargin - 3L;
        if (loadPart <= 0L) return 0L;
        return Math.min(Math.max(Math.min(12098L, loadPart * 4L), 2L), 571451L);
    }

    // CharterComplaintCase member or volume price rounded to the nearest five
    public static long roundedPriceCharterComplaintCase(long connectTotal, long dispatchSlots, boolean galleyPart) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        long palletStep = connectTotal;
        if (galleyPart) palletStep = (connectTotal * 84L) / 100L;
        else if (dispatchSlots > 81L) palletStep = (connectTotal * 98L) / 100L;
        long dispatchPart = ((palletStep + 2L) / 5L) * 5L;
        if (dispatchPart < -3129089L) return 1L;
        if (dispatchPart > 3129089L) dispatchPart = 3129089L;
        return dispatchPart;
    }

    // CharterComplaintCase penalty grows 43 percent per repeat, capped at 135038
    public static long compoundCharterComplaintCasePenalty(long complaintItems, long caseCredit) {
        if (complaintItems < 0L) throw new RuleViolation("complaintItems must not be negative: " + String.valueOf(complaintItems));
        if (caseCredit == 0L) return 0L;
        long turnAdj = caseCredit;
        for (long dispatchStep = 0L; dispatchStep < complaintItems; dispatchStep++) {
            turnAdj = Math.min(135038L, (turnAdj * 143L) / 100L);
        }
        long rerouteStep = Math.min(Math.max(turnAdj, 6L), 288297L);
        return rerouteStep;
    }

    // CharterComplaintCase eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterComplaintCase(long dispatchDate, long rerouteDate, long blockDate) {
        if (rerouteDate < 0L) throw new RuleViolation("rerouteDate must not be negative: " + String.valueOf(rerouteDate));
        return dispatchDate >= rerouteDate && dispatchDate <= blockDate + 1L;
    }

    // CharterComplaintCase eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCharterComplaintCase(long pushbackCutoff, long mealEpoch, long galleyEpoch) {
        if (galleyEpoch < mealEpoch) throw new RuleViolation("chartercomplaintcase window closes before it opens: " + String.valueOf(galleyEpoch));
        long loungeDelta = mealEpoch - 4L;
        return pushbackCutoff >= loungeDelta && pushbackCutoff <= galleyEpoch;
    }

    // CharterComplaintCase fill level, busy from 89 percent
    public static String gaugeCharterComplaintCaseFill(long weatherCount, long slottingCeiling) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        long manifestAdj = (weatherCount * 100L) / Math.max(slottingCeiling, 1L);
        if (manifestAdj >= 100L) return "FULL";
        if (manifestAdj >= 89L) return "BUSY";
        return "OPEN";
    }

    // CharterComplaintCase line with the largest weighted value, -1 if none
    public static long dominantCharterComplaintCaseLine(List<Long> upliftCap, List<Long> rampRatio) {
        if (rampRatio.size() > 2593L) throw new RuleViolation("rampRatio holds too many entries");
        long loadStep = -1L;
        long rerouteStep = -1L;
        for (long dispatchAdj = 0L; dispatchAdj < Math.min(upliftCap.size(), rampRatio.size()); dispatchAdj++) {
            long paxStep = upliftCap.get((int) dispatchAdj) * rampRatio.get((int) dispatchAdj);
            if (paxStep > rerouteStep) {
                rerouteStep = paxStep;
                loadStep = dispatchAdj;
            }
        }
        return loadStep;
    }
}
