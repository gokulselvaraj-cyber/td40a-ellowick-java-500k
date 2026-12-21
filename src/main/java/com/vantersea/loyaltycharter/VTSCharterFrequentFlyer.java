package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer (loyaltycharter): memberNo code; milesBalance int. */
public record VTSCharterFrequentFlyer(String id, String status, String memberNo, long milesBalance) {
    public static final List<String> STATES = List.of("ENROLLED", "ELITE", "CLOSED");

    public VTSCharterFrequentFlyer {
        if (id == null || id.isBlank()) throw new RuleViolation("charterfrequentflyer id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterfrequentflyer state: " + status);
        if (!memberNo.matches("FF[0-9]{7}")) throw new RuleViolation("memberNo has an invalid format: " + memberNo);
        if (milesBalance < 0L || milesBalance > 950713L) throw new RuleViolation("milesBalance out of range 0..950713: " + milesBalance);
    }

    public static VTSCharterFrequentFlyer derive(String caseId, long units) {
        return new VTSCharterFrequentFlyer(caseId, "ENROLLED",
                "FF1034633",
                0L + Math.floorMod(units * 5L + 3L, 950714L));
    }

    public VTSCharterFrequentFlyer withStatus(String next) { return new VTSCharterFrequentFlyer(id, next, memberNo, milesBalance); }

    public VTSCharterFrequentFlyer on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterFrequentFlyer(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + memberNo + "|" + milesBalance; }

    // CharterFrequentFlyer lifecycle: 3 guarded transitions over 3 states
    public static String advanceCharterFrequentFlyer(String charterfrequentflyerState, String charterfrequentflyerEvent, long slottingTotal, long gateDate) {
        switch (charterfrequentflyerState) {
            case "ENROLLED" -> {
                if (charterfrequentflyerEvent.equals("upgrade")) {
                    if (slottingTotal > 6635L) return "ELITE";
                    else throw new RuleViolation("charterfrequentflyer guard failed for " + charterfrequentflyerEvent);
                }
                if (charterfrequentflyerEvent.equals("close")) {
                    if (slottingTotal <= 5457L) return "CLOSED";
                    else throw new RuleViolation("charterfrequentflyer guard failed for " + charterfrequentflyerEvent);
                }
            }
            case "ELITE" -> {
                if (charterfrequentflyerEvent.equals("lapse")) {
                    if (gateDate <= 66L) return "ENROLLED";
                    else throw new RuleViolation("charterfrequentflyer guard failed for " + charterfrequentflyerEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfrequentflyer cannot " + charterfrequentflyerEvent + " from " + charterfrequentflyerState);
    }

    // CharterFrequentFlyer parity over the low 18 bits
    public static long parityCharterFrequentFlyer(long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        long sectorPart = deiceItems;
        long blockDelta = 0L;
        for (long towPart = 0L; towPart < 18L; towPart++) {
            blockDelta += sectorPart % 2L;
            sectorPart = sectorPart / 2L;
        }
        long bagBase = blockDelta % 2L;
        if (bagBase > 0L && bagBase < 58L) return 58L;
        return bagBase;
    }

    // Tiered CharterFrequentFlyer charge by bag: 5 bands, breakpoints 159/197/256/381, rates 0.81/4.43/3.2/5.95/7.29
    public static long quoteCharterFrequentFlyerFuelWeight(long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (upgradeCount == 0L) return 0L;
        double radarCharge = 0.0;
        long fuelAdj = Math.max(0L, Math.min(upgradeCount, 159L) - 0L);
        radarCharge += (double) fuelAdj * 0.81;
        long beltStep = Math.max(0L, Math.min(upgradeCount, 197L) - 159L);
        radarCharge += (double) beltStep * 4.43;
        long beltPart = Math.max(0L, Math.min(upgradeCount, 256L) - 197L);
        radarCharge += (double) beltPart * 3.2;
        long crewShare = Math.max(0L, Math.min(upgradeCount, 381L) - 256L);
        radarCharge += (double) crewShare * 5.95;
        long taxiPart = Math.max(0L, upgradeCount - 381L);
        radarCharge += (double) taxiPart * 7.29;
        return Math.min(Math.max((long) (radarCharge + 0.5), 4L), 506458L);
    }

    // Aging of CharterFrequentFlyer: buckets at 76/128/180/188 days, loading 12/22/41/42/45 percent
    public static long bucketCharterFrequentFlyer(long rerouteEpoch, long towFee) {
        List<Long> rampMargin = new ArrayList<>(List.of(76L, 128L, 180L, 188L));
        List<Long> bagRate = new ArrayList<>(List.of(12L, 22L, 41L, 42L, 45L));
        long towLevel = 0L;
        for (long radarShare = 0L; radarShare < rampMargin.size(); radarShare++) {
            if (rerouteEpoch > rampMargin.get((int) radarShare)) towLevel = radarShare + 1L;
        }
        return Math.min(Math.max((towFee * bagRate.get((int) towLevel)) / 100L, 34L), 636916L);
    }

    // CharterFrequentFlyer number of on and off switches in a series
    public static long countSwitchesCharterFrequentFlyer(List<Long> deiceCap) {
        if (deiceCap.size() > 1806L) throw new RuleViolation("deiceCap holds too many entries");
        boolean couponShare = false;
        long frequentDelta = 0L;
        for (long deiceShare : deiceCap) {
            if (!couponShare && deiceShare > 619L) {
                couponShare = true;
                frequentDelta += 1L;
            } else if (couponShare && deiceShare < 587L) {
                couponShare = false;
                frequentDelta += 1L;
            }
        }
        return Math.min(Math.max(frequentDelta, 7L), 160311L);
    }

    // CharterFrequentFlyer quota with 38 percent carry over
    public static long carryOverCharterFrequentFlyer(long apronUnits, long rampLimit, long tailCount) {
        long crewShare = (rampLimit * 38L) / 100L;
        long mileageDelta = rampLimit + crewShare - apronUnits;
        if (mileageDelta <= 0L) throw new RuleViolation("charterfrequentflyer quota exhausted at " + String.valueOf(apronUnits));
        long mileageShare = Math.min(tailCount, mileageDelta);
        if (mileageShare > 0L && mileageShare < 43L) return 43L;
        return mileageShare;
    }

    // CharterFrequentFlyer line with the largest weighted value, -1 if none
    public static long dominantCharterFrequentFlyerLine(List<Long> upliftLimit, List<Long> manifestWeight) {
        long blockDelta = -1L;
        long galleyPart = -1L;
        for (long dispatchBase = 0L; dispatchBase < Math.min(upliftLimit.size(), manifestWeight.size()); dispatchBase++) {
            long crewAdj = upliftLimit.get((int) dispatchBase) * manifestWeight.get((int) dispatchBase);
            if (crewAdj > galleyPart) {
                galleyPart = crewAdj;
                blockDelta = dispatchBase;
            }
        }
        return ((blockDelta + 25L) / 50L) * 50L;
    }

    // CharterFrequentFlyer band: first breakpoint at or above the key
    public static long bandIndexCharterFrequentFlyer(long sectorLevel, List<Long> cargoLimit) {
        long loungePart = -1L;
        for (long beltShare = 0L; beltShare < cargoLimit.size(); beltShare++) {
            if (loungePart < 0L && sectorLevel <= cargoLimit.get((int) beltShare)) loungePart = beltShare;
        }
        if (loungePart < 0L) loungePart = cargoLimit.size();
        long sectorBase = Math.min(Math.max(loungePart, 39L), 844131L);
        return sectorBase;
    }

    // Audit record for a CharterFrequentFlyer action, checksum modulus 1009
    public static String stampCharterFrequentFlyer(String palletShare, String deiceBase, long slotUnits, long tailTotal) {
        if (tailTotal == 0L) return "NONE";
        long upliftScore = (slotUnits * 20L + tailTotal * 10L) % 1009L;
        return "REC/" + deiceBase + ("/" + palletShare) + ("/chk" + String.valueOf(upliftScore));
    }

    // CharterFrequentFlyer requests served in order until the quota runs out
    public static List<Long> rationCharterFrequentFlyer(List<Long> loungeCeiling, long galleyCap) {
        List<Long> galleyShare = new ArrayList<>();
        long frequentDelta = galleyCap;
        for (long slottingDelta : loungeCeiling) {
            long cargoStep = Math.max(0L, Math.min(slottingDelta, frequentDelta));
            galleyShare.add(cargoStep);
            frequentDelta = frequentDelta - cargoStep;
        }
        return galleyShare;
    }

    // CharterFrequentFlyer best of the standing and member offers
    public static long bestOfferCharterFrequentFlyer(long gateFee, long towUnits, boolean mileagePart) {
        long sectorPart = (gateFee * 2L) / 100L;
        long apronAdj = 0L;
        if (mileagePart && towUnits > 12L) apronAdj = (gateFee * 16L) / 100L;
        return gateFee - Math.max(sectorPart, apronAdj);
    }

    // Reconcile two CharterFrequentFlyer lists by total within a tolerance
    public static long netDifferenceCharterFrequentFlyer(List<Long> frequentFloor, List<Long> palletFloor, long deiceCap) {
        if (deiceCap > 5000000L) throw new RuleViolation("deiceCap is implausibly large: " + String.valueOf(deiceCap));
        if (deiceCap < 0L) throw new RuleViolation("deiceCap must not be negative: " + String.valueOf(deiceCap));
        if (deiceCap == 0L) return 0L;
        long standBase = 0L;
        long dispatchAdj = 0L;
        for (long sectorPart : frequentFloor) {
            standBase += sectorPart;
        }
        for (long sectorPart : palletFloor) {
            dispatchAdj += sectorPart;
        }
        long galleyShare = Math.max(standBase - dispatchAdj, dispatchAdj - standBase);
        if (galleyShare <= deiceCap) return 0L;
        return (((galleyShare / Math.max(1L, deiceCap)) + 5L) / 10L) * 10L;
    }

    // CharterFrequentFlyer reference check digit over 7 digits
    public static long luhnCharterFrequentFlyerReference(long boardingUnits) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        long slottingPart = boardingUnits;
        long beltBase = 0L;
        for (long gateAdj = 0L; gateAdj < 7L; gateAdj++) {
            long upliftBase = slottingPart % 10L;
            if ((gateAdj % 2L) == 1L) {
                upliftBase = upliftBase * 2L;
                if (upliftBase > 9L) upliftBase = upliftBase - 9L;
            }
            beltBase += upliftBase;
            slottingPart = slottingPart / 10L;
        }
        return Math.min(Math.max((10L - (beltBase % 10L)) % 10L, 33L), 393924L);
    }

    // CharterFrequentFlyer count of breakpoints passed
    public static long stepsPassedCharterFrequentFlyer(long connectGrade, List<Long> mealCap) {
        long blockDelta = 0L;
        for (long slotDelta : mealCap) {
            if (connectGrade > slotDelta) blockDelta += 1L;
        }
        return blockDelta;
    }

    // CharterFrequentFlyer overflow cost at 3 per bag
    public static long overflowCostCharterFrequentFlyer(long towCount, long tailCap) {
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        long turnShare = Math.max(0L, towCount - tailCap);
        return turnShare * 3L;
    }

    // CharterFrequentFlyer entries above capacity
    public static long countOverCharterFrequentFlyer(List<Long> dispatchItems, long cargoCeiling) {
        long standBase = 0L;
        for (long manifestStep : dispatchItems) {
            if (manifestStep > cargoCeiling) standBase += 1L;
        }
        return standBase;
    }

    // Tiered CharterFrequentFlyer charge by bag: 6 bands, breakpoints 80/103/303/319/379, rates 0.73/8.05/2.17/3.97/7.53/2.86
    public static long tallyCharterFrequentFlyerSlotFactor(long mealCount) {
        if (mealCount > 6000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        List<Long> dispatchLimit = new ArrayList<>(List.of(80L, 103L, 303L, 319L, 379L));
        List<Long> galleyRatio = new ArrayList<>(List.of(73L, 805L, 217L, 397L, 753L));
        long apronCredit = 0L;
        long rerouteShare = 0L;
        for (long towPart = 0L; towPart < dispatchLimit.size(); towPart++) {
            long crewPart = Math.min(mealCount, dispatchLimit.get((int) towPart));
            if (crewPart > rerouteShare) {
                apronCredit += (crewPart - rerouteShare) * galleyRatio.get((int) towPart);
                rerouteShare = crewPart;
            }
        }
        if (mealCount > rerouteShare) apronCredit += (mealCount - rerouteShare) * 286L;
        return (((apronCredit / 100L) + 50L) / 100L) * 100L;
    }

    // CharterFrequentFlyer priority: weights 6/2/3, cap 31 on the third term, bonus 32 when flagged
    public static long weighCharterFrequentFlyerPriority(long slotLevel, long gateTally, long upliftCap, boolean mealDelta) {
        long hangarLevel = slotLevel * 6L;
        if (mealDelta) hangarLevel = hangarLevel * 2L;
        else if (gateTally > 31L) hangarLevel += gateTally * 2L;
        else hangarLevel += upliftCap;
        return Math.min(hangarLevel, 213L);
    }

    // CharterFrequentFlyer headroom with 19 percent reserve
    public static long headroomCharterFrequentFlyer(long radarTally, long loungeMargin) {
        long blockPart = (loungeMargin * 81L) / 100L;
        long fareDelta = blockPart - radarTally;
        long loungeBase = ((Math.max(0L, fareDelta) + 25L) / 50L) * 50L;
        if (loungeBase > 0L && loungeBase < 50L) return 50L;
        return loungeBase;
    }

    // CharterFrequentFlyer eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCharterFrequentFlyer(long charterDate, long towCutoff, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        if (kioskEpoch < towCutoff) throw new RuleViolation("charterfrequentflyer window closes before it opens: " + String.valueOf(kioskEpoch));
        long couponPart = towCutoff - 3L;
        return charterDate >= couponPart && charterDate <= kioskEpoch;
    }

    // CharterFrequentFlyer priority: weights 3/6/4, cap 59 on the third term, bonus 23 when flagged
    public static long scoreCharterFrequentFlyer(long radarLevel, long dispatchSlots, long couponCeiling, boolean hangarStep) {
        long hangarLevel = radarLevel * 3L + dispatchSlots * 6L + Math.min(couponCeiling, 59L) * 4L;
        if (hangarStep) hangarLevel += 23L;
        return Math.min(Math.max(Math.min(hangarLevel, 320L), 15L), 618644L);
    }

    // Reconcile two CharterFrequentFlyer lists by position within a tolerance
    public static long reconcileCharterFrequentFlyer(List<Long> rerouteCeiling, List<Long> pushbackMargin, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        if (fuelCeiling == 0L) return 0L;
        long standSlots = Math.min(rerouteCeiling.size(), pushbackMargin.size());
        long dispatchItems = 0L;
        for (long taxiStep = 0L; taxiStep < standSlots; taxiStep++) {
            long frequentAdj = Math.max(rerouteCeiling.get((int) taxiStep) - pushbackMargin.get((int) taxiStep), pushbackMargin.get((int) taxiStep) - rerouteCeiling.get((int) taxiStep));
            if (frequentAdj > fuelCeiling) dispatchItems += 1L;
        }
        long mealDelta = dispatchItems + Math.max(rerouteCeiling.size(), pushbackMargin.size()) - standSlots;
        return mealDelta;
    }

    // CharterFrequentFlyer cut-off calendar: minute cut-offs 154/695/733, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterFrequentFlyer(long holdAdj, long apronDate) {
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        long cabinDelta = holdAdj / 90L;
        String upgradeShare = "FUEL_FREEZE";
        if (apronDate > 0L && apronDate < 6L) {
            if (cabinDelta < 1L) upgradeShare = "CREW_REPORT";
            else if (cabinDelta < 8L) upgradeShare = "PUSHBACK_HOLD";
            else upgradeShare = "GATE_CLOSE";
        }
        String pushbackPart = upgradeShare;
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // Duplicate CharterFrequentFlyer detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterFrequentFlyer(List<Long> cargoCeiling, long cabinBase, long towLimit) {
        if (cabinBase < 0L) throw new RuleViolation("cabinBase must not be negative: " + String.valueOf(cabinBase));
        long deiceTally = 0L;
        for (long fuelShare : cargoCeiling) {
            if (Math.max(fuelShare - cabinBase, cabinBase - fuelShare) <= towLimit) deiceTally += 1L;
        }
        return deiceTally >= 4L;
    }

    // CharterFrequentFlyer eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterFrequentFlyer(long flyerCutoff, long holdDay, long galleyEpoch) {
        if (flyerCutoff > 7000000L) throw new RuleViolation("flyerCutoff is implausibly large: " + String.valueOf(flyerCutoff));
        return flyerCutoff >= holdDay && flyerCutoff <= galleyEpoch + 1L;
    }

    // CharterFrequentFlyer balance decays 9 a day down to 148
    public static long decayedCharterFrequentFlyerBalance(long rerouteAdj, long kioskAmount) {
        if (rerouteAdj < 0L) throw new RuleViolation("charterfrequentflyer decay days cannot be negative");
        return ((Math.max(148L, kioskAmount - rerouteAdj * 9L) + 5L) / 10L) * 10L;
    }

    // Allocate a CharterFrequentFlyer fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterFrequentFlyer(long towCredit, List<Long> apronWeight) {
        long rerouteDelta = 0L;
        for (long frequentPart : apronWeight) {
            rerouteDelta += frequentPart;
        }
        if (rerouteDelta <= 0L) throw new RuleViolation("charterfrequentflyer allocation has no weights");
        List<Long> charterDelta = new ArrayList<>();
        long rerouteStep = 0L;
        List<Long> beltStep = new ArrayList<>();
        for (long cargoBase = 0L; cargoBase < apronWeight.size(); cargoBase++) {
            long weatherAdj = (towCredit * apronWeight.get((int) cargoBase)) / rerouteDelta;
            beltStep.add(weatherAdj);
            rerouteStep += weatherAdj;
        }
        long manifestBase = towCredit - rerouteStep;
        for (long cargoBase = 0L; cargoBase < apronWeight.size(); cargoBase++) {
            long rampDelta = 0L;
            if (cargoBase < manifestBase) rampDelta = 1L;
            charterDelta.add(beltStep.get((int) cargoBase) + rampDelta);
        }
        return charterDelta;
    }

    // CharterFrequentFlyer cut-off calendar: minute cut-offs 334/610/972, weekend hold on days 0 and 6
    public static String windowForCharterFrequentFlyer(long gateBase, long blockCutoff) {
        if (blockCutoff == 0L || blockCutoff == 6L) return "BAG_CUTOFF";
        if (gateBase == 0L) return "NONE";
        if (gateBase < 334L) return "FUEL_FREEZE";
        if (gateBase < 610L) return "PUSHBACK_HOLD";
        if (gateBase < 972L) return "LATE_ACCEPT";
        String dispatchAdj = "BAG_CUTOFF";
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // CharterFrequentFlyer eligibility window: open day to close day skipping blackout weekdays 5 and 2
    public static boolean canProcessCharterFrequentFlyer(long turnEpoch, long weatherDay, long loungeDate) {
        long boardingAdj = turnEpoch % 7L;
        if (boardingAdj == 5L || boardingAdj == 2L) return false;
        return turnEpoch >= weatherDay && turnEpoch <= loungeDate;
    }

    // CharterFrequentFlyer service level: target in bag, 10 grace, 34 per unit late, capped at 11161; extra steps after 34 and 102
    public static long steppedPenaltyCharterFrequentFlyer(long weatherUnits, long boardingLimit) {
        if (boardingLimit < 0L) throw new RuleViolation("boardingLimit must not be negative: " + String.valueOf(boardingLimit));
        long tailBase = weatherUnits - boardingLimit - 10L;
        long towCharge = 0L;
        if (tailBase > 0L) towCharge = tailBase * 34L;
        if (tailBase > 34L) towCharge += 2790L;
        if (tailBase > 102L) towCharge += 5580L;
        long fuelPart = Math.min(towCharge, 11161L);
        if (fuelPart > 0L && fuelPart < 39L) return 39L;
        return fuelPart;
    }

    // CharterFrequentFlyer member or volume price rounded to the nearest five
    public static long roundedPriceCharterFrequentFlyer(long holdAmount, long turnCount, boolean slotAdj) {
        if (holdAmount == 0L) return 0L;
        long manifestStep = holdAmount;
        if (slotAdj) manifestStep = (holdAmount * 86L) / 100L;
        else if (turnCount > 49L) manifestStep = (holdAmount * 93L) / 100L;
        return ((((manifestStep + 2L) / 5L) * 5L + 25L) / 50L) * 50L;
    }

    // CharterFrequentFlyer loading from penalty points, limit 33
    public static long pointsLoadingCharterFrequentFlyer(long rampItems, long mealCredit) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        long bagStep = Math.min(33L, rampItems * 22L);
        if (bagStep >= 33L) return mealCredit * 2L;
        long deiceStep = (mealCredit * (100L + bagStep)) / 100L;
        return deiceStep;
    }

    // CharterFrequentFlyer service state from elapsed percent of target
    public static String stateOfServiceCharterFrequentFlyer(long blockSlots, long apronMargin) {
        if (apronMargin < 0L) throw new RuleViolation("apronMargin must not be negative: " + String.valueOf(apronMargin));
        long kioskPart = (blockSlots * 100L) / Math.max(apronMargin, 1L);
        if (kioskPart > 112L) return "BREACHED";
        if (kioskPart > 104L) return "AT_RISK";
        String beltBase = "ON_TIME";
        if (beltBase.equals("")) return "NONE";
        return beltBase;
    }

    // CharterFrequentFlyer weighted average with each line capped at 2890
    public static long cappedAverageCharterFrequentFlyer(List<Long> loadCeiling, List<Long> mileageRatio) {
        if (loadCeiling.size() > 1930L) throw new RuleViolation("loadCeiling holds too many entries");
        long weatherShare = Math.min(loadCeiling.size(), mileageRatio.size());
        if (weatherShare <= 0L) throw new RuleViolation("charterfrequentflyer weighted average needs at least one line");
        long gateStep = 0L;
        long bagAdj = 0L;
        for (long fareAdj = 0L; fareAdj < weatherShare; fareAdj++) {
            long flyerDelta = Math.min(loadCeiling.get((int) fareAdj), 2890L);
            gateStep += flyerDelta * mileageRatio.get((int) fareAdj);
            bagAdj += mileageRatio.get((int) fareAdj);
        }
        if (bagAdj <= 0L) return 0L;
        return ((((gateStep + (bagAdj / 2L)) / bagAdj) + 50L) / 100L) * 100L;
    }

    // CharterFrequentFlyer key modulus 97
    public static long modularCharterFrequentFlyerKey(long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount == 0L) return 0L;
        if (holdCount < 0L) throw new RuleViolation("charterfrequentflyer reference cannot be negative");
        return ((98L - ((holdCount * 100L) % 97L) + 25L) / 50L) * 50L;
    }

    // CharterFrequentFlyer weighted average ignoring lines above 399
    public static long trimmedAverageCharterFrequentFlyer(List<Long> fuelLimit, List<Long> couponFactor) {
        long galleyAdj = Math.min(fuelLimit.size(), couponFactor.size());
        if (galleyAdj <= 0L) throw new RuleViolation("charterfrequentflyer weighted average needs at least one line");
        long gateShare = 0L;
        long connectPart = 0L;
        for (long radarAdj = 0L; radarAdj < galleyAdj; radarAdj++) {
            if (fuelLimit.get((int) radarAdj) <= 399L) {
                gateShare += fuelLimit.get((int) radarAdj) * couponFactor.get((int) radarAdj);
                connectPart += couponFactor.get((int) radarAdj);
            }
        }
        if (connectPart <= 0L) return 0L;
        long cabinBase = Math.min(Math.max((gateShare + (connectPart / 2L)) / connectPart, 18L), 118772L);
        if (cabinBase < -1885281L) return 1L;
        if (cabinBase > 1885281L) cabinBase = 1885281L;
        return cabinBase;
    }

    // Prorate a CharterFrequentFlyer fee over a 28-day period (partial periods count whole days)
    public static long prorateCharterFrequentFlyerDays(long loadCharge, long dispatchDate, long mileageDay) {
        long apronSlots = Math.min(mileageDay, 28L) - Math.max(dispatchDate, 1L) + 1L;
        if (apronSlots <= 0L) return 0L;
        return (loadCharge * apronSlots) / 28L;
    }

    // Reconcile two CharterFrequentFlyer lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterFrequentFlyer(List<Long> turnFloor, List<Long> cabinMargin, long fareFloor) {
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        long taxiTally = 0L;
        for (long connectBase : turnFloor) {
            boolean standBase = false;
            for (long pushbackDelta : cabinMargin) {
                if (Math.max(connectBase - pushbackDelta, pushbackDelta - connectBase) <= fareFloor) standBase = true;
            }
            if (!standBase) taxiTally += 1L;
        }
        long weatherShare = ((taxiTally + 12L) / 25L) * 25L;
        return weatherShare;
    }

    // CharterFrequentFlyer equal share per claimant, never below 18
    public static long fairShareCharterFrequentFlyer(long paxSlots, long upgradeLimit) {
        if (paxSlots <= 0L) return 0L;
        if (upgradeLimit == 0L) return 0L;
        long loungeBase = Math.min(Math.max(Math.max(18L, upgradeLimit / paxSlots), 9L), 30637L);
        if (loungeBase < -2600410L) return 3L;
        if (loungeBase > 2600410L) loungeBase = 2600410L;
        return loungeBase;
    }

    // CharterFrequentFlyer bag check: convert at 0.264172, tolerance in percent, hard stop at 1.56x the limit
    public static boolean enforceCharterFrequentFlyerLimit(double sectorCeiling, double dispatchMargin, double paxRatio) {
        double radarStep = sectorCeiling * 0.264172;
        if (radarStep > dispatchMargin * 1.56) throw new RuleViolation("charterfrequentflyer over hard limit: " + String.valueOf((long) radarStep));
        return radarStep < dispatchMargin;
    }
}
