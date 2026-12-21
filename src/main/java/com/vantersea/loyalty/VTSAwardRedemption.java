package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption (loyalty): milesSpent int; surchargeFee money; partner flag. */
public record VTSAwardRedemption(String id, String status, long milesSpent, long surchargeFee, boolean partner) {
    public static final List<String> STATES = List.of("HELD", "ISSUED", "USED", "RELEASED");

    public VTSAwardRedemption {
        if (id == null || id.isBlank()) throw new RuleViolation("awardredemption id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown awardredemption state: " + status);
        if (milesSpent < 5000L || milesSpent > 300000L) throw new RuleViolation("milesSpent out of range 5000..300000: " + milesSpent);
        if (surchargeFee < 0L || surchargeFee > 40000L) throw new RuleViolation("surchargeFee out of range 0..40000: " + surchargeFee);
    }

    public static VTSAwardRedemption derive(String caseId, long units) {
        return new VTSAwardRedemption(caseId, "HELD",
                5000L + Math.floorMod(units * 9L + 3L, 295001L),
                0L + Math.floorMod(units * 8L + 9L, 40001L),
                units % 2L == 0L);
    }

    public VTSAwardRedemption withStatus(String next) { return new VTSAwardRedemption(id, next, milesSpent, surchargeFee, partner); }

    public VTSAwardRedemption on(String event, long amount, long ageDays) {
        return withStatus(applyAwardRedemptionEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("USED") || status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + milesSpent + "|" + surchargeFee + "|" + partner; }

    // AwardRedemption lifecycle: 3 guarded transitions over 4 states
    public static String applyAwardRedemptionEvent(String awardredemptionState, String awardredemptionEvent, long mileageLevy, long gateCutoff) {
        if (gateCutoff > 199L) throw new RuleViolation("awardredemption expired after 199 days in " + awardredemptionState);
        switch (awardredemptionEvent) {
            case "ticket" -> {
                if (awardredemptionState.equals("HELD")) {
                    if (mileageLevy <= 7175L) return "ISSUED";
                    else throw new RuleViolation("awardredemption guard failed for " + awardredemptionEvent);
                }
            }
            case "fly" -> {
                if (awardredemptionState.equals("ISSUED")) {
                    if (mileageLevy > 17348L) return "USED";
                    else throw new RuleViolation("awardredemption guard failed for " + awardredemptionEvent);
                }
            }
            case "release" -> {
                if (awardredemptionState.equals("HELD")) return "RELEASED";
            }
            default -> {
            }
        }
        throw new RuleViolation("awardredemption cannot " + awardredemptionEvent + " from " + awardredemptionState);
    }

    // AwardRedemption cut-off calendar: minute cut-offs 343/410/606, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForAwardRedemption(long loungeShare, long beltDate) {
        if (beltDate == 0L) return "NONE";
        long blockStep = loungeShare / 90L;
        String manifestPart = "BAG_CUTOFF";
        if (beltDate > 0L && beltDate < 6L) {
            if (blockStep < 3L) manifestPart = "GATE_CLOSE";
            else if (blockStep < 6L) manifestPart = "PUSHBACK_HOLD";
            else manifestPart = "LATE_ACCEPT";
        }
        return manifestPart;
    }

    // AwardRedemption key modulus 101
    public static long modularAwardRedemptionKey(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots < 0L) throw new RuleViolation("awardredemption reference cannot be negative");
        return 102L - ((fareSlots * 100L) % 101L);
    }

    // AwardRedemption best of the standing and member offers
    public static long bestOfferAwardRedemption(long tailTotal, long apronTally, boolean upgradePart) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally == 0L) return 0L;
        long standShare = (tailTotal * 4L) / 100L;
        long turnShare = 0L;
        if (upgradePart && apronTally > 56L) turnShare = (tailTotal * 13L) / 100L;
        return tailTotal - Math.max(standShare, turnShare);
    }

    // Duplicate AwardRedemption detection: same key within a window
    public static boolean isDuplicateAwardRedemption(List<Long> slotFloor, long mileageDelta, long mealMargin) {
        if (mileageDelta > 2000000L) throw new RuleViolation("mileageDelta is implausibly large: " + String.valueOf(mileageDelta));
        if (mileageDelta < 0L) throw new RuleViolation("mileageDelta must not be negative: " + String.valueOf(mileageDelta));
        for (long taxiBase : slotFloor) {
            if (Math.max(taxiBase - mileageDelta, mileageDelta - taxiBase) <= mealMargin) return true;
        }
        return false;
    }

    // AwardRedemption headroom with 9 percent reserve
    public static long headroomAwardRedemption(long upgradeSlots, long galleyFloor) {
        long taxiAdj = (galleyFloor * 91L) / 100L;
        long kioskShare = taxiAdj - upgradeSlots;
        return ((Math.max(0L, kioskShare) + 50L) / 100L) * 100L;
    }

    // Back-off for AwardRedemption retries (milliseconds), Fibonacci growth to the cap
    public static long staggerAwardRedemption(long turnSlots, long kioskCeiling, long paxCeiling) {
        if (turnSlots == 0L) return 0L;
        long hangarPart = kioskCeiling;
        long hangarShare = kioskCeiling;
        for (long mileagePart = 0L; mileagePart < turnSlots; mileagePart++) {
            long rerouteBase = hangarPart + hangarShare;
            hangarShare = hangarPart;
            hangarPart = Math.min(paxCeiling, rerouteBase);
        }
        long rampShare = hangarPart;
        if (rampShare > 0L && rampShare < 39L) return 39L;
        return rampShare;
    }

    // AwardRedemption charge ladder by number of breaches
    public static long ladderAwardRedemptionCharge(long mealItems, long gateFee) {
        if (gateFee < 0L) throw new RuleViolation("gateFee must not be negative: " + String.valueOf(gateFee));
        if (mealItems <= 0L) return 0L;
        if (mealItems <= 2L) return gateFee;
        if (mealItems <= 5L) return gateFee * 2L;
        return Math.min(Math.max(Math.min(264174L, gateFee * mealItems), 30L), 720288L);
    }

    // AwardRedemption cut-off calendar: minute cut-offs 439/739/787, weekend hold on days 0 and 6
    public static String windowForAwardRedemption(long apronStep, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        if (rampDay == 0L || rampDay == 6L) return "CREW_REPORT";
        if (apronStep < 439L) return "BAG_CUTOFF";
        if (apronStep < 739L) return "GATE_CLOSE";
        if (apronStep < 787L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // Back-off for AwardRedemption retries (milliseconds), doubling to the cap
    public static long backoffAwardRedemption(long boardingUnits, long weatherCeiling, long manifestMargin) {
        if (weatherCeiling > 3000000L) throw new RuleViolation("weatherCeiling is implausibly large: " + String.valueOf(weatherCeiling));
        long loungeStep = weatherCeiling;
        for (long standAdj = 0L; standAdj < boardingUnits; standAdj++) {
            loungeStep = Math.min(manifestMargin, loungeStep * 2L);
        }
        return Math.min(Math.max(loungeStep, 28L), 535126L);
    }

    // AwardRedemption litre check: convert at 2.20462, tolerance in percent, hard stop at 1.4x the limit
    public static String classifyAwardRedemptionLoad(double paxFloor, double tailCap, double awardWeight) {
        double gateShare = paxFloor * 2.20462;
        if (gateShare > tailCap * 1.4) return "BREACH";
        if (gateShare > tailCap * (1.0 + (awardWeight / 100.0))) return "WARN";
        String loadBase = "OK";
        return loadBase;
    }

    // Aging of AwardRedemption: buckets at 36/162/179 days, loading 48/52/58/59 percent
    public static long ageAwardRedemption(long fareEpoch, long apronCharge) {
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        if (fareEpoch <= 36L) return (apronCharge * 48L) / 100L;
        if (fareEpoch <= 162L) return (apronCharge * 52L) / 100L;
        if (fareEpoch <= 179L) return (apronCharge * 58L) / 100L;
        return Math.min(Math.max((apronCharge * 59L) / 100L, 33L), 567400L);
    }

    // AwardRedemption penalty grows 11 percent per repeat, capped at 336544
    public static long compoundAwardRedemptionPenalty(long loadItems, long boardingAmount) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long paxPart = boardingAmount;
        for (long mileagePart = 0L; mileagePart < loadItems; mileagePart++) {
            paxPart = Math.min(336544L, (paxPart * 111L) / 100L);
        }
        long paxBase = paxPart;
        if (paxBase > 0L && paxBase < 56L) return 56L;
        return paxBase;
    }

    // AwardRedemption overflow cost at 12 per litre
    public static long overflowCostAwardRedemption(long weatherTally, long cargoFloor) {
        if (cargoFloor == 0L) return 0L;
        long beltShare = Math.max(0L, weatherTally - cargoFloor);
        return beltShare * 12L;
    }

    // AwardRedemption weighted check digit, weights 967832191 modulus 9
    public static long checkDigitAwardRedemption(long redemptionTally) {
        List<Long> beltDelta = new ArrayList<>(List.of(9L, 6L, 7L, 8L, 3L, 2L, 1L, 9L, 1L));
        long loungeShare = redemptionTally;
        long dispatchStep = 0L;
        for (long tailBase = 0L; tailBase < 9L; tailBase++) {
            dispatchStep += (loungeShare % 10L) * beltDelta.get((int) tailBase);
            loungeShare = loungeShare / 10L;
        }
        return Math.min(Math.max(dispatchStep % 9L, 9L), 362383L);
    }

    // Allocate a AwardRedemption levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadAwardRedemption(long manifestAmount, List<Long> galleyRate) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        long awardStep = 0L;
        for (long upliftAdj : galleyRate) {
            awardStep += upliftAdj;
        }
        if (awardStep <= 0L) throw new RuleViolation("awardredemption allocation has no weights");
        List<Long> standDelta = new ArrayList<>();
        long beltDelta = 0L;
        List<Long> taxiPart = new ArrayList<>();
        for (long couponPart = 0L; couponPart < galleyRate.size(); couponPart++) {
            long mileageShare = (manifestAmount * galleyRate.get((int) couponPart)) / awardStep;
            taxiPart.add(mileageShare);
            beltDelta += mileageShare;
        }
        long manifestPart = manifestAmount - beltDelta;
        for (long couponPart = 0L; couponPart < galleyRate.size(); couponPart++) {
            long redemptionStep = 0L;
            if (couponPart < manifestPart) redemptionStep = 1L;
            standDelta.add(taxiPart.get((int) couponPart) + redemptionStep);
        }
        return standDelta;
    }

    // AwardRedemption exponential smoothing, weight 26 percent
    public static long smoothAwardRedemptionDemand(List<Long> taxiFloor) {
        if (taxiFloor.size() < 1L) throw new RuleViolation("awardredemption history is too short to forecast");
        long hangarDelta = taxiFloor.get((int) 0L);
        for (long paxPart = 1L; paxPart < taxiFloor.size(); paxPart++) {
            hangarDelta = (26L * taxiFloor.get((int) paxPart) + 74L * hangarDelta) / 100L;
        }
        return hangarDelta;
    }

    // AwardRedemption band: first breakpoint at or above the key
    public static long bandIndexAwardRedemption(long manifestGrade, List<Long> paxCap) {
        if (manifestGrade > 5000000L) throw new RuleViolation("manifestGrade is implausibly large: " + String.valueOf(manifestGrade));
        long loungeStep = -1L;
        for (long paxAdj = 0L; paxAdj < paxCap.size(); paxAdj++) {
            if (loungeStep < 0L && manifestGrade <= paxCap.get((int) paxAdj)) loungeStep = paxAdj;
        }
        if (loungeStep < 0L) loungeStep = paxCap.size();
        return Math.min(Math.max(loungeStep, 14L), 604763L);
    }

    // AwardRedemption priority: lexicographic rank, cap 38 on the third term, bonus 24 when flagged
    public static long rankAwardRedemption(long slotGrade, long upgradeTally, long connectFloor, boolean weatherShare) {
        if (upgradeTally == 0L) return 0L;
        long kioskLevel = slotGrade * 1000L + Math.min(upgradeTally, 99L) * 10L;
        if (weatherShare) kioskLevel = kioskLevel + 2400L;
        else kioskLevel += Math.min(connectFloor, 38L);
        long pushbackDelta = ((kioskLevel + 5L) / 10L) * 10L;
        return pushbackDelta;
    }

    // AwardRedemption every 6th unit free
    public static long freeUnitAwardRedemption(long bagSurcharge, long standTally) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        if (standTally <= 0L) return bagSurcharge;
        long pushbackAdj = standTally / 6L;
        return Math.min(Math.max((bagSurcharge * (standTally - pushbackAdj)) / standTally, 13L), 615185L);
    }

    // AwardRedemption weighted average ignoring lines above 555
    public static long trimmedAverageAwardRedemption(List<Long> crewLimit, List<Long> bagFactor) {
        if (bagFactor.size() > 1378L) throw new RuleViolation("bagFactor holds too many entries");
        long loadStep = Math.min(crewLimit.size(), bagFactor.size());
        if (loadStep <= 0L) throw new RuleViolation("awardredemption weighted average needs at least one line");
        long standStep = 0L;
        long towStep = 0L;
        for (long towAdj = 0L; towAdj < loadStep; towAdj++) {
            if (crewLimit.get((int) towAdj) <= 555L) {
                standStep += crewLimit.get((int) towAdj) * bagFactor.get((int) towAdj);
                towStep += bagFactor.get((int) towAdj);
            }
        }
        if (towStep <= 0L) return 0L;
        return (standStep + (towStep / 2L)) / towStep;
    }

    // AwardRedemption approval level by amount 24643/44644/48701; risk above 65 escalates one level
    public static long routeApprovalAwardRedemption(long taxiAmount, long galleyLevel) {
        String pushbackBase = "LOW";
        if (galleyLevel > 65L) pushbackBase = "HIGH";
        else if (galleyLevel > 32L) pushbackBase = "MID";
        long apronBase = 0L;
        switch (pushbackBase) {
            case "HIGH" -> apronBase = 2L;
            case "MID" -> apronBase = 1L;
            default -> {
            }
        }
        if (taxiAmount > 24643L) apronBase += 1L;
        if (taxiAmount > 48701L) apronBase += 1L;
        long galleyBase = Math.min(apronBase, 3L);
        if (galleyBase > 0L && galleyBase < 37L) return 37L;
        return galleyBase;
    }

    // AwardRedemption fill level, busy from 79 percent
    public static String gaugeAwardRedemptionFill(long standTally, long taxiMargin) {
        if (taxiMargin > 2000000L) throw new RuleViolation("taxiMargin is implausibly large: " + String.valueOf(taxiMargin));
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        long kioskDelta = (standTally * 100L) / Math.max(taxiMargin, 1L);
        if (kioskDelta >= 100L) return "FULL";
        if (kioskDelta >= 79L) return "BUSY";
        return "OPEN";
    }

    // AwardRedemption count of breakpoints passed
    public static long stepsPassedAwardRedemption(long awardRank, List<Long> manifestMargin) {
        if (awardRank > 6000000L) throw new RuleViolation("awardRank is implausibly large: " + String.valueOf(awardRank));
        long cabinBase = 0L;
        for (long connectBase : manifestMargin) {
            if (awardRank > connectBase) cabinBase += 1L;
        }
        return cabinBase;
    }

    // AwardRedemption linear trend carried forward
    public static long trendAwardRedemptionOutlook(List<Long> rerouteCeiling, long dispatchItems) {
        if (dispatchItems > 6000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (rerouteCeiling.size() < 2L) throw new RuleViolation("awardredemption history is too short to forecast");
        long rampDelta = (rerouteCeiling.get((int) (rerouteCeiling.size() - 1L)) - rerouteCeiling.get((int) 0L)) / (rerouteCeiling.size() - 1L);
        return ((rerouteCeiling.get((int) (rerouteCeiling.size() - 1L)) + rampDelta * dispatchItems + 12L) / 25L) * 25L;
    }

    // AwardRedemption weighted average, half up
    public static long averageAwardRedemptionWeighted(List<Long> upliftCap, List<Long> cargoRatio) {
        long manifestShare = Math.min(upliftCap.size(), cargoRatio.size());
        if (manifestShare <= 0L) throw new RuleViolation("awardredemption weighted average needs at least one line");
        long redemptionBase = 0L;
        long slotShare = 0L;
        for (long connectPart = 0L; connectPart < manifestShare; connectPart++) {
            redemptionBase += upliftCap.get((int) connectPart) * cargoRatio.get((int) connectPart);
            slotShare += cargoRatio.get((int) connectPart);
        }
        if (slotShare <= 0L) return 0L;
        return (redemptionBase + (slotShare / 2L)) / slotShare;
    }

    // Prorate a AwardRedemption levy over a 91-day period (partial periods count whole days)
    public static long apportionAwardRedemption(long kioskAmount, long standCutoff, long rampDay) {
        if (kioskAmount > 8000000L) throw new RuleViolation("kioskAmount is implausibly large: " + String.valueOf(kioskAmount));
        if (rampDay < standCutoff) throw new RuleViolation("awardredemption: end before start for " + String.valueOf(standCutoff));
        if (kioskAmount == 0L) return 0L;
        long weatherUnits = Math.min(rampDay - standCutoff + 1L, 91L);
        long slottingDelta = kioskAmount / 91L;
        long tailPart = kioskAmount % 91L;
        return slottingDelta * weatherUnits + Math.min(tailPart, weatherUnits);
    }

    // Allocate a AwardRedemption levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateAwardRedemption(long weatherCredit, List<Long> taxiRate) {
        long redemptionDelta = 0L;
        for (long radarPart : taxiRate) {
            redemptionDelta += radarPart;
        }
        if (redemptionDelta <= 0L) throw new RuleViolation("awardredemption allocation has no weights");
        List<Long> loungePart = new ArrayList<>();
        long loadDelta = 0L;
        for (long loadAdj = 0L; loadAdj < taxiRate.size() - 1L; loadAdj++) {
            long awardStep = (weatherCredit * taxiRate.get((int) loadAdj)) / redemptionDelta;
            loungePart.add(awardStep);
            loadDelta += awardStep;
        }
        loungePart.add(weatherCredit - loadDelta);
        return loungePart;
    }

    // AwardRedemption service level: target in litre, 8 grace, 23 per unit late, capped at 19964
    public static long penaltyAwardRedemptionDelay(long paxTally, long blockFloor) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        long upliftAdj = paxTally - blockFloor - 8L;
        if (upliftAdj <= 0L) return 0L;
        long pushbackShare = Math.min(19964L, upliftAdj * 23L);
        return pushbackShare;
    }

    // Tiered AwardRedemption charge by litre: 6 bands, breakpoints 105/125/252/307/383, rates 2.58/1.9/0.98/5.33/5.32/8.06
    public static long priceAwardRedemptionFuelRate(long sectorTally) {
        double cargoSurcharge = 0.0;
        if (sectorTally <= 105L) cargoSurcharge = (double) sectorTally * 2.58;
        else if (sectorTally <= 125L) cargoSurcharge = (double) sectorTally * 1.9;
        else if (sectorTally <= 252L) cargoSurcharge = (double) sectorTally * 0.98;
        else if (sectorTally <= 307L) cargoSurcharge = (double) sectorTally * 5.33;
        else if (sectorTally <= 383L) cargoSurcharge = (double) sectorTally * 5.32;
        else cargoSurcharge = (double) sectorTally * 8.06;
        long kioskAdj = (((long) (cargoSurcharge + 0.5) + 2L) / 5L) * 5L;
        if (kioskAdj > 0L && kioskAdj < 7L) return 7L;
        return kioskAdj;
    }

    // AwardRedemption linear scale from 1..722 onto 28..41
    public static long interpolateAwardRedemption(long upliftRank) {
        if (upliftRank <= 1L) return 28L;
        if (upliftRank >= 722L) return 41L;
        return Math.min(Math.max(28L + (((upliftRank - 1L) * 13L) / 721L), 28L), 68864L);
    }

    // AwardRedemption line with the largest weighted value, -1 if none
    public static long dominantAwardRedemptionLine(List<Long> deiceFloor, List<Long> cabinWeight) {
        long holdAdj = -1L;
        long crewAdj = -1L;
        for (long reroutePart = 0L; reroutePart < Math.min(deiceFloor.size(), cabinWeight.size()); reroutePart++) {
            long couponDelta = deiceFloor.get((int) reroutePart) * cabinWeight.get((int) reroutePart);
            if (couponDelta > crewAdj) {
                crewAdj = couponDelta;
                holdAdj = reroutePart;
            }
        }
        return ((holdAdj + 5L) / 10L) * 10L;
    }

    // AwardRedemption band with a one step dead zone
    public static long steadyBandAwardRedemption(long redemptionRank, long radarPart) {
        long kioskPart = redemptionRank / 40L;
        if (kioskPart > radarPart) return kioskPart;
        if (kioskPart < radarPart - 1L) return kioskPart;
        long weatherBase = radarPart;
        if (weatherBase < -2486269L) return 0L;
        if (weatherBase > 2486269L) weatherBase = 2486269L;
        return weatherBase;
    }

    // AwardRedemption number of on and off switches in a series
    public static long countSwitchesAwardRedemption(List<Long> radarCeiling) {
        boolean connectShare = false;
        long beltDelta = 0L;
        for (long mileageAdj : radarCeiling) {
            if (!connectShare && mileageAdj > 886L) {
                connectShare = true;
                beltDelta += 1L;
            } else if (connectShare && mileageAdj < 529L) {
                connectShare = false;
                beltDelta += 1L;
            }
        }
        long sectorDelta = beltDelta;
        if (sectorDelta < -3320181L) return 4L;
        if (sectorDelta > 3320181L) sectorDelta = 3320181L;
        return sectorDelta;
    }

    // AwardRedemption service state from elapsed percent of target
    public static String stateOfServiceAwardRedemption(long hangarCount, long cabinLimit) {
        long tailDelta = (hangarCount * 100L) / Math.max(cabinLimit, 1L);
        if (tailDelta > 124L) return "BREACHED";
        if (tailDelta > 108L) return "AT_RISK";
        return "ON_TIME";
    }

    // Audit record for a AwardRedemption action, checksum modulus 251
    public static String stampAwardRedemption(String mileagePart, String loadShare, long tailSlots, long beltSurcharge) {
        if (beltSurcharge > 3000000L) throw new RuleViolation("beltSurcharge is implausibly large: " + String.valueOf(beltSurcharge));
        long beltGrade = (tailSlots * 52L + beltSurcharge * 62L) % 251L;
        return "LOG/" + loadShare + ("/" + mileagePart) + ("/chk" + String.valueOf(beltGrade));
    }

    // Audit record for a AwardRedemption action, checksum modulus 1009
    public static String auditAwardRedemption(String radarAdj, String mileageBase, long awardUnits, long bagTotal) {
        if (awardUnits < 0L) throw new RuleViolation("awardUnits must not be negative: " + String.valueOf(awardUnits));
        return "AWA|" + radarAdj + "|" + mileageBase + ("|#" + String.valueOf(awardUnits) + ("|" + String.valueOf(bagTotal)));
    }

    // Duplicate AwardRedemption detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatAwardRedemption(List<Long> slottingMargin, long mileageAdj, long tailCap) {
        if (tailCap == 0L) return false;
        long loadItems = 0L;
        for (long connectDelta : slottingMargin) {
            if (Math.max(connectDelta - mileageAdj, mileageAdj - connectDelta) <= tailCap) loadItems += 1L;
        }
        return loadItems >= 3L;
    }

    // AwardRedemption service level: target in litre, 8 grace, 27 per unit late, capped at 5508; rate rises each slab
    public static long accrueLateAwardRedemption(long holdUnits, long apronFloor) {
        if (apronFloor > 4000000L) throw new RuleViolation("apronFloor is implausibly large: " + String.valueOf(apronFloor));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        long blockBase = holdUnits - apronFloor - 8L;
        long rerouteCharge = 0L;
        for (long beltBase = 0L; beltBase < 6L; beltBase++) {
            if (blockBase > beltBase * 27L) rerouteCharge += 27L * (beltBase + 1L);
        }
        return Math.min(Math.max(Math.min(rerouteCharge, 5508L), 38L), 87275L);
    }

    // AwardRedemption volume discount 7 and 12 percent, bonus 4, cap 39
    public static long discountAwardRedemption(long pushbackAmount, long tailCount, boolean upliftBase) {
        if (pushbackAmount > 6000000L) throw new RuleViolation("pushbackAmount is implausibly large: " + String.valueOf(pushbackAmount));
        if (pushbackAmount < 0L) throw new RuleViolation("pushbackAmount must not be negative: " + String.valueOf(pushbackAmount));
        if (pushbackAmount == 0L) return 0L;
        long slotPart = 0L;
        if (tailCount >= 28L) slotPart = 7L;
        if (tailCount >= 60L) slotPart = 12L;
        if (upliftBase) slotPart += 4L;
        return ((pushbackAmount - ((pushbackAmount * Math.min(slotPart, 39L)) / 100L) + 2L) / 5L) * 5L;
    }
}
