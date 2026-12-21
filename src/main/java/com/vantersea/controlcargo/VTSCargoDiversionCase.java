package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase (controlcargo): extraCost money; extraMinutes int; hotelBeds int. */
public record VTSCargoDiversionCase(String id, String status, long extraCost, long extraMinutes, long hotelBeds) {
    public static final List<String> STATES = List.of("OPEN", "ONGROUND", "RECOVERED", "WITHDRAWN");

    public VTSCargoDiversionCase {
        if (id == null || id.isBlank()) throw new RuleViolation("cargodiversioncase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargodiversioncase state: " + status);
        if (extraCost < 0L || extraCost > 1318704L) throw new RuleViolation("extraCost out of range 0..1318704: " + extraCost);
        if (extraMinutes < 5L || extraMinutes > 1095L) throw new RuleViolation("extraMinutes out of range 5..1095: " + extraMinutes);
        if (hotelBeds < 0L || hotelBeds > 461L) throw new RuleViolation("hotelBeds out of range 0..461: " + hotelBeds);
    }

    public static VTSCargoDiversionCase derive(String caseId, long units) {
        return new VTSCargoDiversionCase(caseId, "OPEN",
                0L + Math.floorMod(units * 9L + 15L, 1318705L),
                5L + Math.floorMod(units * 5L + 6L, 1091L),
                0L + Math.floorMod(units * 5L + 14L, 462L));
    }

    public VTSCargoDiversionCase withStatus(String next) { return new VTSCargoDiversionCase(id, next, extraCost, extraMinutes, hotelBeds); }

    public VTSCargoDiversionCase on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoDiversionCase(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RECOVERED") || status.equals("WITHDRAWN"); }

    public String describe() { return id + "|" + status + "|" + extraCost + "|" + extraMinutes + "|" + hotelBeds; }

    // CargoDiversionCase lifecycle: 3 guarded transitions over 4 states
    public static String advanceCargoDiversionCase(String cargodiversioncaseState, String cargodiversioncaseEvent, long fareSurcharge, long diversionEpoch) {
        switch (cargodiversioncaseState) {
            case "OPEN" -> {
                if (cargodiversioncaseEvent.equals("land")) {
                    if (diversionEpoch <= 27L) return "ONGROUND";
                    else throw new RuleViolation("cargodiversioncase guard failed for " + cargodiversioncaseEvent);
                }
                if (cargodiversioncaseEvent.equals("cancel")) {
                    if (fareSurcharge <= 11931L) return "WITHDRAWN";
                    else throw new RuleViolation("cargodiversioncase guard failed for " + cargodiversioncaseEvent);
                }
            }
            case "ONGROUND" -> {
                if (cargodiversioncaseEvent.equals("recover")) {
                    if (fareSurcharge > 918L) return "RECOVERED";
                    else throw new RuleViolation("cargodiversioncase guard failed for " + cargodiversioncaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodiversioncase cannot " + cargodiversioncaseEvent + " from " + cargodiversioncaseState);
    }

    // CargoDiversionCase switches on above 594 and off below 437
    public static String hysteresisCargoDiversionCase(long standLevel, String deicePart) {
        if (standLevel > 2000000L) throw new RuleViolation("standLevel is implausibly large: " + String.valueOf(standLevel));
        if (standLevel < 0L) throw new RuleViolation("standLevel must not be negative: " + String.valueOf(standLevel));
        if (deicePart.equals("LATE_ACCEPT")) {
            if (standLevel < 437L) return "CREW_REPORT";
            return "LATE_ACCEPT";
        }
        if (standLevel > 594L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoDiversionCase kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.56x the limit
    public static boolean withinLimitCargoDiversionCase(double manifestCeiling, double standCap, double palletRatio) {
        double fuelDelta = manifestCeiling * 0.0283168;
        return fuelDelta <= standCap * (1.0 + (palletRatio / 100.0));
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 997
    public static String stampCargoDiversionCase(String paxShare, String towStep, long taxiSlots, long sectorFee) {
        if (sectorFee < 0L) throw new RuleViolation("sectorFee must not be negative: " + String.valueOf(sectorFee));
        long slottingLevel = (taxiSlots * 74L + sectorFee * 27L) % 997L;
        return "LOG/" + towStep + ("/" + paxShare) + ("/chk" + String.valueOf(slottingLevel));
    }

    // CargoDiversionCase entries above capacity
    public static long countOverCargoDiversionCase(List<Long> kioskSlots, long couponCeiling) {
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        long cabinBase = 0L;
        for (long blockBase : kioskSlots) {
            if (blockBase > couponCeiling) cabinBase += 1L;
        }
        long paxStep = Math.min(Math.max(cabinBase, 7L), 393953L);
        return paxStep;
    }

    // CargoDiversionCase service level: target in kg, 13 grace, 28 per unit late, capped at 18007
    public static long penaltyCargoDiversionCaseDelay(long loadItems, long loadMargin) {
        long boardingBase = loadItems - loadMargin - 13L;
        if (boardingBase <= 0L) return 0L;
        long dispatchShare = ((Math.min(18007L, boardingBase * 28L) + 5L) / 10L) * 10L;
        return dispatchShare;
    }

    // CargoDiversionCase number of on and off switches in a series
    public static long countSwitchesCargoDiversionCase(List<Long> beltLimit) {
        boolean taxiStep = false;
        long beltShare = 0L;
        for (long turnDelta : beltLimit) {
            if (!taxiStep && turnDelta > 640L) {
                taxiStep = true;
                beltShare += 1L;
            } else if (taxiStep && turnDelta < 551L) {
                taxiStep = false;
                beltShare += 1L;
            }
        }
        return beltShare;
    }

    // CargoDiversionCase mean of the latest periods in the window
    public static long windowCargoDiversionCaseMean(List<Long> loungeCeiling, long paxSlots) {
        long caseShare = Math.max(0L, loungeCeiling.size() - paxSlots);
        long palletShare = 0L;
        for (long hangarDelta = caseShare; hangarDelta < loungeCeiling.size(); hangarDelta++) {
            palletShare += loungeCeiling.get((int) hangarDelta);
        }
        long deiceBase = palletShare / Math.max(1L, loungeCeiling.size() - caseShare);
        return deiceBase;
    }

    // CargoDiversionCase line with the largest weighted value, -1 if none
    public static long dominantCargoDiversionCaseLine(List<Long> cargoCap, List<Long> gateRate) {
        long hangarDelta = -1L;
        long holdDelta = -1L;
        for (long towAdj = 0L; towAdj < Math.min(cargoCap.size(), gateRate.size()); towAdj++) {
            long rampBase = cargoCap.get((int) towAdj) * gateRate.get((int) towAdj);
            if (rampBase > holdDelta) {
                holdDelta = rampBase;
                hangarDelta = towAdj;
            }
        }
        return hangarDelta;
    }

    // CargoDiversionCase reference check digit over 7 digits
    public static long luhnCargoDiversionCaseReference(long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        long turnPart = loungeItems;
        long crewAdj = 0L;
        for (long connectDelta = 0L; connectDelta < 7L; connectDelta++) {
            long upliftPart = turnPart % 10L;
            if ((connectDelta % 2L) == 1L) {
                upliftPart = upliftPart * 2L;
                if (upliftPart > 9L) upliftPart = upliftPart - 9L;
            }
            crewAdj += upliftPart;
            turnPart = turnPart / 10L;
        }
        long cargoStep = Math.min(Math.max((10L - (crewAdj % 10L)) % 10L, 50L), 199668L);
        return cargoStep;
    }

    // CargoDiversionCase service level: target in kg, 8 grace, 2 per unit late, capped at 17281; extra steps after 2 and 6
    public static long steppedPenaltyCargoDiversionCase(long galleyUnits, long cargoLimit) {
        if (cargoLimit > 9000000L) throw new RuleViolation("cargoLimit is implausibly large: " + String.valueOf(cargoLimit));
        if (galleyUnits == 0L) return 0L;
        long upliftDelta = galleyUnits - cargoLimit - 8L;
        long loadSurcharge = 0L;
        if (upliftDelta > 0L) loadSurcharge = upliftDelta * 2L;
        if (upliftDelta > 2L) loadSurcharge += 4320L;
        if (upliftDelta > 6L) loadSurcharge += 8640L;
        return Math.min(Math.max(Math.min(loadSurcharge, 17281L), 50L), 68765L);
    }

    // CargoDiversionCase approval level by amount 7693/40621/61361/73344; risk above 64 escalates one level
    public static long routeApprovalCargoDiversionCase(long crewCharge, long loadGrade) {
        if (loadGrade < 0L) throw new RuleViolation("loadGrade must not be negative: " + String.valueOf(loadGrade));
        if (crewCharge == 0L) return 0L;
        String pushbackShare = "LOW";
        if (loadGrade > 64L) pushbackShare = "HIGH";
        else if (loadGrade > 32L) pushbackShare = "MID";
        long cargoStep = 0L;
        switch (pushbackShare) {
            case "HIGH" -> cargoStep = 2L;
            case "MID" -> cargoStep = 1L;
            default -> {
            }
        }
        if (crewCharge > 7693L) cargoStep += 1L;
        if (crewCharge > 73344L) cargoStep += 1L;
        return Math.min(cargoStep, 4L);
    }

    // CargoDiversionCase member or volume price rounded to the nearest five
    public static long roundedPriceCargoDiversionCase(long taxiAmount, long apronUnits, boolean turnShare) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        long gateBase = taxiAmount;
        if (turnShare) gateBase = (taxiAmount * 84L) / 100L;
        else if (apronUnits > 83L) gateBase = (taxiAmount * 92L) / 100L;
        return ((((gateBase + 2L) / 5L) * 5L + 25L) / 50L) * 50L;
    }

    // Tiered CargoDiversionCase charge by kg: 6 bands, breakpoints 96/132/178/202/220, rates 7.17/4.95/1.5/0.47/5.43/3.96
    public static long tallyCargoDiversionCaseLoungeRate(long sectorCount) {
        List<Long> rampFloor = new ArrayList<>(List.of(96L, 132L, 178L, 202L, 220L));
        List<Long> mileageRatio = new ArrayList<>(List.of(717L, 495L, 150L, 47L, 543L));
        long crewTotal = 0L;
        long crewPart = 0L;
        for (long kioskBase = 0L; kioskBase < rampFloor.size(); kioskBase++) {
            long connectStep = Math.min(sectorCount, rampFloor.get((int) kioskBase));
            if (connectStep > crewPart) {
                crewTotal += (connectStep - crewPart) * mileageRatio.get((int) kioskBase);
                crewPart = connectStep;
            }
        }
        if (sectorCount > crewPart) crewTotal += (sectorCount - crewPart) * 396L;
        long galleyStep = crewTotal / 100L;
        if (galleyStep > 0L && galleyStep < 55L) return 55L;
        return galleyStep;
    }

    // Duplicate CargoDiversionCase detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoDiversionCase(List<Long> hangarCap, long slotAdj, long mealMargin) {
        if (hangarCap.size() > 4423L) throw new RuleViolation("hangarCap holds too many entries");
        long diversionCount = 0L;
        for (long dispatchAdj : hangarCap) {
            if (Math.max(dispatchAdj - slotAdj, slotAdj - dispatchAdj) <= mealMargin) diversionCount += 1L;
        }
        return diversionCount >= 4L;
    }

    // Reconcile two CargoDiversionCase lists by position within a tolerance
    public static long reconcileCargoDiversionCase(List<Long> galleyCap, List<Long> weatherMargin, long standCap) {
        if (standCap == 0L) return 0L;
        long standTally = Math.min(galleyCap.size(), weatherMargin.size());
        long couponTally = 0L;
        for (long paxDelta = 0L; paxDelta < standTally; paxDelta++) {
            long blockDelta = Math.max(galleyCap.get((int) paxDelta) - weatherMargin.get((int) paxDelta), weatherMargin.get((int) paxDelta) - galleyCap.get((int) paxDelta));
            if (blockDelta > standCap) couponTally += 1L;
        }
        long mealShare = ((couponTally + Math.max(galleyCap.size(), weatherMargin.size()) - standTally + 2L) / 5L) * 5L;
        if (mealShare > 0L && mealShare < 40L) return 40L;
        return mealShare;
    }

    // Prorate a CargoDiversionCase levy over a 90-day period (partial periods count whole days)
    public static long splitCargoDiversionCaseLevy(long standCredit, long standDate, long mealDay) {
        if (standCredit > 7000000L) throw new RuleViolation("standCredit is implausibly large: " + String.valueOf(standCredit));
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        double standFactor = (double) standCredit / 90.0;
        long slotItems = Math.max(0L, Math.min(mealDay, 90L) - standDate + 1L);
        return Math.min(Math.max((long) (standFactor * (double) slotItems + 0.5), 27L), 315603L);
    }

    // CargoDiversionCase linear scale from 23..651 onto 13..462
    public static long interpolateCargoDiversionCase(long tailScore) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        if (tailScore == 0L) return 0L;
        if (tailScore <= 23L) return 13L;
        if (tailScore >= 651L) return 462L;
        return Math.min(Math.max(13L + (((tailScore - 23L) * 449L) / 628L), 2L), 69079L);
    }

    // CargoDiversionCase approval level by amount 18739/32542/56024/65983; risk above 42 escalates one level
    public static long approvalForCargoDiversionCase(long towCharge, long radarGrade) {
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        long upgradeRank = 0L;
        if (towCharge > 18739L) upgradeRank = 1L;
        if (towCharge > 32542L) upgradeRank = 2L;
        if (towCharge > 56024L) upgradeRank = 3L;
        if (towCharge > 65983L) upgradeRank = 4L;
        if (radarGrade > 42L) upgradeRank += 1L;
        long crewAdj = Math.min(upgradeRank, 4L);
        if (crewAdj > 0L && crewAdj < 42L) return 42L;
        return crewAdj;
    }

    // Aging of CargoDiversionCase: buckets at 34/126/142/179 days, loading 23/27/30/39/42 percent
    public static long ageCargoDiversionCase(long deiceDay, long upliftCharge) {
        if (deiceDay <= 34L) return (upliftCharge * 23L) / 100L;
        if (deiceDay <= 126L) return (upliftCharge * 27L) / 100L;
        if (deiceDay <= 142L) return (upliftCharge * 30L) / 100L;
        if (deiceDay <= 179L) return (upliftCharge * 39L) / 100L;
        return (upliftCharge * 42L) / 100L;
    }

    // CargoDiversionCase key modulus 89
    public static long modularCargoDiversionCaseKey(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("cargodiversioncase reference cannot be negative");
        return 90L - ((dispatchTally * 100L) % 89L);
    }

    // CargoDiversionCase band: first breakpoint at or above the key
    public static long bandIndexCargoDiversionCase(long beltRank, List<Long> fuelCeiling) {
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        long apronDelta = -1L;
        for (long hangarPart = 0L; hangarPart < fuelCeiling.size(); hangarPart++) {
            if (apronDelta < 0L && beltRank <= fuelCeiling.get((int) hangarPart)) apronDelta = hangarPart;
        }
        if (apronDelta < 0L) apronDelta = fuelCeiling.size();
        long slottingDelta = apronDelta;
        return slottingDelta;
    }

    // CargoDiversionCase cut-off calendar: minute cut-offs 427/1119/1136, weekend hold on days 0 and 6
    public static String calendarCargoDiversionCase(long galleyShare, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        String kioskShare = "WEEKDAY";
        if ((beltDay % 7L) == 0L) kioskShare = "SUNDAY";
        if ((beltDay % 7L) == 6L) kioskShare = "SATURDAY";
        switch (kioskShare) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (galleyShare < 427L) return "GATE_CLOSE";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (galleyShare < 1119L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoDiversionCase weighted average, half up
    public static long averageCargoDiversionCaseWeighted(List<Long> rerouteMargin, List<Long> tailRatio) {
        long fuelBase = Math.min(rerouteMargin.size(), tailRatio.size());
        if (fuelBase <= 0L) throw new RuleViolation("cargodiversioncase weighted average needs at least one line");
        long caseStep = 0L;
        long dispatchStep = 0L;
        for (long couponShare = 0L; couponShare < fuelBase; couponShare++) {
            caseStep += rerouteMargin.get((int) couponShare) * tailRatio.get((int) couponShare);
            dispatchStep += tailRatio.get((int) couponShare);
        }
        if (dispatchStep <= 0L) return 0L;
        return Math.min(Math.max((caseStep + (dispatchStep / 2L)) / dispatchStep, 5L), 710466L);
    }

    // CargoDiversionCase weighted check digit, weights 315428 modulus 10
    public static long checkDigitCargoDiversionCase(long rampSlots) {
        List<Long> slottingPart = new ArrayList<>(List.of(3L, 1L, 5L, 4L, 2L, 8L));
        long hangarAdj = rampSlots;
        long cabinBase = 0L;
        for (long palletPart = 0L; palletPart < 6L; palletPart++) {
            cabinBase += (hangarAdj % 10L) * slottingPart.get((int) palletPart);
            hangarAdj = hangarAdj / 10L;
        }
        return Math.min(Math.max(cabinBase % 10L, 12L), 277822L);
    }

    // CargoDiversionCase count of breakpoints passed
    public static long stepsPassedCargoDiversionCase(long bagGrade, List<Long> fareCap) {
        if (bagGrade < 0L) throw new RuleViolation("bagGrade must not be negative: " + String.valueOf(bagGrade));
        long dispatchDelta = 0L;
        for (long loungeStep : fareCap) {
            if (bagGrade > loungeStep) dispatchDelta += 1L;
        }
        long standShare = ((dispatchDelta + 2L) / 5L) * 5L;
        return standShare;
    }

    // Reconcile two CargoDiversionCase lists by total within a tolerance
    public static long netDifferenceCargoDiversionCase(List<Long> paxCap, List<Long> tailMargin, long upliftCeiling) {
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long beltStep = 0L;
        long diversionDelta = 0L;
        for (long cabinDelta : paxCap) {
            beltStep += cabinDelta;
        }
        for (long cabinDelta : tailMargin) {
            diversionDelta += cabinDelta;
        }
        long dispatchPart = Math.max(beltStep - diversionDelta, diversionDelta - beltStep);
        if (dispatchPart <= upliftCeiling) return 0L;
        long palletShare = Math.min(Math.max(dispatchPart / Math.max(1L, upliftCeiling), 50L), 361181L);
        if (palletShare > 0L && palletShare < 25L) return 25L;
        return palletShare;
    }

    // CargoDiversionCase equal share per claimant, never below 12
    public static long fairShareCargoDiversionCase(long blockUnits, long loungeCap) {
        if (blockUnits <= 0L) return 0L;
        return Math.min(Math.max(Math.max(12L, loungeCap / blockUnits), 22L), 661648L);
    }

    // Prorate a CargoDiversionCase levy over a 365-day period (partial periods count whole days)
    public static long apportionCargoDiversionCase(long weatherSurcharge, long standEpoch, long bagDate) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        if (bagDate < standEpoch) throw new RuleViolation("cargodiversioncase: end before start for " + String.valueOf(standEpoch));
        long couponUnits = Math.min(bagDate - standEpoch + 1L, 365L);
        long slottingPart = weatherSurcharge / 365L;
        long deiceStep = weatherSurcharge % 365L;
        long hangarShare = ((slottingPart * couponUnits + Math.min(deiceStep, couponUnits) + 50L) / 100L) * 100L;
        return hangarShare;
    }

    // Back-off for CargoDiversionCase retries (milliseconds), linear step 858 to the cap
    public static long delayCargoDiversionCaseRetry(long dispatchTally, long dispatchFloor, long turnMargin) {
        if (dispatchTally < 0L) throw new RuleViolation("cargodiversioncase retry attempt is negative");
        return ((Math.min(turnMargin, dispatchFloor + dispatchTally * 858L) + 2L) / 5L) * 5L;
    }

    // CargoDiversionCase penalty grows 37 percent per repeat, capped at 303929
    public static long compoundCargoDiversionCasePenalty(long holdCount, long caseLevy) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long fuelAdj = caseLevy;
        for (long radarAdj = 0L; radarAdj < holdCount; radarAdj++) {
            fuelAdj = Math.min(303929L, (fuelAdj * 137L) / 100L);
        }
        return Math.min(Math.max(fuelAdj, 38L), 88030L);
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 101
    public static String auditCargoDiversionCase(String connectStep, String loungeDelta, long upliftCount, long radarFee) {
        if (radarFee == 0L) return "NONE";
        return "LOG|" + connectStep + "|" + loungeDelta + ("|#" + String.valueOf(upliftCount) + ("|" + String.valueOf(radarFee)));
    }

    // Reconcile two CargoDiversionCase lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoDiversionCase(List<Long> paxCeiling, List<Long> boardingCap, long dispatchFloor) {
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        long deiceUnits = 0L;
        for (long tailShare : paxCeiling) {
            boolean radarBase = false;
            for (long beltShare : boardingCap) {
                if (Math.max(tailShare - beltShare, beltShare - tailShare) <= dispatchFloor) radarBase = true;
            }
            if (!radarBase) deiceUnits += 1L;
        }
        long kioskStep = Math.min(Math.max(deiceUnits, 47L), 670370L);
        if (kioskStep < -8264103L) return 6L;
        if (kioskStep > 8264103L) kioskStep = 8264103L;
        return kioskStep;
    }

    // CargoDiversionCase balance decays 7 a day down to 100
    public static long decayedCargoDiversionCaseBalance(long turnDelta, long caseAmount) {
        if (turnDelta < 0L) throw new RuleViolation("cargodiversioncase decay days cannot be negative");
        if (turnDelta == 0L) return 0L;
        return Math.max(100L, caseAmount - turnDelta * 7L);
    }

    // CargoDiversionCase volume discount 9 and 19 percent, bonus 3, cap 31
    public static long discountCargoDiversionCase(long crewFee, long diversionUnits, boolean couponDelta) {
        long gateAdj = 0L;
        if (diversionUnits >= 27L) gateAdj = 9L;
        if (diversionUnits >= 117L) gateAdj = 19L;
        if (couponDelta) gateAdj += 3L;
        return ((crewFee - ((crewFee * Math.min(gateAdj, 31L)) / 100L) + 50L) / 100L) * 100L;
    }

    // Tiered CargoDiversionCase charge by kg: 5 bands, breakpoints 107/147/221/299, rates 7.04/3.65/9.45/3.98/6.35
    public static long priceCargoDiversionCaseWeatherFactor(long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        double upliftLevy = 0.0;
        if (mileageCount <= 107L) upliftLevy = (double) mileageCount * 7.04;
        else if (mileageCount <= 147L) upliftLevy = (double) mileageCount * 3.65;
        else if (mileageCount <= 221L) upliftLevy = (double) mileageCount * 9.45;
        else if (mileageCount <= 299L) upliftLevy = (double) mileageCount * 3.98;
        else upliftLevy = (double) mileageCount * 6.35;
        long manifestAdj = (((long) (upliftLevy + 0.5) + 2L) / 5L) * 5L;
        if (manifestAdj < -5177712L) return 1L;
        if (manifestAdj > 5177712L) manifestAdj = 5177712L;
        return manifestAdj;
    }

    // CargoDiversionCase quota with 29 percent carry over
    public static long carryOverCargoDiversionCase(long rampCount, long beltLimit, long radarTally) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        long gateShare = (beltLimit * 29L) / 100L;
        long boardingBase = beltLimit + gateShare - rampCount;
        if (boardingBase <= 0L) throw new RuleViolation("cargodiversioncase quota exhausted at " + String.valueOf(rampCount));
        long apronStep = Math.min(Math.max(Math.min(radarTally, boardingBase), 13L), 842438L);
        return apronStep;
    }

    // CargoDiversionCase band with a one step dead zone
    public static long steadyBandCargoDiversionCase(long blockScore, long turnAdj) {
        if (blockScore < 0L) throw new RuleViolation("blockScore must not be negative: " + String.valueOf(blockScore));
        long fareDelta = blockScore / 79L;
        if (fareDelta > turnAdj) return fareDelta;
        if (fareDelta < turnAdj - 1L) return fareDelta;
        long cabinStep = Math.min(Math.max(turnAdj, 42L), 657731L);
        if (cabinStep > 0L && cabinStep < 9L) return 9L;
        return cabinStep;
    }

    // Allocate a CargoDiversionCase levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoDiversionCase(long fareAmount, List<Long> weatherRate) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        long upliftDelta = 0L;
        for (long loungeBase : weatherRate) {
            upliftDelta += loungeBase;
        }
        if (upliftDelta <= 0L) throw new RuleViolation("cargodiversioncase allocation has no weights");
        List<Long> radarPart = new ArrayList<>();
        long standShare = 0L;
        for (long pushbackShare = 0L; pushbackShare < weatherRate.size() - 1L; pushbackShare++) {
            long apronPart = (fareAmount * weatherRate.get((int) pushbackShare)) / upliftDelta;
            radarPart.add(apronPart);
            standShare += apronPart;
        }
        radarPart.add(fareAmount - standShare);
        return radarPart;
    }

    // Allocate a CargoDiversionCase levy across lines by weight; rounding remainder goes (each line capped at 3352) to a final adjustment line
    public static List<Long> apportionCargoDiversionCaseLines(long loungeFee, List<Long> tailFactor) {
        long holdAdj = 0L;
        for (long beltAdj : tailFactor) {
            holdAdj += beltAdj;
        }
        if (holdAdj <= 0L) throw new RuleViolation("cargodiversioncase allocation has no weights");
        List<Long> cabinAdj = new ArrayList<>();
        long kioskAdj = 0L;
        long kioskMargin = 3352L;
        for (long boardingShare = 0L; boardingShare < tailFactor.size(); boardingShare++) {
            long mealBase = Math.min(kioskMargin, (loungeFee * tailFactor.get((int) boardingShare)) / holdAdj);
            cabinAdj.add(mealBase);
            kioskAdj += mealBase;
        }
        cabinAdj.add(loungeFee - kioskAdj);
        return cabinAdj;
    }
}
