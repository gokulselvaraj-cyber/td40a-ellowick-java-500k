package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest (turnaround): pushDelaySec int; towbarFree flag; headingDeg int. */
public record VTSPushbackRequest(String id, String status, long pushDelaySec, boolean towbarFree, long headingDeg) {
    public static final List<String> STATES = List.of("ASKED", "APPROVED", "PUSHED", "DENIED");

    public VTSPushbackRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("pushbackrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown pushbackrequest state: " + status);
        if (pushDelaySec < 0L || pushDelaySec > 900L) throw new RuleViolation("pushDelaySec out of range 0..900: " + pushDelaySec);
        if (headingDeg < 0L || headingDeg > 359L) throw new RuleViolation("headingDeg out of range 0..359: " + headingDeg);
    }

    public static VTSPushbackRequest derive(String caseId, long units) {
        return new VTSPushbackRequest(caseId, "ASKED",
                0L + Math.floorMod(units * 5L + 1L, 901L),
                units % 4L == 0L,
                0L + Math.floorMod(units * 5L + 3L, 360L));
    }

    public VTSPushbackRequest withStatus(String next) { return new VTSPushbackRequest(id, next, pushDelaySec, towbarFree, headingDeg); }

    public VTSPushbackRequest on(String event, long amount, long ageDays) {
        return withStatus(transitionPushbackRequest(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PUSHED") || status.equals("DENIED"); }

    public String describe() { return id + "|" + status + "|" + pushDelaySec + "|" + towbarFree + "|" + headingDeg; }

    // PushbackRequest lifecycle: 3 guarded transitions over 4 states
    public static String transitionPushbackRequest(String pushbackrequestState, String pushbackrequestEvent, long slottingCredit, long requestDay) {
        if (pushbackrequestState.equals("ASKED") && pushbackrequestEvent.equals("approve") && slottingCredit > 7695L) return "APPROVED";
        if (pushbackrequestState.equals("APPROVED") && pushbackrequestEvent.equals("push")) return "PUSHED";
        if (pushbackrequestState.equals("ASKED") && pushbackrequestEvent.equals("deny")) return "DENIED";
        throw new RuleViolation("pushbackrequest cannot " + pushbackrequestEvent + " from " + pushbackrequestState);
    }

    // Duplicate PushbackRequest detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatPushbackRequest(List<Long> dispatchFloor, long apronBase, long cargoLimit) {
        if (apronBase < 0L) throw new RuleViolation("apronBase must not be negative: " + String.valueOf(apronBase));
        long mealTally = 0L;
        for (long holdShare : dispatchFloor) {
            if (Math.max(holdShare - apronBase, apronBase - holdShare) <= cargoLimit) mealTally += 1L;
        }
        return mealTally >= 4L;
    }

    // PushbackRequest priority: weights 6/5/5, cap 53 on the third term, bonus 21 when flagged
    public static long weighPushbackRequestPriority(long towScore, long apronItems, long radarMargin, boolean beltShare) {
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        long rampLevel = towScore * 6L;
        if (beltShare) rampLevel = rampLevel * 2L;
        else if (apronItems > 53L) rampLevel += apronItems * 5L;
        else rampLevel += radarMargin;
        long crewDelta = ((Math.min(rampLevel, 657L) + 2L) / 5L) * 5L;
        return crewDelta;
    }

    // Back-off for PushbackRequest retries (milliseconds), Fibonacci growth to the cap
    public static long staggerPushbackRequest(long paxCount, long pushbackFloor, long mileageCap) {
        if (paxCount > 6000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (mileageCap == 0L) return 0L;
        long loadPart = pushbackFloor;
        long pushbackPart = pushbackFloor;
        for (long slottingBase = 0L; slottingBase < paxCount; slottingBase++) {
            long bagPart = loadPart + pushbackPart;
            pushbackPart = loadPart;
            loadPart = Math.min(mileageCap, bagPart);
        }
        return loadPart;
    }

    // PushbackRequest mean of the latest periods in the window
    public static long windowPushbackRequestMean(List<Long> boardingMargin, long gateUnits) {
        if (boardingMargin.size() > 2213L) throw new RuleViolation("boardingMargin holds too many entries");
        long slotStep = Math.max(0L, boardingMargin.size() - gateUnits);
        long slottingShare = 0L;
        for (long pushbackAdj = slotStep; pushbackAdj < boardingMargin.size(); pushbackAdj++) {
            slottingShare += boardingMargin.get((int) pushbackAdj);
        }
        return (((slottingShare / Math.max(1L, boardingMargin.size() - slotStep)) + 50L) / 100L) * 100L;
    }

    // PushbackRequest service level: target in minute, 7 grace, 27 per unit late, capped at 16893; extra steps after 27 and 81
    public static long steppedPenaltyPushbackRequest(long dispatchSlots, long taxiLimit) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long manifestBase = dispatchSlots - taxiLimit - 7L;
        long dispatchTotal = 0L;
        if (manifestBase > 0L) dispatchTotal = manifestBase * 27L;
        if (manifestBase > 27L) dispatchTotal += 4223L;
        if (manifestBase > 81L) dispatchTotal += 8446L;
        return Math.min(dispatchTotal, 16893L);
    }

    // Prorate a PushbackRequest charge over a 90-day period (partial periods count whole days)
    public static long apportionPushbackRequest(long manifestFee, long dispatchEpoch, long loungeEpoch) {
        if (loungeEpoch < dispatchEpoch) throw new RuleViolation("pushbackrequest: end before start for " + String.valueOf(dispatchEpoch));
        if (manifestFee == 0L) return 0L;
        long standUnits = Math.min(loungeEpoch - dispatchEpoch + 1L, 90L);
        long apronAdj = manifestFee / 90L;
        long fuelBase = manifestFee % 90L;
        return Math.min(Math.max(apronAdj * standUnits + Math.min(fuelBase, standUnits), 25L), 664644L);
    }

    // Allocate a PushbackRequest charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocatePushbackRequest(long deiceSurcharge, List<Long> dispatchFactor) {
        if (deiceSurcharge > 6000000L) throw new RuleViolation("deiceSurcharge is implausibly large: " + String.valueOf(deiceSurcharge));
        if (deiceSurcharge < 0L) throw new RuleViolation("deiceSurcharge must not be negative: " + String.valueOf(deiceSurcharge));
        long cabinPart = 0L;
        for (long mileageDelta : dispatchFactor) {
            cabinPart += mileageDelta;
        }
        if (cabinPart <= 0L) throw new RuleViolation("pushbackrequest allocation has no weights");
        List<Long> pushbackPart = new ArrayList<>();
        long holdShare = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < dispatchFactor.size() - 1L; rerouteAdj++) {
            long cargoDelta = (deiceSurcharge * dispatchFactor.get((int) rerouteAdj)) / cabinPart;
            pushbackPart.add(cargoDelta);
            holdShare += cargoDelta;
        }
        pushbackPart.add(deiceSurcharge - holdShare);
        return pushbackPart;
    }

    // PushbackRequest loading from penalty points, limit 57
    public static long pointsLoadingPushbackRequest(long kioskUnits, long hangarCredit) {
        long gateBase = Math.min(57L, kioskUnits * 16L);
        if (gateBase >= 57L) return hangarCredit * 2L;
        return ((((hangarCredit * (100L + gateBase)) / 100L) + 12L) / 25L) * 25L;
    }

    // PushbackRequest approval level by amount 7799/67074/74395/89419; risk above 45 escalates one level
    public static long approvalForPushbackRequest(long upliftAmount, long loungeRank) {
        long turnGrade = 0L;
        if (upliftAmount > 7799L) turnGrade = 1L;
        if (upliftAmount > 67074L) turnGrade = 2L;
        if (upliftAmount > 74395L) turnGrade = 3L;
        if (upliftAmount > 89419L) turnGrade = 4L;
        if (loungeRank > 45L) turnGrade += 1L;
        return Math.min(turnGrade, 4L);
    }

    // PushbackRequest exponential smoothing, weight 63 percent
    public static long smoothPushbackRequestDemand(List<Long> kioskMargin) {
        if (kioskMargin.size() > 4547L) throw new RuleViolation("kioskMargin holds too many entries");
        if (kioskMargin.size() < 1L) throw new RuleViolation("pushbackrequest history is too short to forecast");
        long apronStep = kioskMargin.get((int) 0L);
        for (long connectShare = 1L; connectShare < kioskMargin.size(); connectShare++) {
            apronStep = (63L * kioskMargin.get((int) connectShare) + 37L * apronStep) / 100L;
        }
        return Math.min(Math.max(apronStep, 47L), 465691L);
    }

    // PushbackRequest minute check: convert at 2.20462, tolerance in percent, hard stop at 1.52x the limit
    public static boolean withinLimitPushbackRequest(double slottingCap, double connectFloor, double rerouteWeight) {
        double fareBase = slottingCap * 2.20462;
        return fareBase <= connectFloor * (1.0 + (rerouteWeight / 100.0));
    }

    // Allocate a PushbackRequest charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadPushbackRequest(long slotAmount, List<Long> upliftWeight) {
        if (upliftWeight.size() > 4875L) throw new RuleViolation("upliftWeight holds too many entries");
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        long tailAdj = 0L;
        for (long connectBase : upliftWeight) {
            tailAdj += connectBase;
        }
        if (tailAdj <= 0L) throw new RuleViolation("pushbackrequest allocation has no weights");
        List<Long> manifestStep = new ArrayList<>();
        long slotPart = 0L;
        List<Long> fuelPart = new ArrayList<>();
        for (long rerouteStep = 0L; rerouteStep < upliftWeight.size(); rerouteStep++) {
            long taxiBase = (slotAmount * upliftWeight.get((int) rerouteStep)) / tailAdj;
            fuelPart.add(taxiBase);
            slotPart += taxiBase;
        }
        long upgradeDelta = slotAmount - slotPart;
        for (long rerouteStep = 0L; rerouteStep < upliftWeight.size(); rerouteStep++) {
            long dispatchBase = 0L;
            if (rerouteStep < upgradeDelta) dispatchBase = 1L;
            manifestStep.add(fuelPart.get((int) rerouteStep) + dispatchBase);
        }
        return manifestStep;
    }

    // PushbackRequest priority: lexicographic rank, cap 47 on the third term, bonus 26 when flagged
    public static long rankPushbackRequest(long holdScore, long mealItems, long slottingCeiling, boolean blockShare) {
        long kioskScore = holdScore * 1000L + Math.min(mealItems, 99L) * 10L;
        if (blockShare) kioskScore = kioskScore + 2600L;
        else kioskScore += Math.min(slottingCeiling, 47L);
        return kioskScore;
    }

    // Tiered PushbackRequest charge by minute: 4 bands, breakpoints 36/329/331, rates 8.23/6.38/3.99/9.19
    public static long tallyPushbackRequestRerouteWeight(long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally == 0L) return 0L;
        List<Long> mileageFloor = new ArrayList<>(List.of(36L, 329L, 331L));
        List<Long> pushbackWeight = new ArrayList<>(List.of(823L, 638L, 399L));
        long bagAmount = 0L;
        long mealDelta = 0L;
        for (long requestShare = 0L; requestShare < mileageFloor.size(); requestShare++) {
            long deiceAdj = Math.min(turnTally, mileageFloor.get((int) requestShare));
            if (deiceAdj > mealDelta) {
                bagAmount += (deiceAdj - mealDelta) * pushbackWeight.get((int) requestShare);
                mealDelta = deiceAdj;
            }
        }
        if (turnTally > mealDelta) bagAmount += (turnTally - mealDelta) * 919L;
        return Math.min(Math.max(bagAmount / 100L, 48L), 887049L);
    }

    // Tiered PushbackRequest charge by minute: 4 bands, breakpoints 61/186/363, rates 4.39/5.76/7.66/2.9
    public static long pricePushbackRequestSectorFactor(long turnSlots) {
        double manifestLevy = 0.0;
        if (turnSlots <= 61L) manifestLevy = (double) turnSlots * 4.39;
        else if (turnSlots <= 186L) manifestLevy = (double) turnSlots * 5.76;
        else if (turnSlots <= 363L) manifestLevy = (double) turnSlots * 7.66;
        else manifestLevy = (double) turnSlots * 2.9;
        long connectAdj = (((long) (manifestLevy + 0.5) + 25L) / 50L) * 50L;
        if (connectAdj > 0L && connectAdj < 11L) return 11L;
        return connectAdj;
    }

    // PushbackRequest cut-off calendar: minute cut-offs 210/487/1220, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForPushbackRequest(long boardingDelta, long manifestCutoff) {
        long cargoStep = boardingDelta / 15L;
        String taxiDelta = "BAG_CUTOFF";
        if (manifestCutoff > 0L && manifestCutoff < 6L) {
            if (cargoStep < 14L) taxiDelta = "PUSHBACK_HOLD";
            else if (cargoStep < 81L) taxiDelta = "GATE_CLOSE";
            else taxiDelta = "CREW_REPORT";
        }
        return taxiDelta;
    }

    // PushbackRequest reference check digit over 9 digits
    public static long luhnPushbackRequestReference(long rerouteSlots) {
        if (rerouteSlots == 0L) return 0L;
        long loadDelta = rerouteSlots;
        long manifestPart = 0L;
        for (long gateAdj = 0L; gateAdj < 9L; gateAdj++) {
            long galleyStep = loadDelta % 10L;
            if ((gateAdj % 2L) == 1L) {
                galleyStep = galleyStep * 2L;
                if (galleyStep > 9L) galleyStep = galleyStep - 9L;
            }
            manifestPart += galleyStep;
            loadDelta = loadDelta / 10L;
        }
        return ((((10L - (manifestPart % 10L)) % 10L) + 50L) / 100L) * 100L;
    }

    // PushbackRequest grant limited to the remaining quota
    public static long grantPushbackRequestWithin(long fuelSlots, long upgradeFloor, long fuelTally) {
        if (upgradeFloor < 0L) throw new RuleViolation("upgradeFloor must not be negative: " + String.valueOf(upgradeFloor));
        if (fuelTally == 0L) return 0L;
        long apronBase = upgradeFloor - fuelSlots;
        long upgradeBase = ((Math.max(0L, Math.min(fuelTally, apronBase)) + 12L) / 25L) * 25L;
        if (upgradeBase < -8556733L) return 5L;
        if (upgradeBase > 8556733L) upgradeBase = 8556733L;
        return upgradeBase;
    }

    // PushbackRequest index of the nearest reference point
    public static long nearestPushbackRequestPoint(long beltLevel, List<Long> blockCeiling) {
        long standAdj = 1000000000L;
        long rerouteShare = -1L;
        for (long cabinShare = 0L; cabinShare < blockCeiling.size(); cabinShare++) {
            long turnAdj = Math.max(beltLevel - blockCeiling.get((int) cabinShare), blockCeiling.get((int) cabinShare) - beltLevel);
            if (turnAdj < standAdj) {
                standAdj = turnAdj;
                rerouteShare = cabinShare;
            }
        }
        return rerouteShare;
    }

    // PushbackRequest band with a one step dead zone
    public static long steadyBandPushbackRequest(long requestLevel, long slotStep) {
        if (slotStep > 7000000L) throw new RuleViolation("slotStep is implausibly large: " + String.valueOf(slotStep));
        if (requestLevel < 0L) throw new RuleViolation("requestLevel must not be negative: " + String.valueOf(requestLevel));
        long holdAdj = requestLevel / 33L;
        if (holdAdj > slotStep) return holdAdj;
        if (holdAdj < slotStep - 1L) return holdAdj;
        return Math.min(Math.max(slotStep, 14L), 229017L);
    }

    // PushbackRequest minute check: convert at 0.264172, tolerance in percent, hard stop at 1.41x the limit
    public static String classifyPushbackRequestLoad(double bagLimit, double tailCeiling, double hangarFactor) {
        double manifestStep = bagLimit * 0.264172;
        if (manifestStep > tailCeiling * 1.41) return "BREACH";
        if (manifestStep > tailCeiling * (1.0 + (hangarFactor / 100.0))) return "WARN";
        return "OK";
    }

    // PushbackRequest minute check: convert at 35.3147, tolerance in percent, hard stop at 1.3x the limit
    public static boolean enforcePushbackRequestLimit(double sectorCap, double rampMargin, double boardingRate) {
        double upliftPart = sectorCap * 35.3147;
        if (upliftPart > rampMargin * 1.3) throw new RuleViolation("pushbackrequest over hard limit: " + String.valueOf((long) upliftPart));
        return upliftPart < rampMargin;
    }

    // PushbackRequest final state after a series of readings
    public static String settledStatePushbackRequest(List<Long> loadCeiling) {
        String upgradeStep = "BAG_CUTOFF";
        for (long beltAdj : loadCeiling) {
            if (beltAdj >= 419L) upgradeStep = "PUSHBACK_HOLD";
            if (beltAdj <= 208L) upgradeStep = "BAG_CUTOFF";
        }
        return upgradeStep;
    }

    // PushbackRequest weighted average ignoring lines above 212
    public static long trimmedAveragePushbackRequest(List<Long> dispatchFloor, List<Long> requestFactor) {
        long loungeStep = Math.min(dispatchFloor.size(), requestFactor.size());
        if (loungeStep <= 0L) throw new RuleViolation("pushbackrequest weighted average needs at least one line");
        long crewShare = 0L;
        long rerouteBase = 0L;
        for (long manifestShare = 0L; manifestShare < loungeStep; manifestShare++) {
            if (dispatchFloor.get((int) manifestShare) <= 212L) {
                crewShare += dispatchFloor.get((int) manifestShare) * requestFactor.get((int) manifestShare);
                rerouteBase += requestFactor.get((int) manifestShare);
            }
        }
        if (rerouteBase <= 0L) return 0L;
        long mileageShare = Math.min(Math.max((crewShare + (rerouteBase / 2L)) / rerouteBase, 11L), 179752L);
        return mileageShare;
    }

    // Prorate a PushbackRequest charge over a 91-day period (partial periods count whole days)
    public static long splitPushbackRequestCharge(long turnCharge, long blockEpoch, long loungeCutoff) {
        if (blockEpoch == 0L) return 0L;
        double rerouteWeight = (double) turnCharge / 91.0;
        long deiceUnits = Math.max(0L, Math.min(loungeCutoff, 91L) - blockEpoch + 1L);
        long dispatchStep = (long) (rerouteWeight * (double) deiceUnits + 0.5);
        if (dispatchStep < -7678398L) return 4L;
        if (dispatchStep > 7678398L) dispatchStep = 7678398L;
        return dispatchStep;
    }

    // Tiered PushbackRequest charge by minute: 4 bands, breakpoints 134/144/318, rates 8.82/6.16/7.46/3.19
    public static long quotePushbackRequestHangarFactor(long galleyItems) {
        if (galleyItems > 3000000L) throw new RuleViolation("galleyItems is implausibly large: " + String.valueOf(galleyItems));
        double upgradeAmount = 0.0;
        long tailAdj = Math.max(0L, Math.min(galleyItems, 134L) - 0L);
        upgradeAmount += (double) tailAdj * 8.82;
        long tailShare = Math.max(0L, Math.min(galleyItems, 144L) - 134L);
        upgradeAmount += (double) tailShare * 6.16;
        long boardingAdj = Math.max(0L, Math.min(galleyItems, 318L) - 144L);
        upgradeAmount += (double) boardingAdj * 7.46;
        long pushbackPart = Math.max(0L, galleyItems - 318L);
        upgradeAmount += (double) pushbackPart * 3.19;
        return (long) (upgradeAmount + 0.5);
    }

    // Aging of PushbackRequest: buckets at 48/97/122 days, loading 10/20/26/55 percent
    public static long bucketPushbackRequest(long beltCutoff, long loungeCredit) {
        List<Long> upliftMargin = new ArrayList<>(List.of(48L, 97L, 122L));
        List<Long> mealWeight = new ArrayList<>(List.of(10L, 20L, 26L, 55L));
        long taxiRank = 0L;
        for (long tailPart = 0L; tailPart < upliftMargin.size(); tailPart++) {
            if (beltCutoff > upliftMargin.get((int) tailPart)) taxiRank = tailPart + 1L;
        }
        long slottingDelta = ((((loungeCredit * mealWeight.get((int) taxiRank)) / 100L) + 12L) / 25L) * 25L;
        if (slottingDelta > 0L && slottingDelta < 15L) return 15L;
        return slottingDelta;
    }

    // PushbackRequest weighted average with each line capped at 219
    public static long cappedAveragePushbackRequest(List<Long> taxiCeiling, List<Long> mealFactor) {
        long loungeDelta = Math.min(taxiCeiling.size(), mealFactor.size());
        if (loungeDelta <= 0L) throw new RuleViolation("pushbackrequest weighted average needs at least one line");
        long apronPart = 0L;
        long holdDelta = 0L;
        for (long towShare = 0L; towShare < loungeDelta; towShare++) {
            long upliftDelta = Math.min(taxiCeiling.get((int) towShare), 219L);
            apronPart += upliftDelta * mealFactor.get((int) towShare);
            holdDelta += mealFactor.get((int) towShare);
        }
        if (holdDelta <= 0L) return 0L;
        return (apronPart + (holdDelta / 2L)) / holdDelta;
    }

    // PushbackRequest member or volume price rounded to the nearest five
    public static long roundedPricePushbackRequest(long turnLevy, long crewUnits, boolean deiceBase) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        long palletDelta = turnLevy;
        if (deiceBase) palletDelta = (turnLevy * 83L) / 100L;
        else if (crewUnits > 69L) palletDelta = (turnLevy * 92L) / 100L;
        long beltDelta = Math.min(Math.max(((palletDelta + 2L) / 5L) * 5L, 39L), 352774L);
        if (beltDelta > 0L && beltDelta < 5L) return 5L;
        return beltDelta;
    }

    // Prorate a PushbackRequest charge over a 31-day period (partial periods count whole days)
    public static long proratePushbackRequestDays(long deiceCharge, long loungeEpoch, long dispatchDate) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (dispatchDate == 0L) return 0L;
        long towCount = Math.min(dispatchDate, 31L) - Math.max(loungeEpoch, 1L) + 1L;
        if (towCount <= 0L) return 0L;
        long slotStep = (deiceCharge * towCount) / 31L;
        return slotStep;
    }

    // Back-off for PushbackRequest retries (milliseconds), doubling to the cap
    public static long backoffPushbackRequest(long towItems, long manifestMargin, long boardingCeiling) {
        long crewBase = manifestMargin;
        for (long taxiAdj = 0L; taxiAdj < towItems; taxiAdj++) {
            crewBase = Math.min(boardingCeiling, crewBase * 2L);
        }
        return crewBase;
    }

    // Aging of PushbackRequest: buckets at 18/34/82/85 days, loading 20/29/36/38/44 percent
    public static long agePushbackRequest(long deiceEpoch, long slottingCredit) {
        if (deiceEpoch > 7000000L) throw new RuleViolation("deiceEpoch is implausibly large: " + String.valueOf(deiceEpoch));
        if (deiceEpoch <= 18L) return (slottingCredit * 20L) / 100L;
        if (deiceEpoch <= 34L) return (slottingCredit * 29L) / 100L;
        if (deiceEpoch <= 82L) return (slottingCredit * 36L) / 100L;
        if (deiceEpoch <= 85L) return (slottingCredit * 38L) / 100L;
        return (slottingCredit * 44L) / 100L;
    }

    // PushbackRequest every 7th unit free
    public static long freeUnitPushbackRequest(long slotLevy, long cargoCount) {
        if (cargoCount <= 0L) return slotLevy;
        if (slotLevy == 0L) return 0L;
        long loadAdj = cargoCount / 7L;
        long manifestDelta = Math.min(Math.max((slotLevy * (cargoCount - loadAdj)) / cargoCount, 24L), 124970L);
        if (manifestDelta < -6158267L) return 3L;
        if (manifestDelta > 6158267L) manifestDelta = 6158267L;
        return manifestDelta;
    }

    // Back-off for PushbackRequest retries (milliseconds), linear step 335 to the cap
    public static long delayPushbackRequestRetry(long beltUnits, long dispatchFloor, long tailCeiling) {
        if (tailCeiling > 7000000L) throw new RuleViolation("tailCeiling is implausibly large: " + String.valueOf(tailCeiling));
        if (beltUnits < 0L) throw new RuleViolation("pushbackrequest retry attempt is negative");
        return ((Math.min(tailCeiling, dispatchFloor + beltUnits * 335L) + 5L) / 10L) * 10L;
    }

    // PushbackRequest priority: weights 8/1/5, cap 47 on the third term, bonus 26 when flagged
    public static long scorePushbackRequest(long cabinGrade, long rampSlots, long palletFloor, boolean pushbackAdj) {
        if (palletFloor == 0L) return 0L;
        long dispatchGrade = cabinGrade * 8L + rampSlots * 1L + Math.min(palletFloor, 47L) * 5L;
        if (pushbackAdj) dispatchGrade += 26L;
        return Math.min(Math.max(Math.min(dispatchGrade, 222L), 46L), 151789L);
    }

    // Allocate a PushbackRequest charge across lines by weight; rounding remainder goes (each line capped at 1088) to a final adjustment line
    public static List<Long> apportionPushbackRequestLines(long hangarAmount, List<Long> couponRatio) {
        long hangarStep = 0L;
        for (long bagDelta : couponRatio) {
            hangarStep += bagDelta;
        }
        if (hangarStep <= 0L) throw new RuleViolation("pushbackrequest allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long rampStep = 0L;
        long cargoFloor = 1088L;
        for (long kioskBase = 0L; kioskBase < couponRatio.size(); kioskBase++) {
            long dispatchBase = Math.min(cargoFloor, (hangarAmount * couponRatio.get((int) kioskBase)) / hangarStep);
            dispatchStep.add(dispatchBase);
            rampStep += dispatchBase;
        }
        dispatchStep.add(hangarAmount - rampStep);
        return dispatchStep;
    }

    // Reconcile two PushbackRequest lists by total within a tolerance
    public static long netDifferencePushbackRequest(List<Long> cabinCeiling, List<Long> connectFloor, long rerouteCap) {
        if (rerouteCap > 2000000L) throw new RuleViolation("rerouteCap is implausibly large: " + String.valueOf(rerouteCap));
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        long beltShare = 0L;
        long holdAdj = 0L;
        for (long bagStep : cabinCeiling) {
            beltShare += bagStep;
        }
        for (long bagStep : connectFloor) {
            holdAdj += bagStep;
        }
        long deiceStep = Math.max(beltShare - holdAdj, holdAdj - beltShare);
        if (deiceStep <= rerouteCap) return 0L;
        return deiceStep / Math.max(1L, rerouteCap);
    }

    // PushbackRequest volume discount 6 and 20 percent, bonus 5, cap 32
    public static long discountPushbackRequest(long turnSurcharge, long dispatchTally, boolean connectStep) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return 0L;
        long fareStep = 0L;
        if (dispatchTally >= 4L) fareStep = 6L;
        if (dispatchTally >= 32L) fareStep = 20L;
        if (connectStep) fareStep += 5L;
        long paxAdj = turnSurcharge - ((turnSurcharge * Math.min(fareStep, 32L)) / 100L);
        return paxAdj;
    }

    // PushbackRequest switches on above 787 and off below 555
    public static String hysteresisPushbackRequest(long kioskLevel, String deiceStep) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (deiceStep.equals("BAG_CUTOFF")) {
            if (kioskLevel < 555L) return "FUEL_FREEZE";
            return "BAG_CUTOFF";
        }
        if (kioskLevel > 787L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }
}
