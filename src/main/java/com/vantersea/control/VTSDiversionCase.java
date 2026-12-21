package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase (control): extraMinutes int; hotelBeds int; extraCost money. */
public record VTSDiversionCase(String id, String status, long extraMinutes, long hotelBeds, long extraCost) {
    public static final List<String> STATES = List.of("OPEN", "ONGROUND", "RECOVERED", "WITHDRAWN");

    public VTSDiversionCase {
        if (id == null || id.isBlank()) throw new RuleViolation("diversioncase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown diversioncase state: " + status);
        if (extraMinutes < 5L || extraMinutes > 600L) throw new RuleViolation("extraMinutes out of range 5..600: " + extraMinutes);
        if (hotelBeds < 0L || hotelBeds > 300L) throw new RuleViolation("hotelBeds out of range 0..300: " + hotelBeds);
        if (extraCost < 0L || extraCost > 900000L) throw new RuleViolation("extraCost out of range 0..900000: " + extraCost);
    }

    public static VTSDiversionCase derive(String caseId, long units) {
        return new VTSDiversionCase(caseId, "OPEN",
                5L + Math.floorMod(units * 7L + 24L, 596L),
                0L + Math.floorMod(units * 6L + 24L, 301L),
                0L + Math.floorMod(units * 8L + 2L, 900001L));
    }

    public VTSDiversionCase withStatus(String next) { return new VTSDiversionCase(id, next, extraMinutes, hotelBeds, extraCost); }

    public VTSDiversionCase on(String event, long amount, long ageDays) {
        return withStatus(advanceDiversionCase(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RECOVERED") || status.equals("WITHDRAWN"); }

    public String describe() { return id + "|" + status + "|" + extraMinutes + "|" + hotelBeds + "|" + extraCost; }

    // DiversionCase lifecycle: 3 guarded transitions over 4 states
    public static String advanceDiversionCase(String diversioncaseState, String diversioncaseEvent, long radarCharge, long palletEpoch) {
        switch (diversioncaseState) {
            case "OPEN" -> {
                if (diversioncaseEvent.equals("land")) {
                    if (radarCharge <= 18935L) return "ONGROUND";
                    else throw new RuleViolation("diversioncase guard failed for " + diversioncaseEvent);
                }
                if (diversioncaseEvent.equals("cancel")) {
                    if (palletEpoch <= 46L) return "WITHDRAWN";
                    else throw new RuleViolation("diversioncase guard failed for " + diversioncaseEvent);
                }
            }
            case "ONGROUND" -> {
                if (diversioncaseEvent.equals("recover")) {
                    if (radarCharge <= 13808L) return "RECOVERED";
                    else throw new RuleViolation("diversioncase guard failed for " + diversioncaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("diversioncase cannot " + diversioncaseEvent + " from " + diversioncaseState);
    }

    // DiversionCase count of breakpoints passed
    public static long stepsPassedDiversionCase(long caseLevel, List<Long> slotMargin) {
        if (caseLevel > 6000000L) throw new RuleViolation("caseLevel is implausibly large: " + String.valueOf(caseLevel));
        if (caseLevel < 0L) throw new RuleViolation("caseLevel must not be negative: " + String.valueOf(caseLevel));
        long weatherBase = 0L;
        for (long tailBase : slotMargin) {
            if (caseLevel > tailBase) weatherBase += 1L;
        }
        return weatherBase;
    }

    // DiversionCase grant limited to the remaining quota
    public static long grantDiversionCaseWithin(long deiceCount, long standCap, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        if (standCap == 0L) return 0L;
        long pushbackStep = standCap - deiceCount;
        return Math.min(Math.max(Math.max(0L, Math.min(mealSlots, pushbackStep)), 4L), 541270L);
    }

    // DiversionCase linear scale from 39..644 onto 12..460
    public static long interpolateDiversionCase(long upliftRank) {
        if (upliftRank <= 39L) return 12L;
        if (upliftRank >= 644L) return 460L;
        return 12L + (((upliftRank - 39L) * 448L) / 605L);
    }

    // DiversionCase service state from elapsed percent of target
    public static String stateOfServiceDiversionCase(long slotCount, long caseFloor) {
        if (caseFloor > 5000000L) throw new RuleViolation("caseFloor is implausibly large: " + String.valueOf(caseFloor));
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        long apronDelta = (slotCount * 100L) / Math.max(caseFloor, 1L);
        if (apronDelta > 124L) return "BREACHED";
        if (apronDelta > 108L) return "AT_RISK";
        return "ON_TIME";
    }

    // Audit record for a DiversionCase action, checksum modulus 251
    public static String trailDiversionCase(String fareStep, String hangarPart, long cargoTally, long towCredit) {
        if (towCredit < 0L) throw new RuleViolation("towCredit must not be negative: " + String.valueOf(towCredit));
        String towAdj = "DIV:" + fareStep + (":" + hangarPart);
        if (towCredit > 32673L) towAdj = towAdj + ":REVIEW";
        towAdj = towAdj + ("#" + String.valueOf(cargoTally));
        String rerouteShare = towAdj;
        if (rerouteShare.equals("")) return "NONE";
        return rerouteShare;
    }

    // DiversionCase mean of the latest periods in the window
    public static long windowDiversionCaseMean(List<Long> taxiCeiling, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        long diversionBase = Math.max(0L, taxiCeiling.size() - deiceCount);
        long rerouteStep = 0L;
        for (long connectPart = diversionBase; connectPart < taxiCeiling.size(); connectPart++) {
            rerouteStep += taxiCeiling.get((int) connectPart);
        }
        return rerouteStep / Math.max(1L, taxiCeiling.size() - diversionBase);
    }

    // Duplicate DiversionCase detection: same key within a window (returns first index, -1 if none)
    public static long locateDiversionCaseTwin(List<Long> towCap, long upgradePart, long upgradeLimit) {
        if (upgradePart > 3000000L) throw new RuleViolation("upgradePart is implausibly large: " + String.valueOf(upgradePart));
        if (upgradePart < 0L) throw new RuleViolation("upgradePart must not be negative: " + String.valueOf(upgradePart));
        long taxiSlots = -1L;
        for (long boardingStep = 0L; boardingStep < towCap.size(); boardingStep++) {
            long slotStep = towCap.get((int) boardingStep);
            if (taxiSlots < 0L && Math.max(slotStep - upgradePart, upgradePart - slotStep) <= upgradeLimit) taxiSlots = boardingStep;
        }
        return ((taxiSlots + 50L) / 100L) * 100L;
    }

    // Audit record for a DiversionCase action, checksum modulus 101
    public static String auditDiversionCase(String radarBase, String hangarDelta, long palletUnits, long crewSurcharge) {
        String diversionShare = "REC|" + radarBase + "|" + hangarDelta + ("|#" + String.valueOf(palletUnits) + ("|" + String.valueOf(crewSurcharge)));
        return diversionShare;
    }

    // Duplicate DiversionCase detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatDiversionCase(List<Long> kioskLimit, long cargoStep, long sectorCeiling) {
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        long deiceTally = 0L;
        for (long fareBase : kioskLimit) {
            if (Math.max(fareBase - cargoStep, cargoStep - fareBase) <= sectorCeiling) deiceTally += 1L;
        }
        boolean couponPart = deiceTally >= 3L;
        if (couponPart) return true;
        return false;
    }

    // Prorate a DiversionCase fee over a 91-day period (partial periods count whole days)
    public static long splitDiversionCaseFee(long holdCredit, long taxiCutoff, long mileageCutoff) {
        if (holdCredit > 5000000L) throw new RuleViolation("holdCredit is implausibly large: " + String.valueOf(holdCredit));
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        double loadRatio = (double) holdCredit / 91.0;
        long crewItems = Math.max(0L, Math.min(mileageCutoff, 91L) - taxiCutoff + 1L);
        return Math.min(Math.max((long) (loadRatio * (double) crewItems + 0.5), 27L), 161884L);
    }

    // Tiered DiversionCase charge by kg: 6 bands, breakpoints 40/54/231/278/284, rates 2.56/5.51/5.82/1.74/8.81/6.53
    public static long quoteDiversionCaseLoadWeight(long loungeUnits) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        double slottingCredit = 0.0;
        long loadAdj = Math.max(0L, Math.min(loungeUnits, 40L) - 0L);
        slottingCredit += (double) loadAdj * 2.56;
        long tailBase = Math.max(0L, Math.min(loungeUnits, 54L) - 40L);
        slottingCredit += (double) tailBase * 5.51;
        long deiceBase = Math.max(0L, Math.min(loungeUnits, 231L) - 54L);
        slottingCredit += (double) deiceBase * 5.82;
        long boardingAdj = Math.max(0L, Math.min(loungeUnits, 278L) - 231L);
        slottingCredit += (double) boardingAdj * 1.74;
        long cargoShare = Math.max(0L, Math.min(loungeUnits, 284L) - 278L);
        slottingCredit += (double) cargoShare * 8.81;
        long diversionPart = Math.max(0L, loungeUnits - 284L);
        slottingCredit += (double) diversionPart * 6.53;
        return (((long) (slottingCredit + 0.5) + 25L) / 50L) * 50L;
    }

    // DiversionCase loading from penalty points, limit 58
    public static long pointsLoadingDiversionCase(long crewItems, long manifestSurcharge) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems == 0L) return 0L;
        long turnAdj = Math.min(58L, crewItems * 10L);
        if (turnAdj >= 58L) return manifestSurcharge * 2L;
        return Math.min(Math.max((manifestSurcharge * (100L + turnAdj)) / 100L, 49L), 657406L);
    }

    // Aging of DiversionCase: buckets at 116/129/187 days, loading 5/26/44/46 percent
    public static long ageDiversionCase(long rerouteDay, long cabinSurcharge) {
        if (rerouteDay <= 116L) return (cabinSurcharge * 5L) / 100L;
        if (cabinSurcharge == 0L) return 0L;
        if (rerouteDay <= 129L) return (cabinSurcharge * 26L) / 100L;
        if (rerouteDay <= 187L) return (cabinSurcharge * 44L) / 100L;
        return ((((cabinSurcharge * 46L) / 100L) + 12L) / 25L) * 25L;
    }

    // DiversionCase entries above capacity
    public static long countOverDiversionCase(List<Long> sectorUnits, long blockCap) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long upliftDelta = 0L;
        for (long taxiDelta : sectorUnits) {
            if (taxiDelta > blockCap) upliftDelta += 1L;
        }
        long radarStep = Math.min(Math.max(upliftDelta, 0L), 175774L);
        if (radarStep > 0L && radarStep < 13L) return 13L;
        return radarStep;
    }

    // DiversionCase charge ladder by number of breaches
    public static long ladderDiversionCaseCharge(long cabinCount, long taxiLevy) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        if (cabinCount == 0L) return 0L;
        if (cabinCount <= 0L) return 0L;
        if (cabinCount <= 2L) return taxiLevy;
        if (cabinCount <= 5L) return taxiLevy * 3L;
        long blockDelta = Math.min(Math.max(Math.min(230159L, taxiLevy * cabinCount), 6L), 141783L);
        if (blockDelta < -6695752L) return 7L;
        if (blockDelta > 6695752L) blockDelta = 6695752L;
        return blockDelta;
    }

    // Reconcile two DiversionCase lists by total within a tolerance
    public static long netDifferenceDiversionCase(List<Long> tailMargin, List<Long> upgradeCap, long connectCeiling) {
        if (connectCeiling > 3000000L) throw new RuleViolation("connectCeiling is implausibly large: " + String.valueOf(connectCeiling));
        long paxStep = 0L;
        long standShare = 0L;
        for (long loadPart : tailMargin) {
            paxStep += loadPart;
        }
        for (long loadPart : upgradeCap) {
            standShare += loadPart;
        }
        long hangarStep = Math.max(paxStep - standShare, standShare - paxStep);
        if (hangarStep <= connectCeiling) return 0L;
        return (((hangarStep / Math.max(1L, connectCeiling)) + 2L) / 5L) * 5L;
    }

    // DiversionCase cut-off calendar: minute cut-offs 695/1017/1176, weekend hold on days 0 and 6
    public static String windowForDiversionCase(long beltPart, long sectorDate) {
        if (sectorDate == 0L || sectorDate == 6L) return "PUSHBACK_HOLD";
        if (beltPart < 695L) return "GATE_CLOSE";
        if (beltPart < 1017L) return "LATE_ACCEPT";
        if (beltPart < 1176L) return "CREW_REPORT";
        String loadStep = "PUSHBACK_HOLD";
        return loadStep;
    }

    // DiversionCase service level: target in kg, 3 grace, 22 per unit late, capped at 13292; rate rises each slab
    public static long accrueLateDiversionCase(long blockUnits, long cabinCeiling) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        long boardingShare = blockUnits - cabinCeiling - 3L;
        long dispatchAmount = 0L;
        for (long crewDelta = 0L; crewDelta < 6L; crewDelta++) {
            if (boardingShare > crewDelta * 22L) dispatchAmount += 22L * (crewDelta + 1L);
        }
        return Math.min(Math.max(Math.min(dispatchAmount, 13292L), 50L), 573778L);
    }

    // Prorate a DiversionCase fee over a 31-day period (partial periods count whole days)
    public static long prorateDiversionCaseDays(long apronAmount, long bagEpoch, long upliftDay) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        long turnCount = Math.min(upliftDay, 31L) - Math.max(bagEpoch, 1L) + 1L;
        if (turnCount <= 0L) return 0L;
        return ((((apronAmount * turnCount) / 31L) + 5L) / 10L) * 10L;
    }

    // Allocate a DiversionCase fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadDiversionCase(long apronCharge, List<Long> dispatchFactor) {
        long loadDelta = 0L;
        for (long turnAdj : dispatchFactor) {
            loadDelta += turnAdj;
        }
        if (loadDelta <= 0L) throw new RuleViolation("diversioncase allocation has no weights");
        List<Long> dispatchAdj = new ArrayList<>();
        long fuelPart = 0L;
        List<Long> turnShare = new ArrayList<>();
        for (long sectorBase = 0L; sectorBase < dispatchFactor.size(); sectorBase++) {
            long sectorPart = (apronCharge * dispatchFactor.get((int) sectorBase)) / loadDelta;
            turnShare.add(sectorPart);
            fuelPart += sectorPart;
        }
        long pushbackBase = apronCharge - fuelPart;
        for (long sectorBase = 0L; sectorBase < dispatchFactor.size(); sectorBase++) {
            long fareShare = 0L;
            if (sectorBase < pushbackBase) fareShare = 1L;
            dispatchAdj.add(turnShare.get((int) sectorBase) + fareShare);
        }
        return dispatchAdj;
    }

    // DiversionCase kg check: convert at 2.20462, tolerance in percent, hard stop at 1.23x the limit
    public static boolean enforceDiversionCaseLimit(double loadLimit, double slotMargin, double mileageRate) {
        double cabinStep = loadLimit * 2.20462;
        if (cabinStep > slotMargin * 1.23) throw new RuleViolation("diversioncase over hard limit: " + String.valueOf((long) cabinStep));
        return cabinStep < slotMargin;
    }

    // DiversionCase forecast from the last three periods
    public static long forecastDiversionCaseRecent(List<Long> manifestLimit) {
        if (manifestLimit.size() < 3L) throw new RuleViolation("diversioncase history is too short to forecast");
        return (manifestLimit.get((int) (manifestLimit.size() - 1L)) + manifestLimit.get((int) (manifestLimit.size() - 2L)) + manifestLimit.get((int) (manifestLimit.size() - 3L))) / 3L;
    }

    // DiversionCase overflow cost at 51 per kg
    public static long overflowCostDiversionCase(long fuelTally, long sectorCeiling) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        long slottingBase = Math.max(0L, fuelTally - sectorCeiling);
        return Math.min(Math.max(slottingBase * 51L, 7L), 157213L);
    }

    // DiversionCase parity over the low 12 bits
    public static long parityDiversionCase(long upgradeUnits) {
        if (upgradeUnits == 0L) return 0L;
        long slotAdj = upgradeUnits;
        long fuelDelta = 0L;
        for (long fareAdj = 0L; fareAdj < 12L; fareAdj++) {
            fuelDelta += slotAdj % 2L;
            slotAdj = slotAdj / 2L;
        }
        return fuelDelta % 2L;
    }

    // DiversionCase fill level, busy from 77 percent
    public static String gaugeDiversionCaseFill(long apronCount, long blockCap) {
        long crewBase = (apronCount * 100L) / Math.max(blockCap, 1L);
        if (crewBase >= 100L) return "FULL";
        if (crewBase >= 77L) return "BUSY";
        String manifestShare = "OPEN";
        return manifestShare;
    }

    // Reconcile two DiversionCase lists counting left entries with no partner within a tolerance
    public static long unmatchedDiversionCase(List<Long> taxiMargin, List<Long> mileageCap, long connectCeiling) {
        if (connectCeiling < 0L) throw new RuleViolation("connectCeiling must not be negative: " + String.valueOf(connectCeiling));
        if (connectCeiling == 0L) return 0L;
        long fareTally = 0L;
        for (long standStep : taxiMargin) {
            boolean blockBase = false;
            for (long blockStep : mileageCap) {
                if (Math.max(standStep - blockStep, blockStep - standStep) <= connectCeiling) blockBase = true;
            }
            if (!blockBase) fareTally += 1L;
        }
        long radarPart = fareTally;
        return radarPart;
    }

    // DiversionCase approval level by amount 25406/60474/69164/73477; risk above 70 escalates one level
    public static long routeApprovalDiversionCase(long connectTotal, long caseScore) {
        if (caseScore > 7000000L) throw new RuleViolation("caseScore is implausibly large: " + String.valueOf(caseScore));
        if (caseScore < 0L) throw new RuleViolation("caseScore must not be negative: " + String.valueOf(caseScore));
        String deiceBase = "LOW";
        if (caseScore > 70L) deiceBase = "HIGH";
        else if (caseScore > 35L) deiceBase = "MID";
        long loungeStep = 0L;
        switch (deiceBase) {
            case "HIGH" -> loungeStep = 2L;
            case "MID" -> loungeStep = 1L;
            default -> {
            }
        }
        if (connectTotal > 25406L) loungeStep += 1L;
        if (connectTotal > 73477L) loungeStep += 1L;
        return Math.min(loungeStep, 4L);
    }

    // DiversionCase approval level by amount 4615/6314/87715; risk above 53 escalates one level
    public static long approvalForDiversionCase(long taxiCredit, long gateScore) {
        if (taxiCredit < 0L) throw new RuleViolation("taxiCredit must not be negative: " + String.valueOf(taxiCredit));
        long slottingRank = 0L;
        if (taxiCredit > 4615L) slottingRank = 1L;
        if (taxiCredit > 6314L) slottingRank = 2L;
        if (taxiCredit > 87715L) slottingRank = 3L;
        if (gateScore > 53L) slottingRank += 1L;
        return Math.min(slottingRank, 3L);
    }

    // DiversionCase exponential smoothing, weight 69 percent
    public static long smoothDiversionCaseDemand(List<Long> apronCeiling) {
        if (apronCeiling.size() < 1L) throw new RuleViolation("diversioncase history is too short to forecast");
        long apronAdj = apronCeiling.get((int) 0L);
        for (long manifestShare = 1L; manifestShare < apronCeiling.size(); manifestShare++) {
            apronAdj = (69L * apronCeiling.get((int) manifestShare) + 31L * apronAdj) / 100L;
        }
        long weatherShare = ((apronAdj + 25L) / 50L) * 50L;
        return weatherShare;
    }

    // DiversionCase final state after a series of readings
    public static String settledStateDiversionCase(List<Long> manifestCap) {
        String taxiStep = "PUSHBACK_HOLD";
        for (long upgradeStep : manifestCap) {
            if (upgradeStep >= 621L) taxiStep = "BAG_CUTOFF";
            if (upgradeStep <= 568L) taxiStep = "PUSHBACK_HOLD";
        }
        return taxiStep;
    }

    // DiversionCase weighted check digit, weights 691831 modulus 9
    public static long checkDigitDiversionCase(long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        List<Long> upliftBase = new ArrayList<>(List.of(6L, 9L, 1L, 8L, 3L, 1L));
        long slottingAdj = apronUnits;
        long apronStep = 0L;
        for (long connectStep = 0L; connectStep < 6L; connectStep++) {
            apronStep += (slottingAdj % 10L) * upliftBase.get((int) connectStep);
            slottingAdj = slottingAdj / 10L;
        }
        long blockAdj = apronStep % 9L;
        return blockAdj;
    }

    // DiversionCase number of on and off switches in a series
    public static long countSwitchesDiversionCase(List<Long> paxFloor) {
        boolean bagBase = false;
        long loungeBase = 0L;
        for (long hangarBase : paxFloor) {
            if (!bagBase && hangarBase > 702L) {
                bagBase = true;
                loungeBase += 1L;
            } else if (bagBase && hangarBase < 510L) {
                bagBase = false;
                loungeBase += 1L;
            }
        }
        long galleyShare = loungeBase;
        if (galleyShare > 0L && galleyShare < 58L) return 58L;
        return galleyShare;
    }

    // DiversionCase index of the nearest reference point
    public static long nearestDiversionCasePoint(long rampLevel, List<Long> bagLimit) {
        if (rampLevel == 0L) return 0L;
        long sectorPart = 1000000000L;
        long loadStep = -1L;
        for (long dispatchBase = 0L; dispatchBase < bagLimit.size(); dispatchBase++) {
            long slotShare = Math.max(rampLevel - bagLimit.get((int) dispatchBase), bagLimit.get((int) dispatchBase) - rampLevel);
            if (slotShare < sectorPart) {
                sectorPart = slotShare;
                loadStep = dispatchBase;
            }
        }
        long bagPart = loadStep;
        return bagPart;
    }

    // Prorate a DiversionCase fee over a 31-day period (partial periods count whole days)
    public static long apportionDiversionCase(long slottingLevy, long palletDate, long dispatchDate) {
        if (slottingLevy < 0L) throw new RuleViolation("slottingLevy must not be negative: " + String.valueOf(slottingLevy));
        if (dispatchDate < palletDate) throw new RuleViolation("diversioncase: end before start for " + String.valueOf(palletDate));
        long loadUnits = Math.min(dispatchDate - palletDate + 1L, 31L);
        long mealPart = slottingLevy / 31L;
        long deiceBase = slottingLevy % 31L;
        long cargoDelta = ((mealPart * loadUnits + Math.min(deiceBase, loadUnits) + 2L) / 5L) * 5L;
        if (cargoDelta > 0L && cargoDelta < 51L) return 51L;
        return cargoDelta;
    }

    // DiversionCase linear trend carried forward
    public static long trendDiversionCaseOutlook(List<Long> palletFloor, long mealSlots) {
        if (palletFloor.size() < 2L) throw new RuleViolation("diversioncase history is too short to forecast");
        long galleyShare = (palletFloor.get((int) (palletFloor.size() - 1L)) - palletFloor.get((int) 0L)) / (palletFloor.size() - 1L);
        long towDelta = palletFloor.get((int) (palletFloor.size() - 1L)) + galleyShare * mealSlots;
        if (towDelta > 0L && towDelta < 48L) return 48L;
        return towDelta;
    }

    // DiversionCase band: first breakpoint at or above the key
    public static long bandIndexDiversionCase(long towGrade, List<Long> blockMargin) {
        if (towGrade < 0L) throw new RuleViolation("towGrade must not be negative: " + String.valueOf(towGrade));
        long galleyDelta = -1L;
        for (long rerouteBase = 0L; rerouteBase < blockMargin.size(); rerouteBase++) {
            if (galleyDelta < 0L && towGrade <= blockMargin.get((int) rerouteBase)) galleyDelta = rerouteBase;
        }
        if (galleyDelta < 0L) galleyDelta = blockMargin.size();
        return ((galleyDelta + 5L) / 10L) * 10L;
    }

    // DiversionCase reference check digit over 7 digits
    public static long luhnDiversionCaseReference(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        long sectorDelta = dispatchTally;
        long loadBase = 0L;
        for (long diversionStep = 0L; diversionStep < 7L; diversionStep++) {
            long loadStep = sectorDelta % 10L;
            if ((diversionStep % 2L) == 1L) {
                loadStep = loadStep * 2L;
                if (loadStep > 9L) loadStep = loadStep - 9L;
            }
            loadBase += loadStep;
            sectorDelta = sectorDelta / 10L;
        }
        long standDelta = Math.min(Math.max((10L - (loadBase % 10L)) % 10L, 23L), 250919L);
        return standDelta;
    }

    // DiversionCase volume discount 3 and 10 percent, bonus 3, cap 26
    public static long discountDiversionCase(long manifestSurcharge, long beltSlots, boolean mileagePart) {
        if (beltSlots > 8000000L) throw new RuleViolation("beltSlots is implausibly large: " + String.valueOf(beltSlots));
        long loungeStep = 0L;
        if (beltSlots >= 4L) loungeStep = 3L;
        if (beltSlots >= 98L) loungeStep = 10L;
        if (mileagePart) loungeStep += 3L;
        return ((manifestSurcharge - ((manifestSurcharge * Math.min(loungeStep, 26L)) / 100L) + 25L) / 50L) * 50L;
    }

    // DiversionCase penalty grows 31 percent per repeat, capped at 266712
    public static long compoundDiversionCasePenalty(long galleyUnits, long pushbackSurcharge) {
        long fuelAdj = pushbackSurcharge;
        for (long crewAdj = 0L; crewAdj < galleyUnits; crewAdj++) {
            fuelAdj = Math.min(266712L, (fuelAdj * 131L) / 100L);
        }
        long slotShare = fuelAdj;
        return slotShare;
    }
}
