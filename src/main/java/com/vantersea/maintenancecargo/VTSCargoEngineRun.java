package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun (maintenancecargo): egtMargin dec; fuelFlow dec. */
public record VTSCargoEngineRun(String id, String status, double egtMargin, double fuelFlow) {
    public static final List<String> STATES = List.of("SCHEDULED", "PASSED", "RELEASED");

    public VTSCargoEngineRun {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoenginerun id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoenginerun state: " + status);
        if (egtMargin < 0.0 || egtMargin > 194.471) throw new RuleViolation("egtMargin out of range 0.0..194.471: " + egtMargin);
        if (fuelFlow < 200.0 || fuelFlow > 4718.396) throw new RuleViolation("fuelFlow out of range 200.0..4718.396: " + fuelFlow);
    }

    public static VTSCargoEngineRun derive(String caseId, long units) {
        return new VTSCargoEngineRun(caseId, "SCHEDULED",
                Math.min(194.471, 0.0 + Math.floorMod(units * 7L, 40L) * 4.8618),
                Math.min(4718.396, 200.0 + Math.floorMod(units * 8L, 40L) * 112.9599));
    }

    public VTSCargoEngineRun withStatus(String next) { return new VTSCargoEngineRun(id, next, egtMargin, fuelFlow); }

    public VTSCargoEngineRun on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoEngineRun(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + egtMargin + "|" + fuelFlow; }

    // CargoEngineRun lifecycle: 2 guarded transitions over 3 states
    public static String advanceCargoEngineRun(String cargoenginerunState, String cargoenginerunEvent, long weatherFee, long turnDay) {
        switch (cargoenginerunState) {
            case "SCHEDULED" -> {
                if (cargoenginerunEvent.equals("run")) {
                    if (turnDay <= 40L) return "PASSED";
                    else throw new RuleViolation("cargoenginerun guard failed for " + cargoenginerunEvent);
                }
            }
            case "PASSED" -> {
                if (cargoenginerunEvent.equals("release")) return "RELEASED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoenginerun cannot " + cargoenginerunEvent + " from " + cargoenginerunState);
    }

    // CargoEngineRun switches on above 850 and off below 93
    public static String hysteresisCargoEngineRun(long upliftGrade, String loungeAdj) {
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        if (loungeAdj.equals("FUEL_FREEZE")) {
            if (upliftGrade < 93L) return "PUSHBACK_HOLD";
            return "FUEL_FREEZE";
        }
        if (upliftGrade > 850L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoEngineRun linear scale from 14..682 onto 21..255
    public static long interpolateCargoEngineRun(long holdScore) {
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        if (holdScore <= 14L) return 21L;
        if (holdScore >= 682L) return 255L;
        return 21L + (((holdScore - 14L) * 234L) / 668L);
    }

    // CargoEngineRun weighted average, half up
    public static long averageCargoEngineRunWeighted(List<Long> couponCap, List<Long> galleyFactor) {
        long apronDelta = Math.min(couponCap.size(), galleyFactor.size());
        if (apronDelta <= 0L) throw new RuleViolation("cargoenginerun weighted average needs at least one line");
        long fuelBase = 0L;
        long cabinBase = 0L;
        for (long upgradeBase = 0L; upgradeBase < apronDelta; upgradeBase++) {
            fuelBase += couponCap.get((int) upgradeBase) * galleyFactor.get((int) upgradeBase);
            cabinBase += galleyFactor.get((int) upgradeBase);
        }
        if (cabinBase <= 0L) return 0L;
        long palletStep = (fuelBase + (cabinBase / 2L)) / cabinBase;
        if (palletStep > 0L && palletStep < 49L) return 49L;
        return palletStep;
    }

    // Tiered CargoEngineRun charge by bag: 6 bands, breakpoints 30/47/195/290/301, rates 4.01/7.89/9.13/0.77/3.65/5.24
    public static long tallyCargoEngineRunBoardingRatio(long holdCount) {
        List<Long> standFloor = new ArrayList<>(List.of(30L, 47L, 195L, 290L, 301L));
        List<Long> runRatio = new ArrayList<>(List.of(401L, 789L, 913L, 77L, 365L));
        long standSurcharge = 0L;
        long turnBase = 0L;
        for (long dispatchPart = 0L; dispatchPart < standFloor.size(); dispatchPart++) {
            long apronShare = Math.min(holdCount, standFloor.get((int) dispatchPart));
            if (apronShare > turnBase) {
                standSurcharge += (apronShare - turnBase) * runRatio.get((int) dispatchPart);
                turnBase = apronShare;
            }
        }
        if (holdCount > turnBase) standSurcharge += (holdCount - turnBase) * 524L;
        long slotPart = Math.min(Math.max(standSurcharge / 100L, 10L), 767586L);
        if (slotPart < -3625372L) return 0L;
        if (slotPart > 3625372L) slotPart = 3625372L;
        return slotPart;
    }

    // CargoEngineRun weighted average with each line capped at 574
    public static long cappedAverageCargoEngineRun(List<Long> apronCap, List<Long> loungeRatio) {
        long tailAdj = Math.min(apronCap.size(), loungeRatio.size());
        if (tailAdj <= 0L) throw new RuleViolation("cargoenginerun weighted average needs at least one line");
        long manifestAdj = 0L;
        long slottingAdj = 0L;
        for (long deiceStep = 0L; deiceStep < tailAdj; deiceStep++) {
            long fareBase = Math.min(apronCap.get((int) deiceStep), 574L);
            manifestAdj += fareBase * loungeRatio.get((int) deiceStep);
            slottingAdj += loungeRatio.get((int) deiceStep);
        }
        if (slottingAdj <= 0L) return 0L;
        return (manifestAdj + (slottingAdj / 2L)) / slottingAdj;
    }

    // CargoEngineRun index of the nearest reference point
    public static long nearestCargoEngineRunPoint(long fareRank, List<Long> manifestLimit) {
        if (manifestLimit.size() > 4278L) throw new RuleViolation("manifestLimit holds too many entries");
        if (fareRank == 0L) return 0L;
        long bagDelta = 1000000000L;
        long cargoShare = -1L;
        for (long paxDelta = 0L; paxDelta < manifestLimit.size(); paxDelta++) {
            long gateDelta = Math.max(fareRank - manifestLimit.get((int) paxDelta), manifestLimit.get((int) paxDelta) - fareRank);
            if (gateDelta < bagDelta) {
                bagDelta = gateDelta;
                cargoShare = paxDelta;
            }
        }
        return Math.min(Math.max(cargoShare, 38L), 580722L);
    }

    // CargoEngineRun balance decays 2 a day down to 157
    public static long decayedCargoEngineRunBalance(long rampShare, long towLevy) {
        if (rampShare < 0L) throw new RuleViolation("cargoenginerun decay days cannot be negative");
        if (towLevy == 0L) return 0L;
        long upgradeBase = Math.min(Math.max(Math.max(157L, towLevy - rampShare * 2L), 43L), 780900L);
        if (upgradeBase > 0L && upgradeBase < 49L) return 49L;
        return upgradeBase;
    }

    // CargoEngineRun member or volume price rounded to the nearest five
    public static long roundedPriceCargoEngineRun(long beltSurcharge, long towCount, boolean turnPart) {
        long pushbackBase = beltSurcharge;
        if (turnPart) pushbackBase = (beltSurcharge * 81L) / 100L;
        else if (towCount > 62L) pushbackBase = (beltSurcharge * 91L) / 100L;
        return ((pushbackBase + 2L) / 5L) * 5L;
    }

    // Aging of CargoEngineRun: buckets at 26/151/153 days, loading 13/17/35/57 percent
    public static long bucketCargoEngineRun(long taxiDay, long boardingTotal) {
        List<Long> paxFloor = new ArrayList<>(List.of(26L, 151L, 153L));
        List<Long> dispatchRate = new ArrayList<>(List.of(13L, 17L, 35L, 57L));
        long hangarScore = 0L;
        for (long cargoShare = 0L; cargoShare < paxFloor.size(); cargoShare++) {
            if (taxiDay > paxFloor.get((int) cargoShare)) hangarScore = cargoShare + 1L;
        }
        long fuelStep = (boardingTotal * dispatchRate.get((int) hangarScore)) / 100L;
        if (fuelStep < -1589707L) return 3L;
        if (fuelStep > 1589707L) fuelStep = 1589707L;
        return fuelStep;
    }

    // CargoEngineRun final state after a series of readings
    public static String settledStateCargoEngineRun(List<Long> bagLimit) {
        if (bagLimit.size() > 4681L) throw new RuleViolation("bagLimit holds too many entries");
        String boardingBase = "GATE_CLOSE";
        for (long slottingShare : bagLimit) {
            if (slottingShare >= 798L) boardingBase = "LATE_ACCEPT";
            if (slottingShare <= 792L) boardingBase = "GATE_CLOSE";
        }
        return boardingBase;
    }

    // CargoEngineRun best of the standing and member offers
    public static long bestOfferCargoEngineRun(long paxSurcharge, long pushbackUnits, boolean palletBase) {
        if (paxSurcharge > 6000000L) throw new RuleViolation("paxSurcharge is implausibly large: " + String.valueOf(paxSurcharge));
        if (paxSurcharge == 0L) return 0L;
        long dispatchStep = (paxSurcharge * 3L) / 100L;
        long tailShare = 0L;
        if (palletBase && pushbackUnits > 66L) tailShare = (paxSurcharge * 12L) / 100L;
        return paxSurcharge - Math.max(dispatchStep, tailShare);
    }

    // Reconcile two CargoEngineRun lists by total within a tolerance
    public static long netDifferenceCargoEngineRun(List<Long> deiceCeiling, List<Long> engineCap, long apronCap) {
        if (apronCap == 0L) return 0L;
        long fuelAdj = 0L;
        long fuelShare = 0L;
        for (long boardingShare : deiceCeiling) {
            fuelAdj += boardingShare;
        }
        for (long boardingShare : engineCap) {
            fuelShare += boardingShare;
        }
        long bagAdj = Math.max(fuelAdj - fuelShare, fuelShare - fuelAdj);
        if (bagAdj <= apronCap) return 0L;
        long cabinStep = (((bagAdj / Math.max(1L, apronCap)) + 50L) / 100L) * 100L;
        if (cabinStep > 0L && cabinStep < 42L) return 42L;
        return cabinStep;
    }

    // Reconcile two CargoEngineRun lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoEngineRun(List<Long> kioskMargin, List<Long> upliftMargin, long hangarFloor) {
        if (hangarFloor == 0L) return 0L;
        long radarItems = 0L;
        for (long upliftAdj : kioskMargin) {
            boolean rampBase = false;
            for (long rerouteAdj : upliftMargin) {
                if (Math.max(upliftAdj - rerouteAdj, rerouteAdj - upliftAdj) <= hangarFloor) rampBase = true;
            }
            if (!rampBase) radarItems += 1L;
        }
        long boardingBase = Math.min(Math.max(radarItems, 42L), 648497L);
        if (boardingBase < -2306485L) return 9L;
        if (boardingBase > 2306485L) boardingBase = 2306485L;
        return boardingBase;
    }

    // CargoEngineRun linear trend carried forward
    public static long trendCargoEngineRunOutlook(List<Long> dispatchLimit, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (dispatchLimit.size() < 2L) throw new RuleViolation("cargoenginerun history is too short to forecast");
        long galleyStep = (dispatchLimit.get((int) (dispatchLimit.size() - 1L)) - dispatchLimit.get((int) 0L)) / (dispatchLimit.size() - 1L);
        long bagAdj = dispatchLimit.get((int) (dispatchLimit.size() - 1L)) + galleyStep * tailTally;
        if (bagAdj < -7924663L) return 1L;
        if (bagAdj > 7924663L) bagAdj = 7924663L;
        return bagAdj;
    }

    // CargoEngineRun line with the largest weighted value, -1 if none
    public static long dominantCargoEngineRunLine(List<Long> standFloor, List<Long> bagRatio) {
        long standShare = -1L;
        long standStep = -1L;
        for (long pushbackAdj = 0L; pushbackAdj < Math.min(standFloor.size(), bagRatio.size()); pushbackAdj++) {
            long beltPart = standFloor.get((int) pushbackAdj) * bagRatio.get((int) pushbackAdj);
            if (beltPart > standStep) {
                standStep = beltPart;
                standShare = pushbackAdj;
            }
        }
        return Math.min(Math.max(standShare, 40L), 448710L);
    }

    // CargoEngineRun band: first breakpoint at or above the key
    public static long bandIndexCargoEngineRun(long blockRank, List<Long> couponMargin) {
        long palletAdj = -1L;
        for (long beltBase = 0L; beltBase < couponMargin.size(); beltBase++) {
            if (palletAdj < 0L && blockRank <= couponMargin.get((int) beltBase)) palletAdj = beltBase;
        }
        if (palletAdj < 0L) palletAdj = couponMargin.size();
        return palletAdj;
    }

    // CargoEngineRun mean of the latest periods in the window
    public static long windowCargoEngineRunMean(List<Long> hangarMargin, long deiceSlots) {
        if (deiceSlots == 0L) return 0L;
        long boardingDelta = Math.max(0L, hangarMargin.size() - deiceSlots);
        long standAdj = 0L;
        for (long crewAdj = boardingDelta; crewAdj < hangarMargin.size(); crewAdj++) {
            standAdj += hangarMargin.get((int) crewAdj);
        }
        long couponBase = standAdj / Math.max(1L, hangarMargin.size() - boardingDelta);
        if (couponBase < -395000L) return 6L;
        if (couponBase > 395000L) couponBase = 395000L;
        return couponBase;
    }

    // CargoEngineRun priority: weights 2/6/3, cap 49 on the third term, bonus 22 when flagged
    public static long scoreCargoEngineRun(long mealLevel, long fuelItems, long fareLimit, boolean upliftShare) {
        if (mealLevel == 0L) return 0L;
        long rerouteLevel = mealLevel * 2L + fuelItems * 6L + Math.min(fareLimit, 49L) * 3L;
        if (upliftShare) rerouteLevel += 22L;
        return Math.min(rerouteLevel, 785L);
    }

    // CargoEngineRun forecast from the last three periods
    public static long forecastCargoEngineRunRecent(List<Long> dispatchCap) {
        if (dispatchCap.size() < 3L) throw new RuleViolation("cargoenginerun history is too short to forecast");
        return Math.min(Math.max((dispatchCap.get((int) (dispatchCap.size() - 1L)) + dispatchCap.get((int) (dispatchCap.size() - 2L)) + dispatchCap.get((int) (dispatchCap.size() - 3L))) / 3L, 30L), 767998L);
    }

    // CargoEngineRun service state from elapsed percent of target
    public static String stateOfServiceCargoEngineRun(long couponUnits, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long weatherDelta = (couponUnits * 100L) / Math.max(paxCeiling, 1L);
        if (weatherDelta > 145L) return "BREACHED";
        if (weatherDelta > 115L) return "AT_RISK";
        String runAdj = "ON_TIME";
        if (runAdj.equals("")) return "NONE";
        return runAdj;
    }

    // CargoEngineRun cut-off calendar: minute cut-offs 394/523/1025, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoEngineRun(long fuelBase, long sectorCutoff) {
        if (fuelBase < 0L) throw new RuleViolation("fuelBase must not be negative: " + String.valueOf(fuelBase));
        long paxPart = fuelBase / 30L;
        String slotStep = "PUSHBACK_HOLD";
        if (sectorCutoff > 0L && sectorCutoff < 6L) {
            if (paxPart < 13L) slotStep = "CREW_REPORT";
            else if (paxPart < 34L) slotStep = "LATE_ACCEPT";
            else slotStep = "GATE_CLOSE";
        }
        String beltShare = slotStep;
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // CargoEngineRun priority: lexicographic rank, cap 35 on the third term, bonus 34 when flagged
    public static long rankCargoEngineRun(long cabinGrade, long radarUnits, long cabinCeiling, boolean dispatchPart) {
        if (cabinGrade == 0L) return 0L;
        long fuelScore = cabinGrade * 1000L + Math.min(radarUnits, 99L) * 10L;
        if (dispatchPart) fuelScore = fuelScore + 3400L;
        else fuelScore += Math.min(cabinCeiling, 35L);
        long blockStep = ((fuelScore + 12L) / 25L) * 25L;
        return blockStep;
    }

    // Back-off for CargoEngineRun retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoEngineRun(long taxiItems, long paxFloor, long cargoCeiling) {
        long gateShare = paxFloor;
        long boardingShare = paxFloor;
        for (long runStep = 0L; runStep < taxiItems; runStep++) {
            long couponShare = gateShare + boardingShare;
            boardingShare = gateShare;
            gateShare = Math.min(cargoCeiling, couponShare);
        }
        long standDelta = ((gateShare + 25L) / 50L) * 50L;
        if (standDelta > 0L && standDelta < 16L) return 16L;
        return standDelta;
    }

    // Prorate a CargoEngineRun credit over a 365-day period (partial periods count whole days)
    public static long splitCargoEngineRunCredit(long loadLevy, long paxDate, long holdEpoch) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        double kioskRatio = (double) loadLevy / 365.0;
        long palletCount = Math.max(0L, Math.min(holdEpoch, 365L) - paxDate + 1L);
        return (((long) (kioskRatio * (double) palletCount + 0.5) + 2L) / 5L) * 5L;
    }

    // Allocate a CargoEngineRun credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoEngineRun(long paxCredit, List<Long> hangarRatio) {
        long fuelAdj = 0L;
        for (long manifestBase : hangarRatio) {
            fuelAdj += manifestBase;
        }
        if (fuelAdj <= 0L) throw new RuleViolation("cargoenginerun allocation has no weights");
        List<Long> radarDelta = new ArrayList<>();
        long bagBase = 0L;
        for (long dispatchStep = 0L; dispatchStep < hangarRatio.size() - 1L; dispatchStep++) {
            long boardingStep = (paxCredit * hangarRatio.get((int) dispatchStep)) / fuelAdj;
            radarDelta.add(boardingStep);
            bagBase += boardingStep;
        }
        radarDelta.add(paxCredit - bagBase);
        return radarDelta;
    }

    // CargoEngineRun eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCargoEngineRun(long blockDate, long mileageDay, long palletDay) {
        if (mileageDay > 5000000L) throw new RuleViolation("mileageDay is implausibly large: " + String.valueOf(mileageDay));
        if (palletDay < mileageDay) throw new RuleViolation("cargoenginerun window closes before it opens: " + String.valueOf(palletDay));
        long couponPart = mileageDay - 3L;
        return blockDate >= couponPart && blockDate <= palletDay;
    }

    // CargoEngineRun overflow cost at 27 per bag
    public static long overflowCostCargoEngineRun(long slotItems, long upliftMargin) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (upliftMargin == 0L) return 0L;
        long rampBase = Math.max(0L, slotItems - upliftMargin);
        return Math.min(Math.max(rampBase * 27L, 32L), 70650L);
    }

    // Duplicate CargoEngineRun detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoEngineRun(List<Long> loadCap, long manifestShare, long hangarFloor) {
        long apronUnits = 0L;
        for (long loungePart : loadCap) {
            if (Math.max(loungePart - manifestShare, manifestShare - loungePart) <= hangarFloor) apronUnits += 1L;
        }
        boolean loungeStep = apronUnits >= 4L;
        if (loungeStep) return true;
        return false;
    }

    // CargoEngineRun parity over the low 16 bits
    public static long parityCargoEngineRun(long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        if (taxiUnits == 0L) return 0L;
        long engineBase = taxiUnits;
        long sectorBase = 0L;
        for (long blockPart = 0L; blockPart < 16L; blockPart++) {
            sectorBase += engineBase % 2L;
            engineBase = engineBase / 2L;
        }
        long kioskAdj = sectorBase % 2L;
        return kioskAdj;
    }

    // CargoEngineRun fill level, busy from 82 percent
    public static String gaugeCargoEngineRunFill(long standSlots, long hangarCap) {
        if (standSlots > 3000000L) throw new RuleViolation("standSlots is implausibly large: " + String.valueOf(standSlots));
        long gateBase = (standSlots * 100L) / Math.max(hangarCap, 1L);
        if (gateBase >= 100L) return "FULL";
        if (gateBase >= 82L) return "BUSY";
        return "OPEN";
    }

    // CargoEngineRun quota with 32 percent carry over
    public static long carryOverCargoEngineRun(long palletTally, long slotLimit, long deiceUnits) {
        if (palletTally == 0L) return 0L;
        long palletShare = (slotLimit * 32L) / 100L;
        long connectShare = slotLimit + palletShare - palletTally;
        if (connectShare <= 0L) throw new RuleViolation("cargoenginerun quota exhausted at " + String.valueOf(palletTally));
        long palletAdj = Math.min(Math.max(Math.min(deiceUnits, connectShare), 14L), 380811L);
        if (palletAdj < -496734L) return 0L;
        if (palletAdj > 496734L) palletAdj = 496734L;
        return palletAdj;
    }

    // CargoEngineRun key modulus 97
    public static long modularCargoEngineRunKey(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("cargoenginerun reference cannot be negative");
        long weatherShare = ((98L - ((rampTally * 100L) % 97L) + 12L) / 25L) * 25L;
        if (weatherShare > 0L && weatherShare < 57L) return 57L;
        return weatherShare;
    }

    // CargoEngineRun volume discount 5 and 21 percent, bonus 5, cap 29
    public static long discountCargoEngineRun(long blockFee, long sectorSlots, boolean boardingShare) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        long connectStep = 0L;
        if (sectorSlots >= 58L) connectStep = 5L;
        if (sectorSlots >= 80L) connectStep = 21L;
        if (boardingShare) connectStep += 5L;
        return ((blockFee - ((blockFee * Math.min(connectStep, 29L)) / 100L) + 5L) / 10L) * 10L;
    }

    // Audit record for a CargoEngineRun action, checksum modulus 101
    public static String auditCargoEngineRun(String blockPart, String dispatchBase, long palletSlots, long turnTotal) {
        if (turnTotal > 6000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        if (palletSlots == 0L) return "NONE";
        return "REC|" + blockPart + "|" + dispatchBase + ("|#" + String.valueOf(palletSlots) + ("|" + String.valueOf(turnTotal)));
    }

    // Duplicate CargoEngineRun detection: same key within a window
    public static boolean isDuplicateCargoEngineRun(List<Long> pushbackLimit, long connectShare, long slotCeiling) {
        if (connectShare > 8000000L) throw new RuleViolation("connectShare is implausibly large: " + String.valueOf(connectShare));
        if (slotCeiling < 0L) throw new RuleViolation("slotCeiling must not be negative: " + String.valueOf(slotCeiling));
        if (connectShare == 0L) return false;
        for (long runShare : pushbackLimit) {
            if (Math.max(runShare - connectShare, connectShare - runShare) <= slotCeiling) return true;
        }
        return false;
    }

    // CargoEngineRun eligibility window: open day to close day skipping blackout weekdays 5 and 3
    public static boolean canProcessCargoEngineRun(long mealEpoch, long pushbackCutoff, long bagCutoff) {
        long taxiShare = mealEpoch % 7L;
        if (taxiShare == 5L || taxiShare == 3L) return false;
        return mealEpoch >= pushbackCutoff && mealEpoch <= bagCutoff;
    }

    // Tiered CargoEngineRun charge by bag: 5 bands, breakpoints 22/66/92/196, rates 3.91/2.87/5.69/4.67/2.59
    public static long priceCargoEngineRunBagWeight(long standUnits) {
        double loadCredit = 0.0;
        if (standUnits <= 22L) loadCredit = (double) standUnits * 3.91;
        else if (standUnits <= 66L) loadCredit = (double) standUnits * 2.87;
        else if (standUnits <= 92L) loadCredit = (double) standUnits * 5.69;
        else if (standUnits <= 196L) loadCredit = (double) standUnits * 4.67;
        else loadCredit = (double) standUnits * 2.59;
        return (((long) (loadCredit + 0.5) + 25L) / 50L) * 50L;
    }

    // CargoEngineRun number of on and off switches in a series
    public static long countSwitchesCargoEngineRun(List<Long> tailCeiling) {
        boolean taxiDelta = false;
        long cargoPart = 0L;
        for (long loungeBase : tailCeiling) {
            if (!taxiDelta && loungeBase > 400L) {
                taxiDelta = true;
                cargoPart += 1L;
            } else if (taxiDelta && loungeBase < 256L) {
                taxiDelta = false;
                cargoPart += 1L;
            }
        }
        long pushbackPart = ((cargoPart + 12L) / 25L) * 25L;
        if (pushbackPart > 0L && pushbackPart < 8L) return 8L;
        return pushbackPart;
    }

    // CargoEngineRun count of breakpoints passed
    public static long stepsPassedCargoEngineRun(long cargoLevel, List<Long> couponCeiling) {
        if (cargoLevel == 0L) return 0L;
        long slotStep = 0L;
        for (long paxDelta : couponCeiling) {
            if (cargoLevel > paxDelta) slotStep += 1L;
        }
        long cabinShare = ((slotStep + 5L) / 10L) * 10L;
        if (cabinShare > 0L && cabinShare < 37L) return 37L;
        return cabinShare;
    }
}
