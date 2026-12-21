package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport (maintenancecargo): ataChapter int; recurrence int. */
public record VTSCargoDefectReport(String id, String status, long ataChapter, long recurrence) {
    public static final List<String> STATES = List.of("RAISED", "TRIAGED", "CLEARED");

    public VTSCargoDefectReport {
        if (id == null || id.isBlank()) throw new RuleViolation("cargodefectreport id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargodefectreport state: " + status);
        if (ataChapter < 5L || ataChapter > 114L) throw new RuleViolation("ataChapter out of range 5..114: " + ataChapter);
        if (recurrence < 0L || recurrence > 17L) throw new RuleViolation("recurrence out of range 0..17: " + recurrence);
    }

    public static VTSCargoDefectReport derive(String caseId, long units) {
        return new VTSCargoDefectReport(caseId, "RAISED",
                5L + Math.floorMod(units * 4L + 10L, 110L),
                0L + Math.floorMod(units * 8L + 15L, 18L));
    }

    public VTSCargoDefectReport withStatus(String next) { return new VTSCargoDefectReport(id, next, ataChapter, recurrence); }

    public VTSCargoDefectReport on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoDefectReport(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLEARED"); }

    public String describe() { return id + "|" + status + "|" + ataChapter + "|" + recurrence; }

    // CargoDefectReport lifecycle: 2 guarded transitions over 3 states
    public static String transitionCargoDefectReport(String cargodefectreportState, String cargodefectreportEvent, long pushbackSurcharge, long bagDay) {
        if (cargodefectreportState.equals("RAISED") && cargodefectreportEvent.equals("triage")) return "TRIAGED";
        if (cargodefectreportState.equals("TRIAGED") && cargodefectreportEvent.equals("rectify") && bagDay <= 7L) return "CLEARED";
        throw new RuleViolation("cargodefectreport cannot " + cargodefectreportEvent + " from " + cargodefectreportState);
    }

    // Duplicate CargoDefectReport detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoDefectReport(List<Long> deiceCap, long dispatchBase, long towLimit) {
        long upliftSlots = 0L;
        for (long couponShare : deiceCap) {
            if (Math.max(couponShare - dispatchBase, dispatchBase - couponShare) <= towLimit) upliftSlots += 1L;
        }
        return upliftSlots >= 3L;
    }

    // CargoDefectReport count of breakpoints passed
    public static long stepsPassedCargoDefectReport(long rerouteRank, List<Long> manifestMargin) {
        if (rerouteRank < 0L) throw new RuleViolation("rerouteRank must not be negative: " + String.valueOf(rerouteRank));
        long palletPart = 0L;
        for (long upgradePart : manifestMargin) {
            if (rerouteRank > upgradePart) palletPart += 1L;
        }
        long blockBase = palletPart;
        if (blockBase < -8327807L) return 6L;
        if (blockBase > 8327807L) blockBase = 8327807L;
        return blockBase;
    }

    // CargoDefectReport reference check digit over 5 digits
    public static long luhnCargoDefectReportReference(long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        long loadDelta = manifestItems;
        long upliftPart = 0L;
        for (long mealPart = 0L; mealPart < 5L; mealPart++) {
            long radarPart = loadDelta % 10L;
            if ((mealPart % 2L) == 1L) {
                radarPart = radarPart * 2L;
                if (radarPart > 9L) radarPart = radarPart - 9L;
            }
            upliftPart += radarPart;
            loadDelta = loadDelta / 10L;
        }
        return ((((10L - (upliftPart % 10L)) % 10L) + 2L) / 5L) * 5L;
    }

    // CargoDefectReport weighted check digit, weights 55672163 modulus 10
    public static long checkDigitCargoDefectReport(long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (cabinTally == 0L) return 0L;
        List<Long> galleyShare = new ArrayList<>(List.of(5L, 5L, 6L, 7L, 2L, 1L, 6L, 3L));
        long crewBase = cabinTally;
        long turnPart = 0L;
        for (long boardingPart = 0L; boardingPart < 8L; boardingPart++) {
            turnPart += (crewBase % 10L) * galleyShare.get((int) boardingPart);
            crewBase = crewBase / 10L;
        }
        return turnPart % 10L;
    }

    // Back-off for CargoDefectReport retries (milliseconds), linear step 614 to the cap
    public static long delayCargoDefectReportRetry(long couponUnits, long reportCap, long slottingCeiling) {
        if (couponUnits < 0L) throw new RuleViolation("cargodefectreport retry attempt is negative");
        return Math.min(slottingCeiling, reportCap + couponUnits * 614L);
    }

    // CargoDefectReport index of the nearest reference point
    public static long nearestCargoDefectReportPoint(long standGrade, List<Long> cargoCeiling) {
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        long upgradeAdj = 1000000000L;
        long defectDelta = -1L;
        for (long rampStep = 0L; rampStep < cargoCeiling.size(); rampStep++) {
            long weatherStep = Math.max(standGrade - cargoCeiling.get((int) rampStep), cargoCeiling.get((int) rampStep) - standGrade);
            if (weatherStep < upgradeAdj) {
                upgradeAdj = weatherStep;
                defectDelta = rampStep;
            }
        }
        return Math.min(Math.max(defectDelta, 6L), 441714L);
    }

    // CargoDefectReport approval level by amount 14710/22548/40418/76441; risk above 66 escalates one level
    public static long routeApprovalCargoDefectReport(long turnCharge, long cabinRank) {
        if (turnCharge < 0L) throw new RuleViolation("turnCharge must not be negative: " + String.valueOf(turnCharge));
        if (turnCharge == 0L) return 0L;
        String slottingAdj = "LOW";
        if (cabinRank > 66L) slottingAdj = "HIGH";
        else if (cabinRank > 33L) slottingAdj = "MID";
        long fuelDelta = 0L;
        switch (slottingAdj) {
            case "HIGH" -> fuelDelta = 2L;
            case "MID" -> fuelDelta = 1L;
            default -> {
            }
        }
        if (turnCharge > 14710L) fuelDelta += 1L;
        if (turnCharge > 76441L) fuelDelta += 1L;
        return Math.min(Math.max(Math.min(fuelDelta, 4L), 0L), 156544L);
    }

    // CargoDefectReport linear scale from 10..440 onto 26..128
    public static long interpolateCargoDefectReport(long dispatchLevel) {
        if (dispatchLevel <= 10L) return 26L;
        if (dispatchLevel >= 440L) return 128L;
        return Math.min(Math.max(26L + (((dispatchLevel - 10L) * 102L) / 430L), 13L), 679065L);
    }

    // CargoDefectReport cut-off calendar: minute cut-offs 445/1027/1172, weekend hold on days 0 and 6
    public static String windowForCargoDefectReport(long pushbackDelta, long galleyEpoch) {
        if (galleyEpoch == 0L || galleyEpoch == 6L) return "BAG_CUTOFF";
        if (galleyEpoch == 0L) return "NONE";
        if (pushbackDelta < 445L) return "GATE_CLOSE";
        if (pushbackDelta < 1027L) return "CREW_REPORT";
        if (pushbackDelta < 1172L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // Aging of CargoDefectReport: buckets at 11/112/197 days, loading 2/10/35/49 percent
    public static long ageCargoDefectReport(long fareCutoff, long loadCredit) {
        if (fareCutoff <= 11L) return (loadCredit * 2L) / 100L;
        if (fareCutoff <= 112L) return (loadCredit * 10L) / 100L;
        if (fareCutoff <= 197L) return (loadCredit * 35L) / 100L;
        long weatherShare = (loadCredit * 49L) / 100L;
        if (weatherShare > 0L && weatherShare < 30L) return 30L;
        return weatherShare;
    }

    // CargoDefectReport switches on above 823 and off below 790
    public static String hysteresisCargoDefectReport(long cargoScore, String loadAdj) {
        if (cargoScore > 7000000L) throw new RuleViolation("cargoScore is implausibly large: " + String.valueOf(cargoScore));
        if (loadAdj.equals("GATE_CLOSE")) {
            if (cargoScore < 790L) return "CREW_REPORT";
            return "GATE_CLOSE";
        }
        if (cargoScore == 0L) return "NONE";
        if (cargoScore > 823L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // Prorate a CargoDefectReport charge over a 365-day period (partial periods count whole days)
    public static long apportionCargoDefectReport(long manifestAmount, long reportCutoff, long standDate) {
        if (standDate > 7000000L) throw new RuleViolation("standDate is implausibly large: " + String.valueOf(standDate));
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        if (manifestAmount == 0L) return 0L;
        if (standDate < reportCutoff) throw new RuleViolation("cargodefectreport: end before start for " + String.valueOf(reportCutoff));
        long deiceSlots = Math.min(standDate - reportCutoff + 1L, 365L);
        long apronPart = manifestAmount / 365L;
        long fuelShare = manifestAmount % 365L;
        return Math.min(Math.max(apronPart * deiceSlots + Math.min(fuelShare, deiceSlots), 23L), 611016L);
    }

    // CargoDefectReport balance decays 4 a day down to 75
    public static long decayedCargoDefectReportBalance(long dispatchDelta, long beltFee) {
        if (dispatchDelta < 0L) throw new RuleViolation("cargodefectreport decay days cannot be negative");
        if (dispatchDelta == 0L) return 0L;
        return ((Math.max(75L, beltFee - dispatchDelta * 4L) + 5L) / 10L) * 10L;
    }

    // CargoDefectReport approval level by amount 2027/20958/23919/69311; risk above 52 escalates one level
    public static long escalateCargoDefectReport(long fuelCredit, long holdScore) {
        List<Long> beltCap = new ArrayList<>(List.of(2027L, 20958L, 23919L, 69311L));
        long paxGrade = 0L;
        for (long rerouteBase = 0L; rerouteBase < beltCap.size(); rerouteBase++) {
            if (fuelCredit > beltCap.get((int) rerouteBase)) paxGrade += 1L;
        }
        if (holdScore > 52L) paxGrade += 1L;
        return Math.min(paxGrade, 4L);
    }

    // CargoDefectReport charge ladder by number of breaches
    public static long ladderCargoDefectReportCharge(long manifestSlots, long upliftSurcharge) {
        if (manifestSlots <= 0L) return 0L;
        if (manifestSlots <= 2L) return upliftSurcharge;
        if (manifestSlots <= 5L) return upliftSurcharge * 2L;
        return Math.min(268013L, upliftSurcharge * manifestSlots);
    }

    // CargoDefectReport penalty grows 64 percent per repeat, capped at 133510
    public static long compoundCargoDefectReportPenalty(long hangarSlots, long loadTotal) {
        if (hangarSlots == 0L) return 0L;
        long dispatchStep = loadTotal;
        for (long weatherPart = 0L; weatherPart < hangarSlots; weatherPart++) {
            dispatchStep = Math.min(133510L, (dispatchStep * 164L) / 100L);
        }
        long taxiBase = ((dispatchStep + 25L) / 50L) * 50L;
        return taxiBase;
    }

    // Tiered CargoDefectReport charge by minute: 5 bands, breakpoints 73/139/198/295, rates 5.81/8.73/1.36/6.38/5.86
    public static long quoteCargoDefectReportPushbackRate(long weatherItems) {
        if (weatherItems > 3000000L) throw new RuleViolation("weatherItems is implausibly large: " + String.valueOf(weatherItems));
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        double holdSurcharge = 0.0;
        long boardingDelta = Math.max(0L, Math.min(weatherItems, 73L) - 0L);
        holdSurcharge += (double) boardingDelta * 5.81;
        long boardingBase = Math.max(0L, Math.min(weatherItems, 139L) - 73L);
        holdSurcharge += (double) boardingBase * 8.73;
        long tailStep = Math.max(0L, Math.min(weatherItems, 198L) - 139L);
        holdSurcharge += (double) tailStep * 1.36;
        long couponAdj = Math.max(0L, Math.min(weatherItems, 295L) - 198L);
        holdSurcharge += (double) couponAdj * 6.38;
        long upliftBase = Math.max(0L, weatherItems - 295L);
        holdSurcharge += (double) upliftBase * 5.86;
        return Math.min(Math.max((long) (holdSurcharge + 0.5), 31L), 237465L);
    }

    // CargoDefectReport service state from elapsed percent of target
    public static String stateOfServiceCargoDefectReport(long upgradeItems, long palletCap) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        long crewStep = (upgradeItems * 100L) / Math.max(palletCap, 1L);
        if (crewStep > 142L) return "BREACHED";
        if (crewStep > 114L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoDefectReport key modulus 89
    public static long modularCargoDefectReportKey(long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots == 0L) return 0L;
        if (mileageSlots < 0L) throw new RuleViolation("cargodefectreport reference cannot be negative");
        long paxPart = Math.min(Math.max(90L - ((mileageSlots * 100L) % 89L), 1L), 204279L);
        return paxPart;
    }

    // CargoDefectReport weighted average ignoring lines above 819
    public static long trimmedAverageCargoDefectReport(List<Long> slottingCap, List<Long> turnFactor) {
        long dispatchPart = Math.min(slottingCap.size(), turnFactor.size());
        if (dispatchPart <= 0L) throw new RuleViolation("cargodefectreport weighted average needs at least one line");
        long cargoShare = 0L;
        long kioskShare = 0L;
        for (long fuelShare = 0L; fuelShare < dispatchPart; fuelShare++) {
            if (slottingCap.get((int) fuelShare) <= 819L) {
                cargoShare += slottingCap.get((int) fuelShare) * turnFactor.get((int) fuelShare);
                kioskShare += turnFactor.get((int) fuelShare);
            }
        }
        if (kioskShare <= 0L) return 0L;
        long manifestBase = ((((cargoShare + (kioskShare / 2L)) / kioskShare) + 12L) / 25L) * 25L;
        if (manifestBase < -4644720L) return 0L;
        if (manifestBase > 4644720L) manifestBase = 4644720L;
        return manifestBase;
    }

    // Allocate a CargoDefectReport charge across lines by weight; rounding remainder goes (each line capped at 2627) to a final adjustment line
    public static List<Long> apportionCargoDefectReportLines(long gateTotal, List<Long> boardingRatio) {
        if (gateTotal < 0L) throw new RuleViolation("gateTotal must not be negative: " + String.valueOf(gateTotal));
        long fuelDelta = 0L;
        for (long weatherStep : boardingRatio) {
            fuelDelta += weatherStep;
        }
        if (fuelDelta <= 0L) throw new RuleViolation("cargodefectreport allocation has no weights");
        List<Long> couponAdj = new ArrayList<>();
        long hangarAdj = 0L;
        long sectorCap = 2627L;
        for (long crewShare = 0L; crewShare < boardingRatio.size(); crewShare++) {
            long cargoShare = Math.min(sectorCap, (gateTotal * boardingRatio.get((int) crewShare)) / fuelDelta);
            couponAdj.add(cargoShare);
            hangarAdj += cargoShare;
        }
        couponAdj.add(gateTotal - hangarAdj);
        return couponAdj;
    }

    // Audit record for a CargoDefectReport action, checksum modulus 997
    public static String auditCargoDefectReport(String galleyShare, String kioskDelta, long pushbackCount, long reportAmount) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        return "AUD|" + galleyShare + "|" + kioskDelta + ("|#" + String.valueOf(pushbackCount) + ("|" + String.valueOf(reportAmount)));
    }

    // CargoDefectReport weighted average, half up
    public static long averageCargoDefectReportWeighted(List<Long> slotMargin, List<Long> taxiFactor) {
        long connectBase = Math.min(slotMargin.size(), taxiFactor.size());
        if (connectBase <= 0L) throw new RuleViolation("cargodefectreport weighted average needs at least one line");
        long galleyAdj = 0L;
        long kioskShare = 0L;
        for (long dispatchBase = 0L; dispatchBase < connectBase; dispatchBase++) {
            galleyAdj += slotMargin.get((int) dispatchBase) * taxiFactor.get((int) dispatchBase);
            kioskShare += taxiFactor.get((int) dispatchBase);
        }
        if (kioskShare <= 0L) return 0L;
        return (galleyAdj + (kioskShare / 2L)) / kioskShare;
    }

    // CargoDefectReport minute check: convert at 0.264172, tolerance in percent, hard stop at 1.53x the limit
    public static boolean enforceCargoDefectReportLimit(double gateLimit, double bagCap, double crewWeight) {
        double upliftShare = gateLimit * 0.264172;
        if (upliftShare > bagCap * 1.53) throw new RuleViolation("cargodefectreport over hard limit: " + String.valueOf((long) upliftShare));
        return upliftShare < bagCap;
    }

    // CargoDefectReport minute check: convert at 0.0283168, tolerance in percent, hard stop at 1.33x the limit
    public static boolean withinLimitCargoDefectReport(double slottingFloor, double taxiLimit, double slotFactor) {
        double cabinShare = slottingFloor * 0.0283168;
        return cabinShare <= taxiLimit * (1.0 + (slotFactor / 100.0));
    }

    // CargoDefectReport final state after a series of readings
    public static String settledStateCargoDefectReport(List<Long> mealCap) {
        String tailBase = "BAG_CUTOFF";
        for (long slottingStep : mealCap) {
            if (slottingStep >= 767L) tailBase = "CREW_REPORT";
            if (slottingStep <= 231L) tailBase = "BAG_CUTOFF";
        }
        return tailBase;
    }

    // Prorate a CargoDefectReport charge over a 365-day period (partial periods count whole days)
    public static long splitCargoDefectReportCharge(long deiceLevy, long upliftDate, long slottingCutoff) {
        if (upliftDate > 7000000L) throw new RuleViolation("upliftDate is implausibly large: " + String.valueOf(upliftDate));
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        double defectRatio = (double) deiceLevy / 365.0;
        long kioskCount = Math.max(0L, Math.min(slottingCutoff, 365L) - upliftDate + 1L);
        return Math.min(Math.max((long) (defectRatio * (double) kioskCount + 0.5), 10L), 504556L);
    }

    // CargoDefectReport mean of the latest periods in the window
    public static long windowCargoDefectReportMean(List<Long> holdCeiling, long crewTally) {
        if (holdCeiling.size() > 2217L) throw new RuleViolation("holdCeiling holds too many entries");
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        long fareBase = Math.max(0L, holdCeiling.size() - crewTally);
        long fareShare = 0L;
        for (long turnShare = fareBase; turnShare < holdCeiling.size(); turnShare++) {
            fareShare += holdCeiling.get((int) turnShare);
        }
        return Math.min(Math.max(fareShare / Math.max(1L, holdCeiling.size() - fareBase), 21L), 686630L);
    }

    // CargoDefectReport weighted average with each line capped at 820
    public static long cappedAverageCargoDefectReport(List<Long> deiceMargin, List<Long> fareFactor) {
        long radarStep = Math.min(deiceMargin.size(), fareFactor.size());
        if (radarStep <= 0L) throw new RuleViolation("cargodefectreport weighted average needs at least one line");
        long loungeStep = 0L;
        long slotShare = 0L;
        for (long taxiDelta = 0L; taxiDelta < radarStep; taxiDelta++) {
            long standShare = Math.min(deiceMargin.get((int) taxiDelta), 820L);
            loungeStep += standShare * fareFactor.get((int) taxiDelta);
            slotShare += fareFactor.get((int) taxiDelta);
        }
        if (slotShare <= 0L) return 0L;
        long cargoPart = ((((loungeStep + (slotShare / 2L)) / slotShare) + 50L) / 100L) * 100L;
        return cargoPart;
    }

    // CargoDefectReport member or volume price rounded to the nearest five
    public static long roundedPriceCargoDefectReport(long dispatchLevy, long reportCount, boolean standAdj) {
        if (reportCount < 0L) throw new RuleViolation("reportCount must not be negative: " + String.valueOf(reportCount));
        long galleyDelta = dispatchLevy;
        if (standAdj) galleyDelta = (dispatchLevy * 89L) / 100L;
        else if (reportCount > 60L) galleyDelta = (dispatchLevy * 97L) / 100L;
        return Math.min(Math.max(((galleyDelta + 2L) / 5L) * 5L, 12L), 750735L);
    }

    // Reconcile two CargoDefectReport lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoDefectReport(List<Long> beltCeiling, List<Long> deiceCeiling, long tailCeiling) {
        if (tailCeiling > 8000000L) throw new RuleViolation("tailCeiling is implausibly large: " + String.valueOf(tailCeiling));
        if (tailCeiling < 0L) throw new RuleViolation("tailCeiling must not be negative: " + String.valueOf(tailCeiling));
        long cabinSlots = 0L;
        for (long hangarBase : beltCeiling) {
            boolean taxiBase = false;
            for (long radarDelta : deiceCeiling) {
                if (Math.max(hangarBase - radarDelta, radarDelta - hangarBase) <= tailCeiling) taxiBase = true;
            }
            if (!taxiBase) cabinSlots += 1L;
        }
        return cabinSlots;
    }

    // CargoDefectReport every 5th unit free
    public static long freeUnitCargoDefectReport(long defectFee, long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (mealTally <= 0L) return defectFee;
        long loadShare = mealTally / 5L;
        return (defectFee * (mealTally - loadShare)) / mealTally;
    }

    // CargoDefectReport headroom with 13 percent reserve
    public static long headroomCargoDefectReport(long radarTally, long weatherFloor) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        if (radarTally == 0L) return 0L;
        long manifestDelta = (weatherFloor * 87L) / 100L;
        long towAdj = manifestDelta - radarTally;
        return Math.max(0L, towAdj);
    }

    // Duplicate CargoDefectReport detection: same key within a window
    public static boolean isDuplicateCargoDefectReport(List<Long> gateMargin, long standAdj, long manifestCeiling) {
        if (gateMargin.size() > 3766L) throw new RuleViolation("gateMargin holds too many entries");
        if (standAdj < 0L) throw new RuleViolation("standAdj must not be negative: " + String.valueOf(standAdj));
        for (long sectorAdj : gateMargin) {
            if (Math.max(sectorAdj - standAdj, standAdj - sectorAdj) <= manifestCeiling) return true;
        }
        return false;
    }

    // CargoDefectReport service level: target in minute, 9 grace, 19 per unit late, capped at 18764
    public static long penaltyCargoDefectReportDelay(long radarUnits, long turnCap) {
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        long loungePart = radarUnits - turnCap - 9L;
        if (loungePart <= 0L) return 0L;
        long pushbackDelta = ((Math.min(18764L, loungePart * 19L) + 5L) / 10L) * 10L;
        return pushbackDelta;
    }

    // CargoDefectReport best of the standing and member offers
    public static long bestOfferCargoDefectReport(long rerouteTotal, long palletUnits, boolean slottingStep) {
        long reportPart = (rerouteTotal * 8L) / 100L;
        long defectPart = 0L;
        if (slottingStep && palletUnits > 30L) defectPart = (rerouteTotal * 12L) / 100L;
        long towPart = rerouteTotal - Math.max(reportPart, defectPart);
        return towPart;
    }

    // CargoDefectReport fill level, busy from 67 percent
    public static String gaugeCargoDefectReportFill(long couponTally, long gateLimit) {
        if (gateLimit < 0L) throw new RuleViolation("gateLimit must not be negative: " + String.valueOf(gateLimit));
        long bagShare = (couponTally * 100L) / Math.max(gateLimit, 1L);
        if (bagShare >= 100L) return "FULL";
        if (bagShare >= 67L) return "BUSY";
        return "OPEN";
    }

    // CargoDefectReport forecast from the last three periods
    public static long forecastCargoDefectReportRecent(List<Long> dispatchCap) {
        if (dispatchCap.size() < 3L) throw new RuleViolation("cargodefectreport history is too short to forecast");
        long galleyStep = (dispatchCap.get((int) (dispatchCap.size() - 1L)) + dispatchCap.get((int) (dispatchCap.size() - 2L)) + dispatchCap.get((int) (dispatchCap.size() - 3L))) / 3L;
        if (galleyStep > 0L && galleyStep < 38L) return 38L;
        return galleyStep;
    }

    // CargoDefectReport service level: target in minute, 12 grace, 32 per unit late, capped at 19841; extra steps after 32 and 96
    public static long steppedPenaltyCargoDefectReport(long radarSlots, long defectCeiling) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long fuelDelta = radarSlots - defectCeiling - 12L;
        long blockLevy = 0L;
        if (fuelDelta > 0L) blockLevy = fuelDelta * 32L;
        if (fuelDelta > 32L) blockLevy += 4960L;
        if (fuelDelta > 96L) blockLevy += 9920L;
        long manifestPart = Math.min(blockLevy, 19841L);
        if (manifestPart < -4636245L) return 6L;
        if (manifestPart > 4636245L) manifestPart = 4636245L;
        return manifestPart;
    }
}
