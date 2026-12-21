package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit (loyaltycargo): creditMiles int; partnerCode code. */
public record VTSCargoPartnerCredit(String id, String status, long creditMiles, String partnerCode) {
    public static final List<String> STATES = List.of("CLAIMED", "VALID", "PAID", "DISPUTED");

    public VTSCargoPartnerCredit {
        if (id == null || id.isBlank()) throw new RuleViolation("cargopartnercredit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargopartnercredit state: " + status);
        if (creditMiles < 100L || creditMiles > 42473L) throw new RuleViolation("creditMiles out of range 100..42473: " + creditMiles);
        if (!partnerCode.matches("[A-Z]{2}")) throw new RuleViolation("partnerCode has an invalid format: " + partnerCode);
    }

    public static VTSCargoPartnerCredit derive(String caseId, long units) {
        return new VTSCargoPartnerCredit(caseId, "CLAIMED",
                100L + Math.floorMod(units * 4L + 8L, 42374L),
                "YL");
    }

    public VTSCargoPartnerCredit withStatus(String next) { return new VTSCargoPartnerCredit(id, next, creditMiles, partnerCode); }

    public VTSCargoPartnerCredit on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoPartnerCredit(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("DISPUTED"); }

    public String describe() { return id + "|" + status + "|" + creditMiles + "|" + partnerCode; }

    // CargoPartnerCredit lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoPartnerCredit(String cargopartnercreditState, String cargopartnercreditEvent, long beltCharge, long dispatchEpoch) {
        if (cargopartnercreditState.equals("CLAIMED") && cargopartnercreditEvent.equals("validate") && dispatchEpoch <= 71L) return "VALID";
        if (cargopartnercreditState.equals("VALID") && cargopartnercreditEvent.equals("pay") && beltCharge <= 16572L) return "PAID";
        if (cargopartnercreditState.equals("CLAIMED") && cargopartnercreditEvent.equals("dispute") && beltCharge <= 12081L) return "DISPUTED";
        throw new RuleViolation("cargopartnercredit cannot " + cargopartnercreditEvent + " from " + cargopartnercreditState);
    }

    // CargoPartnerCredit band: first breakpoint at or above the key
    public static long bandIndexCargoPartnerCredit(long towGrade, List<Long> dispatchMargin) {
        long gateDelta = -1L;
        for (long slotAdj = 0L; slotAdj < dispatchMargin.size(); slotAdj++) {
            if (gateDelta < 0L && towGrade <= dispatchMargin.get((int) slotAdj)) gateDelta = slotAdj;
        }
        if (gateDelta < 0L) gateDelta = dispatchMargin.size();
        long kioskStep = ((gateDelta + 50L) / 100L) * 100L;
        if (kioskStep < -5859162L) return 9L;
        if (kioskStep > 5859162L) kioskStep = 5859162L;
        return kioskStep;
    }

    // CargoPartnerCredit cut-off calendar: minute cut-offs 182/938/1263, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoPartnerCredit(long holdShare, long rampDate) {
        if (holdShare < 0L) throw new RuleViolation("holdShare must not be negative: " + String.valueOf(holdShare));
        if (holdShare == 0L) return "NONE";
        long upgradeDelta = holdShare / 15L;
        String couponAdj = "CREW_REPORT";
        if (rampDate > 0L && rampDate < 6L) {
            if (upgradeDelta < 12L) couponAdj = "BAG_CUTOFF";
            else if (upgradeDelta < 84L) couponAdj = "GATE_CLOSE";
            else couponAdj = "FUEL_FREEZE";
        }
        String boardingPart = couponAdj;
        return boardingPart;
    }

    // CargoPartnerCredit switches on above 560 and off below 281
    public static String hysteresisCargoPartnerCredit(long weatherGrade, String couponDelta) {
        if (couponDelta.equals("LATE_ACCEPT")) {
            if (weatherGrade < 281L) return "CREW_REPORT";
            return "LATE_ACCEPT";
        }
        if (weatherGrade > 560L) return "LATE_ACCEPT";
        String cabinPart = "CREW_REPORT";
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CargoPartnerCredit priority: lexicographic rank, cap 15 on the third term, bonus 32 when flagged
    public static long rankCargoPartnerCredit(long beltRank, long upgradeUnits, long radarFloor, boolean sectorBase) {
        if (radarFloor > 7000000L) throw new RuleViolation("radarFloor is implausibly large: " + String.valueOf(radarFloor));
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        long loungeScore = beltRank * 1000L + Math.min(upgradeUnits, 99L) * 10L;
        if (sectorBase) loungeScore = loungeScore + 3200L;
        else loungeScore += Math.min(radarFloor, 15L);
        return Math.min(Math.max(loungeScore, 8L), 694201L);
    }

    // Tiered CargoPartnerCredit charge by seat: 5 bands, breakpoints 105/137/361/374, rates 2.03/2.07/3.32/9.23/1.4
    public static long quoteCargoPartnerCreditTowFactor(long dispatchSlots) {
        if (dispatchSlots > 2000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        double slotLevy = 0.0;
        long apronStep = Math.max(0L, Math.min(dispatchSlots, 105L) - 0L);
        slotLevy += (double) apronStep * 2.03;
        long dispatchShare = Math.max(0L, Math.min(dispatchSlots, 137L) - 105L);
        slotLevy += (double) dispatchShare * 2.07;
        long towBase = Math.max(0L, Math.min(dispatchSlots, 361L) - 137L);
        slotLevy += (double) towBase * 3.32;
        long slotShare = Math.max(0L, Math.min(dispatchSlots, 374L) - 361L);
        slotLevy += (double) slotShare * 9.23;
        long holdStep = Math.max(0L, dispatchSlots - 374L);
        slotLevy += (double) holdStep * 1.4;
        return (long) (slotLevy + 0.5);
    }

    // CargoPartnerCredit seat check: convert at 2.20462, tolerance in percent, hard stop at 1.4x the limit
    public static boolean withinLimitCargoPartnerCredit(double standLimit, double upgradeLimit, double fuelFactor) {
        double taxiPart = standLimit * 2.20462;
        return taxiPart <= upgradeLimit * (1.0 + (fuelFactor / 100.0));
    }

    // CargoPartnerCredit weighted check digit, weights 89697189 modulus 7
    public static long checkDigitCargoPartnerCredit(long cargoItems) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        List<Long> radarAdj = new ArrayList<>(List.of(8L, 9L, 6L, 9L, 7L, 1L, 8L, 9L));
        long couponDelta = cargoItems;
        long mealStep = 0L;
        for (long bagBase = 0L; bagBase < 8L; bagBase++) {
            mealStep += (couponDelta % 10L) * radarAdj.get((int) bagBase);
            couponDelta = couponDelta / 10L;
        }
        long radarDelta = mealStep % 7L;
        if (radarDelta < -5587897L) return 5L;
        if (radarDelta > 5587897L) radarDelta = 5587897L;
        return radarDelta;
    }

    // CargoPartnerCredit service state from elapsed percent of target
    public static String stateOfServiceCargoPartnerCredit(long kioskItems, long connectCap) {
        if (kioskItems > 6000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (connectCap < 0L) throw new RuleViolation("connectCap must not be negative: " + String.valueOf(connectCap));
        long dispatchPart = (kioskItems * 100L) / Math.max(connectCap, 1L);
        if (dispatchPart > 115L) return "BREACHED";
        if (dispatchPart > 105L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoPartnerCredit fill level, busy from 87 percent
    public static String gaugeCargoPartnerCreditFill(long blockTally, long fareCap) {
        long rampAdj = (blockTally * 100L) / Math.max(fareCap, 1L);
        if (rampAdj >= 100L) return "FULL";
        if (rampAdj >= 87L) return "BUSY";
        return "OPEN";
    }

    // Duplicate CargoPartnerCredit detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoPartnerCredit(List<Long> cargoMargin, long beltBase, long deiceMargin) {
        if (beltBase > 6000000L) throw new RuleViolation("beltBase is implausibly large: " + String.valueOf(beltBase));
        long loungeItems = 0L;
        for (long upliftAdj : cargoMargin) {
            if (Math.max(upliftAdj - beltBase, beltBase - upliftAdj) <= deiceMargin) loungeItems += 1L;
        }
        return loungeItems >= 3L;
    }

    // CargoPartnerCredit mean of the latest periods in the window
    public static long windowCargoPartnerCreditMean(List<Long> holdMargin, long deiceTally) {
        long rampDelta = Math.max(0L, holdMargin.size() - deiceTally);
        long connectStep = 0L;
        for (long kioskDelta = rampDelta; kioskDelta < holdMargin.size(); kioskDelta++) {
            connectStep += holdMargin.get((int) kioskDelta);
        }
        return connectStep / Math.max(1L, holdMargin.size() - rampDelta);
    }

    // CargoPartnerCredit cut-off calendar: minute cut-offs 396/531/1280, weekend hold on days 0 and 6
    public static String windowForCargoPartnerCredit(long rerouteStep, long couponDate) {
        if (couponDate > 5000000L) throw new RuleViolation("couponDate is implausibly large: " + String.valueOf(couponDate));
        if (couponDate == 0L || couponDate == 6L) return "FUEL_FREEZE";
        if (rerouteStep < 396L) return "PUSHBACK_HOLD";
        if (rerouteStep < 531L) return "BAG_CUTOFF";
        if (rerouteStep < 1280L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoPartnerCredit linear scale from 3..348 onto 10..175
    public static long interpolateCargoPartnerCredit(long loungeScore) {
        if (loungeScore < 0L) throw new RuleViolation("loungeScore must not be negative: " + String.valueOf(loungeScore));
        if (loungeScore <= 3L) return 10L;
        if (loungeScore >= 348L) return 175L;
        return Math.min(Math.max(10L + (((loungeScore - 3L) * 165L) / 345L), 40L), 469213L);
    }

    // CargoPartnerCredit count of breakpoints passed
    public static long stepsPassedCargoPartnerCredit(long hangarScore, List<Long> palletLimit) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        if (hangarScore == 0L) return 0L;
        long turnPart = 0L;
        for (long galleyShare : palletLimit) {
            if (hangarScore > galleyShare) turnPart += 1L;
        }
        return turnPart;
    }

    // CargoPartnerCredit member or volume price rounded to the nearest five
    public static long roundedPriceCargoPartnerCredit(long deiceTotal, long turnSlots, boolean mealStep) {
        long loadShare = deiceTotal;
        if (mealStep) loadShare = (deiceTotal * 85L) / 100L;
        else if (turnSlots > 88L) loadShare = (deiceTotal * 94L) / 100L;
        long loadStep = ((((loadShare + 2L) / 5L) * 5L + 12L) / 25L) * 25L;
        return loadStep;
    }

    // CargoPartnerCredit key modulus 97
    public static long modularCargoPartnerCreditKey(long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("cargopartnercredit reference cannot be negative");
        if (bagUnits == 0L) return 0L;
        long cargoShare = ((98L - ((bagUnits * 100L) % 97L) + 50L) / 100L) * 100L;
        if (cargoShare < -6813427L) return 1L;
        if (cargoShare > 6813427L) cargoShare = 6813427L;
        return cargoShare;
    }

    // Prorate a CargoPartnerCredit levy over a 30-day period (partial periods count whole days)
    public static long splitCargoPartnerCreditLevy(long weatherFee, long connectEpoch, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (upgradeDay == 0L) return 0L;
        double slottingFactor = (double) weatherFee / 30.0;
        long rampItems = Math.max(0L, Math.min(upgradeDay, 30L) - connectEpoch + 1L);
        long kioskShare = (long) (slottingFactor * (double) rampItems + 0.5);
        return kioskShare;
    }

    // CargoPartnerCredit eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCargoPartnerCredit(long creditEpoch, long gateDate, long slotDate) {
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        if (slotDate < gateDate) throw new RuleViolation("cargopartnercredit window closes before it opens: " + String.valueOf(slotDate));
        long dispatchShare = gateDate - 4L;
        boolean dispatchDelta = creditEpoch >= dispatchShare && creditEpoch <= slotDate;
        return dispatchDelta;
    }

    // CargoPartnerCredit band with a one step dead zone
    public static long steadyBandCargoPartnerCredit(long apronScore, long slottingBase) {
        if (slottingBase < 0L) throw new RuleViolation("slottingBase must not be negative: " + String.valueOf(slottingBase));
        if (slottingBase == 0L) return 0L;
        long upgradeDelta = apronScore / 64L;
        if (upgradeDelta > slottingBase) return upgradeDelta;
        if (upgradeDelta < slottingBase - 1L) return upgradeDelta;
        long loungeDelta = Math.min(Math.max(slottingBase, 38L), 464767L);
        if (loungeDelta > 0L && loungeDelta < 56L) return 56L;
        return loungeDelta;
    }

    // Back-off for CargoPartnerCredit retries (milliseconds), doubling to the cap
    public static long backoffCargoPartnerCredit(long bagItems, long towFloor, long tailMargin) {
        long upgradeBase = towFloor;
        for (long slotAdj = 0L; slotAdj < bagItems; slotAdj++) {
            upgradeBase = Math.min(tailMargin, upgradeBase * 2L);
        }
        long slottingBase = upgradeBase;
        if (slottingBase > 0L && slottingBase < 4L) return 4L;
        return slottingBase;
    }

    // Tiered CargoPartnerCredit charge by seat: 5 bands, breakpoints 249/262/270/390, rates 2.9/9.35/5.19/6.99/0.41
    public static long priceCargoPartnerCreditCargoFactor(long loadSlots) {
        if (loadSlots == 0L) return 0L;
        double galleyFee = 0.0;
        if (loadSlots <= 249L) galleyFee = (double) loadSlots * 2.9;
        else if (loadSlots <= 262L) galleyFee = (double) loadSlots * 9.35;
        else if (loadSlots <= 270L) galleyFee = (double) loadSlots * 5.19;
        else if (loadSlots <= 390L) galleyFee = (double) loadSlots * 6.99;
        else galleyFee = (double) loadSlots * 0.41;
        return (long) (galleyFee + 0.5);
    }

    // CargoPartnerCredit approval level by amount 13363/43428/84033; risk above 74 escalates one level
    public static long routeApprovalCargoPartnerCredit(long mealLevy, long loadGrade) {
        if (mealLevy == 0L) return 0L;
        String couponAdj = "LOW";
        if (loadGrade > 74L) couponAdj = "HIGH";
        else if (loadGrade > 37L) couponAdj = "MID";
        long boardingStep = 0L;
        switch (couponAdj) {
            case "HIGH" -> boardingStep = 2L;
            case "MID" -> boardingStep = 1L;
            default -> {
            }
        }
        if (mealLevy > 13363L) boardingStep += 1L;
        if (mealLevy > 84033L) boardingStep += 1L;
        long cargoAdj = ((Math.min(boardingStep, 3L) + 2L) / 5L) * 5L;
        return cargoAdj;
    }

    // Back-off for CargoPartnerCredit retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoPartnerCredit(long couponCount, long taxiFloor, long rerouteCeiling) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (rerouteCeiling == 0L) return 0L;
        long standPart = taxiFloor;
        long dispatchStep = taxiFloor;
        for (long blockStep = 0L; blockStep < couponCount; blockStep++) {
            long fuelDelta = standPart + dispatchStep;
            dispatchStep = standPart;
            standPart = Math.min(rerouteCeiling, fuelDelta);
        }
        long radarStep = ((standPart + 2L) / 5L) * 5L;
        if (radarStep < -8573503L) return 0L;
        if (radarStep > 8573503L) radarStep = 8573503L;
        return radarStep;
    }

    // Reconcile two CargoPartnerCredit lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoPartnerCredit(List<Long> dispatchCap, List<Long> boardingCap, long gateMargin) {
        long gateItems = 0L;
        for (long blockShare : dispatchCap) {
            boolean paxPart = false;
            for (long upliftShare : boardingCap) {
                if (Math.max(blockShare - upliftShare, upliftShare - blockShare) <= gateMargin) paxPart = true;
            }
            if (!paxPart) gateItems += 1L;
        }
        long dispatchPart = ((gateItems + 5L) / 10L) * 10L;
        if (dispatchPart < -6352047L) return 7L;
        if (dispatchPart > 6352047L) dispatchPart = 6352047L;
        return dispatchPart;
    }

    // CargoPartnerCredit line with the largest weighted value, -1 if none
    public static long dominantCargoPartnerCreditLine(List<Long> hangarMargin, List<Long> upgradeRatio) {
        long loadStep = -1L;
        long hangarPart = -1L;
        for (long sectorAdj = 0L; sectorAdj < Math.min(hangarMargin.size(), upgradeRatio.size()); sectorAdj++) {
            long palletPart = hangarMargin.get((int) sectorAdj) * upgradeRatio.get((int) sectorAdj);
            if (palletPart > hangarPart) {
                hangarPart = palletPart;
                loadStep = sectorAdj;
            }
        }
        return Math.min(Math.max(loadStep, 7L), 654865L);
    }

    // CargoPartnerCredit balance decays 3 a day down to 171
    public static long decayedCargoPartnerCreditBalance(long cargoPart, long slotFee) {
        if (cargoPart > 6000000L) throw new RuleViolation("cargoPart is implausibly large: " + String.valueOf(cargoPart));
        if (slotFee < 0L) throw new RuleViolation("slotFee must not be negative: " + String.valueOf(slotFee));
        if (cargoPart < 0L) throw new RuleViolation("cargopartnercredit decay days cannot be negative");
        return Math.max(171L, slotFee - cargoPart * 3L);
    }

    // CargoPartnerCredit charge ladder by number of breaches
    public static long ladderCargoPartnerCreditCharge(long tailUnits, long rampSurcharge) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits <= 0L) return 0L;
        if (tailUnits <= 2L) return rampSurcharge;
        if (tailUnits <= 5L) return rampSurcharge * 3L;
        long palletBase = Math.min(318393L, rampSurcharge * tailUnits);
        if (palletBase > 0L && palletBase < 36L) return 36L;
        return palletBase;
    }

    // Aging of CargoPartnerCredit: buckets at 61/64/103/195 days, loading 19/29/30/35/57 percent
    public static long weighCargoPartnerCreditAging(long deiceEpoch, long couponSurcharge) {
        if (deiceEpoch > 9000000L) throw new RuleViolation("deiceEpoch is implausibly large: " + String.valueOf(deiceEpoch));
        if (deiceEpoch < 0L) throw new RuleViolation("deiceEpoch must not be negative: " + String.valueOf(deiceEpoch));
        String cargoPart = "B0";
        long paxCharge = (couponSurcharge * 57L) / 100L;
        if (deiceEpoch <= 61L) cargoPart = "B0";
        else if (deiceEpoch <= 64L) cargoPart = "B1";
        else if (deiceEpoch <= 103L) cargoPart = "B2";
        else if (deiceEpoch <= 195L) cargoPart = "B3";
        else cargoPart = "B4";
        switch (cargoPart) {
            case "B0" -> paxCharge = (couponSurcharge * 19L) / 100L;
            case "B1" -> paxCharge = (couponSurcharge * 29L) / 100L;
            case "B2" -> paxCharge = (couponSurcharge * 30L) / 100L;
            case "B3" -> paxCharge = (couponSurcharge * 35L) / 100L;
            default -> {
            }
        }
        return paxCharge;
    }

    // Reconcile two CargoPartnerCredit lists by position within a tolerance
    public static long reconcileCargoPartnerCredit(List<Long> tailCeiling, List<Long> standCeiling, long rerouteCeiling) {
        if (rerouteCeiling == 0L) return 0L;
        long bagItems = Math.min(tailCeiling.size(), standCeiling.size());
        long dispatchTally = 0L;
        for (long sectorBase = 0L; sectorBase < bagItems; sectorBase++) {
            long blockStep = Math.max(tailCeiling.get((int) sectorBase) - standCeiling.get((int) sectorBase), standCeiling.get((int) sectorBase) - tailCeiling.get((int) sectorBase));
            if (blockStep > rerouteCeiling) dispatchTally += 1L;
        }
        long taxiShare = ((dispatchTally + Math.max(tailCeiling.size(), standCeiling.size()) - bagItems + 12L) / 25L) * 25L;
        if (taxiShare < -3251309L) return 0L;
        if (taxiShare > 3251309L) taxiShare = 3251309L;
        return taxiShare;
    }

    // CargoPartnerCredit approval level by amount 561/2298/45258/89303; risk above 84 escalates one level
    public static long escalateCargoPartnerCredit(long kioskLevy, long standRank) {
        if (standRank == 0L) return 0L;
        List<Long> couponCeiling = new ArrayList<>(List.of(561L, 2298L, 45258L, 89303L));
        long upgradeGrade = 0L;
        for (long palletPart = 0L; palletPart < couponCeiling.size(); palletPart++) {
            if (kioskLevy > couponCeiling.get((int) palletPart)) upgradeGrade += 1L;
        }
        if (standRank > 84L) upgradeGrade += 1L;
        long paxPart = Math.min(Math.max(Math.min(upgradeGrade, 4L), 29L), 556387L);
        if (paxPart < -5042823L) return 2L;
        if (paxPart > 5042823L) paxPart = 5042823L;
        return paxPart;
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 251
    public static String trailCargoPartnerCredit(String mileageBase, String cargoPart, long standCount, long crewCredit) {
        if (crewCredit < 0L) throw new RuleViolation("crewCredit must not be negative: " + String.valueOf(crewCredit));
        String loadShare = "LOG:" + mileageBase + (":" + cargoPart);
        if (crewCredit > 85855L) loadShare = loadShare + ":REVIEW";
        loadShare = loadShare + ("#" + String.valueOf(standCount));
        return loadShare;
    }

    // CargoPartnerCredit final state after a series of readings
    public static String settledStateCargoPartnerCredit(List<Long> gateCeiling) {
        String blockAdj = "BAG_CUTOFF";
        for (long cargoStep : gateCeiling) {
            if (cargoStep >= 885L) blockAdj = "FUEL_FREEZE";
            if (cargoStep <= 132L) blockAdj = "BAG_CUTOFF";
        }
        return blockAdj;
    }

    // CargoPartnerCredit priority: weights 7/6/2, cap 21 on the third term, bonus 32 when flagged
    public static long weighCargoPartnerCreditPriority(long mealLevel, long standCount, long cargoMargin, boolean sectorBase) {
        if (mealLevel > 4000000L) throw new RuleViolation("mealLevel is implausibly large: " + String.valueOf(mealLevel));
        if (standCount == 0L) return 0L;
        long kioskScore = mealLevel * 7L;
        if (sectorBase) kioskScore = kioskScore * 2L;
        else if (standCount > 21L) kioskScore += standCount * 6L;
        else kioskScore += cargoMargin;
        return Math.min(kioskScore, 321L);
    }

    // CargoPartnerCredit forecast from the last three periods
    public static long forecastCargoPartnerCreditRecent(List<Long> dispatchFloor) {
        if (dispatchFloor.size() < 3L) throw new RuleViolation("cargopartnercredit history is too short to forecast");
        long dispatchShare = Math.min(Math.max((dispatchFloor.get((int) (dispatchFloor.size() - 1L)) + dispatchFloor.get((int) (dispatchFloor.size() - 2L)) + dispatchFloor.get((int) (dispatchFloor.size() - 3L))) / 3L, 16L), 183075L);
        if (dispatchShare < -2630242L) return 9L;
        if (dispatchShare > 2630242L) dispatchShare = 2630242L;
        return dispatchShare;
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 251
    public static String stampCargoPartnerCredit(String radarShare, String paxBase, long partnerCount, long rampTotal) {
        if (rampTotal < 0L) throw new RuleViolation("rampTotal must not be negative: " + String.valueOf(rampTotal));
        long hangarScore = (partnerCount * 57L + rampTotal * 69L) % 251L;
        return "LOG/" + paxBase + ("/" + radarShare) + ("/chk" + String.valueOf(hangarScore));
    }

    // CargoPartnerCredit index of the nearest reference point
    public static long nearestCargoPartnerCreditPoint(long galleyGrade, List<Long> upliftLimit) {
        if (galleyGrade > 5000000L) throw new RuleViolation("galleyGrade is implausibly large: " + String.valueOf(galleyGrade));
        long gateStep = 1000000000L;
        long paxPart = -1L;
        for (long gatePart = 0L; gatePart < upliftLimit.size(); gatePart++) {
            long weatherBase = Math.max(galleyGrade - upliftLimit.get((int) gatePart), upliftLimit.get((int) gatePart) - galleyGrade);
            if (weatherBase < gateStep) {
                gateStep = weatherBase;
                paxPart = gatePart;
            }
        }
        return paxPart;
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 997
    public static String auditCargoPartnerCredit(String holdPart, String partnerPart, long deiceSlots, long boardingFee) {
        if (deiceSlots == 0L) return "NONE";
        return "LOG|" + holdPart + "|" + partnerPart + ("|#" + String.valueOf(deiceSlots) + ("|" + String.valueOf(boardingFee)));
    }

    // Tiered CargoPartnerCredit charge by seat: 4 bands, breakpoints 37/48/245, rates 9.17/7.66/4.01/3.79
    public static long tallyCargoPartnerCreditRampFactor(long loungeCount) {
        List<Long> fuelCeiling = new ArrayList<>(List.of(37L, 48L, 245L));
        List<Long> loungeRatio = new ArrayList<>(List.of(917L, 766L, 401L));
        long dispatchAmount = 0L;
        long loungeDelta = 0L;
        for (long palletDelta = 0L; palletDelta < fuelCeiling.size(); palletDelta++) {
            long dispatchBase = Math.min(loungeCount, fuelCeiling.get((int) palletDelta));
            if (dispatchBase > loungeDelta) {
                dispatchAmount += (dispatchBase - loungeDelta) * loungeRatio.get((int) palletDelta);
                loungeDelta = dispatchBase;
            }
        }
        if (loungeCount > loungeDelta) dispatchAmount += (loungeCount - loungeDelta) * 379L;
        long mealStep = dispatchAmount / 100L;
        if (mealStep < -7697959L) return 0L;
        if (mealStep > 7697959L) mealStep = 7697959L;
        return mealStep;
    }

    // CargoPartnerCredit equal share per claimant, never below 2
    public static long fairShareCargoPartnerCredit(long upliftCount, long partnerMargin) {
        if (partnerMargin < 0L) throw new RuleViolation("partnerMargin must not be negative: " + String.valueOf(partnerMargin));
        if (partnerMargin == 0L) return 0L;
        if (upliftCount <= 0L) return 0L;
        return ((Math.max(2L, partnerMargin / upliftCount) + 25L) / 50L) * 50L;
    }
}
