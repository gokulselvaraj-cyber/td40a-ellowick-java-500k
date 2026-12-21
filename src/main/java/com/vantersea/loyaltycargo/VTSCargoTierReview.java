package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview (loyaltycargo): segments int; qualifyingSpend money; reviewDay day. */
public record VTSCargoTierReview(String id, String status, long segments, long qualifyingSpend, long reviewDay) {
    public static final List<String> STATES = List.of("DUE", "ASSESSED", "NOTIFIED");

    public VTSCargoTierReview {
        if (id == null || id.isBlank()) throw new RuleViolation("cargotierreview id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargotierreview state: " + status);
        if (segments < 0L || segments > 310L) throw new RuleViolation("segments out of range 0..310: " + segments);
        if (qualifyingSpend < 0L || qualifyingSpend > 1583181L) throw new RuleViolation("qualifyingSpend out of range 0..1583181: " + qualifyingSpend);
        if (reviewDay < 18000L || reviewDay > 24000L) throw new RuleViolation("reviewDay out of range 18000..24000: " + reviewDay);
    }

    public static VTSCargoTierReview derive(String caseId, long units) {
        return new VTSCargoTierReview(caseId, "DUE",
                0L + Math.floorMod(units * 7L + 6L, 311L),
                0L + Math.floorMod(units * 4L + 5L, 1583182L),
                18000L + Math.floorMod(units * 2L + 29L, 6000L));
    }

    public VTSCargoTierReview withStatus(String next) { return new VTSCargoTierReview(id, next, segments, qualifyingSpend, reviewDay); }

    public VTSCargoTierReview on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoTierReview(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("NOTIFIED"); }

    public String describe() { return id + "|" + status + "|" + segments + "|" + qualifyingSpend + "|" + reviewDay; }

    // CargoTierReview lifecycle: 2 guarded transitions over 3 states
    public static String advanceCargoTierReview(String cargotierreviewState, String cargotierreviewEvent, long pushbackCredit, long pushbackEpoch) {
        switch (cargotierreviewState) {
            case "DUE" -> {
                if (cargotierreviewEvent.equals("assess")) {
                    if (pushbackCredit <= 11465L) return "ASSESSED";
                    else throw new RuleViolation("cargotierreview guard failed for " + cargotierreviewEvent);
                }
            }
            case "ASSESSED" -> {
                if (cargotierreviewEvent.equals("notify")) {
                    if (pushbackCredit <= 9954L) return "NOTIFIED";
                    else throw new RuleViolation("cargotierreview guard failed for " + cargotierreviewEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotierreview cannot " + cargotierreviewEvent + " from " + cargotierreviewState);
    }

    // Allocate a CargoTierReview charge across lines by weight; rounding remainder goes (each line capped at 2752) to a final adjustment line
    public static List<Long> apportionCargoTierReviewLines(long apronLevy, List<Long> reviewRatio) {
        long sectorDelta = 0L;
        for (long kioskDelta : reviewRatio) {
            sectorDelta += kioskDelta;
        }
        if (sectorDelta <= 0L) throw new RuleViolation("cargotierreview allocation has no weights");
        List<Long> connectShare = new ArrayList<>();
        long bagShare = 0L;
        long holdFloor = 2752L;
        for (long rampDelta = 0L; rampDelta < reviewRatio.size(); rampDelta++) {
            long weatherAdj = Math.min(holdFloor, (apronLevy * reviewRatio.get((int) rampDelta)) / sectorDelta);
            connectShare.add(weatherAdj);
            bagShare += weatherAdj;
        }
        connectShare.add(apronLevy - bagShare);
        return connectShare;
    }

    // CargoTierReview final state after a series of readings
    public static String settledStateCargoTierReview(List<Long> fareMargin) {
        String cargoAdj = "PUSHBACK_HOLD";
        for (long rerouteBase : fareMargin) {
            if (rerouteBase >= 605L) cargoAdj = "GATE_CLOSE";
            if (rerouteBase <= 291L) cargoAdj = "PUSHBACK_HOLD";
        }
        String slottingDelta = cargoAdj;
        return slottingDelta;
    }

    // CargoTierReview cut-off calendar: minute cut-offs 365/666/903, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCargoTierReview(long standShare, long boardingDay) {
        if (standShare < 0L) throw new RuleViolation("standShare must not be negative: " + String.valueOf(standShare));
        if (boardingDay == 0L) return "NONE";
        long upgradePart = standShare / 90L;
        String blockAdj = "PUSHBACK_HOLD";
        if (boardingDay > 0L && boardingDay < 6L) {
            if (upgradePart < 4L) blockAdj = "CREW_REPORT";
            else if (upgradePart < 10L) blockAdj = "FUEL_FREEZE";
            else blockAdj = "BAG_CUTOFF";
        }
        return blockAdj;
    }

    // CargoTierReview eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoTierReview(long dispatchCutoff, long cabinDay, long galleyDay) {
        return dispatchCutoff >= cabinDay && dispatchCutoff <= galleyDay + 3L;
    }

    // CargoTierReview service level: target in minute, 15 grace, 7 per unit late, capped at 6530; extra steps after 7 and 21
    public static long steppedPenaltyCargoTierReview(long deiceItems, long hangarCeiling) {
        long radarAdj = deiceItems - hangarCeiling - 15L;
        long connectAmount = 0L;
        if (radarAdj > 0L) connectAmount = radarAdj * 7L;
        if (radarAdj > 7L) connectAmount += 1632L;
        if (radarAdj > 21L) connectAmount += 3265L;
        long towShare = Math.min(connectAmount, 6530L);
        return towShare;
    }

    // Tiered CargoTierReview charge by minute: 4 bands, breakpoints 75/115/225, rates 2.89/0.57/6.36/2.35
    public static long priceCargoTierReviewStandRatio(long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        double loadLevy = 0.0;
        if (upgradeTally <= 75L) loadLevy = (double) upgradeTally * 2.89;
        else if (upgradeTally <= 115L) loadLevy = (double) upgradeTally * 0.57;
        else if (upgradeTally <= 225L) loadLevy = (double) upgradeTally * 6.36;
        else loadLevy = (double) upgradeTally * 2.35;
        return Math.min(Math.max((long) (loadLevy + 0.5), 1L), 360710L);
    }

    // CargoTierReview priority: lexicographic rank, cap 23 on the third term, bonus 10 when flagged
    public static long rankCargoTierReview(long paxGrade, long cargoItems, long standFloor, boolean gateBase) {
        if (cargoItems == 0L) return 0L;
        long rampRank = paxGrade * 1000L + Math.min(cargoItems, 99L) * 10L;
        if (gateBase) rampRank = rampRank + 1000L;
        else rampRank += Math.min(standFloor, 23L);
        return rampRank;
    }

    // Audit record for a CargoTierReview action, checksum modulus 97
    public static String trailCargoTierReview(String loungeStep, String couponStep, long manifestUnits, long paxCredit) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits == 0L) return "NONE";
        String dispatchBase = "REC:" + loungeStep + (":" + couponStep);
        if (paxCredit > 51764L) dispatchBase = dispatchBase + ":REVIEW";
        dispatchBase = dispatchBase + ("#" + String.valueOf(manifestUnits));
        return dispatchBase;
    }

    // Aging of CargoTierReview: buckets at 87/118/136/141 days, loading 7/14/31/55/59 percent
    public static long bucketCargoTierReview(long radarDay, long fareSurcharge) {
        List<Long> crewFloor = new ArrayList<>(List.of(87L, 118L, 136L, 141L));
        List<Long> cargoFactor = new ArrayList<>(List.of(7L, 14L, 31L, 55L, 59L));
        long crewLevel = 0L;
        for (long connectShare = 0L; connectShare < crewFloor.size(); connectShare++) {
            if (radarDay > crewFloor.get((int) connectShare)) crewLevel = connectShare + 1L;
        }
        long paxStep = (fareSurcharge * cargoFactor.get((int) crewLevel)) / 100L;
        if (paxStep < -1337742L) return 9L;
        if (paxStep > 1337742L) paxStep = 1337742L;
        return paxStep;
    }

    // CargoTierReview fill level, busy from 85 percent
    public static String gaugeCargoTierReviewFill(long fuelSlots, long kioskCeiling) {
        if (fuelSlots == 0L) return "NONE";
        long pushbackStep = (fuelSlots * 100L) / Math.max(kioskCeiling, 1L);
        if (pushbackStep >= 100L) return "FULL";
        if (pushbackStep >= 85L) return "BUSY";
        return "OPEN";
    }

    // CargoTierReview count of breakpoints passed
    public static long stepsPassedCargoTierReview(long fuelScore, List<Long> dispatchMargin) {
        long loadAdj = 0L;
        for (long tierBase : dispatchMargin) {
            if (fuelScore > tierBase) loadAdj += 1L;
        }
        long boardingAdj = loadAdj;
        if (boardingAdj < -3178896L) return 3L;
        if (boardingAdj > 3178896L) boardingAdj = 3178896L;
        return boardingAdj;
    }

    // CargoTierReview every 3th unit free
    public static long freeUnitCargoTierReview(long weatherSurcharge, long crewUnits) {
        if (crewUnits > 7000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (crewUnits <= 0L) return weatherSurcharge;
        long kioskStep = crewUnits / 3L;
        return (weatherSurcharge * (crewUnits - kioskStep)) / crewUnits;
    }

    // CargoTierReview best of the standing and member offers
    public static long bestOfferCargoTierReview(long upliftAmount, long galleySlots, boolean bagStep) {
        long gateBase = (upliftAmount * 9L) / 100L;
        long sectorDelta = 0L;
        if (bagStep && galleySlots > 40L) sectorDelta = (upliftAmount * 18L) / 100L;
        return Math.min(Math.max(upliftAmount - Math.max(gateBase, sectorDelta), 34L), 138499L);
    }

    // Duplicate CargoTierReview detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoTierReview(List<Long> apronFloor, long boardingAdj, long taxiCap) {
        if (taxiCap > 9000000L) throw new RuleViolation("taxiCap is implausibly large: " + String.valueOf(taxiCap));
        if (taxiCap == 0L) return false;
        long apronTally = 0L;
        for (long bagAdj : apronFloor) {
            if (Math.max(bagAdj - boardingAdj, boardingAdj - bagAdj) <= taxiCap) apronTally += 1L;
        }
        return apronTally >= 3L;
    }

    // CargoTierReview member or volume price rounded to the nearest five
    public static long roundedPriceCargoTierReview(long reviewTotal, long slottingUnits, boolean blockAdj) {
        if (slottingUnits == 0L) return 0L;
        long crewPart = reviewTotal;
        if (blockAdj) crewPart = (reviewTotal * 88L) / 100L;
        else if (slottingUnits > 115L) crewPart = (reviewTotal * 91L) / 100L;
        long cabinBase = ((crewPart + 2L) / 5L) * 5L;
        if (cabinBase < -1671184L) return 2L;
        if (cabinBase > 1671184L) cabinBase = 1671184L;
        return cabinBase;
    }

    // CargoTierReview exponential smoothing, weight 65 percent
    public static long smoothCargoTierReviewDemand(List<Long> crewLimit) {
        if (crewLimit.size() < 1L) throw new RuleViolation("cargotierreview history is too short to forecast");
        long cargoDelta = crewLimit.get((int) 0L);
        for (long mileageBase = 1L; mileageBase < crewLimit.size(); mileageBase++) {
            cargoDelta = (65L * crewLimit.get((int) mileageBase) + 35L * cargoDelta) / 100L;
        }
        long couponShare = ((cargoDelta + 50L) / 100L) * 100L;
        if (couponShare < -579220L) return 8L;
        if (couponShare > 579220L) couponShare = 579220L;
        return couponShare;
    }

    // CargoTierReview service level: target in minute, 6 grace, 32 per unit late, capped at 11376; rate rises each slab
    public static long accrueLateCargoTierReview(long dispatchTally, long fuelCap) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        long weatherShare = dispatchTally - fuelCap - 6L;
        long taxiCharge = 0L;
        for (long mileageShare = 0L; mileageShare < 4L; mileageShare++) {
            if (weatherShare > mileageShare * 32L) taxiCharge += 32L * (mileageShare + 1L);
        }
        long towStep = ((Math.min(taxiCharge, 11376L) + 12L) / 25L) * 25L;
        if (towStep > 0L && towStep < 4L) return 4L;
        return towStep;
    }

    // CargoTierReview linear scale from 38..361 onto 8..128
    public static long interpolateCargoTierReview(long rerouteLevel) {
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        if (rerouteLevel <= 38L) return 8L;
        if (rerouteLevel >= 361L) return 128L;
        long slotPart = 8L + (((rerouteLevel - 38L) * 120L) / 323L);
        if (slotPart > 0L && slotPart < 2L) return 2L;
        return slotPart;
    }

    // CargoTierReview linear trend carried forward
    public static long trendCargoTierReviewOutlook(List<Long> bagMargin, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (bagMargin.size() < 2L) throw new RuleViolation("cargotierreview history is too short to forecast");
        long upliftShare = (bagMargin.get((int) (bagMargin.size() - 1L)) - bagMargin.get((int) 0L)) / (bagMargin.size() - 1L);
        long mileageShare = bagMargin.get((int) (bagMargin.size() - 1L)) + upliftShare * upgradeSlots;
        return mileageShare;
    }

    // CargoTierReview weighted average, half up
    public static long averageCargoTierReviewWeighted(List<Long> slottingCap, List<Long> boardingRate) {
        long connectStep = Math.min(slottingCap.size(), boardingRate.size());
        if (connectStep <= 0L) throw new RuleViolation("cargotierreview weighted average needs at least one line");
        long rampStep = 0L;
        long loungeShare = 0L;
        for (long loadAdj = 0L; loadAdj < connectStep; loadAdj++) {
            rampStep += slottingCap.get((int) loadAdj) * boardingRate.get((int) loadAdj);
            loungeShare += boardingRate.get((int) loadAdj);
        }
        if (loungeShare <= 0L) return 0L;
        long connectAdj = ((((rampStep + (loungeShare / 2L)) / loungeShare) + 25L) / 50L) * 50L;
        if (connectAdj < -6025915L) return 9L;
        if (connectAdj > 6025915L) connectAdj = 6025915L;
        return connectAdj;
    }

    // Prorate a CargoTierReview charge over a 31-day period (partial periods count whole days)
    public static long apportionCargoTierReview(long slotCharge, long fareCutoff, long turnEpoch) {
        if (fareCutoff > 5000000L) throw new RuleViolation("fareCutoff is implausibly large: " + String.valueOf(fareCutoff));
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        if (turnEpoch < fareCutoff) throw new RuleViolation("cargotierreview: end before start for " + String.valueOf(fareCutoff));
        long slotSlots = Math.min(turnEpoch - fareCutoff + 1L, 31L);
        long loungeAdj = slotCharge / 31L;
        long towAdj = slotCharge % 31L;
        return loungeAdj * slotSlots + Math.min(towAdj, slotSlots);
    }

    // CargoTierReview minute check: convert at 35.3147, tolerance in percent, hard stop at 1.29x the limit
    public static boolean enforceCargoTierReviewLimit(double tailLimit, double beltCap, double cargoRatio) {
        double reviewPart = tailLimit * 35.3147;
        if (reviewPart > beltCap * 1.29) throw new RuleViolation("cargotierreview over hard limit: " + String.valueOf((long) reviewPart));
        boolean fareStep = reviewPart < beltCap;
        return fareStep;
    }

    // Reconcile two CargoTierReview lists by total within a tolerance
    public static long netDifferenceCargoTierReview(List<Long> standCeiling, List<Long> dispatchLimit, long cargoCap) {
        long loungeAdj = 0L;
        long rampStep = 0L;
        for (long cargoAdj : standCeiling) {
            loungeAdj += cargoAdj;
        }
        for (long cargoAdj : dispatchLimit) {
            rampStep += cargoAdj;
        }
        long bagShare = Math.max(loungeAdj - rampStep, rampStep - loungeAdj);
        if (bagShare <= cargoCap) return 0L;
        long kioskDelta = (((bagShare / Math.max(1L, cargoCap)) + 12L) / 25L) * 25L;
        return kioskDelta;
    }

    // CargoTierReview equal share per claimant, never below 19
    public static long fairShareCargoTierReview(long apronUnits, long loungeFloor) {
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        if (apronUnits == 0L) return 0L;
        if (apronUnits <= 0L) return 0L;
        return ((Math.max(19L, loungeFloor / apronUnits) + 25L) / 50L) * 50L;
    }

    // CargoTierReview cut-off calendar: minute cut-offs 485/669/1213, weekend hold on days 0 and 6
    public static String calendarCargoTierReview(long radarAdj, long tailEpoch) {
        String boardingStep = "WEEKDAY";
        if ((tailEpoch % 7L) == 0L) boardingStep = "SUNDAY";
        if ((tailEpoch % 7L) == 6L) boardingStep = "SATURDAY";
        switch (boardingStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (radarAdj < 485L) return "BAG_CUTOFF";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (radarAdj < 669L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoTierReview headroom with 22 percent reserve
    public static long headroomCargoTierReview(long rampTally, long galleyMargin) {
        long standDelta = (galleyMargin * 78L) / 100L;
        long taxiBase = standDelta - rampTally;
        long hangarStep = ((Math.max(0L, taxiBase) + 12L) / 25L) * 25L;
        if (hangarStep < -7275311L) return 7L;
        if (hangarStep > 7275311L) hangarStep = 7275311L;
        return hangarStep;
    }

    // Tiered CargoTierReview charge by minute: 6 bands, breakpoints 54/61/104/214/239, rates 3.93/8.9/4.5/6.03/6.4/0.49
    public static long tallyCargoTierReviewWeatherFactor(long connectUnits) {
        List<Long> boardingFloor = new ArrayList<>(List.of(54L, 61L, 104L, 214L, 239L));
        List<Long> towRate = new ArrayList<>(List.of(393L, 890L, 450L, 603L, 640L));
        long gateFee = 0L;
        long weatherDelta = 0L;
        for (long deiceAdj = 0L; deiceAdj < boardingFloor.size(); deiceAdj++) {
            long bagAdj = Math.min(connectUnits, boardingFloor.get((int) deiceAdj));
            if (bagAdj > weatherDelta) {
                gateFee += (bagAdj - weatherDelta) * towRate.get((int) deiceAdj);
                weatherDelta = bagAdj;
            }
        }
        if (connectUnits > weatherDelta) gateFee += (connectUnits - weatherDelta) * 49L;
        return Math.min(Math.max(gateFee / 100L, 19L), 532724L);
    }

    // CargoTierReview line with the largest weighted value, -1 if none
    public static long dominantCargoTierReviewLine(List<Long> couponMargin, List<Long> holdRate) {
        long slottingBase = -1L;
        long fareStep = -1L;
        for (long rampStep = 0L; rampStep < Math.min(couponMargin.size(), holdRate.size()); rampStep++) {
            long weatherPart = couponMargin.get((int) rampStep) * holdRate.get((int) rampStep);
            if (weatherPart > fareStep) {
                fareStep = weatherPart;
                slottingBase = rampStep;
            }
        }
        return slottingBase;
    }

    // CargoTierReview weighted average ignoring lines above 325
    public static long trimmedAverageCargoTierReview(List<Long> rampCeiling, List<Long> mileageWeight) {
        long rampPart = Math.min(rampCeiling.size(), mileageWeight.size());
        if (rampPart <= 0L) throw new RuleViolation("cargotierreview weighted average needs at least one line");
        long loungeStep = 0L;
        long deiceStep = 0L;
        for (long deicePart = 0L; deicePart < rampPart; deicePart++) {
            if (rampCeiling.get((int) deicePart) <= 325L) {
                loungeStep += rampCeiling.get((int) deicePart) * mileageWeight.get((int) deicePart);
                deiceStep += mileageWeight.get((int) deicePart);
            }
        }
        if (deiceStep <= 0L) return 0L;
        long pushbackBase = Math.min(Math.max((loungeStep + (deiceStep / 2L)) / deiceStep, 36L), 338822L);
        return pushbackBase;
    }

    // CargoTierReview key modulus 97
    public static long modularCargoTierReviewKey(long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return 0L;
        if (sectorTally < 0L) throw new RuleViolation("cargotierreview reference cannot be negative");
        long rampDelta = 98L - ((sectorTally * 100L) % 97L);
        return rampDelta;
    }

    // CargoTierReview entries above capacity
    public static long countOverCargoTierReview(List<Long> holdCount, long boardingLimit) {
        if (boardingLimit > 8000000L) throw new RuleViolation("boardingLimit is implausibly large: " + String.valueOf(boardingLimit));
        long manifestBase = 0L;
        for (long cargoPart : holdCount) {
            if (cargoPart > boardingLimit) manifestBase += 1L;
        }
        return Math.min(Math.max(manifestBase, 41L), 82522L);
    }

    // Allocate a CargoTierReview charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoTierReview(long cabinAmount, List<Long> slottingFactor) {
        long gateAdj = 0L;
        for (long dispatchShare : slottingFactor) {
            gateAdj += dispatchShare;
        }
        if (gateAdj <= 0L) throw new RuleViolation("cargotierreview allocation has no weights");
        List<Long> standPart = new ArrayList<>();
        long mileageShare = 0L;
        List<Long> connectDelta = new ArrayList<>();
        for (long dispatchPart = 0L; dispatchPart < slottingFactor.size(); dispatchPart++) {
            long couponAdj = (cabinAmount * slottingFactor.get((int) dispatchPart)) / gateAdj;
            connectDelta.add(couponAdj);
            mileageShare += couponAdj;
        }
        long fuelAdj = cabinAmount - mileageShare;
        for (long dispatchPart = 0L; dispatchPart < slottingFactor.size(); dispatchPart++) {
            long tailPart = 0L;
            if (dispatchPart < fuelAdj) tailPart = 1L;
            standPart.add(connectDelta.get((int) dispatchPart) + tailPart);
        }
        return standPart;
    }

    // CargoTierReview charge ladder by number of breaches
    public static long ladderCargoTierReviewCharge(long beltSlots, long pushbackTotal) {
        if (beltSlots <= 0L) return 0L;
        if (beltSlots == 0L) return 0L;
        if (beltSlots <= 2L) return pushbackTotal;
        if (beltSlots <= 5L) return pushbackTotal * 2L;
        return Math.min(63942L, pushbackTotal * beltSlots);
    }

    // CargoTierReview balance decays 9 a day down to 157
    public static long decayedCargoTierReviewBalance(long cargoAdj, long upgradeCharge) {
        if (cargoAdj < 0L) throw new RuleViolation("cargotierreview decay days cannot be negative");
        return ((Math.max(157L, upgradeCharge - cargoAdj * 9L) + 12L) / 25L) * 25L;
    }

    // CargoTierReview priority: weights 5/5/2, cap 42 on the third term, bonus 11 when flagged
    public static long weighCargoTierReviewPriority(long slottingRank, long weatherItems, long blockLimit, boolean turnAdj) {
        if (weatherItems > 5000000L) throw new RuleViolation("weatherItems is implausibly large: " + String.valueOf(weatherItems));
        long loadRank = slottingRank * 5L;
        if (turnAdj) loadRank = loadRank * 2L;
        else if (weatherItems > 42L) loadRank += weatherItems * 5L;
        else loadRank += blockLimit;
        return Math.min(Math.max(Math.min(loadRank, 554L), 2L), 834355L);
    }

    // Reconcile two CargoTierReview lists by position within a tolerance
    public static long reconcileCargoTierReview(List<Long> towLimit, List<Long> hangarMargin, long galleyCeiling) {
        long taxiUnits = Math.min(towLimit.size(), hangarMargin.size());
        long standTally = 0L;
        for (long loadPart = 0L; loadPart < taxiUnits; loadPart++) {
            long fuelAdj = Math.max(towLimit.get((int) loadPart) - hangarMargin.get((int) loadPart), hangarMargin.get((int) loadPart) - towLimit.get((int) loadPart));
            if (fuelAdj > galleyCeiling) standTally += 1L;
        }
        long kioskDelta = standTally + Math.max(towLimit.size(), hangarMargin.size()) - taxiUnits;
        return kioskDelta;
    }

    // CargoTierReview quota with 36 percent carry over
    public static long carryOverCargoTierReview(long slottingUnits, long taxiCeiling, long turnItems) {
        if (taxiCeiling > 9000000L) throw new RuleViolation("taxiCeiling is implausibly large: " + String.valueOf(taxiCeiling));
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return 0L;
        long slottingDelta = (taxiCeiling * 36L) / 100L;
        long fareAdj = taxiCeiling + slottingDelta - slottingUnits;
        if (fareAdj <= 0L) throw new RuleViolation("cargotierreview quota exhausted at " + String.valueOf(slottingUnits));
        return Math.min(turnItems, fareAdj);
    }

    // CargoTierReview switches on above 664 and off below 371
    public static String hysteresisCargoTierReview(long kioskRank, String slotDelta) {
        if (slotDelta.equals("FUEL_FREEZE")) {
            if (kioskRank < 371L) return "GATE_CLOSE";
            return "FUEL_FREEZE";
        }
        if (kioskRank > 664L) return "FUEL_FREEZE";
        String slotBase = "GATE_CLOSE";
        return slotBase;
    }

    // Tiered CargoTierReview charge by minute: 4 bands, breakpoints 266/303/319, rates 4.68/7.03/1.43/6.78
    public static long quoteCargoTierReviewPushbackRatio(long towTally) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (towTally == 0L) return 0L;
        double couponCharge = 0.0;
        long galleyShare = Math.max(0L, Math.min(towTally, 266L) - 0L);
        couponCharge += (double) galleyShare * 4.68;
        long pushbackAdj = Math.max(0L, Math.min(towTally, 303L) - 266L);
        couponCharge += (double) pushbackAdj * 7.03;
        long tierAdj = Math.max(0L, Math.min(towTally, 319L) - 303L);
        couponCharge += (double) tierAdj * 1.43;
        long hangarPart = Math.max(0L, towTally - 319L);
        couponCharge += (double) hangarPart * 6.78;
        long tailAdj = (long) (couponCharge + 0.5);
        if (tailAdj < -6635793L) return 0L;
        if (tailAdj > 6635793L) tailAdj = 6635793L;
        return tailAdj;
    }
}
