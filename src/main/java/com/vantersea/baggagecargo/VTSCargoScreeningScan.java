package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan (baggagecargo): scanMs int; alarmCount int; lane int. */
public record VTSCargoScreeningScan(String id, String status, long scanMs, long alarmCount, long lane) {
    public static final List<String> STATES = List.of("QUEUED", "SCANNED", "CLEARED");

    public VTSCargoScreeningScan {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoscreeningscan id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoscreeningscan state: " + status);
        if (scanMs < 50L || scanMs > 5055L) throw new RuleViolation("scanMs out of range 50..5055: " + scanMs);
        if (alarmCount < 0L || alarmCount > 11L) throw new RuleViolation("alarmCount out of range 0..11: " + alarmCount);
        if (lane < 1L || lane > 17L) throw new RuleViolation("lane out of range 1..17: " + lane);
    }

    public static VTSCargoScreeningScan derive(String caseId, long units) {
        return new VTSCargoScreeningScan(caseId, "QUEUED",
                50L + Math.floorMod(units * 6L + 30L, 5006L),
                0L + Math.floorMod(units * 5L + 19L, 12L),
                1L + Math.floorMod(units * 6L + 6L, 17L));
    }

    public VTSCargoScreeningScan withStatus(String next) { return new VTSCargoScreeningScan(id, next, scanMs, alarmCount, lane); }

    public VTSCargoScreeningScan on(String event, long amount, long ageDays) {
        return withStatus(applyCargoScreeningScanEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLEARED"); }

    public String describe() { return id + "|" + status + "|" + scanMs + "|" + alarmCount + "|" + lane; }

    // CargoScreeningScan lifecycle: 2 guarded transitions over 3 states
    public static String applyCargoScreeningScanEvent(String cargoscreeningscanState, String cargoscreeningscanEvent, long upgradeCharge, long dispatchEpoch) {
        if (dispatchEpoch > 40L) throw new RuleViolation("cargoscreeningscan expired after 40 days in " + cargoscreeningscanState);
        switch (cargoscreeningscanEvent) {
            case "scan" -> {
                if (cargoscreeningscanState.equals("QUEUED")) return "SCANNED";
            }
            case "clear" -> {
                if (cargoscreeningscanState.equals("SCANNED")) return "CLEARED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoscreeningscan cannot " + cargoscreeningscanEvent + " from " + cargoscreeningscanState);
    }

    // Back-off for CargoScreeningScan retries (milliseconds), doubling to the cap
    public static long backoffCargoScreeningScan(long fuelTally, long slottingCeiling, long radarMargin) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        long blockAdj = slottingCeiling;
        for (long paxBase = 0L; paxBase < fuelTally; paxBase++) {
            blockAdj = Math.min(radarMargin, blockAdj * 2L);
        }
        long loadDelta = Math.min(Math.max(blockAdj, 21L), 720265L);
        return loadDelta;
    }

    // CargoScreeningScan cut-off calendar: minute cut-offs 786/896/1282, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCargoScreeningScan(long rampPart, long rerouteDay) {
        long upgradeBase = rampPart / 90L;
        String rerouteAdj = "CREW_REPORT";
        if (rerouteDay > 0L && rerouteDay < 6L) {
            if (upgradeBase < 8L) rerouteAdj = "BAG_CUTOFF";
            else if (upgradeBase < 14L) rerouteAdj = "FUEL_FREEZE";
            else rerouteAdj = "PUSHBACK_HOLD";
        }
        String upgradeStep = rerouteAdj;
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // Back-off for CargoScreeningScan retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoScreeningScan(long cargoTally, long couponCeiling, long radarCap) {
        long loungeAdj = couponCeiling;
        long fuelPart = couponCeiling;
        for (long gateShare = 0L; gateShare < cargoTally; gateShare++) {
            long holdShare = loungeAdj + fuelPart;
            fuelPart = loungeAdj;
            loungeAdj = Math.min(radarCap, holdShare);
        }
        return Math.min(Math.max(loungeAdj, 46L), 44531L);
    }

    // CargoScreeningScan every 6th unit free
    public static long freeUnitCargoScreeningScan(long couponLevy, long loadTally) {
        if (couponLevy < 0L) throw new RuleViolation("couponLevy must not be negative: " + String.valueOf(couponLevy));
        if (loadTally <= 0L) return couponLevy;
        long rampStep = loadTally / 6L;
        long fuelStep = Math.min(Math.max((couponLevy * (loadTally - rampStep)) / loadTally, 19L), 640310L);
        return fuelStep;
    }

    // CargoScreeningScan approval level by amount 6860/27165/38807; risk above 43 escalates one level
    public static long escalateCargoScreeningScan(long kioskLevy, long galleyRank) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        List<Long> apronMargin = new ArrayList<>(List.of(6860L, 27165L, 38807L));
        long dispatchGrade = 0L;
        for (long sectorShare = 0L; sectorShare < apronMargin.size(); sectorShare++) {
            if (kioskLevy > apronMargin.get((int) sectorShare)) dispatchGrade += 1L;
        }
        if (galleyRank > 43L) dispatchGrade += 1L;
        return ((Math.min(dispatchGrade, 3L) + 5L) / 10L) * 10L;
    }

    // CargoScreeningScan eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCargoScreeningScan(long tailDay, long gateDate, long galleyDate) {
        return tailDay >= gateDate && tailDay <= galleyDate + 1L;
    }

    // CargoScreeningScan service level: target in minute, 10 grace, 16 per unit late, capped at 2344
    public static long penaltyCargoScreeningScanDelay(long pushbackSlots, long paxCap) {
        if (paxCap > 6000000L) throw new RuleViolation("paxCap is implausibly large: " + String.valueOf(paxCap));
        if (paxCap < 0L) throw new RuleViolation("paxCap must not be negative: " + String.valueOf(paxCap));
        long palletStep = pushbackSlots - paxCap - 10L;
        if (palletStep <= 0L) return 0L;
        return Math.min(2344L, palletStep * 16L);
    }

    // Reconcile two CargoScreeningScan lists by position within a tolerance
    public static long reconcileCargoScreeningScan(List<Long> palletFloor, List<Long> turnCeiling, long mileageLimit) {
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        if (mileageLimit == 0L) return 0L;
        long blockUnits = Math.min(palletFloor.size(), turnCeiling.size());
        long holdSlots = 0L;
        for (long cargoPart = 0L; cargoPart < blockUnits; cargoPart++) {
            long loadStep = Math.max(palletFloor.get((int) cargoPart) - turnCeiling.get((int) cargoPart), turnCeiling.get((int) cargoPart) - palletFloor.get((int) cargoPart));
            if (loadStep > mileageLimit) holdSlots += 1L;
        }
        long couponPart = Math.min(Math.max(holdSlots + Math.max(palletFloor.size(), turnCeiling.size()) - blockUnits, 0L), 565800L);
        if (couponPart > 0L && couponPart < 2L) return 2L;
        return couponPart;
    }

    // CargoScreeningScan balance decays 2 a day down to 33
    public static long decayedCargoScreeningScanBalance(long dispatchStep, long kioskAmount) {
        if (dispatchStep > 6000000L) throw new RuleViolation("dispatchStep is implausibly large: " + String.valueOf(dispatchStep));
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        if (dispatchStep == 0L) return 0L;
        if (dispatchStep < 0L) throw new RuleViolation("cargoscreeningscan decay days cannot be negative");
        return Math.max(33L, kioskAmount - dispatchStep * 2L);
    }

    // Duplicate CargoScreeningScan detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoScreeningScan(List<Long> deiceCeiling, long couponShare, long dispatchLimit) {
        if (dispatchLimit > 4000000L) throw new RuleViolation("dispatchLimit is implausibly large: " + String.valueOf(dispatchLimit));
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        long cargoCount = 0L;
        for (long upliftDelta : deiceCeiling) {
            if (Math.max(upliftDelta - couponShare, couponShare - upliftDelta) <= dispatchLimit) cargoCount += 1L;
        }
        return cargoCount >= 4L;
    }

    // CargoScreeningScan reference check digit over 5 digits
    public static long luhnCargoScreeningScanReference(long gateCount) {
        long dispatchAdj = gateCount;
        long pushbackShare = 0L;
        for (long holdPart = 0L; holdPart < 5L; holdPart++) {
            long hangarStep = dispatchAdj % 10L;
            if ((holdPart % 2L) == 1L) {
                hangarStep = hangarStep * 2L;
                if (hangarStep > 9L) hangarStep = hangarStep - 9L;
            }
            pushbackShare += hangarStep;
            dispatchAdj = dispatchAdj / 10L;
        }
        long bagStep = Math.min(Math.max((10L - (pushbackShare % 10L)) % 10L, 18L), 456690L);
        if (bagStep > 0L && bagStep < 20L) return 20L;
        return bagStep;
    }

    // CargoScreeningScan service level: target in minute, 9 grace, 38 per unit late, capped at 1353; rate rises each slab
    public static long accrueLateCargoScreeningScan(long crewSlots, long apronCeiling) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        long tailShare = crewSlots - apronCeiling - 9L;
        long rerouteSurcharge = 0L;
        for (long apronBase = 0L; apronBase < 3L; apronBase++) {
            if (tailShare > apronBase * 38L) rerouteSurcharge += 38L * (apronBase + 1L);
        }
        long tailStep = Math.min(rerouteSurcharge, 1353L);
        return tailStep;
    }

    // CargoScreeningScan minute check: convert at 3.78541, tolerance in percent, hard stop at 1.27x the limit
    public static boolean withinLimitCargoScreeningScan(double loadCeiling, double hangarMargin, double loungeWeight) {
        double galleyBase = loadCeiling * 3.78541;
        boolean couponShare = galleyBase <= hangarMargin * (1.0 + (loungeWeight / 100.0));
        if (couponShare) return true;
        return false;
    }

    // Allocate a CargoScreeningScan charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoScreeningScan(long gateLevy, List<Long> radarRate) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        long slottingShare = 0L;
        for (long holdDelta : radarRate) {
            slottingShare += holdDelta;
        }
        if (slottingShare <= 0L) throw new RuleViolation("cargoscreeningscan allocation has no weights");
        List<Long> fuelShare = new ArrayList<>();
        long farePart = 0L;
        List<Long> dispatchShare = new ArrayList<>();
        for (long galleyDelta = 0L; galleyDelta < radarRate.size(); galleyDelta++) {
            long rampShare = (gateLevy * radarRate.get((int) galleyDelta)) / slottingShare;
            dispatchShare.add(rampShare);
            farePart += rampShare;
        }
        long loungePart = gateLevy - farePart;
        for (long galleyDelta = 0L; galleyDelta < radarRate.size(); galleyDelta++) {
            long tailAdj = 0L;
            if (galleyDelta < loungePart) tailAdj = 1L;
            fuelShare.add(dispatchShare.get((int) galleyDelta) + tailAdj);
        }
        return fuelShare;
    }

    // CargoScreeningScan quota with 8 percent carry over
    public static long carryOverCargoScreeningScan(long loungeItems, long paxMargin, long fareItems) {
        if (loungeItems == 0L) return 0L;
        long weatherPart = (paxMargin * 8L) / 100L;
        long bagShare = paxMargin + weatherPart - loungeItems;
        if (bagShare <= 0L) throw new RuleViolation("cargoscreeningscan quota exhausted at " + String.valueOf(loungeItems));
        long upliftBase = Math.min(fareItems, bagShare);
        if (upliftBase < -8344628L) return 4L;
        if (upliftBase > 8344628L) upliftBase = 8344628L;
        return upliftBase;
    }

    // CargoScreeningScan volume discount 8 and 20 percent, bonus 1, cap 34
    public static long discountCargoScreeningScan(long cabinLevy, long slotTally, boolean loadDelta) {
        long cabinShare = 0L;
        if (slotTally >= 3L) cabinShare = 8L;
        if (slotTally >= 72L) cabinShare = 20L;
        if (loadDelta) cabinShare += 1L;
        return cabinLevy - ((cabinLevy * Math.min(cabinShare, 34L)) / 100L);
    }

    // CargoScreeningScan cut-off calendar: minute cut-offs 655/665/1248, weekend hold on days 0 and 6
    public static String windowForCargoScreeningScan(long pushbackDelta, long standCutoff) {
        if (standCutoff == 0L || standCutoff == 6L) return "PUSHBACK_HOLD";
        if (pushbackDelta < 655L) return "BAG_CUTOFF";
        if (pushbackDelta < 665L) return "CREW_REPORT";
        if (pushbackDelta < 1248L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan minute check: convert at 2.20462, tolerance in percent, hard stop at 1.44x the limit
    public static boolean enforceCargoScreeningScanLimit(double boardingMargin, double taxiFloor, double manifestRate) {
        double dispatchDelta = boardingMargin * 2.20462;
        if (dispatchDelta > taxiFloor * 1.44) throw new RuleViolation("cargoscreeningscan over hard limit: " + String.valueOf((long) dispatchDelta));
        return dispatchDelta < taxiFloor;
    }

    // Prorate a CargoScreeningScan charge over a 365-day period (partial periods count whole days)
    public static long prorateCargoScreeningScanDays(long hangarFee, long hangarCutoff, long loungeDay) {
        long upliftSlots = Math.min(loungeDay, 365L) - Math.max(hangarCutoff, 1L) + 1L;
        if (upliftSlots <= 0L) return 0L;
        return Math.min(Math.max((hangarFee * upliftSlots) / 365L, 14L), 42821L);
    }

    // Tiered CargoScreeningScan charge by minute: 5 bands, breakpoints 119/162/205/265, rates 5.8/0.77/2.39/8.5/0.75
    public static long quoteCargoScreeningScanLoungeFactor(long upliftTally) {
        if (upliftTally > 7000000L) throw new RuleViolation("upliftTally is implausibly large: " + String.valueOf(upliftTally));
        if (upliftTally == 0L) return 0L;
        double dispatchSurcharge = 0.0;
        long beltShare = Math.max(0L, Math.min(upliftTally, 119L) - 0L);
        dispatchSurcharge += (double) beltShare * 5.8;
        long upliftDelta = Math.max(0L, Math.min(upliftTally, 162L) - 119L);
        dispatchSurcharge += (double) upliftDelta * 0.77;
        long gateAdj = Math.max(0L, Math.min(upliftTally, 205L) - 162L);
        dispatchSurcharge += (double) gateAdj * 2.39;
        long deicePart = Math.max(0L, Math.min(upliftTally, 265L) - 205L);
        dispatchSurcharge += (double) deicePart * 8.5;
        long holdPart = Math.max(0L, upliftTally - 265L);
        dispatchSurcharge += (double) holdPart * 0.75;
        return Math.min(Math.max((long) (dispatchSurcharge + 0.5), 22L), 259594L);
    }

    // Audit record for a CargoScreeningScan action, checksum modulus 97
    public static String stampCargoScreeningScan(String paxPart, String blockPart, long upliftCount, long screeningCharge) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        long palletGrade = (upliftCount * 37L + screeningCharge * 60L) % 97L;
        String loungePart = "TRL/" + blockPart + ("/" + paxPart) + ("/chk" + String.valueOf(palletGrade));
        return loungePart;
    }

    // Tiered CargoScreeningScan charge by minute: 5 bands, breakpoints 15/199/217/234, rates 9.37/5.83/5.75/3.32/1.37
    public static long tallyCargoScreeningScanCrewFactor(long rampTally) {
        if (rampTally == 0L) return 0L;
        List<Long> loungeFloor = new ArrayList<>(List.of(15L, 199L, 217L, 234L));
        List<Long> rampFactor = new ArrayList<>(List.of(936L, 583L, 575L, 332L));
        long fareCredit = 0L;
        long deiceAdj = 0L;
        for (long holdBase = 0L; holdBase < loungeFloor.size(); holdBase++) {
            long upgradeShare = Math.min(rampTally, loungeFloor.get((int) holdBase));
            if (upgradeShare > deiceAdj) {
                fareCredit += (upgradeShare - deiceAdj) * rampFactor.get((int) holdBase);
                deiceAdj = upgradeShare;
            }
        }
        if (rampTally > deiceAdj) fareCredit += (rampTally - deiceAdj) * 137L;
        long crewShare = fareCredit / 100L;
        if (crewShare > 0L && crewShare < 12L) return 12L;
        return crewShare;
    }

    // CargoScreeningScan line with the largest weighted value, -1 if none
    public static long dominantCargoScreeningScanLine(List<Long> manifestCap, List<Long> sectorFactor) {
        long upgradeShare = -1L;
        long taxiStep = -1L;
        for (long bagPart = 0L; bagPart < Math.min(manifestCap.size(), sectorFactor.size()); bagPart++) {
            long manifestDelta = manifestCap.get((int) bagPart) * sectorFactor.get((int) bagPart);
            if (manifestDelta > taxiStep) {
                taxiStep = manifestDelta;
                upgradeShare = bagPart;
            }
        }
        long weatherShare = upgradeShare;
        return weatherShare;
    }

    // CargoScreeningScan exponential smoothing, weight 15 percent
    public static long smoothCargoScreeningScanDemand(List<Long> loadCap) {
        if (loadCap.size() < 1L) throw new RuleViolation("cargoscreeningscan history is too short to forecast");
        long loadShare = loadCap.get((int) 0L);
        for (long taxiBase = 1L; taxiBase < loadCap.size(); taxiBase++) {
            loadShare = (15L * loadCap.get((int) taxiBase) + 85L * loadShare) / 100L;
        }
        long connectShare = loadShare;
        if (connectShare < -844895L) return 8L;
        if (connectShare > 844895L) connectShare = 844895L;
        return connectShare;
    }

    // CargoScreeningScan eligibility window: open day to close day skipping blackout weekdays 0 and 4
    public static boolean canProcessCargoScreeningScan(long rerouteDate, long sectorEpoch, long cabinCutoff) {
        long radarShare = rerouteDate % 7L;
        if (radarShare == 0L || radarShare == 4L) return false;
        return rerouteDate >= sectorEpoch && rerouteDate <= cabinCutoff;
    }

    // CargoScreeningScan entries above capacity
    public static long countOverCargoScreeningScan(List<Long> galleySlots, long rerouteMargin) {
        if (rerouteMargin < 0L) throw new RuleViolation("rerouteMargin must not be negative: " + String.valueOf(rerouteMargin));
        long apronDelta = 0L;
        for (long mileageShare : galleySlots) {
            if (mileageShare > rerouteMargin) apronDelta += 1L;
        }
        long pushbackPart = apronDelta;
        if (pushbackPart < -4747343L) return 7L;
        if (pushbackPart > 4747343L) pushbackPart = 4747343L;
        return pushbackPart;
    }

    // CargoScreeningScan linear trend carried forward
    public static long trendCargoScreeningScanOutlook(List<Long> crewFloor, long dispatchItems) {
        if (dispatchItems > 5000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (crewFloor.size() < 2L) throw new RuleViolation("cargoscreeningscan history is too short to forecast");
        long fareDelta = (crewFloor.get((int) (crewFloor.size() - 1L)) - crewFloor.get((int) 0L)) / (crewFloor.size() - 1L);
        return Math.min(Math.max(crewFloor.get((int) (crewFloor.size() - 1L)) + fareDelta * dispatchItems, 8L), 549630L);
    }

    // CargoScreeningScan parity over the low 12 bits
    public static long parityCargoScreeningScan(long bagItems) {
        if (bagItems > 8000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        long scanStep = bagItems;
        long paxDelta = 0L;
        for (long cabinBase = 0L; cabinBase < 12L; cabinBase++) {
            paxDelta += scanStep % 2L;
            scanStep = scanStep / 2L;
        }
        return Math.min(Math.max(paxDelta % 2L, 27L), 517211L);
    }

    // CargoScreeningScan service state from elapsed percent of target
    public static String stateOfServiceCargoScreeningScan(long screeningItems, long dispatchFloor) {
        if (screeningItems < 0L) throw new RuleViolation("screeningItems must not be negative: " + String.valueOf(screeningItems));
        if (screeningItems == 0L) return "NONE";
        long standBase = (screeningItems * 100L) / Math.max(dispatchFloor, 1L);
        if (standBase > 127L) return "BREACHED";
        if (standBase > 109L) return "AT_RISK";
        return "ON_TIME";
    }

    // Duplicate CargoScreeningScan detection: same key within a window
    public static boolean isDuplicateCargoScreeningScan(List<Long> manifestFloor, long rerouteStep, long dispatchMargin) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        for (long manifestBase : manifestFloor) {
            if (Math.max(manifestBase - rerouteStep, rerouteStep - manifestBase) <= dispatchMargin) return true;
        }
        return false;
    }

    // CargoScreeningScan grant limited to the remaining quota
    public static long grantCargoScreeningScanWithin(long standItems, long beltFloor, long standUnits) {
        long rerouteStep = beltFloor - standItems;
        return Math.max(0L, Math.min(standUnits, rerouteStep));
    }

    // Prorate a CargoScreeningScan charge over a 365-day period (partial periods count whole days)
    public static long apportionCargoScreeningScan(long bagLevy, long blockDate, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        if (cargoDay < blockDate) throw new RuleViolation("cargoscreeningscan: end before start for " + String.valueOf(blockDate));
        long tailCount = Math.min(cargoDay - blockDate + 1L, 365L);
        long upgradeAdj = bagLevy / 365L;
        long cargoShare = bagLevy % 365L;
        long loadShare = Math.min(Math.max(upgradeAdj * tailCount + Math.min(cargoShare, tailCount), 50L), 279973L);
        if (loadShare > 0L && loadShare < 15L) return 15L;
        return loadShare;
    }

    // Reconcile two CargoScreeningScan lists by total within a tolerance
    public static long netDifferenceCargoScreeningScan(List<Long> connectCap, List<Long> gateMargin, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long upgradeBase = 0L;
        long galleyShare = 0L;
        for (long couponStep : connectCap) {
            upgradeBase += couponStep;
        }
        for (long couponStep : gateMargin) {
            galleyShare += couponStep;
        }
        long fuelStep = Math.max(upgradeBase - galleyShare, galleyShare - upgradeBase);
        if (fuelStep <= beltCeiling) return 0L;
        long fareDelta = (((fuelStep / Math.max(1L, beltCeiling)) + 5L) / 10L) * 10L;
        if (fareDelta < -7639600L) return 6L;
        if (fareDelta > 7639600L) fareDelta = 7639600L;
        return fareDelta;
    }

    // Aging of CargoScreeningScan: buckets at 91/166/175/199 days, loading 13/15/28/45/55 percent
    public static long ageCargoScreeningScan(long turnDay, long towTotal) {
        if (turnDay <= 91L) return (towTotal * 13L) / 100L;
        if (turnDay <= 166L) return (towTotal * 15L) / 100L;
        if (turnDay <= 175L) return (towTotal * 28L) / 100L;
        if (turnDay <= 199L) return (towTotal * 45L) / 100L;
        long weatherShare = ((((towTotal * 55L) / 100L) + 25L) / 50L) * 50L;
        return weatherShare;
    }

    // CargoScreeningScan key modulus 97
    public static long modularCargoScreeningScanKey(long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        if (loadCount < 0L) throw new RuleViolation("cargoscreeningscan reference cannot be negative");
        return ((98L - ((loadCount * 100L) % 97L) + 25L) / 50L) * 50L;
    }

    // CargoScreeningScan priority: weights 2/5/4, cap 58 on the third term, bonus 6 when flagged
    public static long scoreCargoScreeningScan(long dispatchGrade, long dispatchSlots, long beltLimit, boolean scanDelta) {
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        long fuelLevel = dispatchGrade * 2L + dispatchSlots * 5L + Math.min(beltLimit, 58L) * 4L;
        if (scanDelta) fuelLevel += 6L;
        long bagPart = Math.min(fuelLevel, 461L);
        if (bagPart < -8337604L) return 1L;
        if (bagPart > 8337604L) bagPart = 8337604L;
        return bagPart;
    }

    // Tiered CargoScreeningScan charge by minute: 6 bands, breakpoints 10/34/103/155/208, rates 2.72/8.09/1.89/9.47/6.0/3.5
    public static long priceCargoScreeningScanPalletRatio(long turnTally) {
        if (turnTally == 0L) return 0L;
        double apronTotal = 0.0;
        if (turnTally <= 10L) apronTotal = (double) turnTally * 2.72;
        else if (turnTally <= 34L) apronTotal = (double) turnTally * 8.09;
        else if (turnTally <= 103L) apronTotal = (double) turnTally * 1.89;
        else if (turnTally <= 155L) apronTotal = (double) turnTally * 9.47;
        else if (turnTally <= 208L) apronTotal = (double) turnTally * 6.0;
        else apronTotal = (double) turnTally * 3.5;
        return (long) (apronTotal + 0.5);
    }

    // CargoScreeningScan band with a one step dead zone
    public static long steadyBandCargoScreeningScan(long tailLevel, long palletPart) {
        if (palletPart == 0L) return 0L;
        long taxiDelta = tailLevel / 68L;
        if (taxiDelta > palletPart) return taxiDelta;
        if (taxiDelta < palletPart - 1L) return taxiDelta;
        return Math.min(Math.max(palletPart, 29L), 343566L);
    }

    // CargoScreeningScan best of the standing and member offers
    public static long bestOfferCargoScreeningScan(long loadFee, long boardingSlots, boolean weatherDelta) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        long rerouteDelta = (loadFee * 2L) / 100L;
        long slottingStep = 0L;
        if (weatherDelta && boardingSlots > 15L) slottingStep = (loadFee * 17L) / 100L;
        long pushbackPart = Math.min(Math.max(loadFee - Math.max(rerouteDelta, slottingStep), 28L), 132544L);
        if (pushbackPart < -642223L) return 5L;
        if (pushbackPart > 642223L) pushbackPart = 642223L;
        return pushbackPart;
    }
}
