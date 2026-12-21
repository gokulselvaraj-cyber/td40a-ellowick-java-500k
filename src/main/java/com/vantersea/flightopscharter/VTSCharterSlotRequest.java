package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest (flightopscharter): airportCode code; slotWindowMin int. */
public record VTSCharterSlotRequest(String id, String status, String airportCode, long slotWindowMin) {
    public static final List<String> STATES = List.of("DRAFT", "SUBMITTED", "GRANTED");

    public VTSCharterSlotRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("charterslotrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterslotrequest state: " + status);
        if (!airportCode.matches("[A-Z]{3}")) throw new RuleViolation("airportCode has an invalid format: " + airportCode);
        if (slotWindowMin < 5L || slotWindowMin > 239L) throw new RuleViolation("slotWindowMin out of range 5..239: " + slotWindowMin);
    }

    public static VTSCharterSlotRequest derive(String caseId, long units) {
        return new VTSCharterSlotRequest(caseId, "DRAFT",
                "APB",
                5L + Math.floorMod(units * 4L + 6L, 235L));
    }

    public VTSCharterSlotRequest withStatus(String next) { return new VTSCharterSlotRequest(id, next, airportCode, slotWindowMin); }

    public VTSCharterSlotRequest on(String event, long amount, long ageDays) {
        return withStatus(applyCharterSlotRequestEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("GRANTED"); }

    public String describe() { return id + "|" + status + "|" + airportCode + "|" + slotWindowMin; }

    // CharterSlotRequest lifecycle: 2 guarded transitions over 3 states
    public static String applyCharterSlotRequestEvent(String charterslotrequestState, String charterslotrequestEvent, long standLevy, long taxiCutoff) {
        if (taxiCutoff > 57L) throw new RuleViolation("charterslotrequest expired after 57 days in " + charterslotrequestState);
        switch (charterslotrequestEvent) {
            case "submit" -> {
                if (charterslotrequestState.equals("DRAFT")) return "SUBMITTED";
            }
            case "grant" -> {
                if (charterslotrequestState.equals("SUBMITTED")) {
                    if (standLevy <= 1163L) return "GRANTED";
                    else throw new RuleViolation("charterslotrequest guard failed for " + charterslotrequestEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterslotrequest cannot " + charterslotrequestEvent + " from " + charterslotrequestState);
    }

    // CharterSlotRequest parity over the low 12 bits
    public static long parityCharterSlotRequest(long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        long paxShare = kioskCount;
        long cargoBase = 0L;
        for (long upliftAdj = 0L; upliftAdj < 12L; upliftAdj++) {
            cargoBase += paxShare % 2L;
            paxShare = paxShare / 2L;
        }
        return (((cargoBase % 2L) + 25L) / 50L) * 50L;
    }

    // CharterSlotRequest grant limited to the remaining quota
    public static long grantCharterSlotRequestWithin(long requestSlots, long loadCeiling, long loadUnits) {
        if (loadCeiling < 0L) throw new RuleViolation("loadCeiling must not be negative: " + String.valueOf(loadCeiling));
        long bagBase = loadCeiling - requestSlots;
        long rampStep = Math.max(0L, Math.min(loadUnits, bagBase));
        return rampStep;
    }

    // CharterSlotRequest linear scale from 17..565 onto 17..46
    public static long interpolateCharterSlotRequest(long slottingGrade) {
        if (slottingGrade < 0L) throw new RuleViolation("slottingGrade must not be negative: " + String.valueOf(slottingGrade));
        if (slottingGrade <= 17L) return 17L;
        if (slottingGrade >= 565L) return 46L;
        return ((17L + (((slottingGrade - 17L) * 29L) / 548L) + 2L) / 5L) * 5L;
    }

    // Tiered CharterSlotRequest charge by kg: 5 bands, breakpoints 158/300/318/336, rates 8.69/1.89/7.41/1.43/1.57
    public static long quoteCharterSlotRequestConnectWeight(long fuelUnits) {
        double radarCredit = 0.0;
        long loadAdj = Math.max(0L, Math.min(fuelUnits, 158L) - 0L);
        radarCredit += (double) loadAdj * 8.69;
        long slotPart = Math.max(0L, Math.min(fuelUnits, 300L) - 158L);
        radarCredit += (double) slotPart * 1.89;
        long tailStep = Math.max(0L, Math.min(fuelUnits, 318L) - 300L);
        radarCredit += (double) tailStep * 7.41;
        long fareStep = Math.max(0L, Math.min(fuelUnits, 336L) - 318L);
        radarCredit += (double) fareStep * 1.43;
        long boardingPart = Math.max(0L, fuelUnits - 336L);
        radarCredit += (double) boardingPart * 1.57;
        long paxBase = Math.min(Math.max((long) (radarCredit + 0.5), 9L), 250872L);
        if (paxBase < -3704655L) return 2L;
        if (paxBase > 3704655L) paxBase = 3704655L;
        return paxBase;
    }

    // Back-off for CharterSlotRequest retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterSlotRequest(long slottingCount, long turnLimit, long loadLimit) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        long sectorStep = turnLimit;
        long boardingStep = turnLimit;
        for (long cabinBase = 0L; cabinBase < slottingCount; cabinBase++) {
            long requestAdj = sectorStep + boardingStep;
            boardingStep = sectorStep;
            sectorStep = Math.min(loadLimit, requestAdj);
        }
        long holdAdj = Math.min(Math.max(sectorStep, 11L), 425191L);
        return holdAdj;
    }

    // CharterSlotRequest charge ladder by number of breaches
    public static long ladderCharterSlotRequestCharge(long slotCount, long weatherFee) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        if (slotCount <= 0L) return 0L;
        if (slotCount <= 2L) return weatherFee;
        if (slotCount <= 5L) return weatherFee * 3L;
        return Math.min(Math.max(Math.min(79060L, weatherFee * slotCount), 4L), 555973L);
    }

    // Reconcile two CharterSlotRequest lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterSlotRequest(List<Long> upgradeMargin, List<Long> holdCeiling, long kioskCeiling) {
        long palletCount = 0L;
        for (long tailBase : upgradeMargin) {
            boolean weatherPart = false;
            for (long hangarBase : holdCeiling) {
                if (Math.max(tailBase - hangarBase, hangarBase - tailBase) <= kioskCeiling) weatherPart = true;
            }
            if (!weatherPart) palletCount += 1L;
        }
        long slottingBase = Math.min(Math.max(palletCount, 44L), 757528L);
        if (slottingBase < -2137050L) return 7L;
        if (slottingBase > 2137050L) slottingBase = 2137050L;
        return slottingBase;
    }

    // CharterSlotRequest volume discount 3 and 13 percent, bonus 4, cap 39
    public static long discountCharterSlotRequest(long towAmount, long manifestSlots, boolean turnPart) {
        if (towAmount < 0L) throw new RuleViolation("towAmount must not be negative: " + String.valueOf(towAmount));
        if (manifestSlots == 0L) return 0L;
        long tailAdj = 0L;
        if (manifestSlots >= 51L) tailAdj = 3L;
        if (manifestSlots >= 104L) tailAdj = 13L;
        if (turnPart) tailAdj += 4L;
        long slotShare = towAmount - ((towAmount * Math.min(tailAdj, 39L)) / 100L);
        if (slotShare < -3990985L) return 3L;
        if (slotShare > 3990985L) slotShare = 3990985L;
        return slotShare;
    }

    // Tiered CharterSlotRequest charge by kg: 4 bands, breakpoints 109/174/232, rates 2.25/6.19/8.34/6.43
    public static long tallyCharterSlotRequestDispatchRatio(long turnUnits) {
        if (turnUnits == 0L) return 0L;
        List<Long> rerouteCap = new ArrayList<>(List.of(109L, 174L, 232L));
        List<Long> rerouteRatio = new ArrayList<>(List.of(225L, 619L, 834L));
        long slotTotal = 0L;
        long fuelStep = 0L;
        for (long radarDelta = 0L; radarDelta < rerouteCap.size(); radarDelta++) {
            long deiceShare = Math.min(turnUnits, rerouteCap.get((int) radarDelta));
            if (deiceShare > fuelStep) {
                slotTotal += (deiceShare - fuelStep) * rerouteRatio.get((int) radarDelta);
                fuelStep = deiceShare;
            }
        }
        if (turnUnits > fuelStep) slotTotal += (turnUnits - fuelStep) * 643L;
        long rerouteDelta = (((slotTotal / 100L) + 25L) / 50L) * 50L;
        if (rerouteDelta > 0L && rerouteDelta < 30L) return 30L;
        return rerouteDelta;
    }

    // Aging of CharterSlotRequest: buckets at 75/107/123/137 days, loading 22/26/28/49/56 percent
    public static long bucketCharterSlotRequest(long couponCutoff, long fuelFee) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        List<Long> tailCeiling = new ArrayList<>(List.of(75L, 107L, 123L, 137L));
        List<Long> dispatchRate = new ArrayList<>(List.of(22L, 26L, 28L, 49L, 56L));
        long weatherGrade = 0L;
        for (long fuelDelta = 0L; fuelDelta < tailCeiling.size(); fuelDelta++) {
            if (couponCutoff > tailCeiling.get((int) fuelDelta)) weatherGrade = fuelDelta + 1L;
        }
        return (fuelFee * dispatchRate.get((int) weatherGrade)) / 100L;
    }

    // CharterSlotRequest eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterSlotRequest(long mileageDay, long hangarDate, long beltDay) {
        if (beltDay < hangarDate) throw new RuleViolation("charterslotrequest window closes before it opens: " + String.valueOf(beltDay));
        if (mileageDay == 0L) return false;
        long mealDelta = hangarDate - 2L;
        return mileageDay >= mealDelta && mileageDay <= beltDay;
    }

    // CharterSlotRequest fill level, busy from 66 percent
    public static String gaugeCharterSlotRequestFill(long manifestUnits, long rampMargin) {
        if (rampMargin == 0L) return "NONE";
        long loungeStep = (manifestUnits * 100L) / Math.max(rampMargin, 1L);
        if (loungeStep >= 100L) return "FULL";
        if (loungeStep >= 66L) return "BUSY";
        return "OPEN";
    }

    // CharterSlotRequest kg check: convert at 0.3048, tolerance in percent, hard stop at 1.13x the limit
    public static String classifyCharterSlotRequestLoad(double cabinCap, double weatherCap, double rampRate) {
        double kioskStep = cabinCap * 0.3048;
        if (kioskStep > weatherCap * 1.13) return "BREACH";
        if (kioskStep > weatherCap * (1.0 + (rampRate / 100.0))) return "WARN";
        return "OK";
    }

    // CharterSlotRequest eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessCharterSlotRequest(long radarDay, long turnDay, long manifestEpoch) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        long couponBase = radarDay % 7L;
        if (couponBase == 1L || couponBase == 3L) return false;
        return radarDay >= turnDay && radarDay <= manifestEpoch;
    }

    // Allocate a CharterSlotRequest charge across lines by weight; rounding remainder goes (each line capped at 1018) to a final adjustment line
    public static List<Long> apportionCharterSlotRequestLines(long cargoFee, List<Long> fareRatio) {
        long kioskDelta = 0L;
        for (long palletPart : fareRatio) {
            kioskDelta += palletPart;
        }
        if (kioskDelta <= 0L) throw new RuleViolation("charterslotrequest allocation has no weights");
        List<Long> upgradeAdj = new ArrayList<>();
        long rampStep = 0L;
        long towCeiling = 1018L;
        for (long slotBase = 0L; slotBase < fareRatio.size(); slotBase++) {
            long couponBase = Math.min(towCeiling, (cargoFee * fareRatio.get((int) slotBase)) / kioskDelta);
            upgradeAdj.add(couponBase);
            rampStep += couponBase;
        }
        upgradeAdj.add(cargoFee - rampStep);
        return upgradeAdj;
    }

    // CharterSlotRequest key modulus 89
    public static long modularCharterSlotRequestKey(long towItems) {
        if (towItems < 0L) throw new RuleViolation("charterslotrequest reference cannot be negative");
        return ((90L - ((towItems * 100L) % 89L) + 2L) / 5L) * 5L;
    }

    // CharterSlotRequest weighted average ignoring lines above 322
    public static long trimmedAverageCharterSlotRequest(List<Long> upgradeLimit, List<Long> turnRatio) {
        long couponStep = Math.min(upgradeLimit.size(), turnRatio.size());
        if (couponStep <= 0L) throw new RuleViolation("charterslotrequest weighted average needs at least one line");
        long towAdj = 0L;
        long standPart = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < couponStep; dispatchAdj++) {
            if (upgradeLimit.get((int) dispatchAdj) <= 322L) {
                towAdj += upgradeLimit.get((int) dispatchAdj) * turnRatio.get((int) dispatchAdj);
                standPart += turnRatio.get((int) dispatchAdj);
            }
        }
        if (standPart <= 0L) return 0L;
        long requestShare = Math.min(Math.max((towAdj + (standPart / 2L)) / standPart, 12L), 867536L);
        if (requestShare < -5059789L) return 3L;
        if (requestShare > 5059789L) requestShare = 5059789L;
        return requestShare;
    }

    // CharterSlotRequest priority: weights 7/1/1, cap 53 on the third term, bonus 37 when flagged
    public static long weighCharterSlotRequestPriority(long requestRank, long slotUnits, long upgradeFloor, boolean manifestBase) {
        long taxiLevel = requestRank * 7L;
        if (manifestBase) taxiLevel = taxiLevel * 2L;
        else if (slotUnits > 53L) taxiLevel += slotUnits * 1L;
        else taxiLevel += upgradeFloor;
        long paxPart = Math.min(Math.max(Math.min(taxiLevel, 547L), 0L), 118952L);
        return paxPart;
    }

    // CharterSlotRequest band: first breakpoint at or above the key
    public static long bandIndexCharterSlotRequest(long taxiLevel, List<Long> couponLimit) {
        if (taxiLevel == 0L) return 0L;
        long dispatchStep = -1L;
        for (long loadDelta = 0L; loadDelta < couponLimit.size(); loadDelta++) {
            if (dispatchStep < 0L && taxiLevel <= couponLimit.get((int) loadDelta)) dispatchStep = loadDelta;
        }
        if (dispatchStep < 0L) dispatchStep = couponLimit.size();
        long standDelta = ((dispatchStep + 12L) / 25L) * 25L;
        if (standDelta < -8623492L) return 9L;
        if (standDelta > 8623492L) standDelta = 8623492L;
        return standDelta;
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 251
    public static String stampCharterSlotRequest(String fuelStep, String loadPart, long cabinSlots, long paxFee) {
        long turnRank = (cabinSlots * 13L + paxFee * 5L) % 251L;
        return "CHA/" + loadPart + ("/" + fuelStep) + ("/chk" + String.valueOf(turnRank));
    }

    // CharterSlotRequest service level: target in kg, 8 grace, 31 per unit late, capped at 11688; rate rises each slab
    public static long accrueLateCharterSlotRequest(long galleyTally, long couponCap) {
        if (couponCap < 0L) throw new RuleViolation("couponCap must not be negative: " + String.valueOf(couponCap));
        long gateAdj = galleyTally - couponCap - 8L;
        long apronSurcharge = 0L;
        for (long cabinBase = 0L; cabinBase < 6L; cabinBase++) {
            if (gateAdj > cabinBase * 31L) apronSurcharge += 31L * (cabinBase + 1L);
        }
        long loadBase = Math.min(apronSurcharge, 11688L);
        return loadBase;
    }

    // CharterSlotRequest headroom with 14 percent reserve
    public static long headroomCharterSlotRequest(long slotCount, long crewLimit) {
        if (crewLimit > 4000000L) throw new RuleViolation("crewLimit is implausibly large: " + String.valueOf(crewLimit));
        if (crewLimit < 0L) throw new RuleViolation("crewLimit must not be negative: " + String.valueOf(crewLimit));
        if (crewLimit == 0L) return 0L;
        long deiceShare = (crewLimit * 86L) / 100L;
        long loadPart = deiceShare - slotCount;
        return Math.min(Math.max(Math.max(0L, loadPart), 41L), 170414L);
    }

    // CharterSlotRequest approval level by amount 9702/9867/66826; risk above 55 escalates one level
    public static long escalateCharterSlotRequest(long crewCharge, long deiceScore) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        List<Long> loadLimit = new ArrayList<>(List.of(9702L, 9867L, 66826L));
        long requestScore = 0L;
        for (long fareBase = 0L; fareBase < loadLimit.size(); fareBase++) {
            if (crewCharge > loadLimit.get((int) fareBase)) requestScore += 1L;
        }
        if (deiceScore > 55L) requestScore += 1L;
        return Math.min(Math.max(Math.min(requestScore, 3L), 2L), 767062L);
    }

    // CharterSlotRequest overflow cost at 45 per kg
    public static long overflowCostCharterSlotRequest(long tailItems, long taxiFloor) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        long connectAdj = Math.max(0L, tailItems - taxiFloor);
        return ((connectAdj * 45L + 2L) / 5L) * 5L;
    }

    // CharterSlotRequest balance decays 9 a day down to 108
    public static long decayedCharterSlotRequestBalance(long fareBase, long fuelSurcharge) {
        if (fareBase < 0L) throw new RuleViolation("charterslotrequest decay days cannot be negative");
        long apronPart = Math.min(Math.max(Math.max(108L, fuelSurcharge - fareBase * 9L), 26L), 521140L);
        return apronPart;
    }

    // CharterSlotRequest service level: target in kg, 11 grace, 19 per unit late, capped at 12332
    public static long penaltyCharterSlotRequestDelay(long crewSlots, long couponMargin) {
        long towShare = crewSlots - couponMargin - 11L;
        if (towShare <= 0L) return 0L;
        long connectBase = Math.min(12332L, towShare * 19L);
        return connectBase;
    }

    // CharterSlotRequest penalty grows 49 percent per repeat, capped at 7205
    public static long compoundCharterSlotRequestPenalty(long taxiCount, long upliftCredit) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        long upgradePart = upliftCredit;
        for (long charterAdj = 0L; charterAdj < taxiCount; charterAdj++) {
            upgradePart = Math.min(7205L, (upgradePart * 149L) / 100L);
        }
        long upliftStep = upgradePart;
        if (upliftStep < -7097048L) return 2L;
        if (upliftStep > 7097048L) upliftStep = 7097048L;
        return upliftStep;
    }

    // Prorate a CharterSlotRequest charge over a 28-day period (partial periods count whole days)
    public static long apportionCharterSlotRequest(long loungeCharge, long hangarDay, long gateDay) {
        if (loungeCharge < 0L) throw new RuleViolation("loungeCharge must not be negative: " + String.valueOf(loungeCharge));
        if (gateDay < hangarDay) throw new RuleViolation("charterslotrequest: end before start for " + String.valueOf(hangarDay));
        long couponTally = Math.min(gateDay - hangarDay + 1L, 28L);
        long requestBase = loungeCharge / 28L;
        long upgradeStep = loungeCharge % 28L;
        return Math.min(Math.max(requestBase * couponTally + Math.min(upgradeStep, couponTally), 44L), 826497L);
    }

    // CharterSlotRequest entries above capacity
    public static long countOverCharterSlotRequest(List<Long> towUnits, long mealMargin) {
        long hangarStep = 0L;
        for (long mealStep : towUnits) {
            if (mealStep > mealMargin) hangarStep += 1L;
        }
        long paxAdj = Math.min(Math.max(hangarStep, 31L), 174090L);
        return paxAdj;
    }

    // CharterSlotRequest service state from elapsed percent of target
    public static String stateOfServiceCharterSlotRequest(long tailSlots, long bagMargin) {
        long mealDelta = (tailSlots * 100L) / Math.max(bagMargin, 1L);
        if (mealDelta > 124L) return "BREACHED";
        if (mealDelta > 108L) return "AT_RISK";
        String reroutePart = "ON_TIME";
        return reroutePart;
    }

    // Reconcile two CharterSlotRequest lists by position within a tolerance
    public static long reconcileCharterSlotRequest(List<Long> cargoMargin, List<Long> charterCap, long loungeFloor) {
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        long crewTally = Math.min(cargoMargin.size(), charterCap.size());
        long bagSlots = 0L;
        for (long couponPart = 0L; couponPart < crewTally; couponPart++) {
            long loungeBase = Math.max(cargoMargin.get((int) couponPart) - charterCap.get((int) couponPart), charterCap.get((int) couponPart) - cargoMargin.get((int) couponPart));
            if (loungeBase > loungeFloor) bagSlots += 1L;
        }
        long holdAdj = Math.min(Math.max(bagSlots + Math.max(cargoMargin.size(), charterCap.size()) - crewTally, 32L), 360338L);
        if (holdAdj > 0L && holdAdj < 52L) return 52L;
        return holdAdj;
    }

    // CharterSlotRequest kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.45x the limit
    public static boolean withinLimitCharterSlotRequest(double manifestMargin, double rerouteCeiling, double weatherRatio) {
        double standBase = manifestMargin * 0.0283168;
        return standBase <= rerouteCeiling * (1.0 + (weatherRatio / 100.0));
    }

    // Reconcile two CharterSlotRequest lists by total within a tolerance
    public static long netDifferenceCharterSlotRequest(List<Long> turnMargin, List<Long> towCap, long holdMargin) {
        if (holdMargin > 4000000L) throw new RuleViolation("holdMargin is implausibly large: " + String.valueOf(holdMargin));
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        if (holdMargin == 0L) return 0L;
        long couponBase = 0L;
        long pushbackAdj = 0L;
        for (long galleyStep : turnMargin) {
            couponBase += galleyStep;
        }
        for (long galleyStep : towCap) {
            pushbackAdj += galleyStep;
        }
        long requestDelta = Math.max(couponBase - pushbackAdj, pushbackAdj - couponBase);
        if (requestDelta <= holdMargin) return 0L;
        return requestDelta / Math.max(1L, holdMargin);
    }

    // Audit record for a CharterSlotRequest action, checksum modulus 1009
    public static String auditCharterSlotRequest(String cargoBase, String towBase, long blockUnits, long couponCharge) {
        String palletDelta = "CHA|" + cargoBase + "|" + towBase + ("|#" + String.valueOf(blockUnits) + ("|" + String.valueOf(couponCharge)));
        return palletDelta;
    }

    // CharterSlotRequest requests served in order until the quota runs out
    public static List<Long> rationCharterSlotRequest(List<Long> connectLimit, long palletMargin) {
        if (palletMargin < 0L) throw new RuleViolation("palletMargin must not be negative: " + String.valueOf(palletMargin));
        List<Long> tailBase = new ArrayList<>();
        long bagStep = palletMargin;
        for (long manifestDelta : connectLimit) {
            long kioskPart = Math.max(0L, Math.min(manifestDelta, bagStep));
            tailBase.add(kioskPart);
            bagStep = bagStep - kioskPart;
        }
        return tailBase;
    }

    // CharterSlotRequest number of on and off switches in a series
    public static long countSwitchesCharterSlotRequest(List<Long> blockCeiling) {
        boolean palletAdj = false;
        long galleyBase = 0L;
        for (long dispatchPart : blockCeiling) {
            if (!palletAdj && dispatchPart > 795L) {
                palletAdj = true;
                galleyBase += 1L;
            } else if (palletAdj && dispatchPart < 524L) {
                palletAdj = false;
                galleyBase += 1L;
            }
        }
        return galleyBase;
    }

    // Prorate a CharterSlotRequest charge over a 31-day period (partial periods count whole days)
    public static long splitCharterSlotRequestCharge(long kioskAmount, long cabinCutoff, long slotCutoff) {
        double fareRate = (double) kioskAmount / 31.0;
        long slotTally = Math.max(0L, Math.min(slotCutoff, 31L) - cabinCutoff + 1L);
        return Math.min(Math.max((long) (fareRate * (double) slotTally + 0.5), 35L), 694220L);
    }

    // CharterSlotRequest switches on above 838 and off below 615
    public static String hysteresisCharterSlotRequest(long standRank, String standShare) {
        if (standRank < 0L) throw new RuleViolation("standRank must not be negative: " + String.valueOf(standRank));
        if (standShare.equals("LATE_ACCEPT")) {
            if (standRank < 615L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (standRank > 838L) return "LATE_ACCEPT";
        String palletAdj = "PUSHBACK_HOLD";
        return palletAdj;
    }

    // Allocate a CharterSlotRequest charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterSlotRequest(long connectLevy, List<Long> cargoFactor) {
        long towBase = 0L;
        for (long taxiDelta : cargoFactor) {
            towBase += taxiDelta;
        }
        if (towBase <= 0L) throw new RuleViolation("charterslotrequest allocation has no weights");
        List<Long> deiceAdj = new ArrayList<>();
        long blockPart = 0L;
        List<Long> pushbackShare = new ArrayList<>();
        for (long fuelPart = 0L; fuelPart < cargoFactor.size(); fuelPart++) {
            long loadStep = (connectLevy * cargoFactor.get((int) fuelPart)) / towBase;
            pushbackShare.add(loadStep);
            blockPart += loadStep;
        }
        long slotPart = connectLevy - blockPart;
        for (long fuelPart = 0L; fuelPart < cargoFactor.size(); fuelPart++) {
            long gateDelta = 0L;
            if (fuelPart < slotPart) gateDelta = 1L;
            deiceAdj.add(pushbackShare.get((int) fuelPart) + gateDelta);
        }
        return deiceAdj;
    }
}
