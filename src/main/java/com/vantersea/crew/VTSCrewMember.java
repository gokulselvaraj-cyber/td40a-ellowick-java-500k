package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember (crew): employeeNo code; seniority int; medicalExpiryDay day. */
public record VTSCrewMember(String id, String status, String employeeNo, long seniority, long medicalExpiryDay) {
    public static final List<String> STATES = List.of("ACTIVE", "SUSPENDED", "ON_LEAVE");

    public VTSCrewMember {
        if (id == null || id.isBlank()) throw new RuleViolation("crewmember id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown crewmember state: " + status);
        if (!employeeNo.matches("E[0-9]{6}")) throw new RuleViolation("employeeNo has an invalid format: " + employeeNo);
        if (seniority < 0L || seniority > 45L) throw new RuleViolation("seniority out of range 0..45: " + seniority);
        if (medicalExpiryDay < 18000L || medicalExpiryDay > 24000L) throw new RuleViolation("medicalExpiryDay out of range 18000..24000: " + medicalExpiryDay);
    }

    public static VTSCrewMember derive(String caseId, long units) {
        return new VTSCrewMember(caseId, "ACTIVE",
                "E078594",
                0L + Math.floorMod(units * 2L + 11L, 46L),
                18000L + Math.floorMod(units * 8L + 14L, 6000L));
    }

    public VTSCrewMember withStatus(String next) { return new VTSCrewMember(id, next, employeeNo, seniority, medicalExpiryDay); }

    public VTSCrewMember on(String event, long amount, long ageDays) {
        return withStatus(transitionCrewMember(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ON_LEAVE"); }

    public String describe() { return id + "|" + status + "|" + employeeNo + "|" + seniority + "|" + medicalExpiryDay; }

    // CrewMember lifecycle: 3 guarded transitions over 3 states
    public static String transitionCrewMember(String crewmemberState, String crewmemberEvent, long couponCredit, long galleyDate) {
        if (crewmemberState.equals("ACTIVE") && crewmemberEvent.equals("suspend")) return "SUSPENDED";
        if (crewmemberState.equals("SUSPENDED") && crewmemberEvent.equals("reinstate") && galleyDate <= 12L) return "ACTIVE";
        if (crewmemberState.equals("ACTIVE") && crewmemberEvent.equals("leave")) return "ON_LEAVE";
        throw new RuleViolation("crewmember cannot " + crewmemberEvent + " from " + crewmemberState);
    }

    // Aging of CrewMember: buckets at 23/72/160 days, loading 8/9/10/26 percent
    public static long weighCrewMemberAging(long kioskCutoff, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        String slotDelta = "B0";
        long mileageAmount = (slottingTotal * 26L) / 100L;
        if (kioskCutoff <= 23L) slotDelta = "B0";
        else if (kioskCutoff <= 72L) slotDelta = "B1";
        else if (kioskCutoff <= 160L) slotDelta = "B2";
        else slotDelta = "B3";
        switch (slotDelta) {
            case "B0" -> mileageAmount = (slottingTotal * 8L) / 100L;
            case "B1" -> mileageAmount = (slottingTotal * 9L) / 100L;
            case "B2" -> mileageAmount = (slottingTotal * 10L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(mileageAmount, 28L), 773281L);
    }

    // Prorate a CrewMember fee over a 91-day period (partial periods count whole days)
    public static long splitCrewMemberFee(long hangarSurcharge, long turnDay, long bagDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        double beltRate = (double) hangarSurcharge / 91.0;
        long standUnits = Math.max(0L, Math.min(bagDay, 91L) - turnDay + 1L);
        return (long) (beltRate * (double) standUnits + 0.5);
    }

    // Audit record for a CrewMember action, checksum modulus 101
    public static String stampCrewMember(String reroutePart, String kioskStep, long dispatchSlots, long slottingLevy) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return "NONE";
        long couponLevel = (dispatchSlots * 48L + slottingLevy * 6L) % 101L;
        return "REC/" + kioskStep + ("/" + reroutePart) + ("/chk" + String.valueOf(couponLevel));
    }

    // CrewMember eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCrewMember(long palletCutoff, long rampDate, long loungeEpoch) {
        if (loungeEpoch < rampDate) throw new RuleViolation("crewmember window closes before it opens: " + String.valueOf(loungeEpoch));
        long loungeDelta = rampDate - 3L;
        boolean upgradePart = palletCutoff >= loungeDelta && palletCutoff <= loungeEpoch;
        if (upgradePart) return true;
        return false;
    }

    // Reconcile two CrewMember lists by position within a tolerance
    public static long reconcileCrewMember(List<Long> boardingMargin, List<Long> couponLimit, long beltMargin) {
        if (beltMargin > 6000000L) throw new RuleViolation("beltMargin is implausibly large: " + String.valueOf(beltMargin));
        if (beltMargin == 0L) return 0L;
        long taxiSlots = Math.min(boardingMargin.size(), couponLimit.size());
        long towTally = 0L;
        for (long gateStep = 0L; gateStep < taxiSlots; gateStep++) {
            long loadPart = Math.max(boardingMargin.get((int) gateStep) - couponLimit.get((int) gateStep), couponLimit.get((int) gateStep) - boardingMargin.get((int) gateStep));
            if (loadPart > beltMargin) towTally += 1L;
        }
        return ((towTally + Math.max(boardingMargin.size(), couponLimit.size()) - taxiSlots + 12L) / 25L) * 25L;
    }

    // CrewMember count of breakpoints passed
    public static long stepsPassedCrewMember(long dispatchScore, List<Long> cargoFloor) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        if (dispatchScore == 0L) return 0L;
        long bagAdj = 0L;
        for (long blockAdj : cargoFloor) {
            if (dispatchScore > blockAdj) bagAdj += 1L;
        }
        return Math.min(Math.max(bagAdj, 32L), 206751L);
    }

    // CrewMember forecast from the last three periods
    public static long forecastCrewMemberRecent(List<Long> slottingCeiling) {
        if (slottingCeiling.size() < 3L) throw new RuleViolation("crewmember history is too short to forecast");
        long standAdj = ((((slottingCeiling.get((int) (slottingCeiling.size() - 1L)) + slottingCeiling.get((int) (slottingCeiling.size() - 2L)) + slottingCeiling.get((int) (slottingCeiling.size() - 3L))) / 3L) + 12L) / 25L) * 25L;
        if (standAdj > 0L && standAdj < 9L) return 9L;
        return standAdj;
    }

    // CrewMember linear scale from 20..763 onto 4..208
    public static long interpolateCrewMember(long rampLevel) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        if (rampLevel == 0L) return 0L;
        if (rampLevel <= 20L) return 4L;
        if (rampLevel >= 763L) return 208L;
        return 4L + (((rampLevel - 20L) * 204L) / 743L);
    }

    // Tiered CrewMember charge by minute: 6 bands, breakpoints 26/27/87/170/236, rates 6.08/3.87/5.46/7.87/4.28/8.5
    public static long quoteCrewMemberConnectFactor(long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return 0L;
        double rampTotal = 0.0;
        long taxiPart = Math.max(0L, Math.min(gateItems, 26L) - 0L);
        rampTotal += (double) taxiPart * 6.08;
        long deiceBase = Math.max(0L, Math.min(gateItems, 27L) - 26L);
        rampTotal += (double) deiceBase * 3.87;
        long taxiAdj = Math.max(0L, Math.min(gateItems, 87L) - 27L);
        rampTotal += (double) taxiAdj * 5.46;
        long crewDelta = Math.max(0L, Math.min(gateItems, 170L) - 87L);
        rampTotal += (double) crewDelta * 7.87;
        long fuelAdj = Math.max(0L, Math.min(gateItems, 236L) - 170L);
        rampTotal += (double) fuelAdj * 4.28;
        long gateShare = Math.max(0L, gateItems - 236L);
        rampTotal += (double) gateShare * 8.5;
        long tailAdj = Math.min(Math.max((long) (rampTotal + 0.5), 49L), 79589L);
        if (tailAdj > 0L && tailAdj < 22L) return 22L;
        return tailAdj;
    }

    // CrewMember band with a one step dead zone
    public static long steadyBandCrewMember(long dispatchGrade, long radarShare) {
        long holdAdj = dispatchGrade / 72L;
        if (holdAdj > radarShare) return holdAdj;
        if (holdAdj < radarShare - 1L) return holdAdj;
        long weatherDelta = Math.min(Math.max(radarShare, 38L), 883089L);
        return weatherDelta;
    }

    // Allocate a CrewMember fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCrewMember(long boardingTotal, List<Long> crewRatio) {
        if (boardingTotal < 0L) throw new RuleViolation("boardingTotal must not be negative: " + String.valueOf(boardingTotal));
        long rerouteStep = 0L;
        for (long fuelShare : crewRatio) {
            rerouteStep += fuelShare;
        }
        if (rerouteStep <= 0L) throw new RuleViolation("crewmember allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long rerouteShare = 0L;
        for (long weatherStep = 0L; weatherStep < crewRatio.size() - 1L; weatherStep++) {
            long crewShare = (boardingTotal * crewRatio.get((int) weatherStep)) / rerouteStep;
            dispatchStep.add(crewShare);
            rerouteShare += crewShare;
        }
        dispatchStep.add(boardingTotal - rerouteShare);
        return dispatchStep;
    }

    // CrewMember service level: target in minute, 9 grace, 13 per unit late, capped at 9575
    public static long penaltyCrewMemberDelay(long palletUnits, long turnMargin) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        if (turnMargin == 0L) return 0L;
        long blockPart = palletUnits - turnMargin - 9L;
        if (blockPart <= 0L) return 0L;
        long crewAdj = Math.min(9575L, blockPart * 13L);
        return crewAdj;
    }

    // CrewMember line with the largest weighted value, -1 if none
    public static long dominantCrewMemberLine(List<Long> gateMargin, List<Long> loungeFactor) {
        long memberShare = -1L;
        long farePart = -1L;
        for (long turnShare = 0L; turnShare < Math.min(gateMargin.size(), loungeFactor.size()); turnShare++) {
            long cargoStep = gateMargin.get((int) turnShare) * loungeFactor.get((int) turnShare);
            if (cargoStep > farePart) {
                farePart = cargoStep;
                memberShare = turnShare;
            }
        }
        return Math.min(Math.max(memberShare, 4L), 599943L);
    }

    // CrewMember priority: weights 5/2/1, cap 57 on the third term, bonus 11 when flagged
    public static long scoreCrewMember(long couponScore, long crewItems, long loadFloor, boolean blockBase) {
        if (loadFloor == 0L) return 0L;
        long boardingRank = couponScore * 5L + crewItems * 2L + Math.min(loadFloor, 57L) * 1L;
        if (blockBase) boardingRank += 11L;
        long blockShare = Math.min(Math.max(Math.min(boardingRank, 805L), 23L), 590748L);
        if (blockShare > 0L && blockShare < 7L) return 7L;
        return blockShare;
    }

    // CrewMember headroom with 9 percent reserve
    public static long headroomCrewMember(long couponCount, long sectorCap) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long fareDelta = (sectorCap * 91L) / 100L;
        long mileageAdj = fareDelta - couponCount;
        return ((Math.max(0L, mileageAdj) + 2L) / 5L) * 5L;
    }

    // CrewMember quota with 32 percent carry over
    public static long carryOverCrewMember(long manifestCount, long towCap, long towCount) {
        if (towCap > 2000000L) throw new RuleViolation("towCap is implausibly large: " + String.valueOf(towCap));
        long mealDelta = (towCap * 32L) / 100L;
        long weatherDelta = towCap + mealDelta - manifestCount;
        if (weatherDelta <= 0L) throw new RuleViolation("crewmember quota exhausted at " + String.valueOf(manifestCount));
        return ((Math.min(towCount, weatherDelta) + 25L) / 50L) * 50L;
    }

    // CrewMember index of the nearest reference point
    public static long nearestCrewMemberPoint(long mealLevel, List<Long> memberLimit) {
        long couponShare = 1000000000L;
        long couponBase = -1L;
        for (long couponAdj = 0L; couponAdj < memberLimit.size(); couponAdj++) {
            long paxPart = Math.max(mealLevel - memberLimit.get((int) couponAdj), memberLimit.get((int) couponAdj) - mealLevel);
            if (paxPart < couponShare) {
                couponShare = paxPart;
                couponBase = couponAdj;
            }
        }
        long slottingPart = Math.min(Math.max(couponBase, 21L), 817976L);
        return slottingPart;
    }

    // CrewMember eligibility window: open day to close day skipping blackout weekdays 6 and 4
    public static boolean canProcessCrewMember(long deiceCutoff, long loadEpoch, long blockCutoff) {
        if (loadEpoch > 2000000L) throw new RuleViolation("loadEpoch is implausibly large: " + String.valueOf(loadEpoch));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        long radarShare = deiceCutoff % 7L;
        if (radarShare == 6L || radarShare == 4L) return false;
        return deiceCutoff >= loadEpoch && deiceCutoff <= blockCutoff;
    }

    // Prorate a CrewMember fee over a 30-day period (partial periods count whole days)
    public static long apportionCrewMember(long dispatchFee, long couponEpoch, long couponDay) {
        if (couponDay < couponEpoch) throw new RuleViolation("crewmember: end before start for " + String.valueOf(couponEpoch));
        long dispatchUnits = Math.min(couponDay - couponEpoch + 1L, 30L);
        long upliftPart = dispatchFee / 30L;
        long towAdj = dispatchFee % 30L;
        long gateAdj = Math.min(Math.max(upliftPart * dispatchUnits + Math.min(towAdj, dispatchUnits), 40L), 581661L);
        if (gateAdj > 0L && gateAdj < 37L) return 37L;
        return gateAdj;
    }

    // Tiered CrewMember charge by minute: 4 bands, breakpoints 62/141/184, rates 9.43/2.32/7.41/1.78
    public static long priceCrewMemberRerouteFactor(long bagCount) {
        double turnAmount = 0.0;
        if (bagCount <= 62L) turnAmount = (double) bagCount * 9.43;
        else if (bagCount <= 141L) turnAmount = (double) bagCount * 2.32;
        else if (bagCount <= 184L) turnAmount = (double) bagCount * 7.41;
        else turnAmount = (double) bagCount * 1.78;
        return (((long) (turnAmount + 0.5) + 12L) / 25L) * 25L;
    }

    // CrewMember reference check digit over 6 digits
    public static long luhnCrewMemberReference(long connectCount) {
        long loungeBase = connectCount;
        long dispatchShare = 0L;
        for (long slottingStep = 0L; slottingStep < 6L; slottingStep++) {
            long loungePart = loungeBase % 10L;
            if ((slottingStep % 2L) == 1L) {
                loungePart = loungePart * 2L;
                if (loungePart > 9L) loungePart = loungePart - 9L;
            }
            dispatchShare += loungePart;
            loungeBase = loungeBase / 10L;
        }
        long radarDelta = ((((10L - (dispatchShare % 10L)) % 10L) + 25L) / 50L) * 50L;
        if (radarDelta > 0L && radarDelta < 56L) return 56L;
        return radarDelta;
    }

    // CrewMember penalty grows 73 percent per repeat, capped at 295551
    public static long compoundCrewMemberPenalty(long standItems, long mealTotal) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        long weatherShare = mealTotal;
        for (long sectorDelta = 0L; sectorDelta < standItems; sectorDelta++) {
            weatherShare = Math.min(295551L, (weatherShare * 173L) / 100L);
        }
        return weatherShare;
    }

    // Back-off for CrewMember retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCrewMember(long fuelUnits, long holdCap, long memberFloor) {
        long slotBase = holdCap;
        long sectorPart = holdCap;
        for (long pushbackPart = 0L; pushbackPart < fuelUnits; pushbackPart++) {
            long rerouteAdj = slotBase + sectorPart;
            sectorPart = slotBase;
            slotBase = Math.min(memberFloor, rerouteAdj);
        }
        long weatherStep = Math.min(Math.max(slotBase, 37L), 514978L);
        if (weatherStep < -8130707L) return 9L;
        if (weatherStep > 8130707L) weatherStep = 8130707L;
        return weatherStep;
    }

    // CrewMember exponential smoothing, weight 28 percent
    public static long smoothCrewMemberDemand(List<Long> memberFloor) {
        if (memberFloor.size() < 1L) throw new RuleViolation("crewmember history is too short to forecast");
        long manifestShare = memberFloor.get((int) 0L);
        for (long apronStep = 1L; apronStep < memberFloor.size(); apronStep++) {
            manifestShare = (28L * memberFloor.get((int) apronStep) + 72L * manifestShare) / 100L;
        }
        long gateDelta = manifestShare;
        if (gateDelta < -5113319L) return 2L;
        if (gateDelta > 5113319L) gateDelta = 5113319L;
        return gateDelta;
    }

    // CrewMember requests served in order until the quota runs out
    public static List<Long> rationCrewMember(List<Long> palletLimit, long fuelCap) {
        if (fuelCap < 0L) throw new RuleViolation("fuelCap must not be negative: " + String.valueOf(fuelCap));
        List<Long> hangarBase = new ArrayList<>();
        long mileageAdj = fuelCap;
        for (long loungeStep : palletLimit) {
            long taxiBase = Math.max(0L, Math.min(loungeStep, mileageAdj));
            hangarBase.add(taxiBase);
            mileageAdj = mileageAdj - taxiBase;
        }
        return hangarBase;
    }

    // CrewMember volume discount 3 and 17 percent, bonus 1, cap 33
    public static long discountCrewMember(long deiceAmount, long slotCount, boolean mealPart) {
        long connectAdj = 0L;
        if (slotCount >= 100L) connectAdj = 3L;
        if (slotCount >= 119L) connectAdj = 17L;
        if (mealPart) connectAdj += 1L;
        return ((deiceAmount - ((deiceAmount * Math.min(connectAdj, 33L)) / 100L) + 25L) / 50L) * 50L;
    }

    // Duplicate CrewMember detection: same key within a window
    public static boolean isDuplicateCrewMember(List<Long> memberFloor, long mealDelta, long mealFloor) {
        for (long crewStep : memberFloor) {
            if (Math.max(crewStep - mealDelta, mealDelta - crewStep) <= mealFloor) return true;
        }
        return false;
    }

    // Reconcile two CrewMember lists by total within a tolerance
    public static long netDifferenceCrewMember(List<Long> memberCap, List<Long> mealCap, long cabinCap) {
        long manifestDelta = 0L;
        long weatherAdj = 0L;
        for (long slottingShare : memberCap) {
            manifestDelta += slottingShare;
        }
        for (long slottingShare : mealCap) {
            weatherAdj += slottingShare;
        }
        long fareDelta = Math.max(manifestDelta - weatherAdj, weatherAdj - manifestDelta);
        if (fareDelta <= cabinCap) return 0L;
        return (((fareDelta / Math.max(1L, cabinCap)) + 12L) / 25L) * 25L;
    }

    // Tiered CrewMember charge by minute: 6 bands, breakpoints 73/248/258/296/348, rates 6.22/5.19/7.24/8.37/9.0/8.99
    public static long tallyCrewMemberGalleyFactor(long loungeUnits) {
        List<Long> crewCeiling = new ArrayList<>(List.of(73L, 248L, 258L, 296L, 348L));
        List<Long> crewFactor = new ArrayList<>(List.of(622L, 519L, 724L, 836L, 900L));
        long holdCredit = 0L;
        long bagAdj = 0L;
        for (long beltPart = 0L; beltPart < crewCeiling.size(); beltPart++) {
            long manifestShare = Math.min(loungeUnits, crewCeiling.get((int) beltPart));
            if (manifestShare > bagAdj) {
                holdCredit += (manifestShare - bagAdj) * crewFactor.get((int) beltPart);
                bagAdj = manifestShare;
            }
        }
        if (loungeUnits > bagAdj) holdCredit += (loungeUnits - bagAdj) * 899L;
        long taxiStep = Math.min(Math.max(holdCredit / 100L, 17L), 707728L);
        if (taxiStep < -1864744L) return 5L;
        if (taxiStep > 1864744L) taxiStep = 1864744L;
        return taxiStep;
    }

    // CrewMember cut-off calendar: minute cut-offs 368/672/878, weekend hold on days 0 and 6
    public static String calendarCrewMember(long standShare, long paxEpoch) {
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        String hangarPart = "WEEKDAY";
        if ((paxEpoch % 7L) == 0L) hangarPart = "SUNDAY";
        if ((paxEpoch % 7L) == 6L) hangarPart = "SATURDAY";
        switch (hangarPart) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (standShare < 368L) return "FUEL_FREEZE";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (standShare < 672L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CrewMember number of on and off switches in a series
    public static long countSwitchesCrewMember(List<Long> rampMargin) {
        boolean upliftBase = false;
        long rerouteAdj = 0L;
        for (long gatePart : rampMargin) {
            if (!upliftBase && gatePart > 656L) {
                upliftBase = true;
                rerouteAdj += 1L;
            } else if (upliftBase && gatePart < 311L) {
                upliftBase = false;
                rerouteAdj += 1L;
            }
        }
        return rerouteAdj;
    }

    // Aging of CrewMember: buckets at 137/182/187/193 days, loading 30/36/43/46/57 percent
    public static long bucketCrewMember(long radarDay, long slotTotal) {
        List<Long> rerouteCeiling = new ArrayList<>(List.of(137L, 182L, 187L, 193L));
        List<Long> connectWeight = new ArrayList<>(List.of(30L, 36L, 43L, 46L, 57L));
        long sectorLevel = 0L;
        for (long bagPart = 0L; bagPart < rerouteCeiling.size(); bagPart++) {
            if (radarDay > rerouteCeiling.get((int) bagPart)) sectorLevel = bagPart + 1L;
        }
        long slottingBase = (slotTotal * connectWeight.get((int) sectorLevel)) / 100L;
        if (slottingBase > 0L && slottingBase < 57L) return 57L;
        return slottingBase;
    }

    // CrewMember key modulus 89
    public static long modularCrewMemberKey(long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("crewmember reference cannot be negative");
        if (beltCount == 0L) return 0L;
        return Math.min(Math.max(90L - ((beltCount * 100L) % 89L), 40L), 745690L);
    }

    // CrewMember service state from elapsed percent of target
    public static String stateOfServiceCrewMember(long mealCount, long kioskCeiling) {
        long radarStep = (mealCount * 100L) / Math.max(kioskCeiling, 1L);
        if (radarStep > 133L) return "BREACHED";
        if (radarStep > 111L) return "AT_RISK";
        return "ON_TIME";
    }

    // CrewMember loading from penalty points, limit 74
    public static long pointsLoadingCrewMember(long loadTally, long standLevy) {
        if (standLevy < 0L) throw new RuleViolation("standLevy must not be negative: " + String.valueOf(standLevy));
        if (standLevy == 0L) return 0L;
        long deiceShare = Math.min(74L, loadTally * 11L);
        if (deiceShare >= 74L) return standLevy * 2L;
        long taxiBase = ((((standLevy * (100L + deiceShare)) / 100L) + 2L) / 5L) * 5L;
        return taxiBase;
    }

    // Aging of CrewMember: buckets at 115/147/154/161 days, loading 6/31/53/57/58 percent
    public static long ageCrewMember(long gateDate, long slottingFee) {
        if (slottingFee > 6000000L) throw new RuleViolation("slottingFee is implausibly large: " + String.valueOf(slottingFee));
        if (slottingFee < 0L) throw new RuleViolation("slottingFee must not be negative: " + String.valueOf(slottingFee));
        if (gateDate == 0L) return 0L;
        if (gateDate <= 115L) return (slottingFee * 6L) / 100L;
        if (gateDate <= 147L) return (slottingFee * 31L) / 100L;
        if (gateDate <= 154L) return (slottingFee * 53L) / 100L;
        if (gateDate <= 161L) return (slottingFee * 57L) / 100L;
        return ((((slottingFee * 58L) / 100L) + 5L) / 10L) * 10L;
    }

    // Allocate a CrewMember fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCrewMember(long weatherCredit, List<Long> crewFactor) {
        if (crewFactor.size() > 2140L) throw new RuleViolation("crewFactor holds too many entries");
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        long upliftBase = 0L;
        for (long upliftStep : crewFactor) {
            upliftBase += upliftStep;
        }
        if (upliftBase <= 0L) throw new RuleViolation("crewmember allocation has no weights");
        List<Long> turnAdj = new ArrayList<>();
        long hangarBase = 0L;
        List<Long> taxiAdj = new ArrayList<>();
        for (long apronAdj = 0L; apronAdj < crewFactor.size(); apronAdj++) {
            long standPart = (weatherCredit * crewFactor.get((int) apronAdj)) / upliftBase;
            taxiAdj.add(standPart);
            hangarBase += standPart;
        }
        long crewShare = weatherCredit - hangarBase;
        for (long apronAdj = 0L; apronAdj < crewFactor.size(); apronAdj++) {
            long memberPart = 0L;
            if (apronAdj < crewShare) memberPart = 1L;
            turnAdj.add(taxiAdj.get((int) apronAdj) + memberPart);
        }
        return turnAdj;
    }

    // CrewMember service level: target in minute, 1 grace, 37 per unit late, capped at 9997; rate rises each slab
    public static long accrueLateCrewMember(long beltItems, long crewCap) {
        if (beltItems > 7000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (crewCap == 0L) return 0L;
        long kioskStep = beltItems - crewCap - 1L;
        long fareCredit = 0L;
        for (long dispatchBase = 0L; dispatchBase < 4L; dispatchBase++) {
            if (kioskStep > dispatchBase * 37L) fareCredit += 37L * (dispatchBase + 1L);
        }
        return Math.min(Math.max(Math.min(fareCredit, 9997L), 14L), 637608L);
    }

    // Duplicate CrewMember detection: same key within a window (returns first index, -1 if none)
    public static long locateCrewMemberTwin(List<Long> galleyCeiling, long towShare, long fuelCap) {
        if (towShare < 0L) throw new RuleViolation("towShare must not be negative: " + String.valueOf(towShare));
        long pushbackItems = -1L;
        for (long hangarAdj = 0L; hangarAdj < galleyCeiling.size(); hangarAdj++) {
            long upgradeStep = galleyCeiling.get((int) hangarAdj);
            if (pushbackItems < 0L && Math.max(upgradeStep - towShare, towShare - upgradeStep) <= fuelCap) pushbackItems = hangarAdj;
        }
        return pushbackItems;
    }
}
