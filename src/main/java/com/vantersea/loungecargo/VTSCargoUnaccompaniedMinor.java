package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor (loungecargo): age int; guardianPin code. */
public record VTSCargoUnaccompaniedMinor(String id, String status, long age, String guardianPin) {
    public static final List<String> STATES = List.of("REGISTERED", "INCARE", "DELIVERED");

    public VTSCargoUnaccompaniedMinor {
        if (id == null || id.isBlank()) throw new RuleViolation("cargounaccompaniedminor id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargounaccompaniedminor state: " + status);
        if (age < 5L || age > 13L) throw new RuleViolation("age out of range 5..13: " + age);
        if (!guardianPin.matches("[0-9]{4}")) throw new RuleViolation("guardianPin has an invalid format: " + guardianPin);
    }

    public static VTSCargoUnaccompaniedMinor derive(String caseId, long units) {
        return new VTSCargoUnaccompaniedMinor(caseId, "REGISTERED",
                5L + Math.floorMod(units * 4L + 10L, 9L),
                "2703");
    }

    public VTSCargoUnaccompaniedMinor withStatus(String next) { return new VTSCargoUnaccompaniedMinor(id, next, age, guardianPin); }

    public VTSCargoUnaccompaniedMinor on(String event, long amount, long ageDays) {
        return withStatus(applyCargoUnaccompaniedMinorEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DELIVERED"); }

    public String describe() { return id + "|" + status + "|" + age + "|" + guardianPin; }

    // CargoUnaccompaniedMinor lifecycle: 2 guarded transitions over 3 states
    public static String applyCargoUnaccompaniedMinorEvent(String cargounaccompaniedminorState, String cargounaccompaniedminorEvent, long galleyCharge, long kioskCutoff) {
        if (kioskCutoff > 371L) throw new RuleViolation("cargounaccompaniedminor expired after 371 days in " + cargounaccompaniedminorState);
        switch (cargounaccompaniedminorEvent) {
            case "collect" -> {
                if (cargounaccompaniedminorState.equals("REGISTERED")) {
                    if (kioskCutoff <= 28L) return "INCARE";
                    else throw new RuleViolation("cargounaccompaniedminor guard failed for " + cargounaccompaniedminorEvent);
                }
            }
            case "handover" -> {
                if (cargounaccompaniedminorState.equals("INCARE")) {
                    if (galleyCharge <= 2625L) return "DELIVERED";
                    else throw new RuleViolation("cargounaccompaniedminor guard failed for " + cargounaccompaniedminorEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargounaccompaniedminor cannot " + cargounaccompaniedminorEvent + " from " + cargounaccompaniedminorState);
    }

    // CargoUnaccompaniedMinor penalty grows 77 percent per repeat, capped at 194779
    public static long compoundCargoUnaccompaniedMinorPenalty(long dispatchItems, long crewLevy) {
        if (crewLevy > 4000000L) throw new RuleViolation("crewLevy is implausibly large: " + String.valueOf(crewLevy));
        if (dispatchItems == 0L) return 0L;
        long bagDelta = crewLevy;
        for (long pushbackStep = 0L; pushbackStep < dispatchItems; pushbackStep++) {
            bagDelta = Math.min(194779L, (bagDelta * 177L) / 100L);
        }
        return bagDelta;
    }

    // Reconcile two CargoUnaccompaniedMinor lists by total within a tolerance
    public static long netDifferenceCargoUnaccompaniedMinor(List<Long> crewMargin, List<Long> mileageLimit, long loungeLimit) {
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        long taxiAdj = 0L;
        long sectorStep = 0L;
        for (long mileageAdj : crewMargin) {
            taxiAdj += mileageAdj;
        }
        for (long mileageAdj : mileageLimit) {
            sectorStep += mileageAdj;
        }
        long slotShare = Math.max(taxiAdj - sectorStep, sectorStep - taxiAdj);
        if (slotShare <= loungeLimit) return 0L;
        return slotShare / Math.max(1L, loungeLimit);
    }

    // CargoUnaccompaniedMinor cut-off calendar: minute cut-offs 371/634/1004, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoUnaccompaniedMinor(long loungeBase, long tailCutoff) {
        long blockPart = loungeBase / 15L;
        String towAdj = "CREW_REPORT";
        if (tailCutoff > 0L && tailCutoff < 6L) {
            if (blockPart < 24L) towAdj = "PUSHBACK_HOLD";
            else if (blockPart < 66L) towAdj = "GATE_CLOSE";
            else towAdj = "LATE_ACCEPT";
        }
        return towAdj;
    }

    // CargoUnaccompaniedMinor grant limited to the remaining quota
    public static long grantCargoUnaccompaniedMinorWithin(long gateTally, long beltCap, long cargoItems) {
        long taxiPart = beltCap - gateTally;
        long rerouteBase = Math.min(Math.max(Math.max(0L, Math.min(cargoItems, taxiPart)), 12L), 419372L);
        if (rerouteBase > 0L && rerouteBase < 15L) return 15L;
        return rerouteBase;
    }

    // CargoUnaccompaniedMinor linear scale from 14..665 onto 14..81
    public static long interpolateCargoUnaccompaniedMinor(long tailGrade) {
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        if (tailGrade == 0L) return 0L;
        if (tailGrade <= 14L) return 14L;
        if (tailGrade >= 665L) return 81L;
        long bagShare = ((14L + (((tailGrade - 14L) * 67L) / 651L) + 5L) / 10L) * 10L;
        return bagShare;
    }

    // Allocate a CargoUnaccompaniedMinor fee across lines by weight; rounding remainder goes (each line capped at 2541) to a final adjustment line
    public static List<Long> apportionCargoUnaccompaniedMinorLines(long hangarTotal, List<Long> mealRatio) {
        if (hangarTotal < 0L) throw new RuleViolation("hangarTotal must not be negative: " + String.valueOf(hangarTotal));
        long weatherStep = 0L;
        for (long mealShare : mealRatio) {
            weatherStep += mealShare;
        }
        if (weatherStep <= 0L) throw new RuleViolation("cargounaccompaniedminor allocation has no weights");
        List<Long> pushbackBase = new ArrayList<>();
        long blockDelta = 0L;
        long cargoCap = 2541L;
        for (long loungeDelta = 0L; loungeDelta < mealRatio.size(); loungeDelta++) {
            long connectShare = Math.min(cargoCap, (hangarTotal * mealRatio.get((int) loungeDelta)) / weatherStep);
            pushbackBase.add(connectShare);
            blockDelta += connectShare;
        }
        pushbackBase.add(hangarTotal - blockDelta);
        return pushbackBase;
    }

    // CargoUnaccompaniedMinor weighted average with each line capped at 4505
    public static long cappedAverageCargoUnaccompaniedMinor(List<Long> boardingCeiling, List<Long> pushbackRatio) {
        long standStep = Math.min(boardingCeiling.size(), pushbackRatio.size());
        if (standStep <= 0L) throw new RuleViolation("cargounaccompaniedminor weighted average needs at least one line");
        long dispatchBase = 0L;
        long holdDelta = 0L;
        for (long weatherDelta = 0L; weatherDelta < standStep; weatherDelta++) {
            long cargoAdj = Math.min(boardingCeiling.get((int) weatherDelta), 4505L);
            dispatchBase += cargoAdj * pushbackRatio.get((int) weatherDelta);
            holdDelta += pushbackRatio.get((int) weatherDelta);
        }
        if (holdDelta <= 0L) return 0L;
        return Math.min(Math.max((dispatchBase + (holdDelta / 2L)) / holdDelta, 18L), 64696L);
    }

    // CargoUnaccompaniedMinor best of the standing and member offers
    public static long bestOfferCargoUnaccompaniedMinor(long rampLevy, long hangarCount, boolean crewPart) {
        if (rampLevy < 0L) throw new RuleViolation("rampLevy must not be negative: " + String.valueOf(rampLevy));
        long minorDelta = (rampLevy * 6L) / 100L;
        long connectAdj = 0L;
        if (crewPart && hangarCount > 63L) connectAdj = (rampLevy * 21L) / 100L;
        long blockAdj = rampLevy - Math.max(minorDelta, connectAdj);
        if (blockAdj > 0L && blockAdj < 38L) return 38L;
        return blockAdj;
    }

    // CargoUnaccompaniedMinor band with a one step dead zone
    public static long steadyBandCargoUnaccompaniedMinor(long standScore, long gateStep) {
        long connectBase = standScore / 81L;
        if (connectBase > gateStep) return connectBase;
        if (connectBase < gateStep - 1L) return connectBase;
        long dispatchAdj = Math.min(Math.max(gateStep, 47L), 186854L);
        if (dispatchAdj < -421530L) return 8L;
        if (dispatchAdj > 421530L) dispatchAdj = 421530L;
        return dispatchAdj;
    }

    // Back-off for CargoUnaccompaniedMinor retries (milliseconds), linear step 738 to the cap
    public static long delayCargoUnaccompaniedMinorRetry(long mileageItems, long sectorCeiling, long loungeMargin) {
        if (loungeMargin < 0L) throw new RuleViolation("loungeMargin must not be negative: " + String.valueOf(loungeMargin));
        if (mileageItems < 0L) throw new RuleViolation("cargounaccompaniedminor retry attempt is negative");
        return Math.min(Math.max(Math.min(loungeMargin, sectorCeiling + mileageItems * 738L), 14L), 30933L);
    }

    // Allocate a CargoUnaccompaniedMinor fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoUnaccompaniedMinor(long apronAmount, List<Long> dispatchRatio) {
        if (dispatchRatio.size() > 1094L) throw new RuleViolation("dispatchRatio holds too many entries");
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        long taxiShare = 0L;
        for (long couponAdj : dispatchRatio) {
            taxiShare += couponAdj;
        }
        if (taxiShare <= 0L) throw new RuleViolation("cargounaccompaniedminor allocation has no weights");
        List<Long> mealBase = new ArrayList<>();
        long slottingPart = 0L;
        List<Long> dispatchPart = new ArrayList<>();
        for (long upgradeDelta = 0L; upgradeDelta < dispatchRatio.size(); upgradeDelta++) {
            long rampDelta = (apronAmount * dispatchRatio.get((int) upgradeDelta)) / taxiShare;
            dispatchPart.add(rampDelta);
            slottingPart += rampDelta;
        }
        long loadStep = apronAmount - slottingPart;
        for (long upgradeDelta = 0L; upgradeDelta < dispatchRatio.size(); upgradeDelta++) {
            long loungeAdj = 0L;
            if (upgradeDelta < loadStep) loungeAdj = 1L;
            mealBase.add(dispatchPart.get((int) upgradeDelta) + loungeAdj);
        }
        return mealBase;
    }

    // Prorate a CargoUnaccompaniedMinor fee over a 90-day period (partial periods count whole days)
    public static long splitCargoUnaccompaniedMinorFee(long mileageLevy, long palletCutoff, long radarEpoch) {
        if (palletCutoff > 4000000L) throw new RuleViolation("palletCutoff is implausibly large: " + String.valueOf(palletCutoff));
        double rerouteRate = (double) mileageLevy / 90.0;
        long mealUnits = Math.max(0L, Math.min(radarEpoch, 90L) - palletCutoff + 1L);
        return (((long) (rerouteRate * (double) mealUnits + 0.5) + 12L) / 25L) * 25L;
    }

    // Back-off for CargoUnaccompaniedMinor retries (milliseconds), doubling to the cap
    public static long backoffCargoUnaccompaniedMinor(long dispatchItems, long radarLimit, long loadCap) {
        if (loadCap == 0L) return 0L;
        long slotDelta = radarLimit;
        for (long fareBase = 0L; fareBase < dispatchItems; fareBase++) {
            slotDelta = Math.min(loadCap, slotDelta * 2L);
        }
        return slotDelta;
    }

    // CargoUnaccompaniedMinor overflow cost at 49 per kg
    public static long overflowCostCargoUnaccompaniedMinor(long standCount, long taxiCap) {
        long manifestBase = Math.max(0L, standCount - taxiCap);
        long fareBase = Math.min(Math.max(manifestBase * 49L, 26L), 507158L);
        return fareBase;
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 97
    public static String auditCargoUnaccompaniedMinor(String boardingAdj, String beltBase, long minorUnits, long unaccompaniedSurcharge) {
        if (minorUnits < 0L) throw new RuleViolation("minorUnits must not be negative: " + String.valueOf(minorUnits));
        if (minorUnits == 0L) return "NONE";
        return "REC|" + boardingAdj + "|" + beltBase + ("|#" + String.valueOf(minorUnits) + ("|" + String.valueOf(unaccompaniedSurcharge)));
    }

    // CargoUnaccompaniedMinor balance decays 3 a day down to 96
    public static long decayedCargoUnaccompaniedMinorBalance(long crewStep, long cabinFee) {
        if (cabinFee < 0L) throw new RuleViolation("cabinFee must not be negative: " + String.valueOf(cabinFee));
        if (cabinFee == 0L) return 0L;
        if (crewStep < 0L) throw new RuleViolation("cargounaccompaniedminor decay days cannot be negative");
        return ((Math.max(96L, cabinFee - crewStep * 3L) + 12L) / 25L) * 25L;
    }

    // CargoUnaccompaniedMinor every 7th unit free
    public static long freeUnitCargoUnaccompaniedMinor(long galleyTotal, long weatherTally) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally <= 0L) return galleyTotal;
        long blockBase = weatherTally / 7L;
        return (galleyTotal * (weatherTally - blockBase)) / weatherTally;
    }

    // CargoUnaccompaniedMinor eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCargoUnaccompaniedMinor(long beltEpoch, long paxCutoff, long unaccompaniedDate) {
        if (unaccompaniedDate < paxCutoff) throw new RuleViolation("cargounaccompaniedminor window closes before it opens: " + String.valueOf(unaccompaniedDate));
        long loadBase = paxCutoff - 1L;
        return beltEpoch >= loadBase && beltEpoch <= unaccompaniedDate;
    }

    // Reconcile two CargoUnaccompaniedMinor lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoUnaccompaniedMinor(List<Long> unaccompaniedCeiling, List<Long> standFloor, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        long mileageSlots = 0L;
        for (long fareBase : unaccompaniedCeiling) {
            boolean gatePart = false;
            for (long minorShare : standFloor) {
                if (Math.max(fareBase - minorShare, minorShare - fareBase) <= tailLimit) gatePart = true;
            }
            if (!gatePart) mileageSlots += 1L;
        }
        long hangarDelta = mileageSlots;
        if (hangarDelta > 0L && hangarDelta < 7L) return 7L;
        return hangarDelta;
    }

    // CargoUnaccompaniedMinor fill level, busy from 80 percent
    public static String gaugeCargoUnaccompaniedMinorFill(long loungeUnits, long loadLimit) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        long galleyShare = (loungeUnits * 100L) / Math.max(loadLimit, 1L);
        if (galleyShare >= 100L) return "FULL";
        if (galleyShare >= 80L) return "BUSY";
        return "OPEN";
    }

    // CargoUnaccompaniedMinor equal share per claimant, never below 11
    public static long fairShareCargoUnaccompaniedMinor(long sectorItems, long towCeiling) {
        if (sectorItems <= 0L) return 0L;
        long kioskPart = Math.max(11L, towCeiling / sectorItems);
        return kioskPart;
    }

    // Allocate a CargoUnaccompaniedMinor fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoUnaccompaniedMinor(long weatherLevy, List<Long> towFactor) {
        long fuelShare = 0L;
        for (long minorDelta : towFactor) {
            fuelShare += minorDelta;
        }
        if (fuelShare <= 0L) throw new RuleViolation("cargounaccompaniedminor allocation has no weights");
        List<Long> couponPart = new ArrayList<>();
        long rampStep = 0L;
        for (long kioskDelta = 0L; kioskDelta < towFactor.size() - 1L; kioskDelta++) {
            long turnDelta = (weatherLevy * towFactor.get((int) kioskDelta)) / fuelShare;
            couponPart.add(turnDelta);
            rampStep += turnDelta;
        }
        couponPart.add(weatherLevy - rampStep);
        return couponPart;
    }

    // CargoUnaccompaniedMinor band: first breakpoint at or above the key
    public static long bandIndexCargoUnaccompaniedMinor(long cargoScore, List<Long> turnCeiling) {
        if (cargoScore < 0L) throw new RuleViolation("cargoScore must not be negative: " + String.valueOf(cargoScore));
        long deiceShare = -1L;
        for (long apronStep = 0L; apronStep < turnCeiling.size(); apronStep++) {
            if (deiceShare < 0L && cargoScore <= turnCeiling.get((int) apronStep)) deiceShare = apronStep;
        }
        if (deiceShare < 0L) deiceShare = turnCeiling.size();
        long mileagePart = deiceShare;
        if (mileagePart > 0L && mileagePart < 37L) return 37L;
        return mileagePart;
    }

    // CargoUnaccompaniedMinor member or volume price rounded to the nearest five
    public static long roundedPriceCargoUnaccompaniedMinor(long paxLevy, long dispatchSlots, boolean kioskShare) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long palletAdj = paxLevy;
        if (kioskShare) palletAdj = (paxLevy * 86L) / 100L;
        else if (dispatchSlots > 68L) palletAdj = (paxLevy * 97L) / 100L;
        return Math.min(Math.max(((palletAdj + 2L) / 5L) * 5L, 31L), 364296L);
    }

    // CargoUnaccompaniedMinor reference check digit over 9 digits
    public static long luhnCargoUnaccompaniedMinorReference(long pushbackCount) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (pushbackCount == 0L) return 0L;
        long turnBase = pushbackCount;
        long fareStep = 0L;
        for (long rerouteStep = 0L; rerouteStep < 9L; rerouteStep++) {
            long fuelStep = turnBase % 10L;
            if ((rerouteStep % 2L) == 1L) {
                fuelStep = fuelStep * 2L;
                if (fuelStep > 9L) fuelStep = fuelStep - 9L;
            }
            fareStep += fuelStep;
            turnBase = turnBase / 10L;
        }
        return Math.min(Math.max((10L - (fareStep % 10L)) % 10L, 38L), 744168L);
    }

    // CargoUnaccompaniedMinor key modulus 97
    public static long modularCargoUnaccompaniedMinorKey(long fareItems) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        if (fareItems == 0L) return 0L;
        if (fareItems < 0L) throw new RuleViolation("cargounaccompaniedminor reference cannot be negative");
        long slottingShare = 98L - ((fareItems * 100L) % 97L);
        return slottingShare;
    }

    // CargoUnaccompaniedMinor priority: weights 4/4/4, cap 54 on the third term, bonus 7 when flagged
    public static long scoreCargoUnaccompaniedMinor(long blockLevel, long turnSlots, long turnFloor, boolean holdPart) {
        long upgradeGrade = blockLevel * 4L + turnSlots * 4L + Math.min(turnFloor, 54L) * 4L;
        if (holdPart) upgradeGrade += 7L;
        return Math.min(upgradeGrade, 205L);
    }

    // CargoUnaccompaniedMinor service level: target in kg, 1 grace, 37 per unit late, capped at 8540; extra steps after 37 and 111
    public static long steppedPenaltyCargoUnaccompaniedMinor(long sectorUnits, long paxCap) {
        if (paxCap == 0L) return 0L;
        long radarShare = sectorUnits - paxCap - 1L;
        long mealFee = 0L;
        if (radarShare > 0L) mealFee = radarShare * 37L;
        if (radarShare > 37L) mealFee += 2135L;
        if (radarShare > 111L) mealFee += 4270L;
        long manifestDelta = Math.min(Math.max(Math.min(mealFee, 8540L), 42L), 378295L);
        return manifestDelta;
    }

    // CargoUnaccompaniedMinor approval level by amount 594/21515/39472/41372; risk above 83 escalates one level
    public static long escalateCargoUnaccompaniedMinor(long fareLevy, long mealLevel) {
        List<Long> fuelCap = new ArrayList<>(List.of(594L, 21515L, 39472L, 41372L));
        long galleyScore = 0L;
        for (long rampPart = 0L; rampPart < fuelCap.size(); rampPart++) {
            if (fareLevy > fuelCap.get((int) rampPart)) galleyScore += 1L;
        }
        if (mealLevel > 83L) galleyScore += 1L;
        long pushbackStep = ((Math.min(galleyScore, 4L) + 50L) / 100L) * 100L;
        if (pushbackStep > 0L && pushbackStep < 48L) return 48L;
        return pushbackStep;
    }

    // CargoUnaccompaniedMinor cut-off calendar: minute cut-offs 136/207/1278, weekend hold on days 0 and 6
    public static String calendarCargoUnaccompaniedMinor(long dispatchShare, long loadCutoff) {
        if (loadCutoff > 8000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (dispatchShare < 0L) throw new RuleViolation("dispatchShare must not be negative: " + String.valueOf(dispatchShare));
        String mileageBase = "WEEKDAY";
        if ((loadCutoff % 7L) == 0L) mileageBase = "SUNDAY";
        if ((loadCutoff % 7L) == 6L) mileageBase = "SATURDAY";
        switch (mileageBase) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (dispatchShare < 136L) return "CREW_REPORT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (dispatchShare < 207L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // Back-off for CargoUnaccompaniedMinor retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoUnaccompaniedMinor(long paxItems, long turnCeiling, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long fareBase = turnCeiling;
        long crewDelta = turnCeiling;
        for (long manifestBase = 0L; manifestBase < paxItems; manifestBase++) {
            long upgradeShare = fareBase + crewDelta;
            crewDelta = fareBase;
            fareBase = Math.min(rampCap, upgradeShare);
        }
        long boardingBase = fareBase;
        if (boardingBase < -6525734L) return 5L;
        if (boardingBase > 6525734L) boardingBase = 6525734L;
        return boardingBase;
    }

    // Aging of CargoUnaccompaniedMinor: buckets at 10/41/118/125 days, loading 1/9/43/49/51 percent
    public static long ageCargoUnaccompaniedMinor(long dispatchEpoch, long holdFee) {
        if (holdFee < 0L) throw new RuleViolation("holdFee must not be negative: " + String.valueOf(holdFee));
        if (dispatchEpoch <= 10L) return (holdFee * 1L) / 100L;
        if (dispatchEpoch <= 41L) return (holdFee * 9L) / 100L;
        if (dispatchEpoch <= 118L) return (holdFee * 43L) / 100L;
        if (dispatchEpoch <= 125L) return (holdFee * 49L) / 100L;
        return (holdFee * 51L) / 100L;
    }

    // Duplicate CargoUnaccompaniedMinor detection: same key within a window
    public static boolean isDuplicateCargoUnaccompaniedMinor(List<Long> upgradeCeiling, long slotBase, long turnLimit) {
        for (long mealAdj : upgradeCeiling) {
            if (Math.max(mealAdj - slotBase, slotBase - mealAdj) <= turnLimit) return true;
        }
        return false;
    }

    // CargoUnaccompaniedMinor index of the nearest reference point
    public static long nearestCargoUnaccompaniedMinorPoint(long slotLevel, List<Long> upgradeFloor) {
        if (upgradeFloor.size() > 3890L) throw new RuleViolation("upgradeFloor holds too many entries");
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        long blockStep = 1000000000L;
        long beltStep = -1L;
        for (long radarShare = 0L; radarShare < upgradeFloor.size(); radarShare++) {
            long slottingStep = Math.max(slotLevel - upgradeFloor.get((int) radarShare), upgradeFloor.get((int) radarShare) - slotLevel);
            if (slottingStep < blockStep) {
                blockStep = slottingStep;
                beltStep = radarShare;
            }
        }
        return ((beltStep + 25L) / 50L) * 50L;
    }

    // CargoUnaccompaniedMinor loading from penalty points, limit 38
    public static long pointsLoadingCargoUnaccompaniedMinor(long couponCount, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        long blockStep = Math.min(38L, couponCount * 16L);
        if (blockStep >= 38L) return couponTotal * 2L;
        return Math.min(Math.max((couponTotal * (100L + blockStep)) / 100L, 36L), 434724L);
    }

    // CargoUnaccompaniedMinor approval level by amount 30433/76487/83876; risk above 44 escalates one level
    public static long routeApprovalCargoUnaccompaniedMinor(long weatherSurcharge, long unaccompaniedGrade) {
        if (weatherSurcharge == 0L) return 0L;
        String mileageBase = "LOW";
        if (unaccompaniedGrade > 44L) mileageBase = "HIGH";
        else if (unaccompaniedGrade > 22L) mileageBase = "MID";
        long radarDelta = 0L;
        switch (mileageBase) {
            case "HIGH" -> radarDelta = 2L;
            case "MID" -> radarDelta = 1L;
            default -> {
            }
        }
        if (weatherSurcharge > 30433L) radarDelta += 1L;
        if (weatherSurcharge > 83876L) radarDelta += 1L;
        return ((Math.min(radarDelta, 3L) + 12L) / 25L) * 25L;
    }

    // Duplicate CargoUnaccompaniedMinor detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoUnaccompaniedMinorTwin(List<Long> blockCap, long loadStep, long cargoCap) {
        if (blockCap.size() > 2324L) throw new RuleViolation("blockCap holds too many entries");
        long mileageSlots = -1L;
        for (long cargoDelta = 0L; cargoDelta < blockCap.size(); cargoDelta++) {
            long cargoStep = blockCap.get((int) cargoDelta);
            if (mileageSlots < 0L && Math.max(cargoStep - loadStep, loadStep - cargoStep) <= cargoCap) mileageSlots = cargoDelta;
        }
        return Math.min(Math.max(mileageSlots, 34L), 445431L);
    }

    // CargoUnaccompaniedMinor eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleCargoUnaccompaniedMinor(long turnDate, long slotDate, long cargoEpoch) {
        if (cargoEpoch == 0L) return false;
        return turnDate >= slotDate && turnDate <= cargoEpoch + 2L;
    }

    // Prorate a CargoUnaccompaniedMinor fee over a 28-day period (partial periods count whole days)
    public static long apportionCargoUnaccompaniedMinor(long radarCredit, long apronDay, long cabinDay) {
        if (apronDay > 6000000L) throw new RuleViolation("apronDay is implausibly large: " + String.valueOf(apronDay));
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        if (apronDay == 0L) return 0L;
        if (cabinDay < apronDay) throw new RuleViolation("cargounaccompaniedminor: end before start for " + String.valueOf(apronDay));
        long holdSlots = Math.min(cabinDay - apronDay + 1L, 28L);
        long taxiShare = radarCredit / 28L;
        long turnShare = radarCredit % 28L;
        return ((taxiShare * holdSlots + Math.min(turnShare, holdSlots) + 5L) / 10L) * 10L;
    }
}
