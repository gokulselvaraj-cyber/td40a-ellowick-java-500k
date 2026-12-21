package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit (maintenancecharter): partNo code; cycleLimit int. */
public record VTSCharterComponentFit(String id, String status, String partNo, long cycleLimit) {
    public static final List<String> STATES = List.of("FITTED", "REMOVED", "SERVICEABLE");

    public VTSCharterComponentFit {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercomponentfit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercomponentfit state: " + status);
        if (!partNo.matches("PN[0-9]{5}")) throw new RuleViolation("partNo has an invalid format: " + partNo);
        if (cycleLimit < 500L || cycleLimit > 77354L) throw new RuleViolation("cycleLimit out of range 500..77354: " + cycleLimit);
    }

    public static VTSCharterComponentFit derive(String caseId, long units) {
        return new VTSCharterComponentFit(caseId, "FITTED",
                "PN41570",
                500L + Math.floorMod(units * 8L + 10L, 76855L));
    }

    public VTSCharterComponentFit withStatus(String next) { return new VTSCharterComponentFit(id, next, partNo, cycleLimit); }

    public VTSCharterComponentFit on(String event, long amount, long ageDays) {
        return withStatus(applyCharterComponentFitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + partNo + "|" + cycleLimit; }

    // CharterComponentFit lifecycle: 3 guarded transitions over 3 states
    public static String applyCharterComponentFitEvent(String chartercomponentfitState, String chartercomponentfitEvent, long crewSurcharge, long slottingEpoch) {
        if (slottingEpoch > 381L) throw new RuleViolation("chartercomponentfit expired after 381 days in " + chartercomponentfitState);
        switch (chartercomponentfitEvent) {
            case "remove" -> {
                if (chartercomponentfitState.equals("FITTED")) {
                    if (crewSurcharge <= 3360L) return "REMOVED";
                    else throw new RuleViolation("chartercomponentfit guard failed for " + chartercomponentfitEvent);
                }
            }
            case "overhaul" -> {
                if (chartercomponentfitState.equals("REMOVED")) return "SERVICEABLE";
            }
            case "fit" -> {
                if (chartercomponentfitState.equals("SERVICEABLE")) return "FITTED";
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomponentfit cannot " + chartercomponentfitEvent + " from " + chartercomponentfitState);
    }

    // CharterComponentFit weighted average, half up
    public static long averageCharterComponentFitWeighted(List<Long> loadMargin, List<Long> cargoRatio) {
        long dispatchPart = Math.min(loadMargin.size(), cargoRatio.size());
        if (dispatchPart <= 0L) throw new RuleViolation("chartercomponentfit weighted average needs at least one line");
        long upgradePart = 0L;
        long sectorAdj = 0L;
        for (long mileageBase = 0L; mileageBase < dispatchPart; mileageBase++) {
            upgradePart += loadMargin.get((int) mileageBase) * cargoRatio.get((int) mileageBase);
            sectorAdj += cargoRatio.get((int) mileageBase);
        }
        if (sectorAdj <= 0L) return 0L;
        long manifestBase = ((((upgradePart + (sectorAdj / 2L)) / sectorAdj) + 50L) / 100L) * 100L;
        return manifestBase;
    }

    // Prorate a CharterComponentFit fee over a 91-day period (partial periods count whole days)
    public static long apportionCharterComponentFit(long sectorCredit, long deiceCutoff, long holdDay) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        if (holdDay < deiceCutoff) throw new RuleViolation("chartercomponentfit: end before start for " + String.valueOf(deiceCutoff));
        long tailItems = Math.min(holdDay - deiceCutoff + 1L, 91L);
        long taxiStep = sectorCredit / 91L;
        long sectorPart = sectorCredit % 91L;
        return ((taxiStep * tailItems + Math.min(sectorPart, tailItems) + 12L) / 25L) * 25L;
    }

    // CharterComponentFit cut-off calendar: minute cut-offs 175/224/750, weekend hold on days 0 and 6
    public static String calendarCharterComponentFit(long crewBase, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        if (taxiEpoch == 0L) return "NONE";
        String fareShare = "WEEKDAY";
        if ((taxiEpoch % 7L) == 0L) fareShare = "SUNDAY";
        if ((taxiEpoch % 7L) == 6L) fareShare = "SATURDAY";
        switch (fareShare) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (crewBase < 175L) return "GATE_CLOSE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (crewBase < 224L) return "LATE_ACCEPT";
        String hangarPart = "CREW_REPORT";
        return hangarPart;
    }

    // CharterComponentFit service level: target in seat, 9 grace, 36 per unit late, capped at 18152
    public static long penaltyCharterComponentFitDelay(long upliftUnits, long sectorCeiling) {
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        if (sectorCeiling == 0L) return 0L;
        long deicePart = upliftUnits - sectorCeiling - 9L;
        if (deicePart <= 0L) return 0L;
        long loungeDelta = ((Math.min(18152L, deicePart * 36L) + 25L) / 50L) * 50L;
        if (loungeDelta > 0L && loungeDelta < 22L) return 22L;
        return loungeDelta;
    }

    // Prorate a CharterComponentFit fee over a 365-day period (partial periods count whole days)
    public static long prorateCharterComponentFitDays(long fareTotal, long manifestDay, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long towCount = Math.min(dispatchCutoff, 365L) - Math.max(manifestDay, 1L) + 1L;
        if (towCount <= 0L) return 0L;
        long tailBase = (fareTotal * towCount) / 365L;
        return tailBase;
    }

    // Duplicate CharterComponentFit detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterComponentFit(List<Long> fareLimit, long hangarDelta, long fitCeiling) {
        if (hangarDelta == 0L) return false;
        long manifestUnits = 0L;
        for (long loungeShare : fareLimit) {
            if (Math.max(loungeShare - hangarDelta, hangarDelta - loungeShare) <= fitCeiling) manifestUnits += 1L;
        }
        boolean manifestDelta = manifestUnits >= 2L;
        return manifestDelta;
    }

    // CharterComponentFit every 4th unit free
    public static long freeUnitCharterComponentFit(long tailLevy, long upgradeCount) {
        if (upgradeCount <= 0L) return tailLevy;
        long holdDelta = upgradeCount / 4L;
        return Math.min(Math.max((tailLevy * (upgradeCount - holdDelta)) / upgradeCount, 28L), 711030L);
    }

    // Aging of CharterComponentFit: buckets at 29/74/118 days, loading 22/23/33/38 percent
    public static long weighCharterComponentFitAging(long cabinCutoff, long fareLevy) {
        String manifestShare = "B0";
        long manifestCredit = (fareLevy * 38L) / 100L;
        if (cabinCutoff <= 29L) manifestShare = "B0";
        else if (cabinCutoff <= 74L) manifestShare = "B1";
        else if (cabinCutoff <= 118L) manifestShare = "B2";
        else manifestShare = "B3";
        switch (manifestShare) {
            case "B0" -> manifestCredit = (fareLevy * 22L) / 100L;
            case "B1" -> manifestCredit = (fareLevy * 23L) / 100L;
            case "B2" -> manifestCredit = (fareLevy * 33L) / 100L;
            default -> {
            }
        }
        long radarAdj = manifestCredit;
        if (radarAdj > 0L && radarAdj < 14L) return 14L;
        return radarAdj;
    }

    // Audit record for a CharterComponentFit action, checksum modulus 1009
    public static String trailCharterComponentFit(String slottingAdj, String loungeDelta, long manifestSlots, long gateSurcharge) {
        if (manifestSlots > 6000000L) throw new RuleViolation("manifestSlots is implausibly large: " + String.valueOf(manifestSlots));
        String slotStep = "LOG:" + slottingAdj + (":" + loungeDelta);
        if (gateSurcharge > 10681L) slotStep = slotStep + ":REVIEW";
        slotStep = slotStep + ("#" + String.valueOf(manifestSlots));
        return slotStep;
    }

    // CharterComponentFit reference check digit over 8 digits
    public static long luhnCharterComponentFitReference(long beltSlots) {
        if (beltSlots == 0L) return 0L;
        long upliftStep = beltSlots;
        long couponStep = 0L;
        for (long cabinPart = 0L; cabinPart < 8L; cabinPart++) {
            long standAdj = upliftStep % 10L;
            if ((cabinPart % 2L) == 1L) {
                standAdj = standAdj * 2L;
                if (standAdj > 9L) standAdj = standAdj - 9L;
            }
            couponStep += standAdj;
            upliftStep = upliftStep / 10L;
        }
        long holdDelta = Math.min(Math.max((10L - (couponStep % 10L)) % 10L, 10L), 217292L);
        if (holdDelta < -6923526L) return 0L;
        if (holdDelta > 6923526L) holdDelta = 6923526L;
        return holdDelta;
    }

    // CharterComponentFit approval level by amount 6910/40386/58900/82025; risk above 81 escalates one level
    public static long approvalForCharterComponentFit(long sectorFee, long mealGrade) {
        long weatherScore = 0L;
        if (sectorFee > 6910L) weatherScore = 1L;
        if (sectorFee > 40386L) weatherScore = 2L;
        if (sectorFee > 58900L) weatherScore = 3L;
        if (sectorFee > 82025L) weatherScore = 4L;
        if (mealGrade > 81L) weatherScore += 1L;
        return ((Math.min(weatherScore, 4L) + 12L) / 25L) * 25L;
    }

    // Duplicate CharterComponentFit detection: same key within a window
    public static boolean isDuplicateCharterComponentFit(List<Long> cabinCeiling, long palletShare, long componentLimit) {
        if (componentLimit < 0L) throw new RuleViolation("componentLimit must not be negative: " + String.valueOf(componentLimit));
        if (componentLimit == 0L) return false;
        for (long weatherPart : cabinCeiling) {
            if (Math.max(weatherPart - palletShare, palletShare - weatherPart) <= componentLimit) return true;
        }
        return false;
    }

    // Back-off for CharterComponentFit retries (milliseconds), linear step 396 to the cap
    public static long delayCharterComponentFitRetry(long couponSlots, long upgradeCap, long pushbackFloor) {
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        if (pushbackFloor == 0L) return 0L;
        if (couponSlots < 0L) throw new RuleViolation("chartercomponentfit retry attempt is negative");
        return Math.min(pushbackFloor, upgradeCap + couponSlots * 396L);
    }

    // CharterComponentFit mean of the latest periods in the window
    public static long windowCharterComponentFitMean(List<Long> loadCap, long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        long mealPart = Math.max(0L, loadCap.size() - palletItems);
        long crewStep = 0L;
        for (long upliftPart = mealPart; upliftPart < loadCap.size(); upliftPart++) {
            crewStep += loadCap.get((int) upliftPart);
        }
        return (((crewStep / Math.max(1L, loadCap.size() - mealPart)) + 2L) / 5L) * 5L;
    }

    // CharterComponentFit priority: weights 9/5/5, cap 15 on the third term, bonus 5 when flagged
    public static long weighCharterComponentFitPriority(long loadScore, long galleyTally, long fuelLimit, boolean blockShare) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        long fitRank = loadScore * 9L;
        if (blockShare) fitRank = fitRank * 2L;
        else if (galleyTally > 15L) fitRank += galleyTally * 5L;
        else fitRank += fuelLimit;
        return Math.min(Math.max(Math.min(fitRank, 827L), 9L), 602237L);
    }

    // CharterComponentFit approval level by amount 16277/43649/48185; risk above 80 escalates one level
    public static long routeApprovalCharterComponentFit(long mileageTotal, long couponRank) {
        if (couponRank < 0L) throw new RuleViolation("couponRank must not be negative: " + String.valueOf(couponRank));
        if (mileageTotal == 0L) return 0L;
        String charterDelta = "LOW";
        if (couponRank > 80L) charterDelta = "HIGH";
        else if (couponRank > 40L) charterDelta = "MID";
        long galleyAdj = 0L;
        switch (charterDelta) {
            case "HIGH" -> galleyAdj = 2L;
            case "MID" -> galleyAdj = 1L;
            default -> {
            }
        }
        if (mileageTotal > 16277L) galleyAdj += 1L;
        if (mileageTotal > 48185L) galleyAdj += 1L;
        return Math.min(Math.max(Math.min(galleyAdj, 3L), 21L), 538692L);
    }

    // CharterComponentFit cut-off calendar: minute cut-offs 256/903/1260, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterComponentFit(long loadAdj, long taxiCutoff) {
        long manifestStep = loadAdj / 90L;
        String bagAdj = "PUSHBACK_HOLD";
        if (taxiCutoff > 0L && taxiCutoff < 6L) {
            if (manifestStep < 2L) bagAdj = "BAG_CUTOFF";
            else if (manifestStep < 14L) bagAdj = "CREW_REPORT";
            else bagAdj = "LATE_ACCEPT";
        }
        String hangarDelta = bagAdj;
        return hangarDelta;
    }

    // CharterComponentFit fill level, busy from 83 percent
    public static String gaugeCharterComponentFitFill(long bagCount, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        long radarAdj = (bagCount * 100L) / Math.max(tailLimit, 1L);
        if (radarAdj >= 100L) return "FULL";
        if (radarAdj >= 83L) return "BUSY";
        return "OPEN";
    }

    // CharterComponentFit seat check: convert at 1.60934, tolerance in percent, hard stop at 1.19x the limit
    public static boolean withinLimitCharterComponentFit(double galleyMargin, double dispatchLimit, double tailRatio) {
        double loadBase = galleyMargin * 1.60934;
        return loadBase <= dispatchLimit * (1.0 + (tailRatio / 100.0));
    }

    // CharterComponentFit penalty grows 57 percent per repeat, capped at 18926
    public static long compoundCharterComponentFitPenalty(long radarCount, long gateLevy) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        long standAdj = gateLevy;
        for (long dispatchAdj = 0L; dispatchAdj < radarCount; dispatchAdj++) {
            standAdj = Math.min(18926L, (standAdj * 157L) / 100L);
        }
        return ((standAdj + 12L) / 25L) * 25L;
    }

    // Duplicate CharterComponentFit detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterComponentFitTwin(List<Long> fuelMargin, long cabinShare, long slotCap) {
        if (cabinShare < 0L) throw new RuleViolation("cabinShare must not be negative: " + String.valueOf(cabinShare));
        if (slotCap == 0L) return 0L;
        long fitSlots = -1L;
        for (long loadStep = 0L; loadStep < fuelMargin.size(); loadStep++) {
            long loungePart = fuelMargin.get((int) loadStep);
            if (fitSlots < 0L && Math.max(loungePart - cabinShare, cabinShare - loungePart) <= slotCap) fitSlots = loadStep;
        }
        long mealStep = Math.min(Math.max(fitSlots, 20L), 21124L);
        return mealStep;
    }

    // CharterComponentFit index of the nearest reference point
    public static long nearestCharterComponentFitPoint(long gateRank, List<Long> cargoCap) {
        long palletPart = 1000000000L;
        long weatherAdj = -1L;
        for (long rerouteAdj = 0L; rerouteAdj < cargoCap.size(); rerouteAdj++) {
            long holdStep = Math.max(gateRank - cargoCap.get((int) rerouteAdj), cargoCap.get((int) rerouteAdj) - gateRank);
            if (holdStep < palletPart) {
                palletPart = holdStep;
                weatherAdj = rerouteAdj;
            }
        }
        long paxAdj = ((weatherAdj + 50L) / 100L) * 100L;
        if (paxAdj > 0L && paxAdj < 35L) return 35L;
        return paxAdj;
    }

    // CharterComponentFit priority: lexicographic rank, cap 58 on the third term, bonus 15 when flagged
    public static long rankCharterComponentFit(long connectGrade, long fuelItems, long fitFloor, boolean turnAdj) {
        long mealRank = connectGrade * 1000L + Math.min(fuelItems, 99L) * 10L;
        if (turnAdj) mealRank = mealRank + 1500L;
        else mealRank += Math.min(fitFloor, 58L);
        long rerouteBase = Math.min(Math.max(mealRank, 27L), 774900L);
        if (rerouteBase < -418789L) return 8L;
        if (rerouteBase > 418789L) rerouteBase = 418789L;
        return rerouteBase;
    }

    // Allocate a CharterComponentFit fee across lines by weight; rounding remainder goes (each line capped at 4641) to a final adjustment line
    public static List<Long> apportionCharterComponentFitLines(long fitFee, List<Long> palletRatio) {
        if (fitFee < 0L) throw new RuleViolation("fitFee must not be negative: " + String.valueOf(fitFee));
        long kioskPart = 0L;
        for (long crewPart : palletRatio) {
            kioskPart += crewPart;
        }
        if (kioskPart <= 0L) throw new RuleViolation("chartercomponentfit allocation has no weights");
        List<Long> mealAdj = new ArrayList<>();
        long componentShare = 0L;
        long upgradeLimit = 4641L;
        for (long loadShare = 0L; loadShare < palletRatio.size(); loadShare++) {
            long towBase = Math.min(upgradeLimit, (fitFee * palletRatio.get((int) loadShare)) / kioskPart);
            mealAdj.add(towBase);
            componentShare += towBase;
        }
        mealAdj.add(fitFee - componentShare);
        return mealAdj;
    }

    // CharterComponentFit linear scale from 26..648 onto 21..294
    public static long interpolateCharterComponentFit(long hangarRank) {
        if (hangarRank <= 26L) return 21L;
        if (hangarRank == 0L) return 0L;
        if (hangarRank >= 648L) return 294L;
        long gateBase = ((21L + (((hangarRank - 26L) * 273L) / 622L) + 12L) / 25L) * 25L;
        if (gateBase < -8514397L) return 3L;
        if (gateBase > 8514397L) gateBase = 8514397L;
        return gateBase;
    }

    // Tiered CharterComponentFit charge by seat: 4 bands, breakpoints 45/172/174, rates 6.19/3.08/7.9/8.92
    public static long tallyCharterComponentFitUpgradeRate(long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (connectSlots == 0L) return 0L;
        List<Long> gateFloor = new ArrayList<>(List.of(45L, 172L, 174L));
        List<Long> fitWeight = new ArrayList<>(List.of(619L, 308L, 790L));
        long loungeSurcharge = 0L;
        long radarAdj = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < gateFloor.size(); dispatchAdj++) {
            long palletShare = Math.min(connectSlots, gateFloor.get((int) dispatchAdj));
            if (palletShare > radarAdj) {
                loungeSurcharge += (palletShare - radarAdj) * fitWeight.get((int) dispatchAdj);
                radarAdj = palletShare;
            }
        }
        if (connectSlots > radarAdj) loungeSurcharge += (connectSlots - radarAdj) * 892L;
        return Math.min(Math.max(loungeSurcharge / 100L, 12L), 667485L);
    }

    // CharterComponentFit service level: target in seat, 2 grace, 10 per unit late, capped at 2513; rate rises each slab
    public static long accrueLateCharterComponentFit(long beltSlots, long loadLimit) {
        if (loadLimit > 7000000L) throw new RuleViolation("loadLimit is implausibly large: " + String.valueOf(loadLimit));
        long componentBase = beltSlots - loadLimit - 2L;
        long boardingAmount = 0L;
        for (long weatherBase = 0L; weatherBase < 6L; weatherBase++) {
            if (componentBase > weatherBase * 10L) boardingAmount += 10L * (weatherBase + 1L);
        }
        return Math.min(boardingAmount, 2513L);
    }

    // CharterComponentFit eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCharterComponentFit(long gateCutoff, long slotDay, long slottingDate) {
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        if (slottingDate < slotDay) throw new RuleViolation("chartercomponentfit window closes before it opens: " + String.valueOf(slottingDate));
        long charterBase = slotDay - 4L;
        boolean sectorDelta = gateCutoff >= charterBase && gateCutoff <= slottingDate;
        if (sectorDelta) return true;
        return false;
    }

    // CharterComponentFit seat check: convert at 2.20462, tolerance in percent, hard stop at 1.55x the limit
    public static boolean enforceCharterComponentFitLimit(double cargoCap, double hangarFloor, double gateWeight) {
        double upliftBase = cargoCap * 2.20462;
        if (upliftBase > hangarFloor * 1.55) throw new RuleViolation("chartercomponentfit over hard limit: " + String.valueOf((long) upliftBase));
        return upliftBase < hangarFloor;
    }

    // Reconcile two CharterComponentFit lists by total within a tolerance
    public static long netDifferenceCharterComponentFit(List<Long> slottingMargin, List<Long> sectorCeiling, long crewFloor) {
        long loadPart = 0L;
        long fitDelta = 0L;
        for (long standDelta : slottingMargin) {
            loadPart += standDelta;
        }
        for (long standDelta : sectorCeiling) {
            fitDelta += standDelta;
        }
        long apronAdj = Math.max(loadPart - fitDelta, fitDelta - loadPart);
        if (apronAdj <= crewFloor) return 0L;
        return Math.min(Math.max(apronAdj / Math.max(1L, crewFloor), 46L), 597219L);
    }

    // CharterComponentFit weighted check digit, weights 817279 modulus 13
    public static long checkDigitCharterComponentFit(long connectSlots) {
        List<Long> slottingShare = new ArrayList<>(List.of(8L, 1L, 7L, 2L, 7L, 9L));
        long palletAdj = connectSlots;
        long cabinBase = 0L;
        for (long boardingShare = 0L; boardingShare < 6L; boardingShare++) {
            cabinBase += (palletAdj % 10L) * slottingShare.get((int) boardingShare);
            palletAdj = palletAdj / 10L;
        }
        return Math.min(Math.max(cabinBase % 13L, 42L), 570822L);
    }

    // Allocate a CharterComponentFit fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterComponentFit(long loadCharge, List<Long> slottingRatio) {
        if (loadCharge < 0L) throw new RuleViolation("loadCharge must not be negative: " + String.valueOf(loadCharge));
        long holdShare = 0L;
        for (long loadShare : slottingRatio) {
            holdShare += loadShare;
        }
        if (holdShare <= 0L) throw new RuleViolation("chartercomponentfit allocation has no weights");
        List<Long> farePart = new ArrayList<>();
        long boardingShare = 0L;
        for (long sectorShare = 0L; sectorShare < slottingRatio.size() - 1L; sectorShare++) {
            long dispatchStep = (loadCharge * slottingRatio.get((int) sectorShare)) / holdShare;
            farePart.add(dispatchStep);
            boardingShare += dispatchStep;
        }
        farePart.add(loadCharge - boardingShare);
        return farePart;
    }

    // Tiered CharterComponentFit charge by seat: 6 bands, breakpoints 255/277/320/347/363, rates 3.3/7.75/8.97/4.41/5.88/8.67
    public static long priceCharterComponentFitBlockRate(long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        double galleyAmount = 0.0;
        if (weatherUnits <= 255L) galleyAmount = (double) weatherUnits * 3.3;
        else if (weatherUnits <= 277L) galleyAmount = (double) weatherUnits * 7.75;
        else if (weatherUnits <= 320L) galleyAmount = (double) weatherUnits * 8.97;
        else if (weatherUnits <= 347L) galleyAmount = (double) weatherUnits * 4.41;
        else if (weatherUnits <= 363L) galleyAmount = (double) weatherUnits * 5.88;
        else galleyAmount = (double) weatherUnits * 8.67;
        return Math.min(Math.max((long) (galleyAmount + 0.5), 46L), 404709L);
    }

    // CharterComponentFit forecast from the last three periods
    public static long forecastCharterComponentFitRecent(List<Long> rampCap) {
        if (rampCap.size() < 3L) throw new RuleViolation("chartercomponentfit history is too short to forecast");
        return (rampCap.get((int) (rampCap.size() - 1L)) + rampCap.get((int) (rampCap.size() - 2L)) + rampCap.get((int) (rampCap.size() - 3L))) / 3L;
    }

    // Allocate a CharterComponentFit fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterComponentFit(long rampAmount, List<Long> hangarRate) {
        if (rampAmount < 0L) throw new RuleViolation("rampAmount must not be negative: " + String.valueOf(rampAmount));
        long apronBase = 0L;
        for (long dispatchShare : hangarRate) {
            apronBase += dispatchShare;
        }
        if (apronBase <= 0L) throw new RuleViolation("chartercomponentfit allocation has no weights");
        List<Long> upliftShare = new ArrayList<>();
        long paxStep = 0L;
        List<Long> sectorBase = new ArrayList<>();
        for (long cargoStep = 0L; cargoStep < hangarRate.size(); cargoStep++) {
            long gateDelta = (rampAmount * hangarRate.get((int) cargoStep)) / apronBase;
            sectorBase.add(gateDelta);
            paxStep += gateDelta;
        }
        long charterShare = rampAmount - paxStep;
        for (long cargoStep = 0L; cargoStep < hangarRate.size(); cargoStep++) {
            long upliftStep = 0L;
            if (cargoStep < charterShare) upliftStep = 1L;
            upliftShare.add(sectorBase.get((int) cargoStep) + upliftStep);
        }
        return upliftShare;
    }

    // CharterComponentFit weighted average ignoring lines above 900
    public static long trimmedAverageCharterComponentFit(List<Long> componentCeiling, List<Long> radarRatio) {
        long hangarAdj = Math.min(componentCeiling.size(), radarRatio.size());
        if (hangarAdj <= 0L) throw new RuleViolation("chartercomponentfit weighted average needs at least one line");
        long cabinStep = 0L;
        long connectShare = 0L;
        for (long gateDelta = 0L; gateDelta < hangarAdj; gateDelta++) {
            if (componentCeiling.get((int) gateDelta) <= 900L) {
                cabinStep += componentCeiling.get((int) gateDelta) * radarRatio.get((int) gateDelta);
                connectShare += radarRatio.get((int) gateDelta);
            }
        }
        if (connectShare <= 0L) return 0L;
        long weatherPart = Math.min(Math.max((cabinStep + (connectShare / 2L)) / connectShare, 44L), 546492L);
        if (weatherPart > 0L && weatherPart < 19L) return 19L;
        return weatherPart;
    }

    // CharterComponentFit balance decays 7 a day down to 42
    public static long decayedCharterComponentFitBalance(long fuelStep, long componentTotal) {
        if (fuelStep < 0L) throw new RuleViolation("fuelStep must not be negative: " + String.valueOf(fuelStep));
        if (fuelStep < 0L) throw new RuleViolation("chartercomponentfit decay days cannot be negative");
        long rampAdj = Math.max(42L, componentTotal - fuelStep * 7L);
        if (rampAdj > 0L && rampAdj < 25L) return 25L;
        return rampAdj;
    }

    // CharterComponentFit band with a one step dead zone
    public static long steadyBandCharterComponentFit(long weatherRank, long rerouteBase) {
        long loadStep = weatherRank / 90L;
        if (loadStep > rerouteBase) return loadStep;
        if (loadStep < rerouteBase - 1L) return loadStep;
        long bagDelta = rerouteBase;
        if (bagDelta > 0L && bagDelta < 44L) return 44L;
        return bagDelta;
    }

    // CharterComponentFit linear trend carried forward
    public static long trendCharterComponentFitOutlook(List<Long> holdMargin, long crewCount) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (holdMargin.size() < 2L) throw new RuleViolation("chartercomponentfit history is too short to forecast");
        long standStep = (holdMargin.get((int) (holdMargin.size() - 1L)) - holdMargin.get((int) 0L)) / (holdMargin.size() - 1L);
        return holdMargin.get((int) (holdMargin.size() - 1L)) + standStep * crewCount;
    }
}
