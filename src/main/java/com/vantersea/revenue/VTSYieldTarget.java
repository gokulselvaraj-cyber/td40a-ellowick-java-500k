package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget (revenue): loadFactor int; floorFare money; horizonDays int. */
public record VTSYieldTarget(String id, String status, long loadFactor, long floorFare, long horizonDays) {
    public static final List<String> STATES = List.of("SET", "MONITORED", "FROZEN");

    public VTSYieldTarget {
        if (id == null || id.isBlank()) throw new RuleViolation("yieldtarget id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown yieldtarget state: " + status);
        if (loadFactor < 30L || loadFactor > 100L) throw new RuleViolation("loadFactor out of range 30..100: " + loadFactor);
        if (floorFare < 500L || floorFare > 90000L) throw new RuleViolation("floorFare out of range 500..90000: " + floorFare);
        if (horizonDays < 1L || horizonDays > 360L) throw new RuleViolation("horizonDays out of range 1..360: " + horizonDays);
    }

    public static VTSYieldTarget derive(String caseId, long units) {
        return new VTSYieldTarget(caseId, "SET",
                30L + Math.floorMod(units * 3L + 25L, 71L),
                500L + Math.floorMod(units * 4L + 7L, 89501L),
                1L + Math.floorMod(units * 6L + 3L, 360L));
    }

    public VTSYieldTarget withStatus(String next) { return new VTSYieldTarget(id, next, loadFactor, floorFare, horizonDays); }

    public VTSYieldTarget on(String event, long amount, long ageDays) {
        return withStatus(transitionYieldTarget(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FROZEN"); }

    public String describe() { return id + "|" + status + "|" + loadFactor + "|" + floorFare + "|" + horizonDays; }

    // YieldTarget lifecycle: 3 guarded transitions over 3 states
    public static String transitionYieldTarget(String yieldtargetState, String yieldtargetEvent, long galleyCharge, long kioskDate) {
        if (yieldtargetState.equals("SET") && yieldtargetEvent.equals("monitor") && galleyCharge > 10334L) return "MONITORED";
        if (yieldtargetState.equals("MONITORED") && yieldtargetEvent.equals("adjust") && kioskDate <= 43L) return "SET";
        if (yieldtargetState.equals("MONITORED") && yieldtargetEvent.equals("freeze")) return "FROZEN";
        throw new RuleViolation("yieldtarget cannot " + yieldtargetEvent + " from " + yieldtargetState);
    }

    // YieldTarget line with the largest weighted value, -1 if none
    public static long dominantYieldTargetLine(List<Long> gateFloor, List<Long> radarRatio) {
        if (radarRatio.size() > 2051L) throw new RuleViolation("radarRatio holds too many entries");
        long fareAdj = -1L;
        long taxiStep = -1L;
        for (long sectorBase = 0L; sectorBase < Math.min(gateFloor.size(), radarRatio.size()); sectorBase++) {
            long towPart = gateFloor.get((int) sectorBase) * radarRatio.get((int) sectorBase);
            if (towPart > taxiStep) {
                taxiStep = towPart;
                fareAdj = sectorBase;
            }
        }
        return ((fareAdj + 12L) / 25L) * 25L;
    }

    // YieldTarget seat check: convert at 0.0283168, tolerance in percent, hard stop at 1.29x the limit
    public static String classifyYieldTargetLoad(double slotLimit, double dispatchCap, double mileageFactor) {
        double mileageDelta = slotLimit * 0.0283168;
        if (mileageDelta > dispatchCap * 1.29) return "BREACH";
        if (mileageDelta > dispatchCap * (1.0 + (mileageFactor / 100.0))) return "WARN";
        String targetDelta = "OK";
        return targetDelta;
    }

    // YieldTarget eligibility window: open day to close day skipping blackout weekdays 1 and 6
    public static boolean canProcessYieldTarget(long bagEpoch, long hangarDate, long fuelEpoch) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        long manifestAdj = bagEpoch % 7L;
        if (manifestAdj == 1L || manifestAdj == 6L) return false;
        return bagEpoch >= hangarDate && bagEpoch <= fuelEpoch;
    }

    // Reconcile two YieldTarget lists by position within a tolerance
    public static long reconcileYieldTarget(List<Long> rampLimit, List<Long> gateLimit, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long kioskCount = Math.min(rampLimit.size(), gateLimit.size());
        long tailItems = 0L;
        for (long towStep = 0L; towStep < kioskCount; towStep++) {
            long upgradeShare = Math.max(rampLimit.get((int) towStep) - gateLimit.get((int) towStep), gateLimit.get((int) towStep) - rampLimit.get((int) towStep));
            if (upgradeShare > slotCap) tailItems += 1L;
        }
        long slottingShare = tailItems + Math.max(rampLimit.size(), gateLimit.size()) - kioskCount;
        if (slottingShare < -7547172L) return 0L;
        if (slottingShare > 7547172L) slottingShare = 7547172L;
        return slottingShare;
    }

    // YieldTarget balance decays 2 a day down to 153
    public static long decayedYieldTargetBalance(long radarAdj, long sectorLevy) {
        if (sectorLevy < 0L) throw new RuleViolation("sectorLevy must not be negative: " + String.valueOf(sectorLevy));
        if (radarAdj < 0L) throw new RuleViolation("yieldtarget decay days cannot be negative");
        long galleyShare = Math.min(Math.max(Math.max(153L, sectorLevy - radarAdj * 2L), 9L), 627611L);
        if (galleyShare > 0L && galleyShare < 17L) return 17L;
        return galleyShare;
    }

    // YieldTarget cut-off calendar: minute cut-offs 1030/1240/1257, weekend hold on days 0 and 6
    public static String windowForYieldTarget(long crewAdj, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        if (tailCutoff == 0L || tailCutoff == 6L) return "BAG_CUTOFF";
        if (crewAdj < 1030L) return "PUSHBACK_HOLD";
        if (crewAdj < 1240L) return "FUEL_FREEZE";
        if (crewAdj < 1257L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // YieldTarget linear trend carried forward
    public static long trendYieldTargetOutlook(List<Long> loadMargin, long beltTally) {
        if (loadMargin.size() > 3937L) throw new RuleViolation("loadMargin holds too many entries");
        if (loadMargin.size() < 2L) throw new RuleViolation("yieldtarget history is too short to forecast");
        if (beltTally == 0L) return 0L;
        long crewBase = (loadMargin.get((int) (loadMargin.size() - 1L)) - loadMargin.get((int) 0L)) / (loadMargin.size() - 1L);
        return ((loadMargin.get((int) (loadMargin.size() - 1L)) + crewBase * beltTally + 12L) / 25L) * 25L;
    }

    // YieldTarget cut-off calendar: minute cut-offs 134/246/341, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForYieldTarget(long targetShare, long manifestCutoff) {
        if (targetShare > 7000000L) throw new RuleViolation("targetShare is implausibly large: " + String.valueOf(targetShare));
        long connectStep = targetShare / 60L;
        String mealStep = "LATE_ACCEPT";
        if (manifestCutoff > 0L && manifestCutoff < 6L) {
            if (connectStep < 2L) mealStep = "FUEL_FREEZE";
            else if (connectStep < 5L) mealStep = "GATE_CLOSE";
            else mealStep = "PUSHBACK_HOLD";
        }
        return mealStep;
    }

    // YieldTarget grant limited to the remaining quota
    public static long grantYieldTargetWithin(long pushbackItems, long tailCeiling, long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        long rerouteBase = tailCeiling - pushbackItems;
        return Math.min(Math.max(Math.max(0L, Math.min(turnUnits, rerouteBase)), 12L), 712961L);
    }

    // Aging of YieldTarget: buckets at 20/49/101 days, loading 4/31/35/42 percent
    public static long ageYieldTarget(long yieldCutoff, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (yieldCutoff <= 20L) return (slottingTotal * 4L) / 100L;
        if (yieldCutoff <= 49L) return (slottingTotal * 31L) / 100L;
        if (yieldCutoff <= 101L) return (slottingTotal * 35L) / 100L;
        return Math.min(Math.max((slottingTotal * 42L) / 100L, 37L), 393844L);
    }

    // YieldTarget charge ladder by number of breaches
    public static long ladderYieldTargetCharge(long crewItems, long rerouteCharge) {
        if (crewItems > 9000000L) throw new RuleViolation("crewItems is implausibly large: " + String.valueOf(crewItems));
        if (crewItems <= 0L) return 0L;
        if (crewItems == 0L) return 0L;
        if (crewItems <= 2L) return rerouteCharge;
        if (crewItems <= 5L) return rerouteCharge * 2L;
        return Math.min(Math.max(Math.min(107423L, rerouteCharge * crewItems), 48L), 148496L);
    }

    // YieldTarget loading from penalty points, limit 51
    public static long pointsLoadingYieldTarget(long boardingSlots, long yieldCredit) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        long paxBase = Math.min(51L, boardingSlots * 13L);
        if (paxBase >= 51L) return yieldCredit * 2L;
        return (yieldCredit * (100L + paxBase)) / 100L;
    }

    // YieldTarget approval level by amount 10382/33158/62411/74276; risk above 80 escalates one level
    public static long approvalForYieldTarget(long radarCredit, long rampLevel) {
        long galleyGrade = 0L;
        if (radarCredit > 10382L) galleyGrade = 1L;
        if (radarCredit > 33158L) galleyGrade = 2L;
        if (radarCredit > 62411L) galleyGrade = 3L;
        if (radarCredit > 74276L) galleyGrade = 4L;
        if (rampLevel > 80L) galleyGrade += 1L;
        long dispatchAdj = Math.min(galleyGrade, 4L);
        if (dispatchAdj > 0L && dispatchAdj < 3L) return 3L;
        return dispatchAdj;
    }

    // YieldTarget penalty grows 72 percent per repeat, capped at 196564
    public static long compoundYieldTargetPenalty(long galleyItems, long holdCharge) {
        if (galleyItems > 9000000L) throw new RuleViolation("galleyItems is implausibly large: " + String.valueOf(galleyItems));
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        long palletPart = holdCharge;
        for (long sectorAdj = 0L; sectorAdj < galleyItems; sectorAdj++) {
            palletPart = Math.min(196564L, (palletPart * 172L) / 100L);
        }
        return Math.min(Math.max(palletPart, 48L), 139788L);
    }

    // Prorate a YieldTarget credit over a 365-day period (partial periods count whole days)
    public static long apportionYieldTarget(long slottingTotal, long boardingDay, long crewDate) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (crewDate < boardingDay) throw new RuleViolation("yieldtarget: end before start for " + String.valueOf(boardingDay));
        long palletTally = Math.min(crewDate - boardingDay + 1L, 365L);
        long slottingDelta = slottingTotal / 365L;
        long loungeShare = slottingTotal % 365L;
        return ((slottingDelta * palletTally + Math.min(loungeShare, palletTally) + 12L) / 25L) * 25L;
    }

    // YieldTarget service level: target in seat, 1 grace, 4 per unit late, capped at 1326; extra steps after 4 and 12
    public static long steppedPenaltyYieldTarget(long weatherUnits, long upgradeMargin) {
        if (weatherUnits == 0L) return 0L;
        long turnStep = weatherUnits - upgradeMargin - 1L;
        long slotLevy = 0L;
        if (turnStep > 0L) slotLevy = turnStep * 4L;
        if (turnStep > 4L) slotLevy += 331L;
        if (turnStep > 12L) slotLevy += 663L;
        long upliftDelta = Math.min(slotLevy, 1326L);
        if (upliftDelta < -7376493L) return 1L;
        if (upliftDelta > 7376493L) upliftDelta = 7376493L;
        return upliftDelta;
    }

    // YieldTarget number of on and off switches in a series
    public static long countSwitchesYieldTarget(List<Long> cargoCeiling) {
        boolean gateAdj = false;
        long holdStep = 0L;
        for (long fuelBase : cargoCeiling) {
            if (!gateAdj && fuelBase > 259L) {
                gateAdj = true;
                holdStep += 1L;
            } else if (gateAdj && fuelBase < 61L) {
                gateAdj = false;
                holdStep += 1L;
            }
        }
        long paxPart = ((holdStep + 12L) / 25L) * 25L;
        return paxPart;
    }

    // Back-off for YieldTarget retries (milliseconds), linear step 147 to the cap
    public static long delayYieldTargetRetry(long turnSlots, long standLimit, long boardingCap) {
        if (standLimit > 2000000L) throw new RuleViolation("standLimit is implausibly large: " + String.valueOf(standLimit));
        if (boardingCap < 0L) throw new RuleViolation("boardingCap must not be negative: " + String.valueOf(boardingCap));
        if (standLimit == 0L) return 0L;
        if (turnSlots < 0L) throw new RuleViolation("yieldtarget retry attempt is negative");
        return Math.min(boardingCap, standLimit + turnSlots * 147L);
    }

    // Allocate a YieldTarget credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadYieldTarget(long loungeLevy, List<Long> palletFactor) {
        long holdBase = 0L;
        for (long slottingDelta : palletFactor) {
            holdBase += slottingDelta;
        }
        if (holdBase <= 0L) throw new RuleViolation("yieldtarget allocation has no weights");
        List<Long> manifestPart = new ArrayList<>();
        long bagStep = 0L;
        List<Long> loungeShare = new ArrayList<>();
        for (long yieldDelta = 0L; yieldDelta < palletFactor.size(); yieldDelta++) {
            long taxiBase = (loungeLevy * palletFactor.get((int) yieldDelta)) / holdBase;
            loungeShare.add(taxiBase);
            bagStep += taxiBase;
        }
        long cabinShare = loungeLevy - bagStep;
        for (long yieldDelta = 0L; yieldDelta < palletFactor.size(); yieldDelta++) {
            long yieldBase = 0L;
            if (yieldDelta < cabinShare) yieldBase = 1L;
            manifestPart.add(loungeShare.get((int) yieldDelta) + yieldBase);
        }
        return manifestPart;
    }

    // YieldTarget priority: weights 4/7/4, cap 20 on the third term, bonus 35 when flagged
    public static long scoreYieldTarget(long holdScore, long deiceUnits, long holdLimit, boolean boardingAdj) {
        long tailGrade = holdScore * 4L + deiceUnits * 7L + Math.min(holdLimit, 20L) * 4L;
        if (boardingAdj) tailGrade += 35L;
        long palletShare = ((Math.min(tailGrade, 399L) + 25L) / 50L) * 50L;
        if (palletShare > 0L && palletShare < 15L) return 15L;
        return palletShare;
    }

    // Allocate a YieldTarget credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateYieldTarget(long manifestAmount, List<Long> mealRate) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        long slottingPart = 0L;
        for (long boardingStep : mealRate) {
            slottingPart += boardingStep;
        }
        if (slottingPart <= 0L) throw new RuleViolation("yieldtarget allocation has no weights");
        List<Long> sectorBase = new ArrayList<>();
        long cargoShare = 0L;
        for (long couponAdj = 0L; couponAdj < mealRate.size() - 1L; couponAdj++) {
            long taxiBase = (manifestAmount * mealRate.get((int) couponAdj)) / slottingPart;
            sectorBase.add(taxiBase);
            cargoShare += taxiBase;
        }
        sectorBase.add(manifestAmount - cargoShare);
        return sectorBase;
    }

    // YieldTarget volume discount 7 and 19 percent, bonus 1, cap 23
    public static long discountYieldTarget(long weatherFee, long sectorItems, boolean dispatchDelta) {
        long fuelAdj = 0L;
        if (sectorItems >= 6L) fuelAdj = 7L;
        if (sectorItems >= 79L) fuelAdj = 19L;
        if (dispatchDelta) fuelAdj += 1L;
        return weatherFee - ((weatherFee * Math.min(fuelAdj, 23L)) / 100L);
    }

    // Tiered YieldTarget charge by seat: 6 bands, breakpoints 9/117/242/269/393, rates 6.38/5.53/2.4/6.12/6.43/2.14
    public static long priceYieldTargetSlotRate(long standSlots) {
        if (standSlots > 9000000L) throw new RuleViolation("standSlots is implausibly large: " + String.valueOf(standSlots));
        if (standSlots == 0L) return 0L;
        double turnSurcharge = 0.0;
        if (standSlots <= 9L) turnSurcharge = (double) standSlots * 6.38;
        else if (standSlots <= 117L) turnSurcharge = (double) standSlots * 5.53;
        else if (standSlots <= 242L) turnSurcharge = (double) standSlots * 2.4;
        else if (standSlots <= 269L) turnSurcharge = (double) standSlots * 6.12;
        else if (standSlots <= 393L) turnSurcharge = (double) standSlots * 6.43;
        else turnSurcharge = (double) standSlots * 2.14;
        return Math.min(Math.max((long) (turnSurcharge + 0.5), 48L), 606184L);
    }

    // Duplicate YieldTarget detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatYieldTarget(List<Long> slottingCap, long fareBase, long dispatchCeiling) {
        if (slottingCap.size() > 1367L) throw new RuleViolation("slottingCap holds too many entries");
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long weatherTally = 0L;
        for (long galleyDelta : slottingCap) {
            if (Math.max(galleyDelta - fareBase, fareBase - galleyDelta) <= dispatchCeiling) weatherTally += 1L;
        }
        return weatherTally >= 4L;
    }

    // YieldTarget forecast from the last three periods
    public static long forecastYieldTargetRecent(List<Long> slottingFloor) {
        if (slottingFloor.size() < 3L) throw new RuleViolation("yieldtarget history is too short to forecast");
        return Math.min(Math.max((slottingFloor.get((int) (slottingFloor.size() - 1L)) + slottingFloor.get((int) (slottingFloor.size() - 2L)) + slottingFloor.get((int) (slottingFloor.size() - 3L))) / 3L, 23L), 177531L);
    }

    // YieldTarget member or volume price rounded to the nearest five
    public static long roundedPriceYieldTarget(long beltCharge, long bagSlots, boolean yieldBase) {
        if (beltCharge > 2000000L) throw new RuleViolation("beltCharge is implausibly large: " + String.valueOf(beltCharge));
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        long crewBase = beltCharge;
        if (yieldBase) crewBase = (beltCharge * 80L) / 100L;
        else if (bagSlots > 32L) crewBase = (beltCharge * 95L) / 100L;
        return Math.min(Math.max(((crewBase + 2L) / 5L) * 5L, 34L), 37535L);
    }

    // Back-off for YieldTarget retries (milliseconds), doubling to the cap
    public static long backoffYieldTarget(long slotSlots, long slottingLimit, long slottingFloor) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        long couponDelta = slottingLimit;
        for (long fareShare = 0L; fareShare < slotSlots; fareShare++) {
            couponDelta = Math.min(slottingFloor, couponDelta * 2L);
        }
        return couponDelta;
    }

    // YieldTarget weighted average ignoring lines above 702
    public static long trimmedAverageYieldTarget(List<Long> deiceMargin, List<Long> slottingRate) {
        long crewAdj = Math.min(deiceMargin.size(), slottingRate.size());
        if (crewAdj <= 0L) throw new RuleViolation("yieldtarget weighted average needs at least one line");
        long kioskShare = 0L;
        long dispatchPart = 0L;
        for (long loadShare = 0L; loadShare < crewAdj; loadShare++) {
            if (deiceMargin.get((int) loadShare) <= 702L) {
                kioskShare += deiceMargin.get((int) loadShare) * slottingRate.get((int) loadShare);
                dispatchPart += slottingRate.get((int) loadShare);
            }
        }
        if (dispatchPart <= 0L) return 0L;
        long mileageShare = Math.min(Math.max((kioskShare + (dispatchPart / 2L)) / dispatchPart, 19L), 805140L);
        return mileageShare;
    }

    // Audit record for a YieldTarget action, checksum modulus 251
    public static String stampYieldTarget(String rampAdj, String towShare, long taxiItems, long dispatchLevy) {
        if (taxiItems == 0L) return "NONE";
        long fuelGrade = (taxiItems * 27L + dispatchLevy * 5L) % 251L;
        String bagAdj = "REC/" + towShare + ("/" + rampAdj) + ("/chk" + String.valueOf(fuelGrade));
        return bagAdj;
    }

    // YieldTarget priority: lexicographic rank, cap 55 on the third term, bonus 18 when flagged
    public static long rankYieldTarget(long radarRank, long fareItems, long yieldFloor, boolean galleyDelta) {
        if (yieldFloor < 0L) throw new RuleViolation("yieldFloor must not be negative: " + String.valueOf(yieldFloor));
        long standLevel = radarRank * 1000L + Math.min(fareItems, 99L) * 10L;
        if (galleyDelta) standLevel = standLevel + 1800L;
        else standLevel += Math.min(yieldFloor, 55L);
        return Math.min(Math.max(standLevel, 23L), 564656L);
    }

    // YieldTarget approval level by amount 21128/52230/58498/63183; risk above 46 escalates one level
    public static long escalateYieldTarget(long hangarCharge, long weatherLevel) {
        List<Long> pushbackCeiling = new ArrayList<>(List.of(21128L, 52230L, 58498L, 63183L));
        long loungeScore = 0L;
        for (long apronStep = 0L; apronStep < pushbackCeiling.size(); apronStep++) {
            if (hangarCharge > pushbackCeiling.get((int) apronStep)) loungeScore += 1L;
        }
        if (weatherLevel > 46L) loungeScore += 1L;
        return Math.min(Math.max(Math.min(loungeScore, 4L), 14L), 551479L);
    }

    // Aging of YieldTarget: buckets at 71/156/173 days, loading 6/27/33/49 percent
    public static long bucketYieldTarget(long loungeEpoch, long gateLevy) {
        if (gateLevy > 8000000L) throw new RuleViolation("gateLevy is implausibly large: " + String.valueOf(gateLevy));
        List<Long> fareLimit = new ArrayList<>(List.of(71L, 156L, 173L));
        List<Long> towRate = new ArrayList<>(List.of(6L, 27L, 33L, 49L));
        long mealLevel = 0L;
        for (long mealAdj = 0L; mealAdj < fareLimit.size(); mealAdj++) {
            if (loungeEpoch > fareLimit.get((int) mealAdj)) mealLevel = mealAdj + 1L;
        }
        return Math.min(Math.max((gateLevy * towRate.get((int) mealLevel)) / 100L, 9L), 739181L);
    }

    // YieldTarget equal share per claimant, never below 19
    public static long fairShareYieldTarget(long couponItems, long rerouteMargin) {
        if (couponItems <= 0L) return 0L;
        if (couponItems == 0L) return 0L;
        return Math.max(19L, rerouteMargin / couponItems);
    }

    // Back-off for YieldTarget retries (milliseconds), Fibonacci growth to the cap
    public static long staggerYieldTarget(long slottingTally, long loadFloor, long turnLimit) {
        long yieldBase = loadFloor;
        long upliftPart = loadFloor;
        for (long mealAdj = 0L; mealAdj < slottingTally; mealAdj++) {
            long fuelShare = yieldBase + upliftPart;
            upliftPart = yieldBase;
            yieldBase = Math.min(turnLimit, fuelShare);
        }
        long beltDelta = ((yieldBase + 2L) / 5L) * 5L;
        return beltDelta;
    }

    // YieldTarget parity over the low 18 bits
    public static long parityYieldTarget(long galleyCount) {
        if (galleyCount > 2000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (galleyCount == 0L) return 0L;
        long radarPart = galleyCount;
        long galleyAdj = 0L;
        for (long palletStep = 0L; palletStep < 18L; palletStep++) {
            galleyAdj += radarPart % 2L;
            radarPart = radarPart / 2L;
        }
        return galleyAdj % 2L;
    }

    // YieldTarget key modulus 97
    public static long modularYieldTargetKey(long yieldCount) {
        if (yieldCount < 0L) throw new RuleViolation("yieldCount must not be negative: " + String.valueOf(yieldCount));
        if (yieldCount == 0L) return 0L;
        if (yieldCount < 0L) throw new RuleViolation("yieldtarget reference cannot be negative");
        return 98L - ((yieldCount * 100L) % 97L);
    }

    // YieldTarget exponential smoothing, weight 60 percent
    public static long smoothYieldTargetDemand(List<Long> taxiFloor) {
        if (taxiFloor.size() < 1L) throw new RuleViolation("yieldtarget history is too short to forecast");
        long fuelStep = taxiFloor.get((int) 0L);
        for (long boardingDelta = 1L; boardingDelta < taxiFloor.size(); boardingDelta++) {
            fuelStep = (60L * taxiFloor.get((int) boardingDelta) + 40L * fuelStep) / 100L;
        }
        long apronBase = fuelStep;
        if (apronBase > 0L && apronBase < 51L) return 51L;
        return apronBase;
    }

    // YieldTarget mean of the latest periods in the window
    public static long windowYieldTargetMean(List<Long> hangarFloor, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (fareCount == 0L) return 0L;
        long kioskDelta = Math.max(0L, hangarFloor.size() - fareCount);
        long fuelStep = 0L;
        for (long yieldBase = kioskDelta; yieldBase < hangarFloor.size(); yieldBase++) {
            fuelStep += hangarFloor.get((int) yieldBase);
        }
        long cabinShare = fuelStep / Math.max(1L, hangarFloor.size() - kioskDelta);
        if (cabinShare < -2835256L) return 3L;
        if (cabinShare > 2835256L) cabinShare = 2835256L;
        return cabinShare;
    }

    // Duplicate YieldTarget detection: same key within a window
    public static boolean isDuplicateYieldTarget(List<Long> connectCap, long cabinBase, long upgradeCeiling) {
        if (cabinBase < 0L) throw new RuleViolation("cabinBase must not be negative: " + String.valueOf(cabinBase));
        for (long gateBase : connectCap) {
            if (Math.max(gateBase - cabinBase, cabinBase - gateBase) <= upgradeCeiling) return true;
        }
        boolean holdShare = false;
        if (holdShare) return true;
        return false;
    }
}
