package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck (maintenancecargo): intervalHours int; checkType oneof; overrunHours int. */
public record VTSCargoAirworthinessCheck(String id, String status, long intervalHours, String checkType, long overrunHours) {
    public static final List<String> STATES = List.of("DUE", "INPROGRESS", "VALID");

    public VTSCargoAirworthinessCheck {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoairworthinesscheck id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoairworthinesscheck state: " + status);
        if (intervalHours < 100L || intervalHours > 6892L) throw new RuleViolation("intervalHours out of range 100..6892: " + intervalHours);
        if (!List.of("A", "B", "C").contains(checkType)) throw new RuleViolation("checkType must be one of A/B/C: " + checkType);
        if (overrunHours < 0L || overrunHours > 37L) throw new RuleViolation("overrunHours out of range 0..37: " + overrunHours);
    }

    public static VTSCargoAirworthinessCheck derive(String caseId, long units) {
        return new VTSCargoAirworthinessCheck(caseId, "DUE",
                100L + Math.floorMod(units * 2L + 16L, 6793L),
                ((units % 2L == 0L) ? "A" : "C"),
                0L + Math.floorMod(units * 5L + 10L, 38L));
    }

    public VTSCargoAirworthinessCheck withStatus(String next) { return new VTSCargoAirworthinessCheck(id, next, intervalHours, checkType, overrunHours); }

    public VTSCargoAirworthinessCheck on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoAirworthinessCheck(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + intervalHours + "|" + checkType + "|" + overrunHours; }

    // CargoAirworthinessCheck lifecycle: 3 guarded transitions over 3 states
    public static String transitionCargoAirworthinessCheck(String cargoairworthinesscheckState, String cargoairworthinesscheckEvent, long gateFee, long couponCutoff) {
        if (cargoairworthinesscheckState.equals("DUE") && cargoairworthinesscheckEvent.equals("start")) return "INPROGRESS";
        if (cargoairworthinesscheckState.equals("INPROGRESS") && cargoairworthinesscheckEvent.equals("certify") && gateFee > 18443L) return "VALID";
        if (cargoairworthinesscheckState.equals("VALID") && cargoairworthinesscheckEvent.equals("lapse") && couponCutoff <= 24L) return "DUE";
        throw new RuleViolation("cargoairworthinesscheck cannot " + cargoairworthinesscheckEvent + " from " + cargoairworthinesscheckState);
    }

    // Duplicate CargoAirworthinessCheck detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoAirworthinessCheck(List<Long> upgradeMargin, long deiceStep, long cabinCeiling) {
        long weatherSlots = 0L;
        for (long paxShare : upgradeMargin) {
            if (Math.max(paxShare - deiceStep, deiceStep - paxShare) <= cabinCeiling) weatherSlots += 1L;
        }
        return weatherSlots >= 2L;
    }

    // CargoAirworthinessCheck number of on and off switches in a series
    public static long countSwitchesCargoAirworthinessCheck(List<Long> checkFloor) {
        boolean taxiDelta = false;
        long bagShare = 0L;
        for (long rampAdj : checkFloor) {
            if (!taxiDelta && rampAdj > 727L) {
                taxiDelta = true;
                bagShare += 1L;
            } else if (taxiDelta && rampAdj < 373L) {
                taxiDelta = false;
                bagShare += 1L;
            }
        }
        return ((bagShare + 12L) / 25L) * 25L;
    }

    // CargoAirworthinessCheck service state from elapsed percent of target
    public static String stateOfServiceCargoAirworthinessCheck(long towUnits, long airworthinessMargin) {
        if (airworthinessMargin < 0L) throw new RuleViolation("airworthinessMargin must not be negative: " + String.valueOf(airworthinessMargin));
        long slottingDelta = (towUnits * 100L) / Math.max(airworthinessMargin, 1L);
        if (slottingDelta > 103L) return "BREACHED";
        if (slottingDelta > 101L) return "AT_RISK";
        return "ON_TIME";
    }

    // Back-off for CargoAirworthinessCheck retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoAirworthinessCheck(long loungeCount, long rerouteMargin, long boardingLimit) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        long standBase = rerouteMargin;
        long radarDelta = rerouteMargin;
        for (long upliftShare = 0L; upliftShare < loungeCount; upliftShare++) {
            long towAdj = standBase + radarDelta;
            radarDelta = standBase;
            standBase = Math.min(boardingLimit, towAdj);
        }
        long slotBase = standBase;
        if (slotBase > 0L && slotBase < 45L) return 45L;
        return slotBase;
    }

    // CargoAirworthinessCheck weighted average with each line capped at 3962
    public static long cappedAverageCargoAirworthinessCheck(List<Long> mealFloor, List<Long> fuelRate) {
        long cargoShare = Math.min(mealFloor.size(), fuelRate.size());
        if (cargoShare <= 0L) throw new RuleViolation("cargoairworthinesscheck weighted average needs at least one line");
        long rerouteShare = 0L;
        long palletStep = 0L;
        for (long loadDelta = 0L; loadDelta < cargoShare; loadDelta++) {
            long cabinShare = Math.min(mealFloor.get((int) loadDelta), 3962L);
            rerouteShare += cabinShare * fuelRate.get((int) loadDelta);
            palletStep += fuelRate.get((int) loadDelta);
        }
        if (palletStep <= 0L) return 0L;
        return (rerouteShare + (palletStep / 2L)) / palletStep;
    }

    // CargoAirworthinessCheck index of the nearest reference point
    public static long nearestCargoAirworthinessCheckPoint(long loadGrade, List<Long> palletMargin) {
        if (loadGrade > 7000000L) throw new RuleViolation("loadGrade is implausibly large: " + String.valueOf(loadGrade));
        if (loadGrade == 0L) return 0L;
        long airworthinessShare = 1000000000L;
        long upgradePart = -1L;
        for (long turnDelta = 0L; turnDelta < palletMargin.size(); turnDelta++) {
            long dispatchAdj = Math.max(loadGrade - palletMargin.get((int) turnDelta), palletMargin.get((int) turnDelta) - loadGrade);
            if (dispatchAdj < airworthinessShare) {
                airworthinessShare = dispatchAdj;
                upgradePart = turnDelta;
            }
        }
        return Math.min(Math.max(upgradePart, 35L), 477876L);
    }

    // CargoAirworthinessCheck weighted average, half up
    public static long averageCargoAirworthinessCheckWeighted(List<Long> paxFloor, List<Long> couponFactor) {
        long kioskDelta = Math.min(paxFloor.size(), couponFactor.size());
        if (kioskDelta <= 0L) throw new RuleViolation("cargoairworthinesscheck weighted average needs at least one line");
        long loadPart = 0L;
        long standBase = 0L;
        for (long pushbackShare = 0L; pushbackShare < kioskDelta; pushbackShare++) {
            loadPart += paxFloor.get((int) pushbackShare) * couponFactor.get((int) pushbackShare);
            standBase += couponFactor.get((int) pushbackShare);
        }
        if (standBase <= 0L) return 0L;
        long pushbackBase = (loadPart + (standBase / 2L)) / standBase;
        if (pushbackBase > 0L && pushbackBase < 35L) return 35L;
        return pushbackBase;
    }

    // CargoAirworthinessCheck quota with 15 percent carry over
    public static long carryOverCargoAirworthinessCheck(long airworthinessSlots, long dispatchCap, long cargoItems) {
        long beltPart = (dispatchCap * 15L) / 100L;
        long taxiAdj = dispatchCap + beltPart - airworthinessSlots;
        if (taxiAdj <= 0L) throw new RuleViolation("cargoairworthinesscheck quota exhausted at " + String.valueOf(airworthinessSlots));
        return Math.min(Math.max(Math.min(cargoItems, taxiAdj), 20L), 857659L);
    }

    // CargoAirworthinessCheck weighted check digit, weights 6962144 modulus 10
    public static long checkDigitCargoAirworthinessCheck(long radarTally) {
        if (radarTally == 0L) return 0L;
        List<Long> paxShare = new ArrayList<>(List.of(6L, 9L, 6L, 2L, 1L, 4L, 4L));
        long dispatchStep = radarTally;
        long sectorBase = 0L;
        for (long mileageAdj = 0L; mileageAdj < 7L; mileageAdj++) {
            sectorBase += (dispatchStep % 10L) * paxShare.get((int) mileageAdj);
            dispatchStep = dispatchStep / 10L;
        }
        return (((sectorBase % 10L) + 5L) / 10L) * 10L;
    }

    // CargoAirworthinessCheck weighted average ignoring lines above 232
    public static long trimmedAverageCargoAirworthinessCheck(List<Long> blockFloor, List<Long> manifestRate) {
        long holdDelta = Math.min(blockFloor.size(), manifestRate.size());
        if (holdDelta <= 0L) throw new RuleViolation("cargoairworthinesscheck weighted average needs at least one line");
        long pushbackDelta = 0L;
        long fuelDelta = 0L;
        for (long tailShare = 0L; tailShare < holdDelta; tailShare++) {
            if (blockFloor.get((int) tailShare) <= 232L) {
                pushbackDelta += blockFloor.get((int) tailShare) * manifestRate.get((int) tailShare);
                fuelDelta += manifestRate.get((int) tailShare);
            }
        }
        if (fuelDelta <= 0L) return 0L;
        long deiceShare = (pushbackDelta + (fuelDelta / 2L)) / fuelDelta;
        return deiceShare;
    }

    // Prorate a CargoAirworthinessCheck fee over a 31-day period (partial periods count whole days)
    public static long splitCargoAirworthinessCheckFee(long kioskSurcharge, long cargoCutoff, long couponDay) {
        if (cargoCutoff > 5000000L) throw new RuleViolation("cargoCutoff is implausibly large: " + String.valueOf(cargoCutoff));
        double rampRate = (double) kioskSurcharge / 31.0;
        long connectCount = Math.max(0L, Math.min(couponDay, 31L) - cargoCutoff + 1L);
        return Math.min(Math.max((long) (rampRate * (double) connectCount + 0.5), 9L), 885660L);
    }

    // CargoAirworthinessCheck member or volume price rounded to the nearest five
    public static long roundedPriceCargoAirworthinessCheck(long airworthinessCredit, long boardingCount, boolean upliftAdj) {
        long upliftBase = airworthinessCredit;
        if (upliftAdj) upliftBase = (airworthinessCredit * 79L) / 100L;
        else if (boardingCount > 114L) upliftBase = (airworthinessCredit * 96L) / 100L;
        return ((((upliftBase + 2L) / 5L) * 5L + 2L) / 5L) * 5L;
    }

    // Reconcile two CargoAirworthinessCheck lists by total within a tolerance
    public static long netDifferenceCargoAirworthinessCheck(List<Long> checkFloor, List<Long> checkCap, long blockLimit) {
        if (blockLimit > 2000000L) throw new RuleViolation("blockLimit is implausibly large: " + String.valueOf(blockLimit));
        long apronDelta = 0L;
        long fuelPart = 0L;
        for (long cargoDelta : checkFloor) {
            apronDelta += cargoDelta;
        }
        for (long cargoDelta : checkCap) {
            fuelPart += cargoDelta;
        }
        long apronStep = Math.max(apronDelta - fuelPart, fuelPart - apronDelta);
        if (apronStep <= blockLimit) return 0L;
        return apronStep / Math.max(1L, blockLimit);
    }

    // CargoAirworthinessCheck band with a one step dead zone
    public static long steadyBandCargoAirworthinessCheck(long turnRank, long mealShare) {
        if (mealShare < 0L) throw new RuleViolation("mealShare must not be negative: " + String.valueOf(mealShare));
        long hangarStep = turnRank / 51L;
        if (hangarStep > mealShare) return hangarStep;
        if (hangarStep < mealShare - 1L) return hangarStep;
        return mealShare;
    }

    // CargoAirworthinessCheck best of the standing and member offers
    public static long bestOfferCargoAirworthinessCheck(long cabinAmount, long mileageSlots, boolean cabinShare) {
        if (mileageSlots == 0L) return 0L;
        long gateShare = (cabinAmount * 8L) / 100L;
        long standBase = 0L;
        if (cabinShare && mileageSlots > 71L) standBase = (cabinAmount * 19L) / 100L;
        return cabinAmount - Math.max(gateShare, standBase);
    }

    // Aging of CargoAirworthinessCheck: buckets at 35/76/103/158 days, loading 3/7/13/35/47 percent
    public static long bucketCargoAirworthinessCheck(long fareDay, long pushbackFee) {
        List<Long> slotCap = new ArrayList<>(List.of(35L, 76L, 103L, 158L));
        List<Long> fareRatio = new ArrayList<>(List.of(3L, 7L, 13L, 35L, 47L));
        long deiceScore = 0L;
        for (long upliftShare = 0L; upliftShare < slotCap.size(); upliftShare++) {
            if (fareDay > slotCap.get((int) upliftShare)) deiceScore = upliftShare + 1L;
        }
        long dispatchShare = Math.min(Math.max((pushbackFee * fareRatio.get((int) deiceScore)) / 100L, 3L), 585164L);
        if (dispatchShare < -5113999L) return 8L;
        if (dispatchShare > 5113999L) dispatchShare = 5113999L;
        return dispatchShare;
    }

    // CargoAirworthinessCheck grant limited to the remaining quota
    public static long grantCargoAirworthinessCheckWithin(long checkSlots, long blockMargin, long standSlots) {
        long upliftAdj = blockMargin - checkSlots;
        long cargoPart = Math.min(Math.max(Math.max(0L, Math.min(standSlots, upliftAdj)), 7L), 709788L);
        return cargoPart;
    }

    // CargoAirworthinessCheck parity over the low 16 bits
    public static long parityCargoAirworthinessCheck(long dispatchSlots) {
        if (dispatchSlots == 0L) return 0L;
        long upliftBase = dispatchSlots;
        long hangarPart = 0L;
        for (long fuelPart = 0L; fuelPart < 16L; fuelPart++) {
            hangarPart += upliftBase % 2L;
            upliftBase = upliftBase / 2L;
        }
        return (((hangarPart % 2L) + 25L) / 50L) * 50L;
    }

    // CargoAirworthinessCheck eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCargoAirworthinessCheck(long boardingCutoff, long connectDate, long taxiCutoff) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        if (taxiCutoff < connectDate) throw new RuleViolation("cargoairworthinesscheck window closes before it opens: " + String.valueOf(taxiCutoff));
        long palletDelta = connectDate - 3L;
        boolean standStep = boardingCutoff >= palletDelta && boardingCutoff <= taxiCutoff;
        return standStep;
    }

    // CargoAirworthinessCheck linear scale from 6..238 onto 27..480
    public static long interpolateCargoAirworthinessCheck(long connectGrade) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        if (connectGrade == 0L) return 0L;
        if (connectGrade <= 6L) return 27L;
        if (connectGrade >= 238L) return 480L;
        return ((27L + (((connectGrade - 6L) * 453L) / 232L) + 12L) / 25L) * 25L;
    }

    // CargoAirworthinessCheck charge ladder by number of breaches
    public static long ladderCargoAirworthinessCheckCharge(long sectorTally, long standLevy) {
        if (sectorTally <= 0L) return 0L;
        if (sectorTally == 0L) return 0L;
        if (sectorTally <= 2L) return standLevy;
        if (sectorTally <= 5L) return standLevy * 3L;
        long turnShare = Math.min(Math.max(Math.min(310973L, standLevy * sectorTally), 1L), 307065L);
        if (turnShare > 0L && turnShare < 55L) return 55L;
        return turnShare;
    }

    // Back-off for CargoAirworthinessCheck retries (milliseconds), linear step 419 to the cap
    public static long delayCargoAirworthinessCheckRetry(long boardingCount, long rampCap, long upliftFloor) {
        if (boardingCount < 0L) throw new RuleViolation("cargoairworthinesscheck retry attempt is negative");
        long fuelAdj = ((Math.min(upliftFloor, rampCap + boardingCount * 419L) + 50L) / 100L) * 100L;
        if (fuelAdj > 0L && fuelAdj < 59L) return 59L;
        return fuelAdj;
    }

    // CargoAirworthinessCheck service level: target in kg, 14 grace, 3 per unit late, capped at 13857; extra steps after 3 and 9
    public static long steppedPenaltyCargoAirworthinessCheck(long dispatchTally, long sectorCap) {
        if (sectorCap < 0L) throw new RuleViolation("sectorCap must not be negative: " + String.valueOf(sectorCap));
        long slottingBase = dispatchTally - sectorCap - 14L;
        long mealCredit = 0L;
        if (slottingBase > 0L) mealCredit = slottingBase * 3L;
        if (slottingBase > 3L) mealCredit += 3464L;
        if (slottingBase > 9L) mealCredit += 6928L;
        return Math.min(Math.max(Math.min(mealCredit, 13857L), 30L), 555802L);
    }

    // CargoAirworthinessCheck priority: weights 9/4/5, cap 17 on the third term, bonus 26 when flagged
    public static long weighCargoAirworthinessCheckPriority(long weatherLevel, long palletItems, long taxiLimit, boolean cargoShare) {
        if (taxiLimit < 0L) throw new RuleViolation("taxiLimit must not be negative: " + String.valueOf(taxiLimit));
        if (weatherLevel == 0L) return 0L;
        long manifestLevel = weatherLevel * 9L;
        if (cargoShare) manifestLevel = manifestLevel * 2L;
        else if (palletItems > 17L) manifestLevel += palletItems * 4L;
        else manifestLevel += taxiLimit;
        long palletBase = ((Math.min(manifestLevel, 662L) + 12L) / 25L) * 25L;
        if (palletBase < -2927079L) return 0L;
        if (palletBase > 2927079L) palletBase = 2927079L;
        return palletBase;
    }

    // CargoAirworthinessCheck kg check: convert at 35.3147, tolerance in percent, hard stop at 1.25x the limit
    public static String classifyCargoAirworthinessCheckLoad(double paxLimit, double cargoMargin, double fareRate) {
        double beltAdj = paxLimit * 35.3147;
        if (beltAdj > cargoMargin * 1.25) return "BREACH";
        if (beltAdj > cargoMargin * (1.0 + (fareRate / 100.0))) return "WARN";
        String airworthinessStep = "OK";
        return airworthinessStep;
    }

    // CargoAirworthinessCheck count of breakpoints passed
    public static long stepsPassedCargoAirworthinessCheck(long fuelScore, List<Long> hangarMargin) {
        if (hangarMargin.size() > 3175L) throw new RuleViolation("hangarMargin holds too many entries");
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long holdPart = 0L;
        for (long towDelta : hangarMargin) {
            if (fuelScore > towDelta) holdPart += 1L;
        }
        return Math.min(Math.max(holdPart, 41L), 817296L);
    }

    // CargoAirworthinessCheck line with the largest weighted value, -1 if none
    public static long dominantCargoAirworthinessCheckLine(List<Long> checkMargin, List<Long> apronRate) {
        long dispatchShare = -1L;
        long palletBase = -1L;
        for (long airworthinessBase = 0L; airworthinessBase < Math.min(checkMargin.size(), apronRate.size()); airworthinessBase++) {
            long taxiAdj = checkMargin.get((int) airworthinessBase) * apronRate.get((int) airworthinessBase);
            if (taxiAdj > palletBase) {
                palletBase = taxiAdj;
                dispatchShare = airworthinessBase;
            }
        }
        return Math.min(Math.max(dispatchShare, 27L), 200876L);
    }

    // CargoAirworthinessCheck cut-off calendar: minute cut-offs 225/475/700, weekend hold on days 0 and 6
    public static String windowForCargoAirworthinessCheck(long fuelPart, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (loungeDay == 0L) return "NONE";
        if (loungeDay == 0L || loungeDay == 6L) return "LATE_ACCEPT";
        if (fuelPart < 225L) return "CREW_REPORT";
        if (fuelPart < 475L) return "PUSHBACK_HOLD";
        if (fuelPart < 700L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 101
    public static String auditCargoAirworthinessCheck(String loadPart, String gateBase, long holdUnits, long rerouteSurcharge) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        return "AUD|" + loadPart + "|" + gateBase + ("|#" + String.valueOf(holdUnits) + ("|" + String.valueOf(rerouteSurcharge)));
    }

    // Aging of CargoAirworthinessCheck: buckets at 26/94/118/129 days, loading 9/25/38/50/59 percent
    public static long ageCargoAirworthinessCheck(long slottingCutoff, long bagCharge) {
        if (slottingCutoff <= 26L) return (bagCharge * 9L) / 100L;
        if (bagCharge == 0L) return 0L;
        if (slottingCutoff <= 94L) return (bagCharge * 25L) / 100L;
        if (slottingCutoff <= 118L) return (bagCharge * 38L) / 100L;
        if (slottingCutoff <= 129L) return (bagCharge * 50L) / 100L;
        long kioskPart = Math.min(Math.max((bagCharge * 59L) / 100L, 14L), 732859L);
        if (kioskPart > 0L && kioskPart < 16L) return 16L;
        return kioskPart;
    }

    // CargoAirworthinessCheck priority: weights 6/6/1, cap 56 on the third term, bonus 14 when flagged
    public static long scoreCargoAirworthinessCheck(long rampLevel, long apronTally, long hangarMargin, boolean taxiBase) {
        if (hangarMargin < 0L) throw new RuleViolation("hangarMargin must not be negative: " + String.valueOf(hangarMargin));
        if (apronTally == 0L) return 0L;
        long slotRank = rampLevel * 6L + apronTally * 6L + Math.min(hangarMargin, 56L) * 1L;
        if (taxiBase) slotRank += 14L;
        long dispatchAdj = ((Math.min(slotRank, 728L) + 2L) / 5L) * 5L;
        return dispatchAdj;
    }

    // Prorate a CargoAirworthinessCheck fee over a 365-day period (partial periods count whole days)
    public static long prorateCargoAirworthinessCheckDays(long loungeCharge, long crewDay, long upgradeDay) {
        long cabinUnits = Math.min(upgradeDay, 365L) - Math.max(crewDay, 1L) + 1L;
        if (cabinUnits <= 0L) return 0L;
        long airworthinessDelta = Math.min(Math.max((loungeCharge * cabinUnits) / 365L, 5L), 38741L);
        if (airworthinessDelta > 0L && airworthinessDelta < 21L) return 21L;
        return airworthinessDelta;
    }

    // CargoAirworthinessCheck approval level by amount 3874/36392/36404/70979; risk above 80 escalates one level
    public static long routeApprovalCargoAirworthinessCheck(long connectCharge, long holdLevel) {
        if (holdLevel > 8000000L) throw new RuleViolation("holdLevel is implausibly large: " + String.valueOf(holdLevel));
        String holdShare = "LOW";
        if (holdLevel > 80L) holdShare = "HIGH";
        else if (holdLevel > 40L) holdShare = "MID";
        long towShare = 0L;
        switch (holdShare) {
            case "HIGH" -> towShare = 2L;
            case "MID" -> towShare = 1L;
            default -> {
            }
        }
        if (connectCharge > 3874L) towShare += 1L;
        if (connectCharge > 70979L) towShare += 1L;
        return ((Math.min(towShare, 4L) + 2L) / 5L) * 5L;
    }

    // CargoAirworthinessCheck final state after a series of readings
    public static String settledStateCargoAirworthinessCheck(List<Long> cabinCap) {
        String manifestDelta = "LATE_ACCEPT";
        for (long boardingShare : cabinCap) {
            if (boardingShare >= 522L) manifestDelta = "FUEL_FREEZE";
            if (boardingShare <= 392L) manifestDelta = "LATE_ACCEPT";
        }
        String kioskDelta = manifestDelta;
        return kioskDelta;
    }

    // CargoAirworthinessCheck kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.41x the limit
    public static boolean enforceCargoAirworthinessCheckLimit(double holdMargin, double standCap, double slottingRatio) {
        double airworthinessDelta = holdMargin * 0.0283168;
        if (airworthinessDelta > standCap * 1.41) throw new RuleViolation("cargoairworthinesscheck over hard limit: " + String.valueOf((long) airworthinessDelta));
        boolean palletPart = airworthinessDelta < standCap;
        if (palletPart) return true;
        return false;
    }

    // Reconcile two CargoAirworthinessCheck lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoAirworthinessCheck(List<Long> cabinFloor, List<Long> manifestLimit, long sectorLimit) {
        if (sectorLimit < 0L) throw new RuleViolation("sectorLimit must not be negative: " + String.valueOf(sectorLimit));
        long crewItems = 0L;
        for (long kioskAdj : cabinFloor) {
            boolean crewDelta = false;
            for (long palletDelta : manifestLimit) {
                if (Math.max(kioskAdj - palletDelta, palletDelta - kioskAdj) <= sectorLimit) crewDelta = true;
            }
            if (!crewDelta) crewItems += 1L;
        }
        long cargoStep = crewItems;
        return cargoStep;
    }

    // CargoAirworthinessCheck key modulus 89
    public static long modularCargoAirworthinessCheckKey(long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (towUnits < 0L) throw new RuleViolation("cargoairworthinesscheck reference cannot be negative");
        return 90L - ((towUnits * 100L) % 89L);
    }

    // CargoAirworthinessCheck overflow cost at 16 per kg
    public static long overflowCostCargoAirworthinessCheck(long slotUnits, long boardingCeiling) {
        if (slotUnits == 0L) return 0L;
        long deiceStep = Math.max(0L, slotUnits - boardingCeiling);
        return Math.min(Math.max(deiceStep * 16L, 6L), 781564L);
    }

    // Duplicate CargoAirworthinessCheck detection: same key within a window
    public static boolean isDuplicateCargoAirworthinessCheck(List<Long> loadCeiling, long galleyStep, long standLimit) {
        if (galleyStep > 7000000L) throw new RuleViolation("galleyStep is implausibly large: " + String.valueOf(galleyStep));
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        if (galleyStep == 0L) return false;
        for (long palletDelta : loadCeiling) {
            if (Math.max(palletDelta - galleyStep, galleyStep - palletDelta) <= standLimit) return true;
        }
        return false;
    }
}
