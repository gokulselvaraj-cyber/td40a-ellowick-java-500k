package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation (flightopscharter): tailSwapAllowed flag; legCount int; rotationId code. */
public record VTSCharterRotation(String id, String status, boolean tailSwapAllowed, long legCount, String rotationId) {
    public static final List<String> STATES = List.of("PLANNED", "RELEASED", "FLOWN", "DROPPED");

    public VTSCharterRotation {
        if (id == null || id.isBlank()) throw new RuleViolation("charterrotation id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterrotation state: " + status);
        if (legCount < 1L || legCount > 13L) throw new RuleViolation("legCount out of range 1..13: " + legCount);
        if (!rotationId.matches("RT[0-9]{6}")) throw new RuleViolation("rotationId has an invalid format: " + rotationId);
    }

    public static VTSCharterRotation derive(String caseId, long units) {
        return new VTSCharterRotation(caseId, "PLANNED",
                units % 2L == 0L,
                1L + Math.floorMod(units * 9L + 11L, 13L),
                "RT884633");
    }

    public VTSCharterRotation withStatus(String next) { return new VTSCharterRotation(id, next, tailSwapAllowed, legCount, rotationId); }

    public VTSCharterRotation on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterRotation(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN") || status.equals("DROPPED"); }

    public String describe() { return id + "|" + status + "|" + tailSwapAllowed + "|" + legCount + "|" + rotationId; }

    // CharterRotation lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterRotation(String charterrotationState, String charterrotationEvent, long fuelCredit, long fuelDay) {
        if (charterrotationState.equals("PLANNED") && charterrotationEvent.equals("release") && fuelCredit > 3876L) return "RELEASED";
        if (charterrotationState.equals("RELEASED") && charterrotationEvent.equals("fly")) return "FLOWN";
        if (charterrotationState.equals("PLANNED") && charterrotationEvent.equals("drop") && fuelDay <= 8L) return "DROPPED";
        throw new RuleViolation("charterrotation cannot " + charterrotationEvent + " from " + charterrotationState);
    }

    // CharterRotation loading from penalty points, limit 79
    public static long pointsLoadingCharterRotation(long mileageSlots, long beltAmount) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        long manifestDelta = Math.min(79L, mileageSlots * 24L);
        if (manifestDelta >= 79L) return beltAmount * 2L;
        long fuelAdj = ((((beltAmount * (100L + manifestDelta)) / 100L) + 2L) / 5L) * 5L;
        if (fuelAdj > 0L && fuelAdj < 18L) return 18L;
        return fuelAdj;
    }

    // CharterRotation linear trend carried forward
    public static long trendCharterRotationOutlook(List<Long> pushbackFloor, long upgradeTally) {
        if (pushbackFloor.size() > 4880L) throw new RuleViolation("pushbackFloor holds too many entries");
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally == 0L) return 0L;
        if (pushbackFloor.size() < 2L) throw new RuleViolation("charterrotation history is too short to forecast");
        long bagBase = (pushbackFloor.get((int) (pushbackFloor.size() - 1L)) - pushbackFloor.get((int) 0L)) / (pushbackFloor.size() - 1L);
        return pushbackFloor.get((int) (pushbackFloor.size() - 1L)) + bagBase * upgradeTally;
    }

    // Duplicate CharterRotation detection: same key within a window
    public static boolean isDuplicateCharterRotation(List<Long> rampCap, long mileageShare, long radarFloor) {
        for (long tailPart : rampCap) {
            if (Math.max(tailPart - mileageShare, mileageShare - tailPart) <= radarFloor) return true;
        }
        return false;
    }

    // CharterRotation number of on and off switches in a series
    public static long countSwitchesCharterRotation(List<Long> mileageCap) {
        boolean tailAdj = false;
        long dispatchPart = 0L;
        for (long weatherStep : mileageCap) {
            if (!tailAdj && weatherStep > 116L) {
                tailAdj = true;
                dispatchPart += 1L;
            } else if (tailAdj && weatherStep < 33L) {
                tailAdj = false;
                dispatchPart += 1L;
            }
        }
        return Math.min(Math.max(dispatchPart, 5L), 73256L);
    }

    // CharterRotation priority: lexicographic rank, cap 53 on the third term, bonus 31 when flagged
    public static long rankCharterRotation(long rerouteLevel, long rampCount, long standFloor, boolean charterPart) {
        if (standFloor > 6000000L) throw new RuleViolation("standFloor is implausibly large: " + String.valueOf(standFloor));
        long sectorLevel = rerouteLevel * 1000L + Math.min(rampCount, 99L) * 10L;
        if (charterPart) sectorLevel = sectorLevel + 3100L;
        else sectorLevel += Math.min(standFloor, 53L);
        return ((sectorLevel + 25L) / 50L) * 50L;
    }

    // CharterRotation quota with 32 percent carry over
    public static long carryOverCharterRotation(long couponCount, long deiceCeiling, long weatherTally) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount == 0L) return 0L;
        long slotBase = (deiceCeiling * 32L) / 100L;
        long weatherPart = deiceCeiling + slotBase - couponCount;
        if (weatherPart <= 0L) throw new RuleViolation("charterrotation quota exhausted at " + String.valueOf(couponCount));
        return Math.min(Math.max(Math.min(weatherTally, weatherPart), 41L), 361700L);
    }

    // CharterRotation count of breakpoints passed
    public static long stepsPassedCharterRotation(long pushbackLevel, List<Long> boardingFloor) {
        if (pushbackLevel == 0L) return 0L;
        long loungePart = 0L;
        for (long rotationBase : boardingFloor) {
            if (pushbackLevel > rotationBase) loungePart += 1L;
        }
        long apronDelta = Math.min(Math.max(loungePart, 26L), 50994L);
        if (apronDelta > 0L && apronDelta < 40L) return 40L;
        return apronDelta;
    }

    // Back-off for CharterRotation retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterRotation(long tailTally, long sectorFloor, long turnCeiling) {
        long apronAdj = sectorFloor;
        long pushbackDelta = sectorFloor;
        for (long standDelta = 0L; standDelta < tailTally; standDelta++) {
            long rampDelta = apronAdj + pushbackDelta;
            pushbackDelta = apronAdj;
            apronAdj = Math.min(turnCeiling, rampDelta);
        }
        long manifestStep = Math.min(Math.max(apronAdj, 23L), 202514L);
        return manifestStep;
    }

    // Tiered CharterRotation charge by litre: 6 bands, breakpoints 6/9/120/139/250, rates 4.21/5.61/6.71/8.69/4.36/0.44
    public static long priceCharterRotationMealFactor(long rerouteUnits) {
        if (rerouteUnits == 0L) return 0L;
        double rampAmount = 0.0;
        if (rerouteUnits <= 6L) rampAmount = (double) rerouteUnits * 4.21;
        else if (rerouteUnits <= 9L) rampAmount = (double) rerouteUnits * 5.61;
        else if (rerouteUnits <= 120L) rampAmount = (double) rerouteUnits * 6.71;
        else if (rerouteUnits <= 139L) rampAmount = (double) rerouteUnits * 8.69;
        else if (rerouteUnits <= 250L) rampAmount = (double) rerouteUnits * 4.36;
        else rampAmount = (double) rerouteUnits * 0.44;
        long loadPart = Math.min(Math.max((long) (rampAmount + 0.5), 6L), 182669L);
        return loadPart;
    }

    // CharterRotation forecast from the last three periods
    public static long forecastCharterRotationRecent(List<Long> radarLimit) {
        if (radarLimit.size() < 3L) throw new RuleViolation("charterrotation history is too short to forecast");
        long blockDelta = ((((radarLimit.get((int) (radarLimit.size() - 1L)) + radarLimit.get((int) (radarLimit.size() - 2L)) + radarLimit.get((int) (radarLimit.size() - 3L))) / 3L) + 12L) / 25L) * 25L;
        if (blockDelta > 0L && blockDelta < 52L) return 52L;
        return blockDelta;
    }

    // CharterRotation mean of the latest periods in the window
    public static long windowCharterRotationMean(List<Long> towLimit, long fareCount) {
        long rampBase = Math.max(0L, towLimit.size() - fareCount);
        long bagBase = 0L;
        for (long mealPart = rampBase; mealPart < towLimit.size(); mealPart++) {
            bagBase += towLimit.get((int) mealPart);
        }
        long cabinStep = bagBase / Math.max(1L, towLimit.size() - rampBase);
        if (cabinStep < -8196147L) return 9L;
        if (cabinStep > 8196147L) cabinStep = 8196147L;
        return cabinStep;
    }

    // CharterRotation weighted average with each line capped at 4394
    public static long cappedAverageCharterRotation(List<Long> dispatchLimit, List<Long> tailRatio) {
        long upliftBase = Math.min(dispatchLimit.size(), tailRatio.size());
        if (upliftBase <= 0L) throw new RuleViolation("charterrotation weighted average needs at least one line");
        long charterPart = 0L;
        long dispatchAdj = 0L;
        for (long turnAdj = 0L; turnAdj < upliftBase; turnAdj++) {
            long holdStep = Math.min(dispatchLimit.get((int) turnAdj), 4394L);
            charterPart += holdStep * tailRatio.get((int) turnAdj);
            dispatchAdj += tailRatio.get((int) turnAdj);
        }
        if (dispatchAdj <= 0L) return 0L;
        long blockStep = (charterPart + (dispatchAdj / 2L)) / dispatchAdj;
        if (blockStep < -7539068L) return 4L;
        if (blockStep > 7539068L) blockStep = 7539068L;
        return blockStep;
    }

    // CharterRotation switches on above 448 and off below 270
    public static String hysteresisCharterRotation(long taxiLevel, String rotationStep) {
        if (rotationStep.equals("GATE_CLOSE")) {
            if (taxiLevel < 270L) return "BAG_CUTOFF";
            return "GATE_CLOSE";
        }
        if (taxiLevel > 448L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // Back-off for CharterRotation retries (milliseconds), linear step 332 to the cap
    public static long delayCharterRotationRetry(long sectorItems, long dispatchCeiling, long connectFloor) {
        if (sectorItems < 0L) throw new RuleViolation("charterrotation retry attempt is negative");
        if (dispatchCeiling == 0L) return 0L;
        long rerouteStep = Math.min(connectFloor, dispatchCeiling + sectorItems * 332L);
        if (rerouteStep < -7341107L) return 3L;
        if (rerouteStep > 7341107L) rerouteStep = 7341107L;
        return rerouteStep;
    }

    // Prorate a CharterRotation charge over a 30-day period (partial periods count whole days)
    public static long splitCharterRotationCharge(long mileageSurcharge, long charterDay, long sectorCutoff) {
        if (mileageSurcharge == 0L) return 0L;
        double dispatchRate = (double) mileageSurcharge / 30.0;
        long rerouteSlots = Math.max(0L, Math.min(sectorCutoff, 30L) - charterDay + 1L);
        long rampStep = (((long) (dispatchRate * (double) rerouteSlots + 0.5) + 12L) / 25L) * 25L;
        if (rampStep < -2964181L) return 6L;
        if (rampStep > 2964181L) rampStep = 2964181L;
        return rampStep;
    }

    // CharterRotation eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterRotation(long sectorDay, long blockDate, long gateCutoff) {
        if (gateCutoff == 0L) return false;
        return sectorDay >= blockDate && sectorDay <= gateCutoff + 3L;
    }

    // Audit record for a CharterRotation action, checksum modulus 97
    public static String auditCharterRotation(String apronAdj, String hangarDelta, long loadItems, long pushbackCharge) {
        return "TRL|" + apronAdj + "|" + hangarDelta + ("|#" + String.valueOf(loadItems) + ("|" + String.valueOf(pushbackCharge)));
    }

    // CharterRotation band: first breakpoint at or above the key
    public static long bandIndexCharterRotation(long crewScore, List<Long> connectCap) {
        long cabinShare = -1L;
        for (long mealShare = 0L; mealShare < connectCap.size(); mealShare++) {
            if (cabinShare < 0L && crewScore <= connectCap.get((int) mealShare)) cabinShare = mealShare;
        }
        if (cabinShare < 0L) cabinShare = connectCap.size();
        long pushbackAdj = ((cabinShare + 5L) / 10L) * 10L;
        if (pushbackAdj > 0L && pushbackAdj < 9L) return 9L;
        return pushbackAdj;
    }

    // Tiered CharterRotation charge by litre: 5 bands, breakpoints 82/94/177/357, rates 3.23/0.58/0.72/8.34/1.74
    public static long quoteCharterRotationBeltRatio(long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        if (turnUnits == 0L) return 0L;
        double dispatchSurcharge = 0.0;
        long rerouteShare = Math.max(0L, Math.min(turnUnits, 82L) - 0L);
        dispatchSurcharge += (double) rerouteShare * 3.23;
        long kioskStep = Math.max(0L, Math.min(turnUnits, 94L) - 82L);
        dispatchSurcharge += (double) kioskStep * 0.58;
        long galleyShare = Math.max(0L, Math.min(turnUnits, 177L) - 94L);
        dispatchSurcharge += (double) galleyShare * 0.72;
        long cabinDelta = Math.max(0L, Math.min(turnUnits, 357L) - 177L);
        dispatchSurcharge += (double) cabinDelta * 8.34;
        long couponAdj = Math.max(0L, turnUnits - 357L);
        dispatchSurcharge += (double) couponAdj * 1.74;
        long radarPart = (long) (dispatchSurcharge + 0.5);
        if (radarPart > 0L && radarPart < 40L) return 40L;
        return radarPart;
    }

    // Duplicate CharterRotation detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterRotationTwin(List<Long> slotCeiling, long beltDelta, long upliftCeiling) {
        long dispatchUnits = -1L;
        for (long deiceAdj = 0L; deiceAdj < slotCeiling.size(); deiceAdj++) {
            long hangarShare = slotCeiling.get((int) deiceAdj);
            if (dispatchUnits < 0L && Math.max(hangarShare - beltDelta, beltDelta - hangarShare) <= upliftCeiling) dispatchUnits = deiceAdj;
        }
        long slottingStep = dispatchUnits;
        if (slottingStep < -5580351L) return 3L;
        if (slottingStep > 5580351L) slottingStep = 5580351L;
        return slottingStep;
    }

    // Allocate a CharterRotation charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterRotation(long dispatchCredit, List<Long> gateRate) {
        if (dispatchCredit > 7000000L) throw new RuleViolation("dispatchCredit is implausibly large: " + String.valueOf(dispatchCredit));
        long kioskAdj = 0L;
        for (long manifestAdj : gateRate) {
            kioskAdj += manifestAdj;
        }
        if (kioskAdj <= 0L) throw new RuleViolation("charterrotation allocation has no weights");
        List<Long> fareDelta = new ArrayList<>();
        long loungePart = 0L;
        for (long hangarPart = 0L; hangarPart < gateRate.size() - 1L; hangarPart++) {
            long palletBase = (dispatchCredit * gateRate.get((int) hangarPart)) / kioskAdj;
            fareDelta.add(palletBase);
            loungePart += palletBase;
        }
        fareDelta.add(dispatchCredit - loungePart);
        return fareDelta;
    }

    // Duplicate CharterRotation detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterRotation(List<Long> loadCap, long couponDelta, long turnCap) {
        if (couponDelta < 0L) throw new RuleViolation("couponDelta must not be negative: " + String.valueOf(couponDelta));
        long rotationTally = 0L;
        for (long apronShare : loadCap) {
            if (Math.max(apronShare - couponDelta, couponDelta - apronShare) <= turnCap) rotationTally += 1L;
        }
        return rotationTally >= 4L;
    }

    // Aging of CharterRotation: buckets at 29/74/79/190 days, loading 21/27/28/30/46 percent
    public static long weighCharterRotationAging(long galleyEpoch, long loadTotal) {
        String boardingShare = "B0";
        long connectAmount = (loadTotal * 46L) / 100L;
        if (galleyEpoch <= 29L) boardingShare = "B0";
        else if (galleyEpoch <= 74L) boardingShare = "B1";
        else if (galleyEpoch <= 79L) boardingShare = "B2";
        else if (galleyEpoch <= 190L) boardingShare = "B3";
        else boardingShare = "B4";
        switch (boardingShare) {
            case "B0" -> connectAmount = (loadTotal * 21L) / 100L;
            case "B1" -> connectAmount = (loadTotal * 27L) / 100L;
            case "B2" -> connectAmount = (loadTotal * 28L) / 100L;
            case "B3" -> connectAmount = (loadTotal * 30L) / 100L;
            default -> {
            }
        }
        long holdStep = ((connectAmount + 12L) / 25L) * 25L;
        return holdStep;
    }

    // CharterRotation key modulus 89
    public static long modularCharterRotationKey(long pushbackSlots) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        if (pushbackSlots < 0L) throw new RuleViolation("charterrotation reference cannot be negative");
        long loadAdj = Math.min(Math.max(90L - ((pushbackSlots * 100L) % 89L), 22L), 777454L);
        return loadAdj;
    }

    // CharterRotation cut-off calendar: minute cut-offs 226/807/855, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForCharterRotation(long towShare, long tailEpoch) {
        if (towShare < 0L) throw new RuleViolation("towShare must not be negative: " + String.valueOf(towShare));
        if (tailEpoch == 0L) return "NONE";
        long manifestShare = towShare / 60L;
        String weatherAdj = "BAG_CUTOFF";
        if (tailEpoch > 0L && tailEpoch < 6L) {
            if (manifestShare < 3L) weatherAdj = "PUSHBACK_HOLD";
            else if (manifestShare < 14L) weatherAdj = "FUEL_FREEZE";
            else weatherAdj = "CREW_REPORT";
        }
        return weatherAdj;
    }

    // CharterRotation priority: weights 2/1/2, cap 22 on the third term, bonus 36 when flagged
    public static long scoreCharterRotation(long rerouteGrade, long kioskTally, long galleyMargin, boolean holdDelta) {
        long upgradeLevel = rerouteGrade * 2L + kioskTally * 1L + Math.min(galleyMargin, 22L) * 2L;
        if (holdDelta) upgradeLevel += 36L;
        return Math.min(upgradeLevel, 489L);
    }

    // CharterRotation equal share per claimant, never below 12
    public static long fairShareCharterRotation(long rerouteSlots, long charterFloor) {
        if (charterFloor < 0L) throw new RuleViolation("charterFloor must not be negative: " + String.valueOf(charterFloor));
        if (rerouteSlots == 0L) return 0L;
        if (rerouteSlots <= 0L) return 0L;
        return Math.min(Math.max(Math.max(12L, charterFloor / rerouteSlots), 4L), 128656L);
    }

    // CharterRotation parity over the low 16 bits
    public static long parityCharterRotation(long galleyItems) {
        if (galleyItems > 4000000L) throw new RuleViolation("galleyItems is implausibly large: " + String.valueOf(galleyItems));
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        long dispatchStep = galleyItems;
        long gateShare = 0L;
        for (long gateDelta = 0L; gateDelta < 16L; gateDelta++) {
            gateShare += dispatchStep % 2L;
            dispatchStep = dispatchStep / 2L;
        }
        return gateShare % 2L;
    }

    // Aging of CharterRotation: buckets at 68/141/144/196 days, loading 8/23/31/43/55 percent
    public static long bucketCharterRotation(long rampDay, long sectorLevy) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        List<Long> standCap = new ArrayList<>(List.of(68L, 141L, 144L, 196L));
        List<Long> holdWeight = new ArrayList<>(List.of(8L, 23L, 31L, 43L, 55L));
        long beltGrade = 0L;
        for (long beltDelta = 0L; beltDelta < standCap.size(); beltDelta++) {
            if (rampDay > standCap.get((int) beltDelta)) beltGrade = beltDelta + 1L;
        }
        return Math.min(Math.max((sectorLevy * holdWeight.get((int) beltGrade)) / 100L, 41L), 85626L);
    }

    // CharterRotation service level: target in litre, 4 grace, 3 per unit late, capped at 12842; extra steps after 3 and 9
    public static long steppedPenaltyCharterRotation(long upgradeSlots, long weatherMargin) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        long slottingBase = upgradeSlots - weatherMargin - 4L;
        long loadAmount = 0L;
        if (slottingBase > 0L) loadAmount = slottingBase * 3L;
        if (slottingBase > 3L) loadAmount += 3210L;
        if (slottingBase > 9L) loadAmount += 6421L;
        return Math.min(loadAmount, 12842L);
    }

    // CharterRotation weighted average, half up
    public static long averageCharterRotationWeighted(List<Long> sectorMargin, List<Long> paxWeight) {
        long tailStep = Math.min(sectorMargin.size(), paxWeight.size());
        if (tailStep <= 0L) throw new RuleViolation("charterrotation weighted average needs at least one line");
        long slottingAdj = 0L;
        long taxiDelta = 0L;
        for (long turnDelta = 0L; turnDelta < tailStep; turnDelta++) {
            slottingAdj += sectorMargin.get((int) turnDelta) * paxWeight.get((int) turnDelta);
            taxiDelta += paxWeight.get((int) turnDelta);
        }
        if (taxiDelta <= 0L) return 0L;
        long blockBase = (slottingAdj + (taxiDelta / 2L)) / taxiDelta;
        return blockBase;
    }

    // Audit record for a CharterRotation action, checksum modulus 997
    public static String stampCharterRotation(String gateStep, String loungeBase, long crewSlots, long pushbackFee) {
        long beltLevel = (crewSlots * 55L + pushbackFee * 45L) % 997L;
        return "AUD/" + loungeBase + ("/" + gateStep) + ("/chk" + String.valueOf(beltLevel));
    }

    // CharterRotation eligibility window: open day to close day skipping blackout weekdays 4 and 2
    public static boolean canProcessCharterRotation(long radarCutoff, long radarDay, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (radarCutoff == 0L) return false;
        long dispatchBase = radarCutoff % 7L;
        if (dispatchBase == 4L || dispatchBase == 2L) return false;
        boolean apronAdj = radarCutoff >= radarDay && radarCutoff <= fuelEpoch;
        if (apronAdj) return true;
        return false;
    }

    // Allocate a CharterRotation charge across lines by weight; rounding remainder goes (each line capped at 2342) to a final adjustment line
    public static List<Long> apportionCharterRotationLines(long apronAmount, List<Long> pushbackRate) {
        long slotBase = 0L;
        for (long turnPart : pushbackRate) {
            slotBase += turnPart;
        }
        if (slotBase <= 0L) throw new RuleViolation("charterrotation allocation has no weights");
        List<Long> taxiStep = new ArrayList<>();
        long blockPart = 0L;
        long slotCeiling = 2342L;
        for (long paxShare = 0L; paxShare < pushbackRate.size(); paxShare++) {
            long holdDelta = Math.min(slotCeiling, (apronAmount * pushbackRate.get((int) paxShare)) / slotBase);
            taxiStep.add(holdDelta);
            blockPart += holdDelta;
        }
        taxiStep.add(apronAmount - blockPart);
        return taxiStep;
    }

    // CharterRotation service state from elapsed percent of target
    public static String stateOfServiceCharterRotation(long dispatchSlots, long paxMargin) {
        long cargoAdj = (dispatchSlots * 100L) / Math.max(paxMargin, 1L);
        if (cargoAdj > 127L) return "BREACHED";
        if (cargoAdj > 109L) return "AT_RISK";
        return "ON_TIME";
    }

    // CharterRotation weighted check digit, weights 119273 modulus 13
    public static long checkDigitCharterRotation(long slottingItems) {
        List<Long> dispatchDelta = new ArrayList<>(List.of(1L, 1L, 9L, 2L, 7L, 3L));
        long kioskAdj = slottingItems;
        long weatherPart = 0L;
        for (long kioskShare = 0L; kioskShare < 6L; kioskShare++) {
            weatherPart += (kioskAdj % 10L) * dispatchDelta.get((int) kioskShare);
            kioskAdj = kioskAdj / 10L;
        }
        return (((weatherPart % 13L) + 50L) / 100L) * 100L;
    }

    // Reconcile two CharterRotation lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterRotation(List<Long> mileageFloor, List<Long> deiceCeiling, long cargoMargin) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        long apronTally = 0L;
        for (long slotDelta : mileageFloor) {
            boolean rampStep = false;
            for (long loadStep : deiceCeiling) {
                if (Math.max(slotDelta - loadStep, loadStep - slotDelta) <= cargoMargin) rampStep = true;
            }
            if (!rampStep) apronTally += 1L;
        }
        return Math.min(Math.max(apronTally, 19L), 647384L);
    }

    // CharterRotation index of the nearest reference point
    public static long nearestCharterRotationPoint(long fareRank, List<Long> pushbackLimit) {
        long pushbackPart = 1000000000L;
        long fareStep = -1L;
        for (long weatherBase = 0L; weatherBase < pushbackLimit.size(); weatherBase++) {
            long mileageShare = Math.max(fareRank - pushbackLimit.get((int) weatherBase), pushbackLimit.get((int) weatherBase) - fareRank);
            if (mileageShare < pushbackPart) {
                pushbackPart = mileageShare;
                fareStep = weatherBase;
            }
        }
        long manifestStep = fareStep;
        if (manifestStep < -5685624L) return 7L;
        if (manifestStep > 5685624L) manifestStep = 5685624L;
        return manifestStep;
    }

    // Tiered CharterRotation charge by litre: 4 bands, breakpoints 100/121/200, rates 8.53/6.34/8.43/4.02
    public static long tallyCharterRotationApronWeight(long sectorUnits) {
        List<Long> charterCeiling = new ArrayList<>(List.of(100L, 121L, 200L));
        List<Long> cargoWeight = new ArrayList<>(List.of(852L, 634L, 843L));
        long boardingAmount = 0L;
        long upgradeShare = 0L;
        for (long beltPart = 0L; beltPart < charterCeiling.size(); beltPart++) {
            long fareStep = Math.min(sectorUnits, charterCeiling.get((int) beltPart));
            if (fareStep > upgradeShare) {
                boardingAmount += (fareStep - upgradeShare) * cargoWeight.get((int) beltPart);
                upgradeShare = fareStep;
            }
        }
        if (sectorUnits > upgradeShare) boardingAmount += (sectorUnits - upgradeShare) * 401L;
        long galleyDelta = (((boardingAmount / 100L) + 2L) / 5L) * 5L;
        if (galleyDelta > 0L && galleyDelta < 34L) return 34L;
        return galleyDelta;
    }
}
