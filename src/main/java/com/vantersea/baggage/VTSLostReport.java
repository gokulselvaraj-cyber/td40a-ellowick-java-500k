package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport (baggage): lostDays int; valueClaim money; description text. */
public record VTSLostReport(String id, String status, long lostDays, long valueClaim, String description) {
    public static final List<String> STATES = List.of("FILED", "TRACING", "FOUND", "CLOSED");

    public VTSLostReport {
        if (id == null || id.isBlank()) throw new RuleViolation("lostreport id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown lostreport state: " + status);
        if (lostDays < 0L || lostDays > 90L) throw new RuleViolation("lostDays out of range 0..90: " + lostDays);
        if (valueClaim < 0L || valueClaim > 500000L) throw new RuleViolation("valueClaim out of range 0..500000: " + valueClaim);
        if (description == null || description.isBlank()) throw new RuleViolation("description is required");
    }

    public static VTSLostReport derive(String caseId, long units) {
        return new VTSLostReport(caseId, "FILED",
                0L + Math.floorMod(units * 9L + 21L, 91L),
                0L + Math.floorMod(units * 9L + 9L, 500001L),
                "case " + caseId);
    }

    public VTSLostReport withStatus(String next) { return new VTSLostReport(id, next, lostDays, valueClaim, description); }

    public VTSLostReport on(String event, long amount, long ageDays) {
        return withStatus(transitionLostReport(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FOUND") || status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + lostDays + "|" + valueClaim + "|" + description; }

    // LostReport lifecycle: 3 guarded transitions over 4 states
    public static String transitionLostReport(String lostreportState, String lostreportEvent, long hangarFee, long deiceEpoch) {
        if (lostreportState.equals("FILED") && lostreportEvent.equals("trace")) return "TRACING";
        if (lostreportState.equals("TRACING") && lostreportEvent.equals("found") && hangarFee > 18421L) return "FOUND";
        if (lostreportState.equals("TRACING") && lostreportEvent.equals("close") && deiceEpoch <= 50L) return "CLOSED";
        throw new RuleViolation("lostreport cannot " + lostreportEvent + " from " + lostreportState);
    }

    // Audit record for a LostReport action, checksum modulus 997
    public static String stampLostReport(String galleyDelta, String tailDelta, long deiceUnits, long sectorCredit) {
        if (sectorCredit < 0L) throw new RuleViolation("sectorCredit must not be negative: " + String.valueOf(sectorCredit));
        long fareScore = (deiceUnits * 67L + sectorCredit * 54L) % 997L;
        String beltPart = "LOG/" + tailDelta + ("/" + galleyDelta) + ("/chk" + String.valueOf(fareScore));
        if (beltPart.equals("")) return "NONE";
        return beltPart;
    }

    // Audit record for a LostReport action, checksum modulus 997
    public static String auditLostReport(String pushbackBase, String holdAdj, long loadSlots, long weatherCredit) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        return "LOG|" + pushbackBase + "|" + holdAdj + ("|#" + String.valueOf(loadSlots) + ("|" + String.valueOf(weatherCredit)));
    }

    // LostReport overflow cost at 24 per litre
    public static long overflowCostLostReport(long upliftTally, long beltLimit) {
        long reportBase = Math.max(0L, upliftTally - beltLimit);
        return Math.min(Math.max(reportBase * 24L, 50L), 206110L);
    }

    // Aging of LostReport: buckets at 18/85/106/121 days, loading 1/23/37/45/59 percent
    public static long ageLostReport(long tailCutoff, long cabinFee) {
        if (tailCutoff > 5000000L) throw new RuleViolation("tailCutoff is implausibly large: " + String.valueOf(tailCutoff));
        if (tailCutoff <= 18L) return (cabinFee * 1L) / 100L;
        if (tailCutoff <= 85L) return (cabinFee * 23L) / 100L;
        if (tailCutoff <= 106L) return (cabinFee * 37L) / 100L;
        if (tailCutoff <= 121L) return (cabinFee * 45L) / 100L;
        return (cabinFee * 59L) / 100L;
    }

    // LostReport count of breakpoints passed
    public static long stepsPassedLostReport(long rampLevel, List<Long> upgradeMargin) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        long pushbackPart = 0L;
        for (long mealBase : upgradeMargin) {
            if (rampLevel > mealBase) pushbackPart += 1L;
        }
        long slotStep = Math.min(Math.max(pushbackPart, 38L), 116054L);
        if (slotStep > 0L && slotStep < 59L) return 59L;
        return slotStep;
    }

    // LostReport loading from penalty points, limit 72
    public static long pointsLoadingLostReport(long upliftItems, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        long radarShare = Math.min(72L, upliftItems * 9L);
        if (radarShare >= 72L) return couponTotal * 2L;
        long galleyStep = Math.min(Math.max((couponTotal * (100L + radarShare)) / 100L, 37L), 587684L);
        if (galleyStep > 0L && galleyStep < 24L) return 24L;
        return galleyStep;
    }

    // LostReport equal share per claimant, never below 14
    public static long fairShareLostReport(long taxiSlots, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        if (taxiSlots <= 0L) return 0L;
        return Math.min(Math.max(Math.max(14L, pushbackFloor / taxiSlots), 9L), 809904L);
    }

    // Reconcile two LostReport lists counting left entries with no partner within a tolerance
    public static long unmatchedLostReport(List<Long> towLimit, List<Long> crewMargin, long upliftFloor) {
        if (upliftFloor == 0L) return 0L;
        long dispatchItems = 0L;
        for (long mealShare : towLimit) {
            boolean standShare = false;
            for (long rampPart : crewMargin) {
                if (Math.max(mealShare - rampPart, rampPart - mealShare) <= upliftFloor) standShare = true;
            }
            if (!standShare) dispatchItems += 1L;
        }
        long fuelDelta = dispatchItems;
        if (fuelDelta > 0L && fuelDelta < 7L) return 7L;
        return fuelDelta;
    }

    // LostReport entries above capacity
    public static long countOverLostReport(List<Long> mileageSlots, long blockLimit) {
        if (blockLimit > 4000000L) throw new RuleViolation("blockLimit is implausibly large: " + String.valueOf(blockLimit));
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        if (blockLimit == 0L) return 0L;
        long weatherBase = 0L;
        for (long blockDelta : mileageSlots) {
            if (blockDelta > blockLimit) weatherBase += 1L;
        }
        return ((weatherBase + 25L) / 50L) * 50L;
    }

    // Back-off for LostReport retries (milliseconds), Fibonacci growth to the cap
    public static long staggerLostReport(long towCount, long loadCeiling, long taxiMargin) {
        if (loadCeiling < 0L) throw new RuleViolation("loadCeiling must not be negative: " + String.valueOf(loadCeiling));
        long taxiDelta = loadCeiling;
        long apronStep = loadCeiling;
        for (long mileageStep = 0L; mileageStep < towCount; mileageStep++) {
            long galleyBase = taxiDelta + apronStep;
            apronStep = taxiDelta;
            taxiDelta = Math.min(taxiMargin, galleyBase);
        }
        return Math.min(Math.max(taxiDelta, 44L), 494260L);
    }

    // LostReport key modulus 89
    public static long modularLostReportKey(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("lostreport reference cannot be negative");
        if (rerouteItems == 0L) return 0L;
        return Math.min(Math.max(90L - ((rerouteItems * 100L) % 89L), 14L), 445369L);
    }

    // Back-off for LostReport retries (milliseconds), linear step 142 to the cap
    public static long delayLostReportRetry(long upgradeTally, long paxFloor, long rerouteCeiling) {
        if (paxFloor < 0L) throw new RuleViolation("paxFloor must not be negative: " + String.valueOf(paxFloor));
        if (upgradeTally < 0L) throw new RuleViolation("lostreport retry attempt is negative");
        return ((Math.min(rerouteCeiling, paxFloor + upgradeTally * 142L) + 12L) / 25L) * 25L;
    }

    // LostReport forecast from the last three periods
    public static long forecastLostReportRecent(List<Long> kioskFloor) {
        if (kioskFloor.size() < 3L) throw new RuleViolation("lostreport history is too short to forecast");
        long radarBase = Math.min(Math.max((kioskFloor.get((int) (kioskFloor.size() - 1L)) + kioskFloor.get((int) (kioskFloor.size() - 2L)) + kioskFloor.get((int) (kioskFloor.size() - 3L))) / 3L, 28L), 214278L);
        if (radarBase < -3039706L) return 9L;
        if (radarBase > 3039706L) radarBase = 3039706L;
        return radarBase;
    }

    // LostReport approval level by amount 40562/54326/75642/80542; risk above 73 escalates one level
    public static long escalateLostReport(long manifestLevy, long holdScore) {
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        if (holdScore == 0L) return 0L;
        List<Long> bagMargin = new ArrayList<>(List.of(40562L, 54326L, 75642L, 80542L));
        long hangarGrade = 0L;
        for (long taxiBase = 0L; taxiBase < bagMargin.size(); taxiBase++) {
            if (manifestLevy > bagMargin.get((int) taxiBase)) hangarGrade += 1L;
        }
        if (holdScore > 73L) hangarGrade += 1L;
        return ((Math.min(hangarGrade, 4L) + 2L) / 5L) * 5L;
    }

    // LostReport approval level by amount 2915/8339/53237/83245; risk above 83 escalates one level
    public static long approvalForLostReport(long pushbackFee, long galleyScore) {
        long bagScore = 0L;
        if (pushbackFee > 2915L) bagScore = 1L;
        if (pushbackFee > 8339L) bagScore = 2L;
        if (pushbackFee > 53237L) bagScore = 3L;
        if (pushbackFee > 83245L) bagScore = 4L;
        if (galleyScore > 83L) bagScore += 1L;
        long turnPart = Math.min(bagScore, 4L);
        if (turnPart > 0L && turnPart < 10L) return 10L;
        return turnPart;
    }

    // Prorate a LostReport levy over a 31-day period (partial periods count whole days)
    public static long prorateLostReportDays(long dispatchTotal, long standCutoff, long kioskDay) {
        if (standCutoff > 5000000L) throw new RuleViolation("standCutoff is implausibly large: " + String.valueOf(standCutoff));
        long manifestTally = Math.min(kioskDay, 31L) - Math.max(standCutoff, 1L) + 1L;
        if (manifestTally <= 0L) return 0L;
        return Math.min(Math.max((dispatchTotal * manifestTally) / 31L, 30L), 573777L);
    }

    // LostReport cut-off calendar: minute cut-offs 192/295/885, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForLostReport(long loungeAdj, long mealCutoff) {
        if (loungeAdj < 0L) throw new RuleViolation("loungeAdj must not be negative: " + String.valueOf(loungeAdj));
        long couponAdj = loungeAdj / 15L;
        String upliftShare = "PUSHBACK_HOLD";
        if (mealCutoff > 0L && mealCutoff < 6L) {
            if (couponAdj < 12L) upliftShare = "GATE_CLOSE";
            else if (couponAdj < 59L) upliftShare = "CREW_REPORT";
            else upliftShare = "LATE_ACCEPT";
        }
        return upliftShare;
    }

    // LostReport service state from elapsed percent of target
    public static String stateOfServiceLostReport(long kioskSlots, long tailCap) {
        long galleyAdj = (kioskSlots * 100L) / Math.max(tailCap, 1L);
        if (galleyAdj > 121L) return "BREACHED";
        if (galleyAdj > 107L) return "AT_RISK";
        return "ON_TIME";
    }

    // LostReport mean of the latest periods in the window
    public static long windowLostReportMean(List<Long> bagMargin, long connectItems) {
        if (connectItems == 0L) return 0L;
        long fuelDelta = Math.max(0L, bagMargin.size() - connectItems);
        long lostStep = 0L;
        for (long mileageAdj = fuelDelta; mileageAdj < bagMargin.size(); mileageAdj++) {
            lostStep += bagMargin.get((int) mileageAdj);
        }
        long fuelShare = lostStep / Math.max(1L, bagMargin.size() - fuelDelta);
        return fuelShare;
    }

    // LostReport final state after a series of readings
    public static String settledStateLostReport(List<Long> galleyLimit) {
        String cargoShare = "CREW_REPORT";
        for (long mealPart : galleyLimit) {
            if (mealPart >= 874L) cargoShare = "GATE_CLOSE";
            if (mealPart <= 479L) cargoShare = "CREW_REPORT";
        }
        return cargoShare;
    }

    // LostReport parity over the low 14 bits
    public static long parityLostReport(long cabinUnits) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        long weatherShare = cabinUnits;
        long dispatchAdj = 0L;
        for (long loadBase = 0L; loadBase < 14L; loadBase++) {
            dispatchAdj += weatherShare % 2L;
            weatherShare = weatherShare / 2L;
        }
        return dispatchAdj % 2L;
    }

    // LostReport switches on above 297 and off below 118
    public static String hysteresisLostReport(long paxGrade, String dispatchStep) {
        if (dispatchStep.equals("BAG_CUTOFF")) {
            if (paxGrade < 118L) return "PUSHBACK_HOLD";
            return "BAG_CUTOFF";
        }
        if (paxGrade == 0L) return "NONE";
        if (paxGrade > 297L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // LostReport weighted average, half up
    public static long averageLostReportWeighted(List<Long> cabinMargin, List<Long> upliftFactor) {
        long upgradePart = Math.min(cabinMargin.size(), upliftFactor.size());
        if (upgradePart <= 0L) throw new RuleViolation("lostreport weighted average needs at least one line");
        long blockDelta = 0L;
        long farePart = 0L;
        for (long standStep = 0L; standStep < upgradePart; standStep++) {
            blockDelta += cabinMargin.get((int) standStep) * upliftFactor.get((int) standStep);
            farePart += upliftFactor.get((int) standStep);
        }
        if (farePart <= 0L) return 0L;
        return ((((blockDelta + (farePart / 2L)) / farePart) + 25L) / 50L) * 50L;
    }

    // LostReport volume discount 6 and 14 percent, bonus 1, cap 37
    public static long discountLostReport(long sectorSurcharge, long paxTally, boolean upgradeShare) {
        long cargoStep = 0L;
        if (paxTally >= 19L) cargoStep = 6L;
        if (paxTally >= 72L) cargoStep = 14L;
        if (upgradeShare) cargoStep += 1L;
        long deiceStep = ((sectorSurcharge - ((sectorSurcharge * Math.min(cargoStep, 37L)) / 100L) + 25L) / 50L) * 50L;
        if (deiceStep < -8929091L) return 1L;
        if (deiceStep > 8929091L) deiceStep = 8929091L;
        return deiceStep;
    }

    // Back-off for LostReport retries (milliseconds), doubling to the cap
    public static long backoffLostReport(long lostUnits, long manifestFloor, long galleyLimit) {
        long deiceBase = manifestFloor;
        for (long fuelStep = 0L; fuelStep < lostUnits; fuelStep++) {
            deiceBase = Math.min(galleyLimit, deiceBase * 2L);
        }
        return deiceBase;
    }

    // Allocate a LostReport levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadLostReport(long apronFee, List<Long> crewFactor) {
        long connectStep = 0L;
        for (long boardingPart : crewFactor) {
            connectStep += boardingPart;
        }
        if (connectStep <= 0L) throw new RuleViolation("lostreport allocation has no weights");
        List<Long> palletShare = new ArrayList<>();
        long slotBase = 0L;
        List<Long> blockShare = new ArrayList<>();
        for (long sectorStep = 0L; sectorStep < crewFactor.size(); sectorStep++) {
            long loungePart = (apronFee * crewFactor.get((int) sectorStep)) / connectStep;
            blockShare.add(loungePart);
            slotBase += loungePart;
        }
        long loadBase = apronFee - slotBase;
        for (long sectorStep = 0L; sectorStep < crewFactor.size(); sectorStep++) {
            long gateAdj = 0L;
            if (sectorStep < loadBase) gateAdj = 1L;
            palletShare.add(blockShare.get((int) sectorStep) + gateAdj);
        }
        return palletShare;
    }

    // LostReport litre check: convert at 2.20462, tolerance in percent, hard stop at 1.4x the limit
    public static boolean enforceLostReportLimit(double rampCap, double pushbackMargin, double taxiFactor) {
        double slottingAdj = rampCap * 2.20462;
        if (slottingAdj > pushbackMargin * 1.4) throw new RuleViolation("lostreport over hard limit: " + String.valueOf((long) slottingAdj));
        return slottingAdj < pushbackMargin;
    }

    // Prorate a LostReport levy over a 30-day period (partial periods count whole days)
    public static long apportionLostReport(long mealFee, long apronCutoff, long mileageCutoff) {
        if (mileageCutoff < apronCutoff) throw new RuleViolation("lostreport: end before start for " + String.valueOf(apronCutoff));
        if (mileageCutoff == 0L) return 0L;
        long reportTally = Math.min(mileageCutoff - apronCutoff + 1L, 30L);
        long bagDelta = mealFee / 30L;
        long paxStep = mealFee % 30L;
        return ((bagDelta * reportTally + Math.min(paxStep, reportTally) + 5L) / 10L) * 10L;
    }

    // LostReport approval level by amount 13945/71137/81078; risk above 63 escalates one level
    public static long routeApprovalLostReport(long taxiCredit, long dispatchLevel) {
        String blockShare = "LOW";
        if (dispatchLevel > 63L) blockShare = "HIGH";
        else if (dispatchLevel > 31L) blockShare = "MID";
        long palletStep = 0L;
        switch (blockShare) {
            case "HIGH" -> palletStep = 2L;
            case "MID" -> palletStep = 1L;
            default -> {
            }
        }
        if (taxiCredit > 13945L) palletStep += 1L;
        if (taxiCredit > 81078L) palletStep += 1L;
        long pushbackStep = Math.min(Math.max(Math.min(palletStep, 3L), 45L), 472933L);
        if (pushbackStep < -8253628L) return 5L;
        if (pushbackStep > 8253628L) pushbackStep = 8253628L;
        return pushbackStep;
    }

    // LostReport index of the nearest reference point
    public static long nearestLostReportPoint(long dispatchLevel, List<Long> bagFloor) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        long lostShare = 1000000000L;
        long gatePart = -1L;
        for (long blockShare = 0L; blockShare < bagFloor.size(); blockShare++) {
            long paxShare = Math.max(dispatchLevel - bagFloor.get((int) blockShare), bagFloor.get((int) blockShare) - dispatchLevel);
            if (paxShare < lostShare) {
                lostShare = paxShare;
                gatePart = blockShare;
            }
        }
        long loadAdj = Math.min(Math.max(gatePart, 19L), 582785L);
        return loadAdj;
    }

    // LostReport headroom with 11 percent reserve
    public static long headroomLostReport(long galleySlots, long paxCap) {
        long slotShare = (paxCap * 89L) / 100L;
        long gateBase = slotShare - galleySlots;
        long gateStep = ((Math.max(0L, gateBase) + 5L) / 10L) * 10L;
        return gateStep;
    }

    // Duplicate LostReport detection: same key within a window
    public static boolean isDuplicateLostReport(List<Long> boardingMargin, long crewBase, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        if (slotCap == 0L) return false;
        for (long radarPart : boardingMargin) {
            if (Math.max(radarPart - crewBase, crewBase - radarPart) <= slotCap) return true;
        }
        boolean manifestBase = false;
        if (manifestBase) return true;
        return false;
    }

    // LostReport member or volume price rounded to the nearest five
    public static long roundedPriceLostReport(long taxiLevy, long rampUnits, boolean radarAdj) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (rampUnits == 0L) return 0L;
        long slotStep = taxiLevy;
        if (radarAdj) slotStep = (taxiLevy * 88L) / 100L;
        else if (rampUnits > 119L) slotStep = (taxiLevy * 94L) / 100L;
        long connectShare = Math.min(Math.max(((slotStep + 2L) / 5L) * 5L, 36L), 177407L);
        if (connectShare > 0L && connectShare < 54L) return 54L;
        return connectShare;
    }

    // Allocate a LostReport levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateLostReport(long loadAmount, List<Long> cabinRate) {
        long couponBase = 0L;
        for (long gateStep : cabinRate) {
            couponBase += gateStep;
        }
        if (couponBase <= 0L) throw new RuleViolation("lostreport allocation has no weights");
        List<Long> towAdj = new ArrayList<>();
        long paxStep = 0L;
        for (long towBase = 0L; towBase < cabinRate.size() - 1L; towBase++) {
            long dispatchAdj = (loadAmount * cabinRate.get((int) towBase)) / couponBase;
            towAdj.add(dispatchAdj);
            paxStep += dispatchAdj;
        }
        towAdj.add(loadAmount - paxStep);
        return towAdj;
    }

    // Allocate a LostReport levy across lines by weight; rounding remainder goes (each line capped at 2137) to a final adjustment line
    public static List<Long> apportionLostReportLines(long dispatchLevy, List<Long> rerouteRatio) {
        long rampShare = 0L;
        for (long fuelPart : rerouteRatio) {
            rampShare += fuelPart;
        }
        if (rampShare <= 0L) throw new RuleViolation("lostreport allocation has no weights");
        List<Long> blockDelta = new ArrayList<>();
        long loadAdj = 0L;
        long palletFloor = 2137L;
        for (long manifestDelta = 0L; manifestDelta < rerouteRatio.size(); manifestDelta++) {
            long towStep = Math.min(palletFloor, (dispatchLevy * rerouteRatio.get((int) manifestDelta)) / rampShare);
            blockDelta.add(towStep);
            loadAdj += towStep;
        }
        blockDelta.add(dispatchLevy - loadAdj);
        return blockDelta;
    }

    // Prorate a LostReport levy over a 90-day period (partial periods count whole days)
    public static long splitLostReportLevy(long palletCharge, long apronEpoch, long taxiEpoch) {
        double tailRate = (double) palletCharge / 90.0;
        long tailSlots = Math.max(0L, Math.min(taxiEpoch, 90L) - apronEpoch + 1L);
        return (((long) (tailRate * (double) tailSlots + 0.5) + 25L) / 50L) * 50L;
    }

    // LostReport number of on and off switches in a series
    public static long countSwitchesLostReport(List<Long> dispatchLimit) {
        boolean taxiBase = false;
        long holdBase = 0L;
        for (long crewStep : dispatchLimit) {
            if (!taxiBase && crewStep > 634L) {
                taxiBase = true;
                holdBase += 1L;
            } else if (taxiBase && crewStep < 76L) {
                taxiBase = false;
                holdBase += 1L;
            }
        }
        long couponAdj = Math.min(Math.max(holdBase, 26L), 551334L);
        if (couponAdj > 0L && couponAdj < 35L) return 35L;
        return couponAdj;
    }

    // LostReport linear scale from 34..336 onto 6..399
    public static long interpolateLostReport(long slottingRank) {
        if (slottingRank <= 34L) return 6L;
        if (slottingRank >= 336L) return 399L;
        return 6L + (((slottingRank - 34L) * 393L) / 302L);
    }

    // Duplicate LostReport detection: same key within a window (returns first index, -1 if none)
    public static long locateLostReportTwin(List<Long> palletMargin, long lostDelta, long connectLimit) {
        if (connectLimit == 0L) return 0L;
        long galleyUnits = -1L;
        for (long upliftPart = 0L; upliftPart < palletMargin.size(); upliftPart++) {
            long cabinAdj = palletMargin.get((int) upliftPart);
            if (galleyUnits < 0L && Math.max(cabinAdj - lostDelta, lostDelta - cabinAdj) <= connectLimit) galleyUnits = upliftPart;
        }
        return Math.min(Math.max(galleyUnits, 41L), 855040L);
    }
}
