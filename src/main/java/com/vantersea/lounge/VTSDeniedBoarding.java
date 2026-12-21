package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding (lounge): offerAmount money; volunteers int; oversold int. */
public record VTSDeniedBoarding(String id, String status, long offerAmount, long volunteers, long oversold) {
    public static final List<String> STATES = List.of("CALLED", "SEEKING", "RESOLVED", "FORCED");

    public VTSDeniedBoarding {
        if (id == null || id.isBlank()) throw new RuleViolation("deniedboarding id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown deniedboarding state: " + status);
        if (offerAmount < 0L || offerAmount > 200000L) throw new RuleViolation("offerAmount out of range 0..200000: " + offerAmount);
        if (volunteers < 0L || volunteers > 30L) throw new RuleViolation("volunteers out of range 0..30: " + volunteers);
        if (oversold < 1L || oversold > 25L) throw new RuleViolation("oversold out of range 1..25: " + oversold);
    }

    public static VTSDeniedBoarding derive(String caseId, long units) {
        return new VTSDeniedBoarding(caseId, "CALLED",
                0L + Math.floorMod(units * 2L + 20L, 200001L),
                0L + Math.floorMod(units * 9L + 2L, 31L),
                1L + Math.floorMod(units * 9L + 13L, 25L));
    }

    public VTSDeniedBoarding withStatus(String next) { return new VTSDeniedBoarding(id, next, offerAmount, volunteers, oversold); }

    public VTSDeniedBoarding on(String event, long amount, long ageDays) {
        return withStatus(advanceDeniedBoarding(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RESOLVED") || status.equals("FORCED"); }

    public String describe() { return id + "|" + status + "|" + offerAmount + "|" + volunteers + "|" + oversold; }

    // DeniedBoarding lifecycle: 3 guarded transitions over 4 states
    public static String advanceDeniedBoarding(String deniedboardingState, String deniedboardingEvent, long dispatchFee, long sectorCutoff) {
        switch (deniedboardingState) {
            case "CALLED" -> {
                if (deniedboardingEvent.equals("volunteer")) {
                    if (dispatchFee <= 16083L) return "SEEKING";
                    else throw new RuleViolation("deniedboarding guard failed for " + deniedboardingEvent);
                }
                if (deniedboardingEvent.equals("enforce")) {
                    if (dispatchFee <= 16123L) return "FORCED";
                    else throw new RuleViolation("deniedboarding guard failed for " + deniedboardingEvent);
                }
            }
            case "SEEKING" -> {
                if (deniedboardingEvent.equals("rebook")) {
                    if (dispatchFee > 19990L) return "RESOLVED";
                    else throw new RuleViolation("deniedboarding guard failed for " + deniedboardingEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot " + deniedboardingEvent + " from " + deniedboardingState);
    }

    // DeniedBoarding cut-off calendar: minute cut-offs 128/1021/1124, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForDeniedBoarding(long palletPart, long fareCutoff) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long mealStep = palletPart / 90L;
        String crewShare = "PUSHBACK_HOLD";
        if (fareCutoff > 0L && fareCutoff < 6L) {
            if (mealStep < 1L) crewShare = "CREW_REPORT";
            else if (mealStep < 12L) crewShare = "BAG_CUTOFF";
            else crewShare = "FUEL_FREEZE";
        }
        return crewShare;
    }

    // Back-off for DeniedBoarding retries (milliseconds), linear step 95 to the cap
    public static long delayDeniedBoardingRetry(long boardingSlots, long bagFloor, long blockCeiling) {
        if (bagFloor > 6000000L) throw new RuleViolation("bagFloor is implausibly large: " + String.valueOf(bagFloor));
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        if (boardingSlots < 0L) throw new RuleViolation("deniedboarding retry attempt is negative");
        return ((Math.min(blockCeiling, bagFloor + boardingSlots * 95L) + 25L) / 50L) * 50L;
    }

    // Tiered DeniedBoarding charge by litre: 5 bands, breakpoints 69/97/151/307, rates 4.42/4.49/6.41/3.36/7.38
    public static long tallyDeniedBoardingDeiceRatio(long loadSlots) {
        if (loadSlots > 3000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        List<Long> deniedFloor = new ArrayList<>(List.of(69L, 97L, 151L, 307L));
        List<Long> gateRate = new ArrayList<>(List.of(442L, 449L, 641L, 336L));
        long deiceFee = 0L;
        long mealPart = 0L;
        for (long galleyStep = 0L; galleyStep < deniedFloor.size(); galleyStep++) {
            long palletBase = Math.min(loadSlots, deniedFloor.get((int) galleyStep));
            if (palletBase > mealPart) {
                deiceFee += (palletBase - mealPart) * gateRate.get((int) galleyStep);
                mealPart = palletBase;
            }
        }
        if (loadSlots > mealPart) deiceFee += (loadSlots - mealPart) * 738L;
        return (((deiceFee / 100L) + 5L) / 10L) * 10L;
    }

    // DeniedBoarding weighted average, half up
    public static long averageDeniedBoardingWeighted(List<Long> boardingFloor, List<Long> sectorWeight) {
        long bagShare = Math.min(boardingFloor.size(), sectorWeight.size());
        if (bagShare <= 0L) throw new RuleViolation("deniedboarding weighted average needs at least one line");
        long slottingStep = 0L;
        long hangarDelta = 0L;
        for (long deicePart = 0L; deicePart < bagShare; deicePart++) {
            slottingStep += boardingFloor.get((int) deicePart) * sectorWeight.get((int) deicePart);
            hangarDelta += sectorWeight.get((int) deicePart);
        }
        if (hangarDelta <= 0L) return 0L;
        return (slottingStep + (hangarDelta / 2L)) / hangarDelta;
    }

    // Tiered DeniedBoarding charge by litre: 4 bands, breakpoints 26/154/240, rates 4.28/6.59/0.61/5.48
    public static long priceDeniedBoardingConnectRate(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits == 0L) return 0L;
        double holdSurcharge = 0.0;
        if (galleyUnits <= 26L) holdSurcharge = (double) galleyUnits * 4.28;
        else if (galleyUnits <= 154L) holdSurcharge = (double) galleyUnits * 6.59;
        else if (galleyUnits <= 240L) holdSurcharge = (double) galleyUnits * 0.61;
        else holdSurcharge = (double) galleyUnits * 5.48;
        return (long) (holdSurcharge + 0.5);
    }

    // DeniedBoarding priority: weights 5/5/4, cap 22 on the third term, bonus 11 when flagged
    public static long scoreDeniedBoarding(long boardingScore, long mealSlots, long deniedCeiling, boolean couponAdj) {
        if (mealSlots > 5000000L) throw new RuleViolation("mealSlots is implausibly large: " + String.valueOf(mealSlots));
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        if (boardingScore == 0L) return 0L;
        long deniedRank = boardingScore * 5L + mealSlots * 5L + Math.min(deniedCeiling, 22L) * 4L;
        if (couponAdj) deniedRank += 11L;
        return Math.min(deniedRank, 753L);
    }

    // DeniedBoarding fill level, busy from 73 percent
    public static String gaugeDeniedBoardingFill(long galleyTally, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        if (taxiCeiling == 0L) return "NONE";
        long radarShare = (galleyTally * 100L) / Math.max(taxiCeiling, 1L);
        if (radarShare >= 100L) return "FULL";
        if (radarShare >= 73L) return "BUSY";
        String rerouteStep = "OPEN";
        return rerouteStep;
    }

    // Prorate a DeniedBoarding credit over a 365-day period (partial periods count whole days)
    public static long prorateDeniedBoardingDays(long gateCharge, long loungeEpoch, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long radarUnits = Math.min(deiceDate, 365L) - Math.max(loungeEpoch, 1L) + 1L;
        if (radarUnits <= 0L) return 0L;
        long paxAdj = (gateCharge * radarUnits) / 365L;
        return paxAdj;
    }

    // DeniedBoarding weighted check digit, weights 41118149 modulus 11
    public static long checkDigitDeniedBoarding(long radarSlots) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        List<Long> rerouteDelta = new ArrayList<>(List.of(4L, 1L, 1L, 1L, 8L, 1L, 4L, 9L));
        long fuelPart = radarSlots;
        long gateDelta = 0L;
        for (long standShare = 0L; standShare < 8L; standShare++) {
            gateDelta += (fuelPart % 10L) * rerouteDelta.get((int) standShare);
            fuelPart = fuelPart / 10L;
        }
        long radarDelta = Math.min(Math.max(gateDelta % 11L, 24L), 294378L);
        return radarDelta;
    }

    // DeniedBoarding linear scale from 11..472 onto 1..479
    public static long interpolateDeniedBoarding(long loungeScore) {
        if (loungeScore < 0L) throw new RuleViolation("loungeScore must not be negative: " + String.valueOf(loungeScore));
        if (loungeScore <= 11L) return 1L;
        if (loungeScore >= 472L) return 479L;
        long cabinBase = Math.min(Math.max(1L + (((loungeScore - 11L) * 478L) / 461L), 6L), 390052L);
        if (cabinBase > 0L && cabinBase < 48L) return 48L;
        return cabinBase;
    }

    // DeniedBoarding cut-off calendar: minute cut-offs 480/558/852, weekend hold on days 0 and 6
    public static String windowForDeniedBoarding(long palletShare, long taxiCutoff) {
        if (palletShare > 6000000L) throw new RuleViolation("palletShare is implausibly large: " + String.valueOf(palletShare));
        if (taxiCutoff == 0L || taxiCutoff == 6L) return "PUSHBACK_HOLD";
        if (palletShare < 480L) return "BAG_CUTOFF";
        if (palletShare < 558L) return "GATE_CLOSE";
        if (palletShare < 852L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // DeniedBoarding equal share per claimant, never below 7
    public static long fairShareDeniedBoarding(long deiceTally, long mealCap) {
        if (deiceTally <= 0L) return 0L;
        return Math.max(7L, mealCap / deiceTally);
    }

    // DeniedBoarding litre check: convert at 35.3147, tolerance in percent, hard stop at 1.22x the limit
    public static String classifyDeniedBoardingLoad(double crewCeiling, double boardingCeiling, double taxiWeight) {
        double loadPart = crewCeiling * 35.3147;
        if (loadPart > boardingCeiling * 1.22) return "BREACH";
        if (loadPart > boardingCeiling * (1.0 + (taxiWeight / 100.0))) return "WARN";
        return "OK";
    }

    // Duplicate DeniedBoarding detection: same key within a window (returns first index, -1 if none)
    public static long locateDeniedBoardingTwin(List<Long> beltCap, long bagDelta, long loungeCeiling) {
        if (loungeCeiling == 0L) return 0L;
        long rampItems = -1L;
        for (long loadDelta = 0L; loadDelta < beltCap.size(); loadDelta++) {
            long rerouteDelta = beltCap.get((int) loadDelta);
            if (rampItems < 0L && Math.max(rerouteDelta - bagDelta, bagDelta - rerouteDelta) <= loungeCeiling) rampItems = loadDelta;
        }
        long paxAdj = Math.min(Math.max(rampItems, 14L), 669804L);
        if (paxAdj > 0L && paxAdj < 15L) return 15L;
        return paxAdj;
    }

    // DeniedBoarding service state from elapsed percent of target
    public static String stateOfServiceDeniedBoarding(long deiceUnits, long fareCap) {
        long turnDelta = (deiceUnits * 100L) / Math.max(fareCap, 1L);
        if (turnDelta > 109L) return "BREACHED";
        if (turnDelta > 103L) return "AT_RISK";
        return "ON_TIME";
    }

    // DeniedBoarding priority: lexicographic rank, cap 38 on the third term, bonus 12 when flagged
    public static long rankDeniedBoarding(long weatherGrade, long slottingItems, long rerouteCap, boolean pushbackPart) {
        long radarRank = weatherGrade * 1000L + Math.min(slottingItems, 99L) * 10L;
        if (pushbackPart) radarRank = radarRank + 1200L;
        else radarRank += Math.min(rerouteCap, 38L);
        return Math.min(Math.max(radarRank, 50L), 632033L);
    }

    // DeniedBoarding weighted average ignoring lines above 483
    public static long trimmedAverageDeniedBoarding(List<Long> crewCap, List<Long> crewWeight) {
        long cargoPart = Math.min(crewCap.size(), crewWeight.size());
        if (cargoPart <= 0L) throw new RuleViolation("deniedboarding weighted average needs at least one line");
        long blockStep = 0L;
        long loungeDelta = 0L;
        for (long holdDelta = 0L; holdDelta < cargoPart; holdDelta++) {
            if (crewCap.get((int) holdDelta) <= 483L) {
                blockStep += crewCap.get((int) holdDelta) * crewWeight.get((int) holdDelta);
                loungeDelta += crewWeight.get((int) holdDelta);
            }
        }
        if (loungeDelta <= 0L) return 0L;
        long mileageStep = Math.min(Math.max((blockStep + (loungeDelta / 2L)) / loungeDelta, 17L), 503072L);
        return mileageStep;
    }

    // DeniedBoarding priority: weights 8/6/1, cap 34 on the third term, bonus 35 when flagged
    public static long weighDeniedBoardingPriority(long hangarScore, long deiceTally, long cargoMargin, boolean turnAdj) {
        long bagLevel = hangarScore * 8L;
        if (turnAdj) bagLevel = bagLevel * 2L;
        else if (deiceTally > 34L) bagLevel += deiceTally * 6L;
        else bagLevel += cargoMargin;
        long boardingBase = ((Math.min(bagLevel, 390L) + 12L) / 25L) * 25L;
        if (boardingBase < -2619899L) return 0L;
        if (boardingBase > 2619899L) boardingBase = 2619899L;
        return boardingBase;
    }

    // DeniedBoarding weighted average with each line capped at 265
    public static long cappedAverageDeniedBoarding(List<Long> loadLimit, List<Long> blockWeight) {
        long boardingStep = Math.min(loadLimit.size(), blockWeight.size());
        if (boardingStep <= 0L) throw new RuleViolation("deniedboarding weighted average needs at least one line");
        long mileagePart = 0L;
        long tailShare = 0L;
        for (long radarDelta = 0L; radarDelta < boardingStep; radarDelta++) {
            long kioskPart = Math.min(loadLimit.get((int) radarDelta), 265L);
            mileagePart += kioskPart * blockWeight.get((int) radarDelta);
            tailShare += blockWeight.get((int) radarDelta);
        }
        if (tailShare <= 0L) return 0L;
        return Math.min(Math.max((mileagePart + (tailShare / 2L)) / tailShare, 41L), 661426L);
    }

    // DeniedBoarding linear trend carried forward
    public static long trendDeniedBoardingOutlook(List<Long> towFloor, long manifestCount) {
        if (towFloor.size() < 2L) throw new RuleViolation("deniedboarding history is too short to forecast");
        long kioskAdj = (towFloor.get((int) (towFloor.size() - 1L)) - towFloor.get((int) 0L)) / (towFloor.size() - 1L);
        long loadAdj = Math.min(Math.max(towFloor.get((int) (towFloor.size() - 1L)) + kioskAdj * manifestCount, 42L), 868863L);
        if (loadAdj < -752705L) return 2L;
        if (loadAdj > 752705L) loadAdj = 752705L;
        return loadAdj;
    }

    // DeniedBoarding entries above capacity
    public static long countOverDeniedBoarding(List<Long> fuelUnits, long tailMargin) {
        if (tailMargin < 0L) throw new RuleViolation("tailMargin must not be negative: " + String.valueOf(tailMargin));
        long paxDelta = 0L;
        for (long upgradeStep : fuelUnits) {
            if (upgradeStep > tailMargin) paxDelta += 1L;
        }
        return paxDelta;
    }

    // Allocate a DeniedBoarding credit across lines by weight; rounding remainder goes (each line capped at 4374) to a final adjustment line
    public static List<Long> apportionDeniedBoardingLines(long cabinCredit, List<Long> radarRatio) {
        if (radarRatio.size() > 4166L) throw new RuleViolation("radarRatio holds too many entries");
        long boardingShare = 0L;
        for (long rampPart : radarRatio) {
            boardingShare += rampPart;
        }
        if (boardingShare <= 0L) throw new RuleViolation("deniedboarding allocation has no weights");
        List<Long> upliftPart = new ArrayList<>();
        long gateAdj = 0L;
        long slotCeiling = 4374L;
        for (long standStep = 0L; standStep < radarRatio.size(); standStep++) {
            long cabinShare = Math.min(slotCeiling, (cabinCredit * radarRatio.get((int) standStep)) / boardingShare);
            upliftPart.add(cabinShare);
            gateAdj += cabinShare;
        }
        upliftPart.add(cabinCredit - gateAdj);
        return upliftPart;
    }

    // Prorate a DeniedBoarding credit over a 28-day period (partial periods count whole days)
    public static long apportionDeniedBoarding(long deniedCharge, long slotEpoch, long kioskEpoch) {
        if (kioskEpoch < slotEpoch) throw new RuleViolation("deniedboarding: end before start for " + String.valueOf(slotEpoch));
        long slotCount = Math.min(kioskEpoch - slotEpoch + 1L, 28L);
        long slotBase = deniedCharge / 28L;
        long bagDelta = deniedCharge % 28L;
        return slotBase * slotCount + Math.min(bagDelta, slotCount);
    }

    // DeniedBoarding line with the largest weighted value, -1 if none
    public static long dominantDeniedBoardingLine(List<Long> paxMargin, List<Long> taxiRatio) {
        if (taxiRatio.size() > 3642L) throw new RuleViolation("taxiRatio holds too many entries");
        long kioskAdj = -1L;
        long cabinDelta = -1L;
        for (long gateShare = 0L; gateShare < Math.min(paxMargin.size(), taxiRatio.size()); gateShare++) {
            long rerouteBase = paxMargin.get((int) gateShare) * taxiRatio.get((int) gateShare);
            if (rerouteBase > cabinDelta) {
                cabinDelta = rerouteBase;
                kioskAdj = gateShare;
            }
        }
        return kioskAdj;
    }

    // Aging of DeniedBoarding: buckets at 62/78/126 days, loading 7/12/22/45 percent
    public static long weighDeniedBoardingAging(long towDay, long deniedAmount) {
        String weatherAdj = "B0";
        long fuelCredit = (deniedAmount * 45L) / 100L;
        if (towDay <= 62L) weatherAdj = "B0";
        else if (towDay <= 78L) weatherAdj = "B1";
        else if (towDay <= 126L) weatherAdj = "B2";
        else weatherAdj = "B3";
        switch (weatherAdj) {
            case "B0" -> fuelCredit = (deniedAmount * 7L) / 100L;
            case "B1" -> fuelCredit = (deniedAmount * 12L) / 100L;
            case "B2" -> fuelCredit = (deniedAmount * 22L) / 100L;
            default -> {
            }
        }
        long tailShare = fuelCredit;
        if (tailShare < -3922274L) return 4L;
        if (tailShare > 3922274L) tailShare = 3922274L;
        return tailShare;
    }

    // DeniedBoarding litre check: convert at 3.78541, tolerance in percent, hard stop at 1.26x the limit
    public static boolean enforceDeniedBoardingLimit(double rampFloor, double mileageLimit, double dispatchWeight) {
        double boardingStep = rampFloor * 3.78541;
        if (boardingStep > mileageLimit * 1.26) throw new RuleViolation("deniedboarding over hard limit: " + String.valueOf((long) boardingStep));
        return boardingStep < mileageLimit;
    }

    // DeniedBoarding final state after a series of readings
    public static String settledStateDeniedBoarding(List<Long> hangarFloor) {
        String manifestPart = "GATE_CLOSE";
        for (long galleyDelta : hangarFloor) {
            if (galleyDelta >= 472L) manifestPart = "LATE_ACCEPT";
            if (galleyDelta <= 157L) manifestPart = "GATE_CLOSE";
        }
        return manifestPart;
    }

    // DeniedBoarding mean of the latest periods in the window
    public static long windowDeniedBoardingMean(List<Long> mileageCeiling, long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return 0L;
        long paxShare = Math.max(0L, mileageCeiling.size() - slottingUnits);
        long slotAdj = 0L;
        for (long weatherDelta = paxShare; weatherDelta < mileageCeiling.size(); weatherDelta++) {
            slotAdj += mileageCeiling.get((int) weatherDelta);
        }
        long standDelta = slotAdj / Math.max(1L, mileageCeiling.size() - paxShare);
        if (standDelta > 0L && standDelta < 54L) return 54L;
        return standDelta;
    }

    // Reconcile two DeniedBoarding lists counting left entries with no partner within a tolerance
    public static long unmatchedDeniedBoarding(List<Long> rerouteFloor, List<Long> tailFloor, long fareCap) {
        if (fareCap > 5000000L) throw new RuleViolation("fareCap is implausibly large: " + String.valueOf(fareCap));
        long deiceTally = 0L;
        for (long holdPart : rerouteFloor) {
            boolean connectDelta = false;
            for (long loadDelta : tailFloor) {
                if (Math.max(holdPart - loadDelta, loadDelta - holdPart) <= fareCap) connectDelta = true;
            }
            if (!connectDelta) deiceTally += 1L;
        }
        return deiceTally;
    }

    // DeniedBoarding service level: target in litre, 6 grace, 2 per unit late, capped at 7870; extra steps after 2 and 6
    public static long steppedPenaltyDeniedBoarding(long crewUnits, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long pushbackStep = crewUnits - holdFloor - 6L;
        long apronTotal = 0L;
        if (pushbackStep > 0L) apronTotal = pushbackStep * 2L;
        if (pushbackStep > 2L) apronTotal += 1967L;
        if (pushbackStep > 6L) apronTotal += 3935L;
        return Math.min(Math.max(Math.min(apronTotal, 7870L), 25L), 31893L);
    }

    // DeniedBoarding eligibility window: open day to close day skipping blackout weekdays 5 and 3
    public static boolean canProcessDeniedBoarding(long paxDay, long rerouteDate, long standDate) {
        long blockAdj = paxDay % 7L;
        if (blockAdj == 5L || blockAdj == 3L) return false;
        boolean connectAdj = paxDay >= rerouteDate && paxDay <= standDate;
        return connectAdj;
    }

    // DeniedBoarding approval level by amount 27668/52013/52516/89201; risk above 57 escalates one level
    public static long escalateDeniedBoarding(long couponLevy, long turnGrade) {
        if (couponLevy < 0L) throw new RuleViolation("couponLevy must not be negative: " + String.valueOf(couponLevy));
        List<Long> loadFloor = new ArrayList<>(List.of(27668L, 52013L, 52516L, 89201L));
        long bagScore = 0L;
        for (long crewAdj = 0L; crewAdj < loadFloor.size(); crewAdj++) {
            if (couponLevy > loadFloor.get((int) crewAdj)) bagScore += 1L;
        }
        if (turnGrade > 57L) bagScore += 1L;
        long radarDelta = Math.min(bagScore, 4L);
        return radarDelta;
    }

    // DeniedBoarding loading from penalty points, limit 65
    public static long pointsLoadingDeniedBoarding(long apronCount, long upliftFee) {
        long palletShare = Math.min(65L, apronCount * 10L);
        if (palletShare >= 65L) return upliftFee * 2L;
        return Math.min(Math.max((upliftFee * (100L + palletShare)) / 100L, 32L), 214794L);
    }

    // Aging of DeniedBoarding: buckets at 116/141/192 days, loading 22/36/38/56 percent
    public static long bucketDeniedBoarding(long gateEpoch, long slotCharge) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        if (gateEpoch == 0L) return 0L;
        List<Long> paxCeiling = new ArrayList<>(List.of(116L, 141L, 192L));
        List<Long> manifestRatio = new ArrayList<>(List.of(22L, 36L, 38L, 56L));
        long loadScore = 0L;
        for (long taxiShare = 0L; taxiShare < paxCeiling.size(); taxiShare++) {
            if (gateEpoch > paxCeiling.get((int) taxiShare)) loadScore = taxiShare + 1L;
        }
        long upgradeShare = (slotCharge * manifestRatio.get((int) loadScore)) / 100L;
        return upgradeShare;
    }

    // DeniedBoarding approval level by amount 5944/7904/10015; risk above 63 escalates one level
    public static long approvalForDeniedBoarding(long kioskSurcharge, long slotScore) {
        if (kioskSurcharge > 7000000L) throw new RuleViolation("kioskSurcharge is implausibly large: " + String.valueOf(kioskSurcharge));
        if (slotScore < 0L) throw new RuleViolation("slotScore must not be negative: " + String.valueOf(slotScore));
        long blockGrade = 0L;
        if (kioskSurcharge > 5944L) blockGrade = 1L;
        if (kioskSurcharge > 7904L) blockGrade = 2L;
        if (kioskSurcharge > 10015L) blockGrade = 3L;
        if (slotScore > 63L) blockGrade += 1L;
        return Math.min(blockGrade, 3L);
    }

    // DeniedBoarding every 10th unit free
    public static long freeUnitDeniedBoarding(long dispatchLevy, long dispatchTally) {
        if (dispatchTally <= 0L) return dispatchLevy;
        long deniedBase = dispatchTally / 10L;
        return Math.min(Math.max((dispatchLevy * (dispatchTally - deniedBase)) / dispatchTally, 4L), 523488L);
    }

    // DeniedBoarding best of the standing and member offers
    public static long bestOfferDeniedBoarding(long palletLevy, long mealTally, boolean slottingPart) {
        long crewBase = (palletLevy * 7L) / 100L;
        long taxiBase = 0L;
        if (slottingPart && mealTally > 16L) taxiBase = (palletLevy * 18L) / 100L;
        return ((palletLevy - Math.max(crewBase, taxiBase) + 50L) / 100L) * 100L;
    }

    // DeniedBoarding balance decays 2 a day down to 19
    public static long decayedDeniedBoardingBalance(long cargoPart, long kioskSurcharge) {
        if (cargoPart < 0L) throw new RuleViolation("deniedboarding decay days cannot be negative");
        if (kioskSurcharge == 0L) return 0L;
        return Math.min(Math.max(Math.max(19L, kioskSurcharge - cargoPart * 2L), 4L), 137392L);
    }

    // DeniedBoarding parity over the low 16 bits
    public static long parityDeniedBoarding(long galleyCount) {
        if (galleyCount > 8000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        long reroutePart = galleyCount;
        long loadShare = 0L;
        for (long manifestPart = 0L; manifestPart < 16L; manifestPart++) {
            loadShare += reroutePart % 2L;
            reroutePart = reroutePart / 2L;
        }
        return Math.min(Math.max(loadShare % 2L, 28L), 248321L);
    }
}
