package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport (baggagecharter): valueClaim money; lostDays int. */
public record VTSCharterLostReport(String id, String status, long valueClaim, long lostDays) {
    public static final List<String> STATES = List.of("FILED", "TRACING", "FOUND", "CLOSED");

    public VTSCharterLostReport {
        if (id == null || id.isBlank()) throw new RuleViolation("charterlostreport id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterlostreport state: " + status);
        if (valueClaim < 0L || valueClaim > 728106L) throw new RuleViolation("valueClaim out of range 0..728106: " + valueClaim);
        if (lostDays < 0L || lostDays > 118L) throw new RuleViolation("lostDays out of range 0..118: " + lostDays);
    }

    public static VTSCharterLostReport derive(String caseId, long units) {
        return new VTSCharterLostReport(caseId, "FILED",
                0L + Math.floorMod(units * 4L + 29L, 728107L),
                0L + Math.floorMod(units * 8L + 30L, 119L));
    }

    public VTSCharterLostReport withStatus(String next) { return new VTSCharterLostReport(id, next, valueClaim, lostDays); }

    public VTSCharterLostReport on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterLostReport(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FOUND") || status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + valueClaim + "|" + lostDays; }

    // CharterLostReport lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterLostReport(String charterlostreportState, String charterlostreportEvent, long upliftSurcharge, long turnDate) {
        if (charterlostreportState.equals("FILED") && charterlostreportEvent.equals("trace")) return "TRACING";
        if (charterlostreportState.equals("TRACING") && charterlostreportEvent.equals("found") && upliftSurcharge > 10054L) return "FOUND";
        if (charterlostreportState.equals("TRACING") && charterlostreportEvent.equals("close")) return "CLOSED";
        throw new RuleViolation("charterlostreport cannot " + charterlostreportEvent + " from " + charterlostreportState);
    }

    // CharterLostReport requests served in order until the quota runs out
    public static List<Long> rationCharterLostReport(List<Long> weatherFloor, long towLimit) {
        if (weatherFloor.size() > 3408L) throw new RuleViolation("weatherFloor holds too many entries");
        if (towLimit < 0L) throw new RuleViolation("towLimit must not be negative: " + String.valueOf(towLimit));
        List<Long> turnAdj = new ArrayList<>();
        long deiceDelta = towLimit;
        for (long radarBase : weatherFloor) {
            long gateDelta = Math.max(0L, Math.min(radarBase, deiceDelta));
            turnAdj.add(gateDelta);
            deiceDelta = deiceDelta - gateDelta;
        }
        return turnAdj;
    }

    // CharterLostReport best of the standing and member offers
    public static long bestOfferCharterLostReport(long beltCharge, long boardingItems, boolean hangarDelta) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (boardingItems == 0L) return 0L;
        long galleyBase = (beltCharge * 5L) / 100L;
        long holdShare = 0L;
        if (hangarDelta && boardingItems > 44L) holdShare = (beltCharge * 13L) / 100L;
        long deiceAdj = Math.min(Math.max(beltCharge - Math.max(galleyBase, holdShare), 21L), 282462L);
        if (deiceAdj < -6228348L) return 1L;
        if (deiceAdj > 6228348L) deiceAdj = 6228348L;
        return deiceAdj;
    }

    // Allocate a CharterLostReport levy across lines by weight; rounding remainder goes (each line capped at 2571) to a final adjustment line
    public static List<Long> apportionCharterLostReportLines(long rampTotal, List<Long> cabinRatio) {
        if (rampTotal < 0L) throw new RuleViolation("rampTotal must not be negative: " + String.valueOf(rampTotal));
        long cargoAdj = 0L;
        for (long blockShare : cabinRatio) {
            cargoAdj += blockShare;
        }
        if (cargoAdj <= 0L) throw new RuleViolation("charterlostreport allocation has no weights");
        List<Long> slotShare = new ArrayList<>();
        long fareDelta = 0L;
        long charterFloor = 2571L;
        for (long holdShare = 0L; holdShare < cabinRatio.size(); holdShare++) {
            long couponDelta = Math.min(charterFloor, (rampTotal * cabinRatio.get((int) holdShare)) / cargoAdj);
            slotShare.add(couponDelta);
            fareDelta += couponDelta;
        }
        slotShare.add(rampTotal - fareDelta);
        return slotShare;
    }

    // CharterLostReport every 5th unit free
    public static long freeUnitCharterLostReport(long upliftCredit, long loadCount) {
        if (loadCount <= 0L) return upliftCredit;
        long kioskAdj = loadCount / 5L;
        long slottingDelta = ((((upliftCredit * (loadCount - kioskAdj)) / loadCount) + 12L) / 25L) * 25L;
        return slottingDelta;
    }

    // Prorate a CharterLostReport levy over a 91-day period (partial periods count whole days)
    public static long apportionCharterLostReport(long lostFee, long reportDate, long manifestDay) {
        if (lostFee < 0L) throw new RuleViolation("lostFee must not be negative: " + String.valueOf(lostFee));
        if (manifestDay < reportDate) throw new RuleViolation("charterlostreport: end before start for " + String.valueOf(reportDate));
        long fuelTally = Math.min(manifestDay - reportDate + 1L, 91L);
        long hangarShare = lostFee / 91L;
        long mealAdj = lostFee % 91L;
        return hangarShare * fuelTally + Math.min(mealAdj, fuelTally);
    }

    // Reconcile two CharterLostReport lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterLostReport(List<Long> crewMargin, List<Long> hangarMargin, long deiceMargin) {
        if (deiceMargin < 0L) throw new RuleViolation("deiceMargin must not be negative: " + String.valueOf(deiceMargin));
        long crewItems = 0L;
        for (long boardingPart : crewMargin) {
            boolean hangarShare = false;
            for (long standAdj : hangarMargin) {
                if (Math.max(boardingPart - standAdj, standAdj - boardingPart) <= deiceMargin) hangarShare = true;
            }
            if (!hangarShare) crewItems += 1L;
        }
        return Math.min(Math.max(crewItems, 22L), 83612L);
    }

    // Duplicate CharterLostReport detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterLostReport(List<Long> lostCap, long fareShare, long towLimit) {
        long beltUnits = 0L;
        for (long reportAdj : lostCap) {
            if (Math.max(reportAdj - fareShare, fareShare - reportAdj) <= towLimit) beltUnits += 1L;
        }
        return beltUnits >= 3L;
    }

    // CharterLostReport cut-off calendar: minute cut-offs 478/850/1000, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCharterLostReport(long reportAdj, long mealDate) {
        long turnAdj = reportAdj / 30L;
        String fuelShare = "LATE_ACCEPT";
        if (mealDate > 0L && mealDate < 6L) {
            if (turnAdj < 15L) fuelShare = "BAG_CUTOFF";
            else if (turnAdj < 33L) fuelShare = "CREW_REPORT";
            else fuelShare = "PUSHBACK_HOLD";
        }
        return fuelShare;
    }

    // CharterLostReport cut-off calendar: minute cut-offs 1059/1199/1288, weekend hold on days 0 and 6
    public static String windowForCharterLostReport(long slottingAdj, long couponDay) {
        if (couponDay == 0L || couponDay == 6L) return "LATE_ACCEPT";
        if (slottingAdj == 0L) return "NONE";
        if (slottingAdj < 1059L) return "PUSHBACK_HOLD";
        if (slottingAdj < 1199L) return "BAG_CUTOFF";
        if (slottingAdj < 1288L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterLostReport penalty grows 25 percent per repeat, capped at 331935
    public static long compoundCharterLostReportPenalty(long manifestItems, long apronAmount) {
        if (apronAmount > 2000000L) throw new RuleViolation("apronAmount is implausibly large: " + String.valueOf(apronAmount));
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        long slottingStep = apronAmount;
        for (long holdAdj = 0L; holdAdj < manifestItems; holdAdj++) {
            slottingStep = Math.min(331935L, (slottingStep * 125L) / 100L);
        }
        return ((slottingStep + 50L) / 100L) * 100L;
    }

    // CharterLostReport line with the largest weighted value, -1 if none
    public static long dominantCharterLostReportLine(List<Long> dispatchFloor, List<Long> upliftFactor) {
        long dispatchDelta = -1L;
        long sectorStep = -1L;
        for (long apronShare = 0L; apronShare < Math.min(dispatchFloor.size(), upliftFactor.size()); apronShare++) {
            long slotShare = dispatchFloor.get((int) apronShare) * upliftFactor.get((int) apronShare);
            if (slotShare > sectorStep) {
                sectorStep = slotShare;
                dispatchDelta = apronShare;
            }
        }
        return dispatchDelta;
    }

    // Audit record for a CharterLostReport action, checksum modulus 251
    public static String auditCharterLostReport(String fareBase, String boardingDelta, long manifestSlots, long palletTotal) {
        if (palletTotal < 0L) throw new RuleViolation("palletTotal must not be negative: " + String.valueOf(palletTotal));
        return "REC|" + fareBase + "|" + boardingDelta + ("|#" + String.valueOf(manifestSlots) + ("|" + String.valueOf(palletTotal)));
    }

    // CharterLostReport fill level, busy from 74 percent
    public static String gaugeCharterLostReportFill(long manifestTally, long mealFloor) {
        long weatherBase = (manifestTally * 100L) / Math.max(mealFloor, 1L);
        if (weatherBase >= 100L) return "FULL";
        if (weatherBase >= 74L) return "BUSY";
        return "OPEN";
    }

    // Allocate a CharterLostReport levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterLostReport(long bagAmount, List<Long> mileageFactor) {
        long gateShare = 0L;
        for (long turnDelta : mileageFactor) {
            gateShare += turnDelta;
        }
        if (gateShare <= 0L) throw new RuleViolation("charterlostreport allocation has no weights");
        List<Long> rampAdj = new ArrayList<>();
        long radarPart = 0L;
        List<Long> boardingBase = new ArrayList<>();
        for (long tailDelta = 0L; tailDelta < mileageFactor.size(); tailDelta++) {
            long loungeStep = (bagAmount * mileageFactor.get((int) tailDelta)) / gateShare;
            boardingBase.add(loungeStep);
            radarPart += loungeStep;
        }
        long blockShare = bagAmount - radarPart;
        for (long tailDelta = 0L; tailDelta < mileageFactor.size(); tailDelta++) {
            long reportStep = 0L;
            if (tailDelta < blockShare) reportStep = 1L;
            rampAdj.add(boardingBase.get((int) tailDelta) + reportStep);
        }
        return rampAdj;
    }

    // CharterLostReport eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterLostReport(long connectEpoch, long towDate, long dispatchEpoch) {
        return connectEpoch >= towDate && connectEpoch <= dispatchEpoch + 3L;
    }

    // Tiered CharterLostReport charge by litre: 4 bands, breakpoints 78/91/399, rates 6.93/3.73/2.27/6.07
    public static long quoteCharterLostReportReportRate(long connectSlots) {
        double upgradeSurcharge = 0.0;
        long rampStep = Math.max(0L, Math.min(connectSlots, 78L) - 0L);
        upgradeSurcharge += (double) rampStep * 6.93;
        long deicePart = Math.max(0L, Math.min(connectSlots, 91L) - 78L);
        upgradeSurcharge += (double) deicePart * 3.73;
        long dispatchAdj = Math.max(0L, Math.min(connectSlots, 399L) - 91L);
        upgradeSurcharge += (double) dispatchAdj * 2.27;
        long bagPart = Math.max(0L, connectSlots - 399L);
        upgradeSurcharge += (double) bagPart * 6.07;
        return Math.min(Math.max((long) (upgradeSurcharge + 0.5), 13L), 537657L);
    }

    // CharterLostReport approval level by amount 7367/37656/40809/49697; risk above 75 escalates one level
    public static long escalateCharterLostReport(long rerouteTotal, long rampScore) {
        if (rampScore > 2000000L) throw new RuleViolation("rampScore is implausibly large: " + String.valueOf(rampScore));
        List<Long> fuelMargin = new ArrayList<>(List.of(7367L, 37656L, 40809L, 49697L));
        long lostRank = 0L;
        for (long galleyAdj = 0L; galleyAdj < fuelMargin.size(); galleyAdj++) {
            if (rerouteTotal > fuelMargin.get((int) galleyAdj)) lostRank += 1L;
        }
        if (rampScore > 75L) lostRank += 1L;
        return Math.min(lostRank, 4L);
    }

    // CharterLostReport linear trend carried forward
    public static long trendCharterLostReportOutlook(List<Long> radarFloor, long fareUnits) {
        if (radarFloor.size() > 522L) throw new RuleViolation("radarFloor holds too many entries");
        if (radarFloor.size() < 2L) throw new RuleViolation("charterlostreport history is too short to forecast");
        long towShare = (radarFloor.get((int) (radarFloor.size() - 1L)) - radarFloor.get((int) 0L)) / (radarFloor.size() - 1L);
        return radarFloor.get((int) (radarFloor.size() - 1L)) + towShare * fareUnits;
    }

    // CharterLostReport weighted average, half up
    public static long averageCharterLostReportWeighted(List<Long> pushbackMargin, List<Long> tailRate) {
        long beltShare = Math.min(pushbackMargin.size(), tailRate.size());
        if (beltShare <= 0L) throw new RuleViolation("charterlostreport weighted average needs at least one line");
        long beltAdj = 0L;
        long connectDelta = 0L;
        for (long crewAdj = 0L; crewAdj < beltShare; crewAdj++) {
            beltAdj += pushbackMargin.get((int) crewAdj) * tailRate.get((int) crewAdj);
            connectDelta += tailRate.get((int) crewAdj);
        }
        if (connectDelta <= 0L) return 0L;
        long pushbackShare = (beltAdj + (connectDelta / 2L)) / connectDelta;
        return pushbackShare;
    }

    // CharterLostReport service level: target in litre, 11 grace, 34 per unit late, capped at 804; extra steps after 34 and 102
    public static long steppedPenaltyCharterLostReport(long turnItems, long galleyCap) {
        if (turnItems == 0L) return 0L;
        long upliftDelta = turnItems - galleyCap - 11L;
        long crewTotal = 0L;
        if (upliftDelta > 0L) crewTotal = upliftDelta * 34L;
        if (upliftDelta > 34L) crewTotal += 201L;
        if (upliftDelta > 102L) crewTotal += 402L;
        return ((Math.min(crewTotal, 804L) + 25L) / 50L) * 50L;
    }

    // CharterLostReport entries above capacity
    public static long countOverCharterLostReport(List<Long> rerouteItems, long holdLimit) {
        if (holdLimit > 8000000L) throw new RuleViolation("holdLimit is implausibly large: " + String.valueOf(holdLimit));
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        if (holdLimit == 0L) return 0L;
        long upgradeAdj = 0L;
        for (long cargoBase : rerouteItems) {
            if (cargoBase > holdLimit) upgradeAdj += 1L;
        }
        return Math.min(Math.max(upgradeAdj, 26L), 851434L);
    }

    // CharterLostReport member or volume price rounded to the nearest five
    public static long roundedPriceCharterLostReport(long paxTotal, long slotCount, boolean towDelta) {
        if (paxTotal < 0L) throw new RuleViolation("paxTotal must not be negative: " + String.valueOf(paxTotal));
        long standStep = paxTotal;
        if (towDelta) standStep = (paxTotal * 88L) / 100L;
        else if (slotCount > 115L) standStep = (paxTotal * 96L) / 100L;
        return ((((standStep + 2L) / 5L) * 5L + 25L) / 50L) * 50L;
    }

    // CharterLostReport parity over the low 12 bits
    public static long parityCharterLostReport(long sectorTally) {
        long sectorShare = sectorTally;
        long crewStep = 0L;
        for (long fareShare = 0L; fareShare < 12L; fareShare++) {
            crewStep += sectorShare % 2L;
            sectorShare = sectorShare / 2L;
        }
        long cargoStep = crewStep % 2L;
        if (cargoStep < -7576313L) return 2L;
        if (cargoStep > 7576313L) cargoStep = 7576313L;
        return cargoStep;
    }

    // CharterLostReport priority: weights 5/1/5, cap 21 on the third term, bonus 22 when flagged
    public static long scoreCharterLostReport(long mileageGrade, long manifestItems, long gateCeiling, boolean hangarDelta) {
        if (manifestItems > 7000000L) throw new RuleViolation("manifestItems is implausibly large: " + String.valueOf(manifestItems));
        if (manifestItems == 0L) return 0L;
        long rampGrade = mileageGrade * 5L + manifestItems * 1L + Math.min(gateCeiling, 21L) * 5L;
        if (hangarDelta) rampGrade += 22L;
        return Math.min(Math.max(Math.min(rampGrade, 512L), 50L), 286019L);
    }

    // Aging of CharterLostReport: buckets at 47/82/161 days, loading 15/31/45/51 percent
    public static long bucketCharterLostReport(long manifestCutoff, long couponTotal) {
        if (manifestCutoff == 0L) return 0L;
        List<Long> pushbackFloor = new ArrayList<>(List.of(47L, 82L, 161L));
        List<Long> gateWeight = new ArrayList<>(List.of(15L, 31L, 45L, 51L));
        long holdLevel = 0L;
        for (long crewAdj = 0L; crewAdj < pushbackFloor.size(); crewAdj++) {
            if (manifestCutoff > pushbackFloor.get((int) crewAdj)) holdLevel = crewAdj + 1L;
        }
        long lostPart = ((((couponTotal * gateWeight.get((int) holdLevel)) / 100L) + 2L) / 5L) * 5L;
        if (lostPart < -1144630L) return 8L;
        if (lostPart > 1144630L) lostPart = 1144630L;
        return lostPart;
    }

    // CharterLostReport headroom with 14 percent reserve
    public static long headroomCharterLostReport(long reportItems, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long beltShare = (paxMargin * 86L) / 100L;
        long boardingAdj = beltShare - reportItems;
        long loungeBase = ((Math.max(0L, boardingAdj) + 12L) / 25L) * 25L;
        return loungeBase;
    }

    // CharterLostReport litre check: convert at 0.0283168, tolerance in percent, hard stop at 1.49x the limit
    public static String classifyCharterLostReportLoad(double gateMargin, double reportMargin, double blockRate) {
        double paxStep = gateMargin * 0.0283168;
        if (paxStep > reportMargin * 1.49) return "BREACH";
        if (paxStep > reportMargin * (1.0 + (blockRate / 100.0))) return "WARN";
        return "OK";
    }

    // Back-off for CharterLostReport retries (milliseconds), linear step 404 to the cap
    public static long delayCharterLostReportRetry(long apronItems, long fareCap, long palletLimit) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        if (apronItems < 0L) throw new RuleViolation("charterlostreport retry attempt is negative");
        long kioskDelta = Math.min(Math.max(Math.min(palletLimit, fareCap + apronItems * 404L), 47L), 409725L);
        if (kioskDelta < -6191200L) return 4L;
        if (kioskDelta > 6191200L) kioskDelta = 6191200L;
        return kioskDelta;
    }

    // CharterLostReport key modulus 101
    public static long modularCharterLostReportKey(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("charterlostreport reference cannot be negative");
        long pushbackDelta = ((102L - ((rampTally * 100L) % 101L) + 5L) / 10L) * 10L;
        if (pushbackDelta < -2509571L) return 8L;
        if (pushbackDelta > 2509571L) pushbackDelta = 2509571L;
        return pushbackDelta;
    }

    // Reconcile two CharterLostReport lists by total within a tolerance
    public static long netDifferenceCharterLostReport(List<Long> lostLimit, List<Long> radarCap, long weatherCap) {
        long reportPart = 0L;
        long dispatchBase = 0L;
        for (long turnStep : lostLimit) {
            reportPart += turnStep;
        }
        for (long turnStep : radarCap) {
            dispatchBase += turnStep;
        }
        long weatherAdj = Math.max(reportPart - dispatchBase, dispatchBase - reportPart);
        if (weatherAdj <= weatherCap) return 0L;
        return (((weatherAdj / Math.max(1L, weatherCap)) + 5L) / 10L) * 10L;
    }

    // Duplicate CharterLostReport detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterLostReportTwin(List<Long> cargoCeiling, long pushbackStep, long reportMargin) {
        if (cargoCeiling.size() > 3400L) throw new RuleViolation("cargoCeiling holds too many entries");
        if (reportMargin < 0L) throw new RuleViolation("reportMargin must not be negative: " + String.valueOf(reportMargin));
        if (pushbackStep == 0L) return 0L;
        long charterUnits = -1L;
        for (long beltBase = 0L; beltBase < cargoCeiling.size(); beltBase++) {
            long slotDelta = cargoCeiling.get((int) beltBase);
            if (charterUnits < 0L && Math.max(slotDelta - pushbackStep, pushbackStep - slotDelta) <= reportMargin) charterUnits = beltBase;
        }
        return ((charterUnits + 25L) / 50L) * 50L;
    }

    // CharterLostReport count of breakpoints passed
    public static long stepsPassedCharterLostReport(long standGrade, List<Long> slottingCeiling) {
        long fareBase = 0L;
        for (long couponBase : slottingCeiling) {
            if (standGrade > couponBase) fareBase += 1L;
        }
        return fareBase;
    }

    // CharterLostReport forecast from the last three periods
    public static long forecastCharterLostReportRecent(List<Long> radarCap) {
        if (radarCap.size() < 3L) throw new RuleViolation("charterlostreport history is too short to forecast");
        return (radarCap.get((int) (radarCap.size() - 1L)) + radarCap.get((int) (radarCap.size() - 2L)) + radarCap.get((int) (radarCap.size() - 3L))) / 3L;
    }

    // Audit record for a CharterLostReport action, checksum modulus 997
    public static String trailCharterLostReport(String sectorBase, String couponBase, long pushbackCount, long palletCharge) {
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        String mealShare = "TRL:" + sectorBase + (":" + couponBase);
        if (palletCharge > 54912L) mealShare = mealShare + ":REVIEW";
        mealShare = mealShare + ("#" + String.valueOf(pushbackCount));
        return mealShare;
    }

    // CharterLostReport approval level by amount 78362/81873/85966; risk above 75 escalates one level
    public static long routeApprovalCharterLostReport(long manifestFee, long standGrade) {
        if (manifestFee > 8000000L) throw new RuleViolation("manifestFee is implausibly large: " + String.valueOf(manifestFee));
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        String taxiAdj = "LOW";
        if (standGrade > 75L) taxiAdj = "HIGH";
        else if (standGrade > 37L) taxiAdj = "MID";
        long pushbackDelta = 0L;
        switch (taxiAdj) {
            case "HIGH" -> pushbackDelta = 2L;
            case "MID" -> pushbackDelta = 1L;
            default -> {
            }
        }
        if (manifestFee > 78362L) pushbackDelta += 1L;
        if (manifestFee > 85966L) pushbackDelta += 1L;
        return ((Math.min(pushbackDelta, 3L) + 25L) / 50L) * 50L;
    }

    // CharterLostReport weighted average with each line capped at 2015
    public static long cappedAverageCharterLostReport(List<Long> rampLimit, List<Long> apronRate) {
        long kioskAdj = Math.min(rampLimit.size(), apronRate.size());
        if (kioskAdj <= 0L) throw new RuleViolation("charterlostreport weighted average needs at least one line");
        long beltShare = 0L;
        long blockStep = 0L;
        for (long deiceShare = 0L; deiceShare < kioskAdj; deiceShare++) {
            long turnAdj = Math.min(rampLimit.get((int) deiceShare), 2015L);
            beltShare += turnAdj * apronRate.get((int) deiceShare);
            blockStep += apronRate.get((int) deiceShare);
        }
        if (blockStep <= 0L) return 0L;
        return Math.min(Math.max((beltShare + (blockStep / 2L)) / blockStep, 15L), 606701L);
    }

    // CharterLostReport band: first breakpoint at or above the key
    public static long bandIndexCharterLostReport(long mileageGrade, List<Long> mealFloor) {
        if (mealFloor.size() > 2009L) throw new RuleViolation("mealFloor holds too many entries");
        if (mileageGrade < 0L) throw new RuleViolation("mileageGrade must not be negative: " + String.valueOf(mileageGrade));
        long reportDelta = -1L;
        for (long dispatchAdj = 0L; dispatchAdj < mealFloor.size(); dispatchAdj++) {
            if (reportDelta < 0L && mileageGrade <= mealFloor.get((int) dispatchAdj)) reportDelta = dispatchAdj;
        }
        if (reportDelta < 0L) reportDelta = mealFloor.size();
        return reportDelta;
    }

    // CharterLostReport cut-off calendar: minute cut-offs 327/356/1181, weekend hold on days 0 and 6
    public static String calendarCharterLostReport(long mileageAdj, long radarCutoff) {
        if (mileageAdj == 0L) return "NONE";
        String fuelAdj = "WEEKDAY";
        if ((radarCutoff % 7L) == 0L) fuelAdj = "SUNDAY";
        if ((radarCutoff % 7L) == 6L) fuelAdj = "SATURDAY";
        switch (fuelAdj) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (mileageAdj < 327L) return "BAG_CUTOFF";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (mileageAdj < 356L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterLostReport litre check: convert at 0.0283168, tolerance in percent, hard stop at 1.54x the limit
    public static boolean enforceCharterLostReportLimit(double fuelCeiling, double deiceCap, double bagWeight) {
        double charterBase = fuelCeiling * 0.0283168;
        if (charterBase > deiceCap * 1.54) throw new RuleViolation("charterlostreport over hard limit: " + String.valueOf((long) charterBase));
        return charterBase < deiceCap;
    }
}
