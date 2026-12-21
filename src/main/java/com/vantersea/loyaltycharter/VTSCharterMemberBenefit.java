package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit (loyaltycharter): expiryDay day; benefitCode code. */
public record VTSCharterMemberBenefit(String id, String status, long expiryDay, String benefitCode) {
    public static final List<String> STATES = List.of("ACTIVE", "EXPIRED", "REVOKED");

    public VTSCharterMemberBenefit {
        if (id == null || id.isBlank()) throw new RuleViolation("chartermemberbenefit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartermemberbenefit state: " + status);
        if (expiryDay < 18000L || expiryDay > 24000L) throw new RuleViolation("expiryDay out of range 18000..24000: " + expiryDay);
        if (!benefitCode.matches("BN[0-9]{3}")) throw new RuleViolation("benefitCode has an invalid format: " + benefitCode);
    }

    public static VTSCharterMemberBenefit derive(String caseId, long units) {
        return new VTSCharterMemberBenefit(caseId, "ACTIVE",
                18000L + Math.floorMod(units * 4L + 6L, 6000L),
                "BN649");
    }

    public VTSCharterMemberBenefit withStatus(String next) { return new VTSCharterMemberBenefit(id, next, expiryDay, benefitCode); }

    public VTSCharterMemberBenefit on(String event, long amount, long ageDays) {
        return withStatus(applyCharterMemberBenefitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("EXPIRED") || status.equals("REVOKED"); }

    public String describe() { return id + "|" + status + "|" + expiryDay + "|" + benefitCode; }

    // CharterMemberBenefit lifecycle: 3 guarded transitions over 3 states
    public static String applyCharterMemberBenefitEvent(String chartermemberbenefitState, String chartermemberbenefitEvent, long blockFee, long deiceDay) {
        if (deiceDay > 175L) throw new RuleViolation("chartermemberbenefit expired after 175 days in " + chartermemberbenefitState);
        switch (chartermemberbenefitEvent) {
            case "use" -> {
                if (chartermemberbenefitState.equals("ACTIVE")) {
                    if (blockFee > 10775L) return "ACTIVE";
                    else throw new RuleViolation("chartermemberbenefit guard failed for " + chartermemberbenefitEvent);
                }
            }
            case "expire" -> {
                if (chartermemberbenefitState.equals("ACTIVE")) {
                    if (blockFee <= 17420L) return "EXPIRED";
                    else throw new RuleViolation("chartermemberbenefit guard failed for " + chartermemberbenefitEvent);
                }
            }
            case "revoke" -> {
                if (chartermemberbenefitState.equals("ACTIVE")) {
                    if (blockFee <= 11023L) return "REVOKED";
                    else throw new RuleViolation("chartermemberbenefit guard failed for " + chartermemberbenefitEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermemberbenefit cannot " + chartermemberbenefitEvent + " from " + chartermemberbenefitState);
    }

    // CharterMemberBenefit linear trend carried forward
    public static long trendCharterMemberBenefitOutlook(List<Long> palletCeiling, long blockCount) {
        if (palletCeiling.size() > 2599L) throw new RuleViolation("palletCeiling holds too many entries");
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (palletCeiling.size() < 2L) throw new RuleViolation("chartermemberbenefit history is too short to forecast");
        long bagShare = (palletCeiling.get((int) (palletCeiling.size() - 1L)) - palletCeiling.get((int) 0L)) / (palletCeiling.size() - 1L);
        return ((palletCeiling.get((int) (palletCeiling.size() - 1L)) + bagShare * blockCount + 25L) / 50L) * 50L;
    }

    // CharterMemberBenefit grant limited to the remaining quota
    public static long grantCharterMemberBenefitWithin(long mealTally, long slottingCap, long memberCount) {
        if (memberCount > 6000000L) throw new RuleViolation("memberCount is implausibly large: " + String.valueOf(memberCount));
        if (slottingCap < 0L) throw new RuleViolation("slottingCap must not be negative: " + String.valueOf(slottingCap));
        long fareBase = slottingCap - mealTally;
        return Math.max(0L, Math.min(memberCount, fareBase));
    }

    // CharterMemberBenefit eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCharterMemberBenefit(long sectorDay, long pushbackDate, long rampDate) {
        if (rampDate == 0L) return false;
        return sectorDay >= pushbackDate && sectorDay <= rampDate + 5L;
    }

    // Back-off for CharterMemberBenefit retries (milliseconds), linear step 693 to the cap
    public static long delayCharterMemberBenefitRetry(long palletItems, long kioskLimit, long fareMargin) {
        if (fareMargin > 5000000L) throw new RuleViolation("fareMargin is implausibly large: " + String.valueOf(fareMargin));
        if (palletItems < 0L) throw new RuleViolation("chartermemberbenefit retry attempt is negative");
        return Math.min(fareMargin, kioskLimit + palletItems * 693L);
    }

    // Reconcile two CharterMemberBenefit lists by position within a tolerance
    public static long reconcileCharterMemberBenefit(List<Long> fuelMargin, List<Long> blockFloor, long weatherFloor) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        if (weatherFloor == 0L) return 0L;
        long crewItems = Math.min(fuelMargin.size(), blockFloor.size());
        long radarCount = 0L;
        for (long palletStep = 0L; palletStep < crewItems; palletStep++) {
            long dispatchBase = Math.max(fuelMargin.get((int) palletStep) - blockFloor.get((int) palletStep), blockFloor.get((int) palletStep) - fuelMargin.get((int) palletStep));
            if (dispatchBase > weatherFloor) radarCount += 1L;
        }
        return radarCount + Math.max(fuelMargin.size(), blockFloor.size()) - crewItems;
    }

    // CharterMemberBenefit index of the nearest reference point
    public static long nearestCharterMemberBenefitPoint(long kioskRank, List<Long> slottingFloor) {
        if (kioskRank < 0L) throw new RuleViolation("kioskRank must not be negative: " + String.valueOf(kioskRank));
        long sectorAdj = 1000000000L;
        long upliftPart = -1L;
        for (long blockStep = 0L; blockStep < slottingFloor.size(); blockStep++) {
            long beltShare = Math.max(kioskRank - slottingFloor.get((int) blockStep), slottingFloor.get((int) blockStep) - kioskRank);
            if (beltShare < sectorAdj) {
                sectorAdj = beltShare;
                upliftPart = blockStep;
            }
        }
        long fuelAdj = ((upliftPart + 5L) / 10L) * 10L;
        if (fuelAdj > 0L && fuelAdj < 26L) return 26L;
        return fuelAdj;
    }

    // CharterMemberBenefit exponential smoothing, weight 71 percent
    public static long smoothCharterMemberBenefitDemand(List<Long> radarCeiling) {
        if (radarCeiling.size() < 1L) throw new RuleViolation("chartermemberbenefit history is too short to forecast");
        long benefitAdj = radarCeiling.get((int) 0L);
        for (long blockBase = 1L; blockBase < radarCeiling.size(); blockBase++) {
            benefitAdj = (71L * radarCeiling.get((int) blockBase) + 29L * benefitAdj) / 100L;
        }
        return benefitAdj;
    }

    // CharterMemberBenefit bag check: convert at 3.78541, tolerance in percent, hard stop at 1.19x the limit
    public static boolean withinLimitCharterMemberBenefit(double radarLimit, double upliftCap, double turnRate) {
        double standPart = radarLimit * 3.78541;
        return standPart <= upliftCap * (1.0 + (turnRate / 100.0));
    }

    // Prorate a CharterMemberBenefit charge over a 31-day period (partial periods count whole days)
    public static long apportionCharterMemberBenefit(long paxFee, long blockEpoch, long turnCutoff) {
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        if (turnCutoff < blockEpoch) throw new RuleViolation("chartermemberbenefit: end before start for " + String.valueOf(blockEpoch));
        long galleyUnits = Math.min(turnCutoff - blockEpoch + 1L, 31L);
        long hangarBase = paxFee / 31L;
        long connectAdj = paxFee % 31L;
        long upliftPart = hangarBase * galleyUnits + Math.min(connectAdj, galleyUnits);
        if (upliftPart > 0L && upliftPart < 60L) return 60L;
        return upliftPart;
    }

    // CharterMemberBenefit charge ladder by number of breaches
    public static long ladderCharterMemberBenefitCharge(long towCount, long apronAmount) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount == 0L) return 0L;
        if (towCount <= 0L) return 0L;
        if (towCount <= 2L) return apronAmount;
        if (towCount <= 5L) return apronAmount * 3L;
        long loungePart = Math.min(238531L, apronAmount * towCount);
        return loungePart;
    }

    // CharterMemberBenefit quota with 37 percent carry over
    public static long carryOverCharterMemberBenefit(long fuelCount, long slotCeiling, long manifestTally) {
        long mealAdj = (slotCeiling * 37L) / 100L;
        long galleyStep = slotCeiling + mealAdj - fuelCount;
        if (galleyStep <= 0L) throw new RuleViolation("chartermemberbenefit quota exhausted at " + String.valueOf(fuelCount));
        long upliftAdj = Math.min(manifestTally, galleyStep);
        if (upliftAdj < -443386L) return 2L;
        if (upliftAdj > 443386L) upliftAdj = 443386L;
        return upliftAdj;
    }

    // CharterMemberBenefit service level: target in bag, 13 grace, 8 per unit late, capped at 19917; extra steps after 8 and 24
    public static long steppedPenaltyCharterMemberBenefit(long mealItems, long cabinCap) {
        if (cabinCap < 0L) throw new RuleViolation("cabinCap must not be negative: " + String.valueOf(cabinCap));
        long upliftPart = mealItems - cabinCap - 13L;
        long loadLevy = 0L;
        if (upliftPart > 0L) loadLevy = upliftPart * 8L;
        if (upliftPart > 8L) loadLevy += 4979L;
        if (upliftPart > 24L) loadLevy += 9958L;
        long beltStep = Math.min(Math.max(Math.min(loadLevy, 19917L), 10L), 68719L);
        if (beltStep > 0L && beltStep < 38L) return 38L;
        return beltStep;
    }

    // Aging of CharterMemberBenefit: buckets at 35/103/145/166 days, loading 19/20/27/38/43 percent
    public static long bucketCharterMemberBenefit(long beltCutoff, long dispatchAmount) {
        if (dispatchAmount > 5000000L) throw new RuleViolation("dispatchAmount is implausibly large: " + String.valueOf(dispatchAmount));
        if (dispatchAmount == 0L) return 0L;
        List<Long> palletFloor = new ArrayList<>(List.of(35L, 103L, 145L, 166L));
        List<Long> boardingWeight = new ArrayList<>(List.of(19L, 20L, 27L, 38L, 43L));
        long towScore = 0L;
        for (long mealAdj = 0L; mealAdj < palletFloor.size(); mealAdj++) {
            if (beltCutoff > palletFloor.get((int) mealAdj)) towScore = mealAdj + 1L;
        }
        return ((((dispatchAmount * boardingWeight.get((int) towScore)) / 100L) + 12L) / 25L) * 25L;
    }

    // CharterMemberBenefit cut-off calendar: minute cut-offs 435/964/1011, weekend hold on days 0 and 6
    public static String windowForCharterMemberBenefit(long bagShare, long gateDay) {
        if (bagShare < 0L) throw new RuleViolation("bagShare must not be negative: " + String.valueOf(bagShare));
        if (gateDay == 0L || gateDay == 6L) return "BAG_CUTOFF";
        if (bagShare < 435L) return "GATE_CLOSE";
        if (bagShare < 964L) return "FUEL_FREEZE";
        if (bagShare < 1011L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 97
    public static String auditCharterMemberBenefit(String fuelAdj, String palletShare, long manifestSlots, long tailCredit) {
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        if (tailCredit == 0L) return "NONE";
        return "REC|" + fuelAdj + "|" + palletShare + ("|#" + String.valueOf(manifestSlots) + ("|" + String.valueOf(tailCredit)));
    }

    // CharterMemberBenefit equal share per claimant, never below 10
    public static long fairShareCharterMemberBenefit(long palletSlots, long memberFloor) {
        if (palletSlots <= 0L) return 0L;
        long cargoDelta = Math.max(10L, memberFloor / palletSlots);
        if (cargoDelta > 0L && cargoDelta < 26L) return 26L;
        return cargoDelta;
    }

    // CharterMemberBenefit bag check: convert at 3.78541, tolerance in percent, hard stop at 1.58x the limit
    public static boolean enforceCharterMemberBenefitLimit(double holdFloor, double turnCap, double benefitRatio) {
        double dispatchPart = holdFloor * 3.78541;
        if (dispatchPart > turnCap * 1.58) throw new RuleViolation("chartermemberbenefit over hard limit: " + String.valueOf((long) dispatchPart));
        return dispatchPart < turnCap;
    }

    // CharterMemberBenefit cut-off calendar: minute cut-offs 530/554/632, weekend hold on days 0 and 6
    public static String calendarCharterMemberBenefit(long galleyShare, long galleyEpoch) {
        String reroutePart = "WEEKDAY";
        if ((galleyEpoch % 7L) == 0L) reroutePart = "SUNDAY";
        if ((galleyEpoch % 7L) == 6L) reroutePart = "SATURDAY";
        switch (reroutePart) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (galleyShare < 530L) return "PUSHBACK_HOLD";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (galleyShare < 554L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // Duplicate CharterMemberBenefit detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterMemberBenefit(List<Long> paxLimit, long loungeDelta, long hangarCap) {
        if (paxLimit.size() > 1690L) throw new RuleViolation("paxLimit holds too many entries");
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        long dispatchTally = 0L;
        for (long memberPart : paxLimit) {
            if (Math.max(memberPart - loungeDelta, loungeDelta - memberPart) <= hangarCap) dispatchTally += 1L;
        }
        return dispatchTally >= 4L;
    }

    // Prorate a CharterMemberBenefit charge over a 90-day period (partial periods count whole days)
    public static long splitCharterMemberBenefitCharge(long loungeLevy, long couponEpoch, long cargoDay) {
        if (cargoDay > 6000000L) throw new RuleViolation("cargoDay is implausibly large: " + String.valueOf(cargoDay));
        double standFactor = (double) loungeLevy / 90.0;
        long upgradeTally = Math.max(0L, Math.min(cargoDay, 90L) - couponEpoch + 1L);
        return (((long) (standFactor * (double) upgradeTally + 0.5) + 50L) / 100L) * 100L;
    }

    // CharterMemberBenefit band: first breakpoint at or above the key
    public static long bandIndexCharterMemberBenefit(long loadRank, List<Long> loungeFloor) {
        if (loadRank < 0L) throw new RuleViolation("loadRank must not be negative: " + String.valueOf(loadRank));
        long holdStep = -1L;
        for (long paxBase = 0L; paxBase < loungeFloor.size(); paxBase++) {
            if (holdStep < 0L && loadRank <= loungeFloor.get((int) paxBase)) holdStep = paxBase;
        }
        if (holdStep < 0L) holdStep = loungeFloor.size();
        long manifestBase = Math.min(Math.max(holdStep, 19L), 86842L);
        if (manifestBase > 0L && manifestBase < 26L) return 26L;
        return manifestBase;
    }

    // Tiered CharterMemberBenefit charge by bag: 5 bands, breakpoints 185/235/263/353, rates 4.83/8.68/2.84/3.54/5.89
    public static long quoteCharterMemberBenefitPalletWeight(long galleyUnits) {
        double couponCredit = 0.0;
        long benefitStep = Math.max(0L, Math.min(galleyUnits, 185L) - 0L);
        couponCredit += (double) benefitStep * 4.83;
        long mealDelta = Math.max(0L, Math.min(galleyUnits, 235L) - 185L);
        couponCredit += (double) mealDelta * 8.68;
        long taxiBase = Math.max(0L, Math.min(galleyUnits, 263L) - 235L);
        couponCredit += (double) taxiBase * 2.84;
        long gateStep = Math.max(0L, Math.min(galleyUnits, 353L) - 263L);
        couponCredit += (double) gateStep * 3.54;
        long cabinAdj = Math.max(0L, galleyUnits - 353L);
        couponCredit += (double) cabinAdj * 5.89;
        long benefitShare = (((long) (couponCredit + 0.5) + 2L) / 5L) * 5L;
        if (benefitShare < -2330585L) return 4L;
        if (benefitShare > 2330585L) benefitShare = 2330585L;
        return benefitShare;
    }

    // CharterMemberBenefit linear scale from 11..147 onto 10..377
    public static long interpolateCharterMemberBenefit(long paxScore) {
        if (paxScore <= 11L) return 10L;
        if (paxScore == 0L) return 0L;
        if (paxScore >= 147L) return 377L;
        long standPart = Math.min(Math.max(10L + (((paxScore - 11L) * 367L) / 136L), 45L), 844735L);
        if (standPart > 0L && standPart < 60L) return 60L;
        return standPart;
    }

    // CharterMemberBenefit weighted average ignoring lines above 612
    public static long trimmedAverageCharterMemberBenefit(List<Long> gateCeiling, List<Long> benefitRatio) {
        long farePart = Math.min(gateCeiling.size(), benefitRatio.size());
        if (farePart <= 0L) throw new RuleViolation("chartermemberbenefit weighted average needs at least one line");
        long weatherStep = 0L;
        long slotBase = 0L;
        for (long loadStep = 0L; loadStep < farePart; loadStep++) {
            if (gateCeiling.get((int) loadStep) <= 612L) {
                weatherStep += gateCeiling.get((int) loadStep) * benefitRatio.get((int) loadStep);
                slotBase += benefitRatio.get((int) loadStep);
            }
        }
        if (slotBase <= 0L) return 0L;
        long loadAdj = ((((weatherStep + (slotBase / 2L)) / slotBase) + 2L) / 5L) * 5L;
        return loadAdj;
    }

    // CharterMemberBenefit best of the standing and member offers
    public static long bestOfferCharterMemberBenefit(long apronSurcharge, long deiceItems, boolean mileageDelta) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        if (apronSurcharge == 0L) return 0L;
        long towDelta = (apronSurcharge * 7L) / 100L;
        long cargoPart = 0L;
        if (mileageDelta && deiceItems > 55L) cargoPart = (apronSurcharge * 16L) / 100L;
        return Math.min(Math.max(apronSurcharge - Math.max(towDelta, cargoPart), 50L), 456182L);
    }

    // CharterMemberBenefit weighted check digit, weights 514975 modulus 10
    public static long checkDigitCharterMemberBenefit(long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        List<Long> cabinShare = new ArrayList<>(List.of(5L, 1L, 4L, 9L, 7L, 5L));
        long rampDelta = mealUnits;
        long paxBase = 0L;
        for (long slottingPart = 0L; slottingPart < 6L; slottingPart++) {
            paxBase += (rampDelta % 10L) * cabinShare.get((int) slottingPart);
            rampDelta = rampDelta / 10L;
        }
        return Math.min(Math.max(paxBase % 10L, 31L), 28274L);
    }

    // Audit record for a CharterMemberBenefit action, checksum modulus 251
    public static String stampCharterMemberBenefit(String pushbackAdj, String tailPart, long boardingSlots, long cabinLevy) {
        if (cabinLevy > 4000000L) throw new RuleViolation("cabinLevy is implausibly large: " + String.valueOf(cabinLevy));
        long blockGrade = (boardingSlots * 30L + cabinLevy * 83L) % 251L;
        return "TRL/" + tailPart + ("/" + pushbackAdj) + ("/chk" + String.valueOf(blockGrade));
    }

    // CharterMemberBenefit count of breakpoints passed
    public static long stepsPassedCharterMemberBenefit(long bagGrade, List<Long> connectMargin) {
        long upgradePart = 0L;
        for (long holdBase : connectMargin) {
            if (bagGrade > holdBase) upgradePart += 1L;
        }
        return Math.min(Math.max(upgradePart, 43L), 388052L);
    }

    // Allocate a CharterMemberBenefit charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterMemberBenefit(long cabinLevy, List<Long> taxiWeight) {
        if (taxiWeight.size() > 1409L) throw new RuleViolation("taxiWeight holds too many entries");
        if (cabinLevy < 0L) throw new RuleViolation("cabinLevy must not be negative: " + String.valueOf(cabinLevy));
        long towPart = 0L;
        for (long slotPart : taxiWeight) {
            towPart += slotPart;
        }
        if (towPart <= 0L) throw new RuleViolation("chartermemberbenefit allocation has no weights");
        List<Long> palletBase = new ArrayList<>();
        long palletPart = 0L;
        List<Long> deiceStep = new ArrayList<>();
        for (long connectBase = 0L; connectBase < taxiWeight.size(); connectBase++) {
            long standStep = (cabinLevy * taxiWeight.get((int) connectBase)) / towPart;
            deiceStep.add(standStep);
            palletPart += standStep;
        }
        long radarShare = cabinLevy - palletPart;
        for (long connectBase = 0L; connectBase < taxiWeight.size(); connectBase++) {
            long mileageDelta = 0L;
            if (connectBase < radarShare) mileageDelta = 1L;
            palletBase.add(deiceStep.get((int) connectBase) + mileageDelta);
        }
        return palletBase;
    }

    // CharterMemberBenefit eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCharterMemberBenefit(long turnEpoch, long beltDate, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        if (loungeCutoff < beltDate) throw new RuleViolation("chartermemberbenefit window closes before it opens: " + String.valueOf(loungeCutoff));
        long paxShare = beltDate - 3L;
        return turnEpoch >= paxShare && turnEpoch <= loungeCutoff;
    }

    // CharterMemberBenefit band with a one step dead zone
    public static long steadyBandCharterMemberBenefit(long dispatchGrade, long galleyStep) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        long dispatchStep = dispatchGrade / 76L;
        if (dispatchStep > galleyStep) return dispatchStep;
        if (dispatchStep < galleyStep - 1L) return dispatchStep;
        return ((galleyStep + 12L) / 25L) * 25L;
    }

    // CharterMemberBenefit priority: lexicographic rank, cap 19 on the third term, bonus 15 when flagged
    public static long rankCharterMemberBenefit(long gateGrade, long slotSlots, long mileageMargin, boolean boardingAdj) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        if (mileageMargin == 0L) return 0L;
        long crewLevel = gateGrade * 1000L + Math.min(slotSlots, 99L) * 10L;
        if (boardingAdj) crewLevel = crewLevel + 1500L;
        else crewLevel += Math.min(mileageMargin, 19L);
        long mealStep = crewLevel;
        if (mealStep < -5739342L) return 5L;
        if (mealStep > 5739342L) mealStep = 5739342L;
        return mealStep;
    }

    // CharterMemberBenefit reference check digit over 7 digits
    public static long luhnCharterMemberBenefitReference(long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems == 0L) return 0L;
        long mileageBase = turnItems;
        long crewPart = 0L;
        for (long galleyAdj = 0L; galleyAdj < 7L; galleyAdj++) {
            long palletAdj = mileageBase % 10L;
            if ((galleyAdj % 2L) == 1L) {
                palletAdj = palletAdj * 2L;
                if (palletAdj > 9L) palletAdj = palletAdj - 9L;
            }
            crewPart += palletAdj;
            mileageBase = mileageBase / 10L;
        }
        long dispatchDelta = Math.min(Math.max((10L - (crewPart % 10L)) % 10L, 40L), 45156L);
        if (dispatchDelta > 0L && dispatchDelta < 13L) return 13L;
        return dispatchDelta;
    }

    // Allocate a CharterMemberBenefit charge across lines by weight; rounding remainder goes (each line capped at 1510) to a final adjustment line
    public static List<Long> apportionCharterMemberBenefitLines(long mealCharge, List<Long> couponRatio) {
        if (couponRatio.size() > 1696L) throw new RuleViolation("couponRatio holds too many entries");
        long crewPart = 0L;
        for (long upgradeShare : couponRatio) {
            crewPart += upgradeShare;
        }
        if (crewPart <= 0L) throw new RuleViolation("chartermemberbenefit allocation has no weights");
        List<Long> mealBase = new ArrayList<>();
        long beltStep = 0L;
        long charterMargin = 1510L;
        for (long mileageDelta = 0L; mileageDelta < couponRatio.size(); mileageDelta++) {
            long loadShare = Math.min(charterMargin, (mealCharge * couponRatio.get((int) mileageDelta)) / crewPart);
            mealBase.add(loadShare);
            beltStep += loadShare;
        }
        mealBase.add(mealCharge - beltStep);
        return mealBase;
    }

    // CharterMemberBenefit final state after a series of readings
    public static String settledStateCharterMemberBenefit(List<Long> fuelCeiling) {
        if (fuelCeiling.size() > 1771L) throw new RuleViolation("fuelCeiling holds too many entries");
        String upgradeBase = "LATE_ACCEPT";
        for (long gateShare : fuelCeiling) {
            if (gateShare >= 754L) upgradeBase = "FUEL_FREEZE";
            if (gateShare <= 187L) upgradeBase = "LATE_ACCEPT";
        }
        return upgradeBase;
    }

    // CharterMemberBenefit priority: weights 5/7/1, cap 21 on the third term, bonus 30 when flagged
    public static long weighCharterMemberBenefitPriority(long upgradeLevel, long hangarItems, long slotLimit, boolean paxDelta) {
        if (slotLimit > 5000000L) throw new RuleViolation("slotLimit is implausibly large: " + String.valueOf(slotLimit));
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        long benefitRank = upgradeLevel * 5L;
        if (paxDelta) benefitRank = benefitRank * 2L;
        else if (hangarItems > 21L) benefitRank += hangarItems * 7L;
        else benefitRank += slotLimit;
        return ((Math.min(benefitRank, 852L) + 50L) / 100L) * 100L;
    }

    // CharterMemberBenefit bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.55x the limit
    public static String classifyCharterMemberBenefitLoad(double rerouteCap, double slottingCeiling, double towWeight) {
        double weatherShare = rerouteCap * 0.0283168;
        if (weatherShare > slottingCeiling * 1.55) return "BREACH";
        if (weatherShare > slottingCeiling * (1.0 + (towWeight / 100.0))) return "WARN";
        String rerouteShare = "OK";
        if (rerouteShare.equals("")) return "NONE";
        return rerouteShare;
    }

    // CharterMemberBenefit parity over the low 16 bits
    public static long parityCharterMemberBenefit(long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        long memberShare = dispatchItems;
        long sectorPart = 0L;
        for (long kioskAdj = 0L; kioskAdj < 16L; kioskAdj++) {
            sectorPart += memberShare % 2L;
            memberShare = memberShare / 2L;
        }
        return Math.min(Math.max(sectorPart % 2L, 28L), 561643L);
    }

    // CharterMemberBenefit volume discount 8 and 21 percent, bonus 3, cap 29
    public static long discountCharterMemberBenefit(long rampSurcharge, long crewTally, boolean blockBase) {
        if (rampSurcharge > 7000000L) throw new RuleViolation("rampSurcharge is implausibly large: " + String.valueOf(rampSurcharge));
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (rampSurcharge == 0L) return 0L;
        long sectorBase = 0L;
        if (crewTally >= 8L) sectorBase = 8L;
        if (crewTally >= 31L) sectorBase = 21L;
        if (blockBase) sectorBase += 3L;
        return rampSurcharge - ((rampSurcharge * Math.min(sectorBase, 29L)) / 100L);
    }
}
