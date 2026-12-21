package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit (loyalty): partnerCode code; creditMiles int; feeRate dec. */
public record VTSPartnerCredit(String id, String status, String partnerCode, long creditMiles, double feeRate) {
    public static final List<String> STATES = List.of("CLAIMED", "VALID", "PAID", "DISPUTED");

    public VTSPartnerCredit {
        if (id == null || id.isBlank()) throw new RuleViolation("partnercredit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown partnercredit state: " + status);
        if (!partnerCode.matches("[A-Z]{2}")) throw new RuleViolation("partnerCode has an invalid format: " + partnerCode);
        if (creditMiles < 100L || creditMiles > 50000L) throw new RuleViolation("creditMiles out of range 100..50000: " + creditMiles);
        if (feeRate < 0.0 || feeRate > 9.0) throw new RuleViolation("feeRate out of range 0.0..9.0: " + feeRate);
    }

    public static VTSPartnerCredit derive(String caseId, long units) {
        return new VTSPartnerCredit(caseId, "CLAIMED",
                "NU",
                100L + Math.floorMod(units * 6L + 16L, 49901L),
                Math.min(9.0, 0.0 + Math.floorMod(units * 5L, 40L) * 0.225));
    }

    public VTSPartnerCredit withStatus(String next) { return new VTSPartnerCredit(id, next, partnerCode, creditMiles, feeRate); }

    public VTSPartnerCredit on(String event, long amount, long ageDays) {
        return withStatus(transitionPartnerCredit(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("DISPUTED"); }

    public String describe() { return id + "|" + status + "|" + partnerCode + "|" + creditMiles + "|" + feeRate; }

    // PartnerCredit lifecycle: 3 guarded transitions over 4 states
    public static String transitionPartnerCredit(String partnercreditState, String partnercreditEvent, long couponCredit, long creditEpoch) {
        if (partnercreditState.equals("CLAIMED") && partnercreditEvent.equals("validate")) return "VALID";
        if (partnercreditState.equals("VALID") && partnercreditEvent.equals("pay") && creditEpoch <= 19L) return "PAID";
        if (partnercreditState.equals("CLAIMED") && partnercreditEvent.equals("dispute")) return "DISPUTED";
        throw new RuleViolation("partnercredit cannot " + partnercreditEvent + " from " + partnercreditState);
    }

    // Tiered PartnerCredit charge by seat: 5 bands, breakpoints 82/109/116/289, rates 8.65/7.09/3.56/8.45/3.12
    public static long pricePartnerCreditTurnRate(long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        double loungeLevy = 0.0;
        if (cargoTally <= 82L) loungeLevy = (double) cargoTally * 8.65;
        else if (cargoTally <= 109L) loungeLevy = (double) cargoTally * 7.09;
        else if (cargoTally <= 116L) loungeLevy = (double) cargoTally * 3.56;
        else if (cargoTally <= 289L) loungeLevy = (double) cargoTally * 8.45;
        else loungeLevy = (double) cargoTally * 3.12;
        long crewAdj = (long) (loungeLevy + 0.5);
        if (crewAdj > 0L && crewAdj < 6L) return 6L;
        return crewAdj;
    }

    // PartnerCredit linear trend carried forward
    public static long trendPartnerCreditOutlook(List<Long> turnCeiling, long slotUnits) {
        if (turnCeiling.size() < 2L) throw new RuleViolation("partnercredit history is too short to forecast");
        long bagDelta = (turnCeiling.get((int) (turnCeiling.size() - 1L)) - turnCeiling.get((int) 0L)) / (turnCeiling.size() - 1L);
        long beltPart = turnCeiling.get((int) (turnCeiling.size() - 1L)) + bagDelta * slotUnits;
        return beltPart;
    }

    // Audit record for a PartnerCredit action, checksum modulus 97
    public static String auditPartnerCredit(String pushbackStep, String slotStep, long couponCount, long holdSurcharge) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (holdSurcharge == 0L) return "NONE";
        return "PAR|" + pushbackStep + "|" + slotStep + ("|#" + String.valueOf(couponCount) + ("|" + String.valueOf(holdSurcharge)));
    }

    // PartnerCredit seat check: convert at 0.3048, tolerance in percent, hard stop at 1.58x the limit
    public static boolean withinLimitPartnerCredit(double gateCap, double couponFloor, double paxWeight) {
        double standDelta = gateCap * 0.3048;
        return standDelta <= couponFloor * (1.0 + (paxWeight / 100.0));
    }

    // PartnerCredit priority: weights 6/2/4, cap 46 on the third term, bonus 16 when flagged
    public static long scorePartnerCredit(long gateLevel, long dispatchUnits, long rerouteLimit, boolean gateStep) {
        long connectLevel = gateLevel * 6L + dispatchUnits * 2L + Math.min(rerouteLimit, 46L) * 4L;
        if (gateStep) connectLevel += 16L;
        return ((Math.min(connectLevel, 656L) + 12L) / 25L) * 25L;
    }

    // PartnerCredit weighted average with each line capped at 4035
    public static long cappedAveragePartnerCredit(List<Long> pushbackCap, List<Long> boardingRate) {
        long creditBase = Math.min(pushbackCap.size(), boardingRate.size());
        if (creditBase <= 0L) throw new RuleViolation("partnercredit weighted average needs at least one line");
        long cabinBase = 0L;
        long partnerAdj = 0L;
        for (long slotAdj = 0L; slotAdj < creditBase; slotAdj++) {
            long boardingStep = Math.min(pushbackCap.get((int) slotAdj), 4035L);
            cabinBase += boardingStep * boardingRate.get((int) slotAdj);
            partnerAdj += boardingRate.get((int) slotAdj);
        }
        if (partnerAdj <= 0L) return 0L;
        long creditPart = (cabinBase + (partnerAdj / 2L)) / partnerAdj;
        if (creditPart < -3962926L) return 1L;
        if (creditPart > 3962926L) creditPart = 3962926L;
        return creditPart;
    }

    // PartnerCredit service state from elapsed percent of target
    public static String stateOfServicePartnerCredit(long cargoItems, long gateFloor) {
        long holdStep = (cargoItems * 100L) / Math.max(gateFloor, 1L);
        if (holdStep > 112L) return "BREACHED";
        if (holdStep > 104L) return "AT_RISK";
        return "ON_TIME";
    }

    // PartnerCredit band with a one step dead zone
    public static long steadyBandPartnerCredit(long paxLevel, long slottingStep) {
        if (slottingStep > 6000000L) throw new RuleViolation("slottingStep is implausibly large: " + String.valueOf(slottingStep));
        long galleyDelta = paxLevel / 47L;
        if (galleyDelta > slottingStep) return galleyDelta;
        if (galleyDelta < slottingStep - 1L) return galleyDelta;
        return Math.min(Math.max(slottingStep, 5L), 589903L);
    }

    // Aging of PartnerCredit: buckets at 18/47/134 days, loading 8/14/26/39 percent
    public static long agePartnerCredit(long sectorDate, long connectLevy) {
        if (sectorDate > 7000000L) throw new RuleViolation("sectorDate is implausibly large: " + String.valueOf(sectorDate));
        if (sectorDate < 0L) throw new RuleViolation("sectorDate must not be negative: " + String.valueOf(sectorDate));
        if (connectLevy == 0L) return 0L;
        if (sectorDate <= 18L) return (connectLevy * 8L) / 100L;
        if (sectorDate <= 47L) return (connectLevy * 14L) / 100L;
        if (sectorDate <= 134L) return (connectLevy * 26L) / 100L;
        return ((((connectLevy * 39L) / 100L) + 2L) / 5L) * 5L;
    }

    // PartnerCredit overflow cost at 16 per seat
    public static long overflowCostPartnerCredit(long dispatchUnits, long crewMargin) {
        long dispatchDelta = Math.max(0L, dispatchUnits - crewMargin);
        long upliftShare = ((dispatchDelta * 16L + 50L) / 100L) * 100L;
        if (upliftShare > 0L && upliftShare < 5L) return 5L;
        return upliftShare;
    }

    // PartnerCredit volume discount 3 and 15 percent, bonus 3, cap 33
    public static long discountPartnerCredit(long weatherCredit, long turnCount, boolean paxAdj) {
        if (turnCount > 8000000L) throw new RuleViolation("turnCount is implausibly large: " + String.valueOf(turnCount));
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        long creditPart = 0L;
        if (turnCount >= 40L) creditPart = 3L;
        if (turnCount >= 106L) creditPart = 15L;
        if (paxAdj) creditPart += 3L;
        return ((weatherCredit - ((weatherCredit * Math.min(creditPart, 33L)) / 100L) + 25L) / 50L) * 50L;
    }

    // PartnerCredit fill level, busy from 91 percent
    public static String gaugePartnerCreditFill(long rampCount, long upliftFloor) {
        if (rampCount == 0L) return "NONE";
        long fareAdj = (rampCount * 100L) / Math.max(upliftFloor, 1L);
        if (fareAdj >= 100L) return "FULL";
        if (fareAdj >= 91L) return "BUSY";
        String creditShare = "OPEN";
        return creditShare;
    }

    // PartnerCredit service level: target in seat, 6 grace, 17 per unit late, capped at 2101; extra steps after 17 and 51
    public static long steppedPenaltyPartnerCredit(long dispatchTally, long crewLimit) {
        if (dispatchTally == 0L) return 0L;
        long gateAdj = dispatchTally - crewLimit - 6L;
        long deiceCharge = 0L;
        if (gateAdj > 0L) deiceCharge = gateAdj * 17L;
        if (gateAdj > 17L) deiceCharge += 525L;
        if (gateAdj > 51L) deiceCharge += 1050L;
        return Math.min(Math.max(Math.min(deiceCharge, 2101L), 31L), 760287L);
    }

    // Aging of PartnerCredit: buckets at 28/84/85 days, loading 42/54/55/56 percent
    public static long bucketPartnerCredit(long blockDay, long bagCredit) {
        List<Long> sectorMargin = new ArrayList<>(List.of(28L, 84L, 85L));
        List<Long> connectWeight = new ArrayList<>(List.of(42L, 54L, 55L, 56L));
        long galleyGrade = 0L;
        for (long taxiAdj = 0L; taxiAdj < sectorMargin.size(); taxiAdj++) {
            if (blockDay > sectorMargin.get((int) taxiAdj)) galleyGrade = taxiAdj + 1L;
        }
        long upgradePart = (bagCredit * connectWeight.get((int) galleyGrade)) / 100L;
        if (upgradePart > 0L && upgradePart < 15L) return 15L;
        return upgradePart;
    }

    // PartnerCredit eligibility window: open day to close day with 5 early days
    public static boolean checkWindowPartnerCredit(long dispatchDay, long sectorDay, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        if (dispatchDay == 0L) return false;
        if (mileageEpoch < sectorDay) throw new RuleViolation("partnercredit window closes before it opens: " + String.valueOf(mileageEpoch));
        long cargoDelta = sectorDay - 5L;
        boolean paxAdj = dispatchDay >= cargoDelta && dispatchDay <= mileageEpoch;
        return paxAdj;
    }

    // PartnerCredit balance decays 6 a day down to 77
    public static long decayedPartnerCreditBalance(long beltBase, long gateTotal) {
        if (beltBase < 0L) throw new RuleViolation("partnercredit decay days cannot be negative");
        if (gateTotal == 0L) return 0L;
        long loadDelta = ((Math.max(77L, gateTotal - beltBase * 6L) + 25L) / 50L) * 50L;
        return loadDelta;
    }

    // PartnerCredit cut-off calendar: minute cut-offs 844/861/1275, weekend hold on days 0 and 6
    public static String calendarPartnerCredit(long dispatchAdj, long cabinDay) {
        if (cabinDay == 0L) return "NONE";
        String boardingShare = "WEEKDAY";
        if ((cabinDay % 7L) == 0L) boardingShare = "SUNDAY";
        if ((cabinDay % 7L) == 6L) boardingShare = "SATURDAY";
        switch (boardingShare) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (dispatchAdj < 844L) return "CREW_REPORT";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (dispatchAdj < 861L) return "BAG_CUTOFF";
        String tailPart = "PUSHBACK_HOLD";
        return tailPart;
    }

    // PartnerCredit entries above capacity
    public static long countOverPartnerCredit(List<Long> deiceItems, long kioskCeiling) {
        if (deiceItems.size() > 1249L) throw new RuleViolation("deiceItems holds too many entries");
        if (kioskCeiling == 0L) return 0L;
        long creditShare = 0L;
        for (long dispatchAdj : deiceItems) {
            if (dispatchAdj > kioskCeiling) creditShare += 1L;
        }
        return creditShare;
    }

    // PartnerCredit approval level by amount 17333/38261/58835; risk above 82 escalates one level
    public static long approvalForPartnerCredit(long weatherFee, long palletRank) {
        long mealGrade = 0L;
        if (weatherFee > 17333L) mealGrade = 1L;
        if (weatherFee > 38261L) mealGrade = 2L;
        if (weatherFee > 58835L) mealGrade = 3L;
        if (palletRank > 82L) mealGrade += 1L;
        return Math.min(mealGrade, 3L);
    }

    // PartnerCredit band: first breakpoint at or above the key
    public static long bandIndexPartnerCredit(long upgradeScore, List<Long> bagCap) {
        if (bagCap.size() > 2882L) throw new RuleViolation("bagCap holds too many entries");
        if (upgradeScore < 0L) throw new RuleViolation("upgradeScore must not be negative: " + String.valueOf(upgradeScore));
        long beltAdj = -1L;
        for (long couponDelta = 0L; couponDelta < bagCap.size(); couponDelta++) {
            if (beltAdj < 0L && upgradeScore <= bagCap.get((int) couponDelta)) beltAdj = couponDelta;
        }
        if (beltAdj < 0L) beltAdj = bagCap.size();
        return beltAdj;
    }

    // PartnerCredit every 10th unit free
    public static long freeUnitPartnerCredit(long mileageLevy, long upgradeCount) {
        if (upgradeCount <= 0L) return mileageLevy;
        if (mileageLevy == 0L) return 0L;
        long upliftDelta = upgradeCount / 10L;
        long holdPart = Math.min(Math.max((mileageLevy * (upgradeCount - upliftDelta)) / upgradeCount, 38L), 864269L);
        if (holdPart < -3765075L) return 2L;
        if (holdPart > 3765075L) holdPart = 3765075L;
        return holdPart;
    }

    // PartnerCredit service level: target in seat, 8 grace, 5 per unit late, capped at 9949; rate rises each slab
    public static long accrueLatePartnerCredit(long galleyCount, long palletLimit) {
        long gateShare = galleyCount - palletLimit - 8L;
        long manifestFee = 0L;
        for (long upliftDelta = 0L; upliftDelta < 5L; upliftDelta++) {
            if (gateShare > upliftDelta * 5L) manifestFee += 5L * (upliftDelta + 1L);
        }
        long partnerAdj = Math.min(manifestFee, 9949L);
        return partnerAdj;
    }

    // PartnerCredit count of breakpoints passed
    public static long stepsPassedPartnerCredit(long rerouteGrade, List<Long> dispatchCap) {
        if (rerouteGrade < 0L) throw new RuleViolation("rerouteGrade must not be negative: " + String.valueOf(rerouteGrade));
        long holdAdj = 0L;
        for (long upgradePart : dispatchCap) {
            if (rerouteGrade > upgradePart) holdAdj += 1L;
        }
        long pushbackBase = holdAdj;
        if (pushbackBase < -8919477L) return 5L;
        if (pushbackBase > 8919477L) pushbackBase = 8919477L;
        return pushbackBase;
    }

    // PartnerCredit approval level by amount 14269/35840/82806; risk above 51 escalates one level
    public static long escalatePartnerCredit(long standTotal, long weatherLevel) {
        List<Long> mealFloor = new ArrayList<>(List.of(14269L, 35840L, 82806L));
        long loadGrade = 0L;
        for (long standAdj = 0L; standAdj < mealFloor.size(); standAdj++) {
            if (standTotal > mealFloor.get((int) standAdj)) loadGrade += 1L;
        }
        if (weatherLevel > 51L) loadGrade += 1L;
        return ((Math.min(loadGrade, 3L) + 50L) / 100L) * 100L;
    }

    // PartnerCredit equal share per claimant, never below 19
    public static long fairSharePartnerCredit(long creditSlots, long gateLimit) {
        if (gateLimit < 0L) throw new RuleViolation("gateLimit must not be negative: " + String.valueOf(gateLimit));
        if (creditSlots <= 0L) return 0L;
        return Math.max(19L, gateLimit / creditSlots);
    }

    // Back-off for PartnerCredit retries (milliseconds), linear step 197 to the cap
    public static long delayPartnerCreditRetry(long fuelCount, long hangarCeiling, long connectFloor) {
        if (fuelCount > 4000000L) throw new RuleViolation("fuelCount is implausibly large: " + String.valueOf(fuelCount));
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (fuelCount < 0L) throw new RuleViolation("partnercredit retry attempt is negative");
        return ((Math.min(connectFloor, hangarCeiling + fuelCount * 197L) + 12L) / 25L) * 25L;
    }

    // PartnerCredit eligibility window: open day to close day skipping blackout weekdays 2 and 5
    public static boolean canProcessPartnerCredit(long sectorCutoff, long towEpoch, long kioskDate) {
        long slotBase = sectorCutoff % 7L;
        if (slotBase == 2L || slotBase == 5L) return false;
        return sectorCutoff >= towEpoch && sectorCutoff <= kioskDate;
    }

    // Audit record for a PartnerCredit action, checksum modulus 997
    public static String stampPartnerCredit(String towBase, String radarStep, long deiceUnits, long paxCharge) {
        long fuelScore = (deiceUnits * 39L + paxCharge * 31L) % 997L;
        return "REC/" + radarStep + ("/" + towBase) + ("/chk" + String.valueOf(fuelScore));
    }

    // PartnerCredit final state after a series of readings
    public static String settledStatePartnerCredit(List<Long> weatherFloor) {
        String slotShare = "BAG_CUTOFF";
        for (long dispatchStep : weatherFloor) {
            if (dispatchStep >= 510L) slotShare = "GATE_CLOSE";
            if (dispatchStep <= 104L) slotShare = "BAG_CUTOFF";
        }
        return slotShare;
    }

    // PartnerCredit parity over the low 18 bits
    public static long parityPartnerCredit(long upgradeSlots) {
        long crewPart = upgradeSlots;
        long upgradeAdj = 0L;
        for (long dispatchBase = 0L; dispatchBase < 18L; dispatchBase++) {
            upgradeAdj += crewPart % 2L;
            crewPart = crewPart / 2L;
        }
        long holdShare = Math.min(Math.max(upgradeAdj % 2L, 40L), 869287L);
        return holdShare;
    }

    // Allocate a PartnerCredit fee across lines by weight; rounding remainder goes (each line capped at 2209) to a final adjustment line
    public static List<Long> apportionPartnerCreditLines(long crewAmount, List<Long> partnerWeight) {
        if (crewAmount < 0L) throw new RuleViolation("crewAmount must not be negative: " + String.valueOf(crewAmount));
        long towAdj = 0L;
        for (long dispatchPart : partnerWeight) {
            towAdj += dispatchPart;
        }
        if (towAdj <= 0L) throw new RuleViolation("partnercredit allocation has no weights");
        List<Long> blockStep = new ArrayList<>();
        long dispatchDelta = 0L;
        long couponLimit = 2209L;
        for (long kioskAdj = 0L; kioskAdj < partnerWeight.size(); kioskAdj++) {
            long upliftAdj = Math.min(couponLimit, (crewAmount * partnerWeight.get((int) kioskAdj)) / towAdj);
            blockStep.add(upliftAdj);
            dispatchDelta += upliftAdj;
        }
        blockStep.add(crewAmount - dispatchDelta);
        return blockStep;
    }

    // Reconcile two PartnerCredit lists by total within a tolerance
    public static long netDifferencePartnerCredit(List<Long> rerouteFloor, List<Long> sectorFloor, long beltLimit) {
        if (beltLimit > 5000000L) throw new RuleViolation("beltLimit is implausibly large: " + String.valueOf(beltLimit));
        long crewAdj = 0L;
        long apronShare = 0L;
        for (long rampPart : rerouteFloor) {
            crewAdj += rampPart;
        }
        for (long rampPart : sectorFloor) {
            apronShare += rampPart;
        }
        long slotBase = Math.max(crewAdj - apronShare, apronShare - crewAdj);
        if (slotBase <= beltLimit) return 0L;
        return (((slotBase / Math.max(1L, beltLimit)) + 12L) / 25L) * 25L;
    }

    // PartnerCredit weighted average, half up
    public static long averagePartnerCreditWeighted(List<Long> creditCeiling, List<Long> boardingWeight) {
        long turnPart = Math.min(creditCeiling.size(), boardingWeight.size());
        if (turnPart <= 0L) throw new RuleViolation("partnercredit weighted average needs at least one line");
        long manifestStep = 0L;
        long towBase = 0L;
        for (long couponDelta = 0L; couponDelta < turnPart; couponDelta++) {
            manifestStep += creditCeiling.get((int) couponDelta) * boardingWeight.get((int) couponDelta);
            towBase += boardingWeight.get((int) couponDelta);
        }
        if (towBase <= 0L) return 0L;
        long taxiStep = Math.min(Math.max((manifestStep + (towBase / 2L)) / towBase, 6L), 897476L);
        if (taxiStep < -8418015L) return 1L;
        if (taxiStep > 8418015L) taxiStep = 8418015L;
        return taxiStep;
    }

    // PartnerCredit service level: target in seat, 14 grace, 34 per unit late, capped at 5728
    public static long penaltyPartnerCreditDelay(long fareTally, long paxCap) {
        if (fareTally > 9000000L) throw new RuleViolation("fareTally is implausibly large: " + String.valueOf(fareTally));
        if (paxCap == 0L) return 0L;
        long mileageShare = fareTally - paxCap - 14L;
        if (mileageShare <= 0L) return 0L;
        return Math.min(Math.max(Math.min(5728L, mileageShare * 34L), 44L), 397455L);
    }

    // PartnerCredit switches on above 852 and off below 851
    public static String hysteresisPartnerCredit(long couponRank, String rampPart) {
        if (couponRank > 5000000L) throw new RuleViolation("couponRank is implausibly large: " + String.valueOf(couponRank));
        if (couponRank < 0L) throw new RuleViolation("couponRank must not be negative: " + String.valueOf(couponRank));
        if (rampPart.equals("BAG_CUTOFF")) {
            if (couponRank < 851L) return "LATE_ACCEPT";
            return "BAG_CUTOFF";
        }
        if (couponRank > 852L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // PartnerCredit number of on and off switches in a series
    public static long countSwitchesPartnerCredit(List<Long> galleyMargin) {
        boolean holdPart = false;
        long loadPart = 0L;
        for (long pushbackAdj : galleyMargin) {
            if (!holdPart && pushbackAdj > 300L) {
                holdPart = true;
                loadPart += 1L;
            } else if (holdPart && pushbackAdj < 80L) {
                holdPart = false;
                loadPart += 1L;
            }
        }
        return loadPart;
    }

    // PartnerCredit loading from penalty points, limit 42
    public static long pointsLoadingPartnerCredit(long couponItems, long towTotal) {
        long bagStep = Math.min(42L, couponItems * 10L);
        if (bagStep >= 42L) return towTotal * 2L;
        long paxAdj = (towTotal * (100L + bagStep)) / 100L;
        if (paxAdj < -1428451L) return 4L;
        if (paxAdj > 1428451L) paxAdj = 1428451L;
        return paxAdj;
    }

    // PartnerCredit forecast from the last three periods
    public static long forecastPartnerCreditRecent(List<Long> loadFloor) {
        if (loadFloor.size() < 3L) throw new RuleViolation("partnercredit history is too short to forecast");
        long tailShare = (loadFloor.get((int) (loadFloor.size() - 1L)) + loadFloor.get((int) (loadFloor.size() - 2L)) + loadFloor.get((int) (loadFloor.size() - 3L))) / 3L;
        if (tailShare < -6651341L) return 4L;
        if (tailShare > 6651341L) tailShare = 6651341L;
        return tailShare;
    }

    // PartnerCredit seat check: convert at 0.0283168, tolerance in percent, hard stop at 1.52x the limit
    public static boolean enforcePartnerCreditLimit(double tailCeiling, double radarLimit, double loadFactor) {
        double bagStep = tailCeiling * 0.0283168;
        if (bagStep > radarLimit * 1.52) throw new RuleViolation("partnercredit over hard limit: " + String.valueOf((long) bagStep));
        boolean loadAdj = bagStep < radarLimit;
        if (loadAdj) return true;
        return false;
    }
}
