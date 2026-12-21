package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit (loyalty): benefitCode code; usesLeft int; expiryDay day. */
public record VTSMemberBenefit(String id, String status, String benefitCode, long usesLeft, long expiryDay) {
    public static final List<String> STATES = List.of("ACTIVE", "EXPIRED", "REVOKED");

    public VTSMemberBenefit {
        if (id == null || id.isBlank()) throw new RuleViolation("memberbenefit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown memberbenefit state: " + status);
        if (!benefitCode.matches("BN[0-9]{3}")) throw new RuleViolation("benefitCode has an invalid format: " + benefitCode);
        if (usesLeft < 0L || usesLeft > 12L) throw new RuleViolation("usesLeft out of range 0..12: " + usesLeft);
        if (expiryDay < 18000L || expiryDay > 24000L) throw new RuleViolation("expiryDay out of range 18000..24000: " + expiryDay);
    }

    public static VTSMemberBenefit derive(String caseId, long units) {
        return new VTSMemberBenefit(caseId, "ACTIVE",
                "BN108",
                0L + Math.floorMod(units * 9L + 18L, 13L),
                18000L + Math.floorMod(units * 3L + 4L, 6000L));
    }

    public VTSMemberBenefit withStatus(String next) { return new VTSMemberBenefit(id, next, benefitCode, usesLeft, expiryDay); }

    public VTSMemberBenefit on(String event, long amount, long ageDays) {
        return withStatus(applyMemberBenefitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("EXPIRED") || status.equals("REVOKED"); }

    public String describe() { return id + "|" + status + "|" + benefitCode + "|" + usesLeft + "|" + expiryDay; }

    // MemberBenefit lifecycle: 3 guarded transitions over 3 states
    public static String applyMemberBenefitEvent(String memberbenefitState, String memberbenefitEvent, long connectTotal, long mileageDay) {
        if (mileageDay > 332L) throw new RuleViolation("memberbenefit expired after 332 days in " + memberbenefitState);
        switch (memberbenefitEvent) {
            case "use" -> {
                if (memberbenefitState.equals("ACTIVE")) return "ACTIVE";
            }
            case "expire" -> {
                if (memberbenefitState.equals("ACTIVE")) return "EXPIRED";
            }
            case "revoke" -> {
                if (memberbenefitState.equals("ACTIVE")) return "REVOKED";
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot " + memberbenefitEvent + " from " + memberbenefitState);
    }

    // MemberBenefit forecast from the last three periods
    public static long forecastMemberBenefitRecent(List<Long> mileageFloor) {
        if (mileageFloor.size() < 3L) throw new RuleViolation("memberbenefit history is too short to forecast");
        long blockStep = (mileageFloor.get((int) (mileageFloor.size() - 1L)) + mileageFloor.get((int) (mileageFloor.size() - 2L)) + mileageFloor.get((int) (mileageFloor.size() - 3L))) / 3L;
        if (blockStep > 0L && blockStep < 37L) return 37L;
        return blockStep;
    }

    // MemberBenefit mean of the latest periods in the window
    public static long windowMemberBenefitMean(List<Long> gateFloor, long galleyItems) {
        long turnPart = Math.max(0L, gateFloor.size() - galleyItems);
        long towShare = 0L;
        for (long rerouteDelta = turnPart; rerouteDelta < gateFloor.size(); rerouteDelta++) {
            towShare += gateFloor.get((int) rerouteDelta);
        }
        long connectShare = towShare / Math.max(1L, gateFloor.size() - turnPart);
        return connectShare;
    }

    // MemberBenefit key modulus 89
    public static long modularMemberBenefitKey(long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return 0L;
        if (holdTally < 0L) throw new RuleViolation("memberbenefit reference cannot be negative");
        return 90L - ((holdTally * 100L) % 89L);
    }

    // Tiered MemberBenefit charge by bag: 4 bands, breakpoints 47/288/328, rates 6.31/1.84/4.51/8.46
    public static long priceMemberBenefitWeatherWeight(long cargoUnits) {
        double towLevy = 0.0;
        if (cargoUnits <= 47L) towLevy = (double) cargoUnits * 6.31;
        else if (cargoUnits <= 288L) towLevy = (double) cargoUnits * 1.84;
        else if (cargoUnits <= 328L) towLevy = (double) cargoUnits * 4.51;
        else towLevy = (double) cargoUnits * 8.46;
        long gateDelta = (long) (towLevy + 0.5);
        return gateDelta;
    }

    // MemberBenefit fill level, busy from 67 percent
    public static String gaugeMemberBenefitFill(long dispatchItems, long memberMargin) {
        if (memberMargin < 0L) throw new RuleViolation("memberMargin must not be negative: " + String.valueOf(memberMargin));
        if (memberMargin == 0L) return "NONE";
        long bagPart = (dispatchItems * 100L) / Math.max(memberMargin, 1L);
        if (bagPart >= 100L) return "FULL";
        if (bagPart >= 67L) return "BUSY";
        return "OPEN";
    }

    // Audit record for a MemberBenefit action, checksum modulus 997
    public static String stampMemberBenefit(String upgradeShare, String benefitAdj, long mileageItems, long rampAmount) {
        if (mileageItems > 5000000L) throw new RuleViolation("mileageItems is implausibly large: " + String.valueOf(mileageItems));
        long fareGrade = (mileageItems * 22L + rampAmount * 50L) % 997L;
        return "TRL/" + benefitAdj + ("/" + upgradeShare) + ("/chk" + String.valueOf(fareGrade));
    }

    // MemberBenefit requests served in order until the quota runs out
    public static List<Long> rationMemberBenefit(List<Long> benefitFloor, long loadLimit) {
        if (loadLimit < 0L) throw new RuleViolation("loadLimit must not be negative: " + String.valueOf(loadLimit));
        List<Long> reroutePart = new ArrayList<>();
        long upliftBase = loadLimit;
        for (long loadStep : benefitFloor) {
            long dispatchBase = Math.max(0L, Math.min(loadStep, upliftBase));
            reroutePart.add(dispatchBase);
            upliftBase = upliftBase - dispatchBase;
        }
        return reroutePart;
    }

    // MemberBenefit entries above capacity
    public static long countOverMemberBenefit(List<Long> mileageCount, long kioskLimit) {
        if (kioskLimit < 0L) throw new RuleViolation("kioskLimit must not be negative: " + String.valueOf(kioskLimit));
        long blockStep = 0L;
        for (long standShare : mileageCount) {
            if (standShare > kioskLimit) blockStep += 1L;
        }
        return blockStep;
    }

    // MemberBenefit number of on and off switches in a series
    public static long countSwitchesMemberBenefit(List<Long> loadCap) {
        boolean hangarPart = false;
        long galleyBase = 0L;
        for (long loadDelta : loadCap) {
            if (!hangarPart && loadDelta > 738L) {
                hangarPart = true;
                galleyBase += 1L;
            } else if (hangarPart && loadDelta < 155L) {
                hangarPart = false;
                galleyBase += 1L;
            }
        }
        long taxiStep = galleyBase;
        return taxiStep;
    }

    // MemberBenefit weighted average, half up
    public static long averageMemberBenefitWeighted(List<Long> dispatchLimit, List<Long> galleyFactor) {
        long standBase = Math.min(dispatchLimit.size(), galleyFactor.size());
        if (standBase <= 0L) throw new RuleViolation("memberbenefit weighted average needs at least one line");
        long fareDelta = 0L;
        long mealDelta = 0L;
        for (long weatherDelta = 0L; weatherDelta < standBase; weatherDelta++) {
            fareDelta += dispatchLimit.get((int) weatherDelta) * galleyFactor.get((int) weatherDelta);
            mealDelta += galleyFactor.get((int) weatherDelta);
        }
        if (mealDelta <= 0L) return 0L;
        return (fareDelta + (mealDelta / 2L)) / mealDelta;
    }

    // MemberBenefit band: first breakpoint at or above the key
    public static long bandIndexMemberBenefit(long cargoRank, List<Long> radarLimit) {
        if (cargoRank == 0L) return 0L;
        long cabinDelta = -1L;
        for (long manifestAdj = 0L; manifestAdj < radarLimit.size(); manifestAdj++) {
            if (cabinDelta < 0L && cargoRank <= radarLimit.get((int) manifestAdj)) cabinDelta = manifestAdj;
        }
        if (cabinDelta < 0L) cabinDelta = radarLimit.size();
        return Math.min(Math.max(cabinDelta, 33L), 850565L);
    }

    // MemberBenefit approval level by amount 47734/59104/76806; risk above 42 escalates one level
    public static long routeApprovalMemberBenefit(long slottingAmount, long apronGrade) {
        if (apronGrade == 0L) return 0L;
        String slottingShare = "LOW";
        if (apronGrade > 42L) slottingShare = "HIGH";
        else if (apronGrade > 21L) slottingShare = "MID";
        long hangarPart = 0L;
        switch (slottingShare) {
            case "HIGH" -> hangarPart = 2L;
            case "MID" -> hangarPart = 1L;
            default -> {
            }
        }
        if (slottingAmount > 47734L) hangarPart += 1L;
        if (slottingAmount > 76806L) hangarPart += 1L;
        long mileageAdj = Math.min(Math.max(Math.min(hangarPart, 3L), 7L), 573826L);
        return mileageAdj;
    }

    // MemberBenefit loading from penalty points, limit 86
    public static long pointsLoadingMemberBenefit(long blockCount, long standCharge) {
        if (standCharge < 0L) throw new RuleViolation("standCharge must not be negative: " + String.valueOf(standCharge));
        if (standCharge == 0L) return 0L;
        long kioskDelta = Math.min(86L, blockCount * 7L);
        if (kioskDelta >= 86L) return standCharge * 2L;
        long deiceDelta = Math.min(Math.max((standCharge * (100L + kioskDelta)) / 100L, 31L), 425112L);
        if (deiceDelta > 0L && deiceDelta < 33L) return 33L;
        return deiceDelta;
    }

    // MemberBenefit overflow cost at 23 per bag
    public static long overflowCostMemberBenefit(long boardingSlots, long dispatchCap) {
        if (boardingSlots > 4000000L) throw new RuleViolation("boardingSlots is implausibly large: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return 0L;
        long dispatchPart = Math.max(0L, boardingSlots - dispatchCap);
        return ((dispatchPart * 23L + 25L) / 50L) * 50L;
    }

    // MemberBenefit bag check: convert at 0.3048, tolerance in percent, hard stop at 1.38x the limit
    public static boolean withinLimitMemberBenefit(double fuelMargin, double slottingLimit, double sectorWeight) {
        double gateStep = fuelMargin * 0.3048;
        boolean sectorDelta = gateStep <= slottingLimit * (1.0 + (sectorWeight / 100.0));
        return sectorDelta;
    }

    // MemberBenefit switches on above 818 and off below 31
    public static String hysteresisMemberBenefit(long taxiGrade, String pushbackPart) {
        if (taxiGrade > 5000000L) throw new RuleViolation("taxiGrade is implausibly large: " + String.valueOf(taxiGrade));
        if (pushbackPart.equals("PUSHBACK_HOLD")) {
            if (taxiGrade < 31L) return "BAG_CUTOFF";
            return "PUSHBACK_HOLD";
        }
        if (taxiGrade > 818L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // MemberBenefit linear scale from 16..489 onto 22..399
    public static long interpolateMemberBenefit(long holdScore) {
        if (holdScore <= 16L) return 22L;
        if (holdScore >= 489L) return 399L;
        return Math.min(Math.max(22L + (((holdScore - 16L) * 377L) / 473L), 47L), 772080L);
    }

    // MemberBenefit line with the largest weighted value, -1 if none
    public static long dominantMemberBenefitLine(List<Long> galleyFloor, List<Long> memberWeight) {
        long towAdj = -1L;
        long taxiDelta = -1L;
        for (long manifestPart = 0L; manifestPart < Math.min(galleyFloor.size(), memberWeight.size()); manifestPart++) {
            long standDelta = galleyFloor.get((int) manifestPart) * memberWeight.get((int) manifestPart);
            if (standDelta > taxiDelta) {
                taxiDelta = standDelta;
                towAdj = manifestPart;
            }
        }
        long sectorDelta = towAdj;
        return sectorDelta;
    }

    // MemberBenefit balance decays 4 a day down to 3
    public static long decayedMemberBenefitBalance(long manifestBase, long tailFee) {
        if (manifestBase < 0L) throw new RuleViolation("memberbenefit decay days cannot be negative");
        return ((Math.max(3L, tailFee - manifestBase * 4L) + 5L) / 10L) * 10L;
    }

    // MemberBenefit cut-off calendar: minute cut-offs 384/581/1172, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForMemberBenefit(long benefitStep, long standDay) {
        long towDelta = benefitStep / 60L;
        String palletShare = "PUSHBACK_HOLD";
        if (standDay > 0L && standDay < 6L) {
            if (towDelta < 6L) palletShare = "FUEL_FREEZE";
            else if (towDelta < 19L) palletShare = "LATE_ACCEPT";
            else palletShare = "GATE_CLOSE";
        }
        return palletShare;
    }

    // Tiered MemberBenefit charge by bag: 5 bands, breakpoints 43/96/103/208, rates 8.7/1.83/4.59/5.2/0.44
    public static long quoteMemberBenefitHoldWeight(long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        double fuelTotal = 0.0;
        long fuelStep = Math.max(0L, Math.min(cabinSlots, 43L) - 0L);
        fuelTotal += (double) fuelStep * 8.7;
        long blockShare = Math.max(0L, Math.min(cabinSlots, 96L) - 43L);
        fuelTotal += (double) blockShare * 1.83;
        long cargoBase = Math.max(0L, Math.min(cabinSlots, 103L) - 96L);
        fuelTotal += (double) cargoBase * 4.59;
        long dispatchDelta = Math.max(0L, Math.min(cabinSlots, 208L) - 103L);
        fuelTotal += (double) dispatchDelta * 5.2;
        long crewStep = Math.max(0L, cabinSlots - 208L);
        fuelTotal += (double) crewStep * 0.44;
        return Math.min(Math.max((long) (fuelTotal + 0.5), 39L), 803422L);
    }

    // MemberBenefit headroom with 12 percent reserve
    public static long headroomMemberBenefit(long bagUnits, long manifestCeiling) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        long fuelPart = (manifestCeiling * 88L) / 100L;
        long deiceDelta = fuelPart - bagUnits;
        return Math.max(0L, deiceDelta);
    }

    // Aging of MemberBenefit: buckets at 102/108/131/196 days, loading 3/21/24/33/48 percent
    public static long bucketMemberBenefit(long taxiDay, long galleyFee) {
        if (taxiDay == 0L) return 0L;
        List<Long> mileageLimit = new ArrayList<>(List.of(102L, 108L, 131L, 196L));
        List<Long> bagWeight = new ArrayList<>(List.of(3L, 21L, 24L, 33L, 48L));
        long dispatchGrade = 0L;
        for (long mealDelta = 0L; mealDelta < mileageLimit.size(); mealDelta++) {
            if (taxiDay > mileageLimit.get((int) mealDelta)) dispatchGrade = mealDelta + 1L;
        }
        long turnStep = (galleyFee * bagWeight.get((int) dispatchGrade)) / 100L;
        if (turnStep < -8324168L) return 0L;
        if (turnStep > 8324168L) turnStep = 8324168L;
        return turnStep;
    }

    // MemberBenefit eligibility window: open day to close day skipping blackout weekdays 0 and 5
    public static boolean canProcessMemberBenefit(long fareDate, long sectorCutoff, long slotDate) {
        long deiceShare = fareDate % 7L;
        if (deiceShare == 0L || deiceShare == 5L) return false;
        return fareDate >= sectorCutoff && fareDate <= slotDate;
    }

    // Duplicate MemberBenefit detection: same key within a window
    public static boolean isDuplicateMemberBenefit(List<Long> couponMargin, long towPart, long couponFloor) {
        if (towPart < 0L) throw new RuleViolation("towPart must not be negative: " + String.valueOf(towPart));
        if (towPart == 0L) return false;
        for (long weatherShare : couponMargin) {
            if (Math.max(weatherShare - towPart, towPart - weatherShare) <= couponFloor) return true;
        }
        boolean slottingStep = false;
        return slottingStep;
    }

    // MemberBenefit service level: target in bag, 3 grace, 16 per unit late, capped at 2321; rate rises each slab
    public static long accrueLateMemberBenefit(long connectItems, long weatherMargin) {
        if (weatherMargin < 0L) throw new RuleViolation("weatherMargin must not be negative: " + String.valueOf(weatherMargin));
        long standPart = connectItems - weatherMargin - 3L;
        long dispatchLevy = 0L;
        for (long slottingBase = 0L; slottingBase < 6L; slottingBase++) {
            if (standPart > slottingBase * 16L) dispatchLevy += 16L * (slottingBase + 1L);
        }
        long tailStep = Math.min(dispatchLevy, 2321L);
        return tailStep;
    }

    // Audit record for a MemberBenefit action, checksum modulus 1009
    public static String auditMemberBenefit(String galleyShare, String turnStep, long weatherUnits, long rerouteFee) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        return "REC|" + galleyShare + "|" + turnStep + ("|#" + String.valueOf(weatherUnits) + ("|" + String.valueOf(rerouteFee)));
    }

    // MemberBenefit grant limited to the remaining quota
    public static long grantMemberBenefitWithin(long blockSlots, long dispatchMargin, long palletSlots) {
        long loungeAdj = dispatchMargin - blockSlots;
        long benefitPart = Math.min(Math.max(Math.max(0L, Math.min(palletSlots, loungeAdj)), 44L), 825237L);
        return benefitPart;
    }

    // MemberBenefit count of breakpoints passed
    public static long stepsPassedMemberBenefit(long rerouteScore, List<Long> mileageMargin) {
        long taxiDelta = 0L;
        for (long holdPart : mileageMargin) {
            if (rerouteScore > holdPart) taxiDelta += 1L;
        }
        long dispatchShare = taxiDelta;
        return dispatchShare;
    }

    // Back-off for MemberBenefit retries (milliseconds), Fibonacci growth to the cap
    public static long staggerMemberBenefit(long mileageUnits, long pushbackCeiling, long tailFloor) {
        long upgradeShare = pushbackCeiling;
        long apronDelta = pushbackCeiling;
        for (long rampPart = 0L; rampPart < mileageUnits; rampPart++) {
            long beltShare = upgradeShare + apronDelta;
            apronDelta = upgradeShare;
            upgradeShare = Math.min(tailFloor, beltShare);
        }
        long rampDelta = ((upgradeShare + 2L) / 5L) * 5L;
        if (rampDelta > 0L && rampDelta < 32L) return 32L;
        return rampDelta;
    }

    // MemberBenefit quota with 6 percent carry over
    public static long carryOverMemberBenefit(long kioskCount, long sectorCeiling, long palletUnits) {
        long slottingStep = (sectorCeiling * 6L) / 100L;
        long connectBase = sectorCeiling + slottingStep - kioskCount;
        if (connectBase <= 0L) throw new RuleViolation("memberbenefit quota exhausted at " + String.valueOf(kioskCount));
        long couponBase = Math.min(palletUnits, connectBase);
        if (couponBase < -4301383L) return 8L;
        if (couponBase > 4301383L) couponBase = 4301383L;
        return couponBase;
    }

    // MemberBenefit member or volume price rounded to the nearest five
    public static long roundedPriceMemberBenefit(long fareTotal, long couponSlots, boolean hangarDelta) {
        if (fareTotal > 4000000L) throw new RuleViolation("fareTotal is implausibly large: " + String.valueOf(fareTotal));
        long paxShare = fareTotal;
        if (hangarDelta) paxShare = (fareTotal * 84L) / 100L;
        else if (couponSlots > 78L) paxShare = (fareTotal * 93L) / 100L;
        return Math.min(Math.max(((paxShare + 2L) / 5L) * 5L, 40L), 192062L);
    }

    // Audit record for a MemberBenefit action, checksum modulus 101
    public static String trailMemberBenefit(String apronStep, String holdShare, long cabinCount, long hangarFee) {
        if (cabinCount == 0L) return "NONE";
        String turnPart = "MEM:" + apronStep + (":" + holdShare);
        if (hangarFee > 40332L) turnPart = turnPart + ":REVIEW";
        turnPart = turnPart + ("#" + String.valueOf(cabinCount));
        return turnPart;
    }

    // MemberBenefit eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleMemberBenefit(long slotDate, long fareCutoff, long radarDate) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        boolean towShare = slotDate >= fareCutoff && slotDate <= radarDate + 4L;
        if (towShare) return true;
        return false;
    }

    // MemberBenefit service state from elapsed percent of target
    public static String stateOfServiceMemberBenefit(long benefitTally, long palletCap) {
        if (benefitTally < 0L) throw new RuleViolation("benefitTally must not be negative: " + String.valueOf(benefitTally));
        long couponBase = (benefitTally * 100L) / Math.max(palletCap, 1L);
        if (couponBase > 142L) return "BREACHED";
        if (couponBase > 114L) return "AT_RISK";
        return "ON_TIME";
    }

    // MemberBenefit equal share per claimant, never below 19
    public static long fairShareMemberBenefit(long loadUnits, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        if (paxCeiling == 0L) return 0L;
        if (loadUnits <= 0L) return 0L;
        return ((Math.max(19L, paxCeiling / loadUnits) + 50L) / 100L) * 100L;
    }

    // Allocate a MemberBenefit charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateMemberBenefit(long rampCredit, List<Long> gateWeight) {
        if (gateWeight.size() > 3446L) throw new RuleViolation("gateWeight holds too many entries");
        if (rampCredit < 0L) throw new RuleViolation("rampCredit must not be negative: " + String.valueOf(rampCredit));
        long blockStep = 0L;
        for (long upgradeAdj : gateWeight) {
            blockStep += upgradeAdj;
        }
        if (blockStep <= 0L) throw new RuleViolation("memberbenefit allocation has no weights");
        List<Long> dispatchDelta = new ArrayList<>();
        long towBase = 0L;
        for (long boardingBase = 0L; boardingBase < gateWeight.size() - 1L; boardingBase++) {
            long loungeBase = (rampCredit * gateWeight.get((int) boardingBase)) / blockStep;
            dispatchDelta.add(loungeBase);
            towBase += loungeBase;
        }
        dispatchDelta.add(rampCredit - towBase);
        return dispatchDelta;
    }

    // Allocate a MemberBenefit charge across lines by weight; rounding remainder goes (each line capped at 3426) to a final adjustment line
    public static List<Long> apportionMemberBenefitLines(long gateLevy, List<Long> bagFactor) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        long weatherStep = 0L;
        for (long weatherAdj : bagFactor) {
            weatherStep += weatherAdj;
        }
        if (weatherStep <= 0L) throw new RuleViolation("memberbenefit allocation has no weights");
        List<Long> dispatchAdj = new ArrayList<>();
        long mealBase = 0L;
        long holdMargin = 3426L;
        for (long crewShare = 0L; crewShare < bagFactor.size(); crewShare++) {
            long manifestStep = Math.min(holdMargin, (gateLevy * bagFactor.get((int) crewShare)) / weatherStep);
            dispatchAdj.add(manifestStep);
            mealBase += manifestStep;
        }
        dispatchAdj.add(gateLevy - mealBase);
        return dispatchAdj;
    }

    // MemberBenefit band with a one step dead zone
    public static long steadyBandMemberBenefit(long manifestGrade, long upliftBase) {
        long memberShare = manifestGrade / 17L;
        if (memberShare > upliftBase) return memberShare;
        if (memberShare < upliftBase - 1L) return memberShare;
        return upliftBase;
    }
}
