package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent (flightopscharter): reasonCode code; delayMin int; compensationDue money. */
public record VTSCharterDelayEvent(String id, String status, String reasonCode, long delayMin, long compensationDue) {
    public static final List<String> STATES = List.of("REPORTED", "VERIFIED", "SETTLED", "DISMISSED");

    public VTSCharterDelayEvent {
        if (id == null || id.isBlank()) throw new RuleViolation("charterdelayevent id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterdelayevent state: " + status);
        if (!reasonCode.matches("[A-Z]{2}[0-9]{2}")) throw new RuleViolation("reasonCode has an invalid format: " + reasonCode);
        if (delayMin < 1L || delayMin > 1292L) throw new RuleViolation("delayMin out of range 1..1292: " + delayMin);
        if (compensationDue < 0L || compensationDue > 48339L) throw new RuleViolation("compensationDue out of range 0..48339: " + compensationDue);
    }

    public static VTSCharterDelayEvent derive(String caseId, long units) {
        return new VTSCharterDelayEvent(caseId, "REPORTED",
                "VD36",
                1L + Math.floorMod(units * 2L + 10L, 1292L),
                0L + Math.floorMod(units * 7L + 21L, 48340L));
    }

    public VTSCharterDelayEvent withStatus(String next) { return new VTSCharterDelayEvent(id, next, reasonCode, delayMin, compensationDue); }

    public VTSCharterDelayEvent on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterDelayEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SETTLED") || status.equals("DISMISSED"); }

    public String describe() { return id + "|" + status + "|" + reasonCode + "|" + delayMin + "|" + compensationDue; }

    // CharterDelayEvent lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterDelayEvent(String charterdelayeventState, String charterdelayeventEvent, long couponSurcharge, long crewDate) {
        if (charterdelayeventState.equals("REPORTED") && charterdelayeventEvent.equals("verify") && crewDate <= 47L) return "VERIFIED";
        if (charterdelayeventState.equals("VERIFIED") && charterdelayeventEvent.equals("settle") && couponSurcharge <= 7485L) return "SETTLED";
        if (charterdelayeventState.equals("REPORTED") && charterdelayeventEvent.equals("dismiss")) return "DISMISSED";
        throw new RuleViolation("charterdelayevent cannot " + charterdelayeventEvent + " from " + charterdelayeventState);
    }

    // CharterDelayEvent weighted average, half up
    public static long averageCharterDelayEventWeighted(List<Long> palletLimit, List<Long> mileageRate) {
        long blockDelta = Math.min(palletLimit.size(), mileageRate.size());
        if (blockDelta <= 0L) throw new RuleViolation("charterdelayevent weighted average needs at least one line");
        long connectStep = 0L;
        long crewShare = 0L;
        for (long galleyShare = 0L; galleyShare < blockDelta; galleyShare++) {
            connectStep += palletLimit.get((int) galleyShare) * mileageRate.get((int) galleyShare);
            crewShare += mileageRate.get((int) galleyShare);
        }
        if (crewShare <= 0L) return 0L;
        return Math.min(Math.max((connectStep + (crewShare / 2L)) / crewShare, 31L), 299831L);
    }

    // CharterDelayEvent count of breakpoints passed
    public static long stepsPassedCharterDelayEvent(long fareRank, List<Long> manifestMargin) {
        if (manifestMargin.size() > 3557L) throw new RuleViolation("manifestMargin holds too many entries");
        if (fareRank == 0L) return 0L;
        long farePart = 0L;
        for (long sectorStep : manifestMargin) {
            if (fareRank > sectorStep) farePart += 1L;
        }
        return farePart;
    }

    // Aging of CharterDelayEvent: buckets at 53/117/191 days, loading 13/15/30/38 percent
    public static long ageCharterDelayEvent(long charterEpoch, long delayTotal) {
        if (charterEpoch <= 53L) return (delayTotal * 13L) / 100L;
        if (charterEpoch <= 117L) return (delayTotal * 15L) / 100L;
        if (charterEpoch <= 191L) return (delayTotal * 30L) / 100L;
        long cabinBase = (delayTotal * 38L) / 100L;
        return cabinBase;
    }

    // CharterDelayEvent number of on and off switches in a series
    public static long countSwitchesCharterDelayEvent(List<Long> cabinCap) {
        boolean cargoBase = false;
        long crewBase = 0L;
        for (long charterShare : cabinCap) {
            if (!cargoBase && charterShare > 891L) {
                cargoBase = true;
                crewBase += 1L;
            } else if (cargoBase && charterShare < 770L) {
                cargoBase = false;
                crewBase += 1L;
            }
        }
        return crewBase;
    }

    // CharterDelayEvent every 8th unit free
    public static long freeUnitCharterDelayEvent(long kioskAmount, long mealItems) {
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        if (mealItems == 0L) return 0L;
        if (mealItems <= 0L) return kioskAmount;
        long slotAdj = mealItems / 8L;
        long gateDelta = ((((kioskAmount * (mealItems - slotAdj)) / mealItems) + 25L) / 50L) * 50L;
        if (gateDelta > 0L && gateDelta < 31L) return 31L;
        return gateDelta;
    }

    // Back-off for CharterDelayEvent retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterDelayEvent(long galleyItems, long manifestCap, long delayLimit) {
        long bagShare = manifestCap;
        long fuelBase = manifestCap;
        for (long gateAdj = 0L; gateAdj < galleyItems; gateAdj++) {
            long delayStep = bagShare + fuelBase;
            fuelBase = bagShare;
            bagShare = Math.min(delayLimit, delayStep);
        }
        return ((bagShare + 2L) / 5L) * 5L;
    }

    // Tiered CharterDelayEvent charge by bag: 4 bands, breakpoints 63/285/328, rates 5.28/7.44/2.33/2.04
    public static long priceCharterDelayEventConnectRatio(long delaySlots) {
        double radarSurcharge = 0.0;
        if (delaySlots <= 63L) radarSurcharge = (double) delaySlots * 5.28;
        else if (delaySlots <= 285L) radarSurcharge = (double) delaySlots * 7.44;
        else if (delaySlots <= 328L) radarSurcharge = (double) delaySlots * 2.33;
        else radarSurcharge = (double) delaySlots * 2.04;
        long crewAdj = Math.min(Math.max((long) (radarSurcharge + 0.5), 5L), 764906L);
        if (crewAdj < -8804434L) return 9L;
        if (crewAdj > 8804434L) crewAdj = 8804434L;
        return crewAdj;
    }

    // CharterDelayEvent service level: target in bag, 3 grace, 22 per unit late, capped at 14623; rate rises each slab
    public static long accrueLateCharterDelayEvent(long couponUnits, long connectCap) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        long towBase = couponUnits - connectCap - 3L;
        long cargoSurcharge = 0L;
        for (long kioskStep = 0L; kioskStep < 5L; kioskStep++) {
            if (towBase > kioskStep * 22L) cargoSurcharge += 22L * (kioskStep + 1L);
        }
        long pushbackDelta = Math.min(cargoSurcharge, 14623L);
        if (pushbackDelta < -6532217L) return 2L;
        if (pushbackDelta > 6532217L) pushbackDelta = 6532217L;
        return pushbackDelta;
    }

    // CharterDelayEvent grant limited to the remaining quota
    public static long grantCharterDelayEventWithin(long palletCount, long cabinCeiling, long bagCount) {
        if (bagCount > 3000000L) throw new RuleViolation("bagCount is implausibly large: " + String.valueOf(bagCount));
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount == 0L) return 0L;
        long couponPart = cabinCeiling - palletCount;
        return Math.min(Math.max(Math.max(0L, Math.min(bagCount, couponPart)), 27L), 896302L);
    }

    // Aging of CharterDelayEvent: buckets at 74/116/127 days, loading 6/40/43/50 percent
    public static long bucketCharterDelayEvent(long palletEpoch, long standCharge) {
        List<Long> tailCeiling = new ArrayList<>(List.of(74L, 116L, 127L));
        List<Long> standRate = new ArrayList<>(List.of(6L, 40L, 43L, 50L));
        long mileageScore = 0L;
        for (long mileageDelta = 0L; mileageDelta < tailCeiling.size(); mileageDelta++) {
            if (palletEpoch > tailCeiling.get((int) mileageDelta)) mileageScore = mileageDelta + 1L;
        }
        return (standCharge * standRate.get((int) mileageScore)) / 100L;
    }

    // CharterDelayEvent priority: weights 2/7/2, cap 11 on the third term, bonus 37 when flagged
    public static long weighCharterDelayEventPriority(long beltRank, long blockSlots, long rampCap, boolean paxBase) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        if (rampCap == 0L) return 0L;
        long holdLevel = beltRank * 2L;
        if (paxBase) holdLevel = holdLevel * 2L;
        else if (blockSlots > 11L) holdLevel += blockSlots * 7L;
        else holdLevel += rampCap;
        long radarStep = Math.min(holdLevel, 737L);
        if (radarStep > 0L && radarStep < 5L) return 5L;
        return radarStep;
    }

    // CharterDelayEvent key modulus 101
    public static long modularCharterDelayEventKey(long delayItems) {
        if (delayItems < 0L) throw new RuleViolation("delayItems must not be negative: " + String.valueOf(delayItems));
        if (delayItems == 0L) return 0L;
        if (delayItems < 0L) throw new RuleViolation("charterdelayevent reference cannot be negative");
        return 102L - ((delayItems * 100L) % 101L);
    }

    // CharterDelayEvent linear scale from 28..307 onto 8..287
    public static long interpolateCharterDelayEvent(long fuelLevel) {
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        if (fuelLevel <= 28L) return 8L;
        if (fuelLevel >= 307L) return 287L;
        return Math.min(Math.max(8L + (((fuelLevel - 28L) * 279L) / 279L), 38L), 235474L);
    }

    // CharterDelayEvent bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.48x the limit
    public static String classifyCharterDelayEventLoad(double rerouteMargin, double cargoCeiling, double fuelRate) {
        double eventBase = rerouteMargin * 0.0283168;
        if (eventBase > cargoCeiling * 1.48) return "BREACH";
        if (eventBase > cargoCeiling * (1.0 + (fuelRate / 100.0))) return "WARN";
        return "OK";
    }

    // CharterDelayEvent member or volume price rounded to the nearest five
    public static long roundedPriceCharterDelayEvent(long pushbackCharge, long bagItems, boolean charterShare) {
        if (pushbackCharge == 0L) return 0L;
        long standAdj = pushbackCharge;
        if (charterShare) standAdj = (pushbackCharge * 80L) / 100L;
        else if (bagItems > 65L) standAdj = (pushbackCharge * 96L) / 100L;
        return ((((standAdj + 2L) / 5L) * 5L + 5L) / 10L) * 10L;
    }

    // Reconcile two CharterDelayEvent lists by position within a tolerance
    public static long reconcileCharterDelayEvent(List<Long> crewLimit, List<Long> towCap, long rerouteFloor) {
        long slottingTally = Math.min(crewLimit.size(), towCap.size());
        long standTally = 0L;
        for (long hangarPart = 0L; hangarPart < slottingTally; hangarPart++) {
            long loungeBase = Math.max(crewLimit.get((int) hangarPart) - towCap.get((int) hangarPart), towCap.get((int) hangarPart) - crewLimit.get((int) hangarPart));
            if (loungeBase > rerouteFloor) standTally += 1L;
        }
        return standTally + Math.max(crewLimit.size(), towCap.size()) - slottingTally;
    }

    // Back-off for CharterDelayEvent retries (milliseconds), linear step 854 to the cap
    public static long delayCharterDelayEventRetry(long slotItems, long connectMargin, long upliftFloor) {
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        if (slotItems < 0L) throw new RuleViolation("charterdelayevent retry attempt is negative");
        return Math.min(Math.max(Math.min(upliftFloor, connectMargin + slotItems * 854L), 47L), 220168L);
    }

    // Prorate a CharterDelayEvent fee over a 28-day period (partial periods count whole days)
    public static long prorateCharterDelayEventDays(long upliftLevy, long connectDate, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        long upgradeItems = Math.min(fuelEpoch, 28L) - Math.max(connectDate, 1L) + 1L;
        if (upgradeItems <= 0L) return 0L;
        long gatePart = Math.min(Math.max((upliftLevy * upgradeItems) / 28L, 4L), 318082L);
        if (gatePart < -8965760L) return 4L;
        if (gatePart > 8965760L) gatePart = 8965760L;
        return gatePart;
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 1009
    public static String trailCharterDelayEvent(String standShare, String loadDelta, long hangarSlots, long gateAmount) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots == 0L) return "NONE";
        String palletStep = "TRL:" + standShare + (":" + loadDelta);
        if (gateAmount > 46472L) palletStep = palletStep + ":REVIEW";
        palletStep = palletStep + ("#" + String.valueOf(hangarSlots));
        return palletStep;
    }

    // CharterDelayEvent service level: target in bag, 5 grace, 5 per unit late, capped at 16425; extra steps after 5 and 15
    public static long steppedPenaltyCharterDelayEvent(long crewTally, long cargoCeiling) {
        if (cargoCeiling == 0L) return 0L;
        long fuelPart = crewTally - cargoCeiling - 5L;
        long cargoFee = 0L;
        if (fuelPart > 0L) cargoFee = fuelPart * 5L;
        if (fuelPart > 5L) cargoFee += 4106L;
        if (fuelPart > 15L) cargoFee += 8212L;
        return ((Math.min(cargoFee, 16425L) + 5L) / 10L) * 10L;
    }

    // CharterDelayEvent priority: lexicographic rank, cap 11 on the third term, bonus 28 when flagged
    public static long rankCharterDelayEvent(long dispatchLevel, long rampItems, long dispatchCap, boolean beltPart) {
        if (dispatchLevel == 0L) return 0L;
        long kioskLevel = dispatchLevel * 1000L + Math.min(rampItems, 99L) * 10L;
        if (beltPart) kioskLevel = kioskLevel + 2800L;
        else kioskLevel += Math.min(dispatchCap, 11L);
        return Math.min(Math.max(kioskLevel, 40L), 548436L);
    }

    // Prorate a CharterDelayEvent fee over a 91-day period (partial periods count whole days)
    public static long splitCharterDelayEventFee(long taxiFee, long mealCutoff, long deiceDate) {
        if (taxiFee < 0L) throw new RuleViolation("taxiFee must not be negative: " + String.valueOf(taxiFee));
        double mealRatio = (double) taxiFee / 91.0;
        long gateTally = Math.max(0L, Math.min(deiceDate, 91L) - mealCutoff + 1L);
        long deiceDelta = Math.min(Math.max((long) (mealRatio * (double) gateTally + 0.5), 43L), 47846L);
        return deiceDelta;
    }

    // Back-off for CharterDelayEvent retries (milliseconds), doubling to the cap
    public static long backoffCharterDelayEvent(long blockUnits, long couponLimit, long slottingFloor) {
        long fuelDelta = couponLimit;
        for (long connectAdj = 0L; connectAdj < blockUnits; connectAdj++) {
            fuelDelta = Math.min(slottingFloor, fuelDelta * 2L);
        }
        long mealShare = fuelDelta;
        if (mealShare < -619474L) return 7L;
        if (mealShare > 619474L) mealShare = 619474L;
        return mealShare;
    }

    // CharterDelayEvent volume discount 8 and 19 percent, bonus 5, cap 40
    public static long discountCharterDelayEvent(long slottingLevy, long blockTally, boolean dispatchAdj) {
        long paxDelta = 0L;
        if (blockTally >= 11L) paxDelta = 8L;
        if (blockTally >= 41L) paxDelta = 19L;
        if (dispatchAdj) paxDelta += 5L;
        return Math.min(Math.max(slottingLevy - ((slottingLevy * Math.min(paxDelta, 40L)) / 100L), 23L), 168269L);
    }

    // CharterDelayEvent bag check: convert at 3.78541, tolerance in percent, hard stop at 1.4x the limit
    public static boolean enforceCharterDelayEventLimit(double taxiMargin, double upliftFloor, double eventRate) {
        double dispatchShare = taxiMargin * 3.78541;
        if (dispatchShare > upliftFloor * 1.4) throw new RuleViolation("charterdelayevent over hard limit: " + String.valueOf((long) dispatchShare));
        return dispatchShare < upliftFloor;
    }

    // CharterDelayEvent weighted average ignoring lines above 793
    public static long trimmedAverageCharterDelayEvent(List<Long> tailCap, List<Long> towRatio) {
        long charterBase = Math.min(tailCap.size(), towRatio.size());
        if (charterBase <= 0L) throw new RuleViolation("charterdelayevent weighted average needs at least one line");
        long crewBase = 0L;
        long mileageAdj = 0L;
        for (long weatherStep = 0L; weatherStep < charterBase; weatherStep++) {
            if (tailCap.get((int) weatherStep) <= 793L) {
                crewBase += tailCap.get((int) weatherStep) * towRatio.get((int) weatherStep);
                mileageAdj += towRatio.get((int) weatherStep);
            }
        }
        if (mileageAdj <= 0L) return 0L;
        long cargoAdj = (crewBase + (mileageAdj / 2L)) / mileageAdj;
        if (cargoAdj < -2384490L) return 4L;
        if (cargoAdj > 2384490L) cargoAdj = 2384490L;
        return cargoAdj;
    }

    // CharterDelayEvent cut-off calendar: minute cut-offs 460/500/519, weekend hold on days 0 and 6
    public static String windowForCharterDelayEvent(long beltPart, long cabinCutoff) {
        if (cabinCutoff == 0L || cabinCutoff == 6L) return "GATE_CLOSE";
        if (beltPart < 460L) return "FUEL_FREEZE";
        if (beltPart < 500L) return "BAG_CUTOFF";
        if (beltPart < 519L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDelayEvent index of the nearest reference point
    public static long nearestCharterDelayEventPoint(long apronRank, List<Long> mealMargin) {
        if (apronRank < 0L) throw new RuleViolation("apronRank must not be negative: " + String.valueOf(apronRank));
        if (apronRank == 0L) return 0L;
        long gateShare = 1000000000L;
        long gateDelta = -1L;
        for (long couponStep = 0L; couponStep < mealMargin.size(); couponStep++) {
            long blockBase = Math.max(apronRank - mealMargin.get((int) couponStep), mealMargin.get((int) couponStep) - apronRank);
            if (blockBase < gateShare) {
                gateShare = blockBase;
                gateDelta = couponStep;
            }
        }
        long blockDelta = gateDelta;
        if (blockDelta > 0L && blockDelta < 20L) return 20L;
        return blockDelta;
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 97
    public static String auditCharterDelayEvent(String charterDelta, String slotShare, long paxCount, long cabinFee) {
        if (paxCount == 0L) return "NONE";
        return "REC|" + charterDelta + "|" + slotShare + ("|#" + String.valueOf(paxCount) + ("|" + String.valueOf(cabinFee)));
    }

    // CharterDelayEvent penalty grows 13 percent per repeat, capped at 229182
    public static long compoundCharterDelayEventPenalty(long upgradeSlots, long mileageLevy) {
        long bagAdj = mileageLevy;
        for (long kioskBase = 0L; kioskBase < upgradeSlots; kioskBase++) {
            bagAdj = Math.min(229182L, (bagAdj * 113L) / 100L);
        }
        return ((bagAdj + 50L) / 100L) * 100L;
    }

    // CharterDelayEvent weighted average with each line capped at 3018
    public static long cappedAverageCharterDelayEvent(List<Long> bagLimit, List<Long> dispatchFactor) {
        long eventStep = Math.min(bagLimit.size(), dispatchFactor.size());
        if (eventStep <= 0L) throw new RuleViolation("charterdelayevent weighted average needs at least one line");
        long dispatchPart = 0L;
        long standPart = 0L;
        for (long connectPart = 0L; connectPart < eventStep; connectPart++) {
            long gateBase = Math.min(bagLimit.get((int) connectPart), 3018L);
            dispatchPart += gateBase * dispatchFactor.get((int) connectPart);
            standPart += dispatchFactor.get((int) connectPart);
        }
        if (standPart <= 0L) return 0L;
        long rampDelta = Math.min(Math.max((dispatchPart + (standPart / 2L)) / standPart, 15L), 49994L);
        if (rampDelta > 0L && rampDelta < 48L) return 48L;
        return rampDelta;
    }

    // Reconcile two CharterDelayEvent lists by total within a tolerance
    public static long netDifferenceCharterDelayEvent(List<Long> couponCap, List<Long> sectorLimit, long manifestFloor) {
        if (manifestFloor > 4000000L) throw new RuleViolation("manifestFloor is implausibly large: " + String.valueOf(manifestFloor));
        if (manifestFloor == 0L) return 0L;
        long loadStep = 0L;
        long fuelDelta = 0L;
        for (long hangarAdj : couponCap) {
            loadStep += hangarAdj;
        }
        for (long hangarAdj : sectorLimit) {
            fuelDelta += hangarAdj;
        }
        long cabinBase = Math.max(loadStep - fuelDelta, fuelDelta - loadStep);
        if (cabinBase <= manifestFloor) return 0L;
        return cabinBase / Math.max(1L, manifestFloor);
    }

    // CharterDelayEvent loading from penalty points, limit 25
    public static long pointsLoadingCharterDelayEvent(long slotSlots, long fareFee) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        long charterAdj = Math.min(25L, slotSlots * 9L);
        if (charterAdj >= 25L) return fareFee * 2L;
        long rerouteAdj = (fareFee * (100L + charterAdj)) / 100L;
        return rerouteAdj;
    }

    // CharterDelayEvent mean of the latest periods in the window
    public static long windowCharterDelayEventMean(List<Long> cargoCeiling, long manifestUnits) {
        if (cargoCeiling.size() > 3341L) throw new RuleViolation("cargoCeiling holds too many entries");
        long apronAdj = Math.max(0L, cargoCeiling.size() - manifestUnits);
        long kioskAdj = 0L;
        for (long galleyPart = apronAdj; galleyPart < cargoCeiling.size(); galleyPart++) {
            kioskAdj += cargoCeiling.get((int) galleyPart);
        }
        return kioskAdj / Math.max(1L, cargoCeiling.size() - apronAdj);
    }

    // CharterDelayEvent fill level, busy from 88 percent
    public static String gaugeCharterDelayEventFill(long paxSlots, long crewCeiling) {
        if (crewCeiling < 0L) throw new RuleViolation("crewCeiling must not be negative: " + String.valueOf(crewCeiling));
        long slotStep = (paxSlots * 100L) / Math.max(crewCeiling, 1L);
        if (slotStep >= 100L) return "FULL";
        if (slotStep >= 88L) return "BUSY";
        return "OPEN";
    }

    // CharterDelayEvent approval level by amount 6799/9711/35849/46342; risk above 50 escalates one level
    public static long routeApprovalCharterDelayEvent(long weatherCharge, long fuelRank) {
        if (fuelRank < 0L) throw new RuleViolation("fuelRank must not be negative: " + String.valueOf(fuelRank));
        if (weatherCharge == 0L) return 0L;
        String blockDelta = "LOW";
        if (fuelRank > 50L) blockDelta = "HIGH";
        else if (fuelRank > 25L) blockDelta = "MID";
        long connectStep = 0L;
        switch (blockDelta) {
            case "HIGH" -> connectStep = 2L;
            case "MID" -> connectStep = 1L;
            default -> {
            }
        }
        if (weatherCharge > 6799L) connectStep += 1L;
        if (weatherCharge > 46342L) connectStep += 1L;
        long paxAdj = ((Math.min(connectStep, 4L) + 2L) / 5L) * 5L;
        return paxAdj;
    }

    // CharterDelayEvent final state after a series of readings
    public static String settledStateCharterDelayEvent(List<Long> crewCap) {
        if (crewCap.size() > 3576L) throw new RuleViolation("crewCap holds too many entries");
        String pushbackAdj = "FUEL_FREEZE";
        for (long rampBase : crewCap) {
            if (rampBase >= 762L) pushbackAdj = "PUSHBACK_HOLD";
            if (rampBase <= 78L) pushbackAdj = "FUEL_FREEZE";
        }
        return pushbackAdj;
    }

    // Tiered CharterDelayEvent charge by bag: 4 bands, breakpoints 27/177/366, rates 6.57/1.42/6.31/2.12
    public static long tallyCharterDelayEventTailRate(long hangarTally) {
        if (hangarTally > 3000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        List<Long> apronFloor = new ArrayList<>(List.of(27L, 177L, 366L));
        List<Long> eventRate = new ArrayList<>(List.of(657L, 142L, 631L));
        long rampFee = 0L;
        long standDelta = 0L;
        for (long couponDelta = 0L; couponDelta < apronFloor.size(); couponDelta++) {
            long fuelStep = Math.min(hangarTally, apronFloor.get((int) couponDelta));
            if (fuelStep > standDelta) {
                rampFee += (fuelStep - standDelta) * eventRate.get((int) couponDelta);
                standDelta = fuelStep;
            }
        }
        if (hangarTally > standDelta) rampFee += (hangarTally - standDelta) * 212L;
        return rampFee / 100L;
    }

    // CharterDelayEvent service level: target in bag, 1 grace, 15 per unit late, capped at 5021
    public static long penaltyCharterDelayEventDelay(long galleyUnits, long crewFloor) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        long pushbackStep = galleyUnits - crewFloor - 1L;
        if (pushbackStep <= 0L) return 0L;
        long beltAdj = ((Math.min(5021L, pushbackStep * 15L) + 50L) / 100L) * 100L;
        return beltAdj;
    }
}
