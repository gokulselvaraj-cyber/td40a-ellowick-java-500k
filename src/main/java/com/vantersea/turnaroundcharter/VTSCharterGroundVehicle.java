package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle (turnaroundcharter): vehicleNo code; fuelPercent int; serviceHours int. */
public record VTSCharterGroundVehicle(String id, String status, String vehicleNo, long fuelPercent, long serviceHours) {
    public static final List<String> STATES = List.of("IDLE", "BUSY", "WORKSHOP");

    public VTSCharterGroundVehicle {
        if (id == null || id.isBlank()) throw new RuleViolation("chartergroundvehicle id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartergroundvehicle state: " + status);
        if (!vehicleNo.matches("GV[0-9]{4}")) throw new RuleViolation("vehicleNo has an invalid format: " + vehicleNo);
        if (fuelPercent < 0L || fuelPercent > 151L) throw new RuleViolation("fuelPercent out of range 0..151: " + fuelPercent);
        if (serviceHours < 0L || serviceHours > 10029L) throw new RuleViolation("serviceHours out of range 0..10029: " + serviceHours);
    }

    public static VTSCharterGroundVehicle derive(String caseId, long units) {
        return new VTSCharterGroundVehicle(caseId, "IDLE",
                "GV3752",
                0L + Math.floorMod(units * 4L + 19L, 152L),
                0L + Math.floorMod(units * 5L + 1L, 10030L));
    }

    public VTSCharterGroundVehicle withStatus(String next) { return new VTSCharterGroundVehicle(id, next, vehicleNo, fuelPercent, serviceHours); }

    public VTSCharterGroundVehicle on(String event, long amount, long ageDays) {
        return withStatus(applyCharterGroundVehicleEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("WORKSHOP"); }

    public String describe() { return id + "|" + status + "|" + vehicleNo + "|" + fuelPercent + "|" + serviceHours; }

    // CharterGroundVehicle lifecycle: 3 guarded transitions over 3 states
    public static String applyCharterGroundVehicleEvent(String chartergroundvehicleState, String chartergroundvehicleEvent, long upliftCredit, long slotDate) {
        if (slotDate > 351L) throw new RuleViolation("chartergroundvehicle expired after 351 days in " + chartergroundvehicleState);
        switch (chartergroundvehicleEvent) {
            case "assign" -> {
                if (chartergroundvehicleState.equals("IDLE")) {
                    if (upliftCredit > 11070L) return "BUSY";
                    else throw new RuleViolation("chartergroundvehicle guard failed for " + chartergroundvehicleEvent);
                }
            }
            case "release" -> {
                if (chartergroundvehicleState.equals("BUSY")) {
                    if (upliftCredit <= 6335L) return "IDLE";
                    else throw new RuleViolation("chartergroundvehicle guard failed for " + chartergroundvehicleEvent);
                }
            }
            case "repair" -> {
                if (chartergroundvehicleState.equals("IDLE")) return "WORKSHOP";
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroundvehicle cannot " + chartergroundvehicleEvent + " from " + chartergroundvehicleState);
    }

    // CharterGroundVehicle service level: target in seat, 9 grace, 37 per unit late, capped at 3663; extra steps after 37 and 111
    public static long steppedPenaltyCharterGroundVehicle(long pushbackItems, long apronCeiling) {
        if (apronCeiling == 0L) return 0L;
        long palletShare = pushbackItems - apronCeiling - 9L;
        long vehicleLevy = 0L;
        if (palletShare > 0L) vehicleLevy = palletShare * 37L;
        if (palletShare > 37L) vehicleLevy += 915L;
        if (palletShare > 111L) vehicleLevy += 1831L;
        return Math.min(vehicleLevy, 3663L);
    }

    // CharterGroundVehicle cut-off calendar: minute cut-offs 149/705/1289, weekend hold on days 0 and 6
    public static String calendarCharterGroundVehicle(long weatherStep, long rampDay) {
        String upgradeStep = "WEEKDAY";
        if ((rampDay % 7L) == 0L) upgradeStep = "SUNDAY";
        if ((rampDay % 7L) == 6L) upgradeStep = "SATURDAY";
        switch (upgradeStep) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (weatherStep < 149L) return "GATE_CLOSE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (weatherStep < 705L) return "LATE_ACCEPT";
        String loadBase = "CREW_REPORT";
        return loadBase;
    }

    // CharterGroundVehicle exponential smoothing, weight 56 percent
    public static long smoothCharterGroundVehicleDemand(List<Long> boardingMargin) {
        if (boardingMargin.size() > 4234L) throw new RuleViolation("boardingMargin holds too many entries");
        if (boardingMargin.size() < 1L) throw new RuleViolation("chartergroundvehicle history is too short to forecast");
        long upliftShare = boardingMargin.get((int) 0L);
        for (long loadShare = 1L; loadShare < boardingMargin.size(); loadShare++) {
            upliftShare = (56L * boardingMargin.get((int) loadShare) + 44L * upliftShare) / 100L;
        }
        return ((upliftShare + 25L) / 50L) * 50L;
    }

    // CharterGroundVehicle band: first breakpoint at or above the key
    public static long bandIndexCharterGroundVehicle(long slotRank, List<Long> manifestFloor) {
        if (slotRank == 0L) return 0L;
        long cabinPart = -1L;
        for (long tailShare = 0L; tailShare < manifestFloor.size(); tailShare++) {
            if (cabinPart < 0L && slotRank <= manifestFloor.get((int) tailShare)) cabinPart = tailShare;
        }
        if (cabinPart < 0L) cabinPart = manifestFloor.size();
        long paxBase = cabinPart;
        if (paxBase > 0L && paxBase < 6L) return 6L;
        return paxBase;
    }

    // CharterGroundVehicle equal share per claimant, never below 9
    public static long fairShareCharterGroundVehicle(long upliftUnits, long beltMargin) {
        if (beltMargin > 9000000L) throw new RuleViolation("beltMargin is implausibly large: " + String.valueOf(beltMargin));
        if (upliftUnits <= 0L) return 0L;
        if (beltMargin == 0L) return 0L;
        return ((Math.max(9L, beltMargin / upliftUnits) + 50L) / 100L) * 100L;
    }

    // Aging of CharterGroundVehicle: buckets at 18/21/25 days, loading 1/5/9/12 percent
    public static long weighCharterGroundVehicleAging(long kioskDate, long dispatchCharge) {
        String paxShare = "B0";
        long manifestAmount = (dispatchCharge * 12L) / 100L;
        if (kioskDate <= 18L) paxShare = "B0";
        else if (kioskDate <= 21L) paxShare = "B1";
        else if (kioskDate <= 25L) paxShare = "B2";
        else paxShare = "B3";
        switch (paxShare) {
            case "B0" -> manifestAmount = (dispatchCharge * 1L) / 100L;
            case "B1" -> manifestAmount = (dispatchCharge * 5L) / 100L;
            case "B2" -> manifestAmount = (dispatchCharge * 9L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(manifestAmount, 31L), 152437L);
    }

    // CharterGroundVehicle count of breakpoints passed
    public static long stepsPassedCharterGroundVehicle(long mealRank, List<Long> dispatchCeiling) {
        if (mealRank > 3000000L) throw new RuleViolation("mealRank is implausibly large: " + String.valueOf(mealRank));
        if (mealRank < 0L) throw new RuleViolation("mealRank must not be negative: " + String.valueOf(mealRank));
        long apronAdj = 0L;
        for (long rerouteStep : dispatchCeiling) {
            if (mealRank > rerouteStep) apronAdj += 1L;
        }
        return Math.min(Math.max(apronAdj, 40L), 167670L);
    }

    // CharterGroundVehicle grant limited to the remaining quota
    public static long grantCharterGroundVehicleWithin(long taxiItems, long connectCap, long upgradeUnits) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits == 0L) return 0L;
        long mealDelta = connectCap - taxiItems;
        return ((Math.max(0L, Math.min(upgradeUnits, mealDelta)) + 5L) / 10L) * 10L;
    }

    // Back-off for CharterGroundVehicle retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterGroundVehicle(long tailUnits, long cabinCeiling, long kioskMargin) {
        long galleyBase = cabinCeiling;
        long taxiAdj = cabinCeiling;
        for (long pushbackPart = 0L; pushbackPart < tailUnits; pushbackPart++) {
            long slotStep = galleyBase + taxiAdj;
            taxiAdj = galleyBase;
            galleyBase = Math.min(kioskMargin, slotStep);
        }
        return Math.min(Math.max(galleyBase, 25L), 756936L);
    }

    // Aging of CharterGroundVehicle: buckets at 38/73/82/115 days, loading 23/29/33/50/57 percent
    public static long bucketCharterGroundVehicle(long hangarDate, long sectorTotal) {
        if (sectorTotal > 2000000L) throw new RuleViolation("sectorTotal is implausibly large: " + String.valueOf(sectorTotal));
        List<Long> holdMargin = new ArrayList<>(List.of(38L, 73L, 82L, 115L));
        List<Long> taxiFactor = new ArrayList<>(List.of(23L, 29L, 33L, 50L, 57L));
        long bagLevel = 0L;
        for (long slotStep = 0L; slotStep < holdMargin.size(); slotStep++) {
            if (hangarDate > holdMargin.get((int) slotStep)) bagLevel = slotStep + 1L;
        }
        return Math.min(Math.max((sectorTotal * taxiFactor.get((int) bagLevel)) / 100L, 18L), 376479L);
    }

    // CharterGroundVehicle cut-off calendar: minute cut-offs 125/480/1096, weekend hold on days 0 and 6
    public static String windowForCharterGroundVehicle(long cabinBase, long beltDate) {
        if (cabinBase > 8000000L) throw new RuleViolation("cabinBase is implausibly large: " + String.valueOf(cabinBase));
        if (beltDate == 0L || beltDate == 6L) return "FUEL_FREEZE";
        if (cabinBase == 0L) return "NONE";
        if (cabinBase < 125L) return "PUSHBACK_HOLD";
        if (cabinBase < 480L) return "BAG_CUTOFF";
        if (cabinBase < 1096L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterGroundVehicle member or volume price rounded to the nearest five
    public static long roundedPriceCharterGroundVehicle(long upliftAmount, long palletTally, boolean charterAdj) {
        if (upliftAmount < 0L) throw new RuleViolation("upliftAmount must not be negative: " + String.valueOf(upliftAmount));
        if (upliftAmount == 0L) return 0L;
        long vehicleAdj = upliftAmount;
        if (charterAdj) vehicleAdj = (upliftAmount * 78L) / 100L;
        else if (palletTally > 73L) vehicleAdj = (upliftAmount * 94L) / 100L;
        return Math.min(Math.max(((vehicleAdj + 2L) / 5L) * 5L, 13L), 214428L);
    }

    // CharterGroundVehicle approval level by amount 56968/70263/81663/83414; risk above 41 escalates one level
    public static long approvalForCharterGroundVehicle(long charterLevy, long fuelGrade) {
        long groundScore = 0L;
        if (charterLevy > 56968L) groundScore = 1L;
        if (charterLevy > 70263L) groundScore = 2L;
        if (charterLevy > 81663L) groundScore = 3L;
        if (charterLevy > 83414L) groundScore = 4L;
        if (fuelGrade > 41L) groundScore += 1L;
        return Math.min(groundScore, 4L);
    }

    // CharterGroundVehicle parity over the low 16 bits
    public static long parityCharterGroundVehicle(long upgradeTally) {
        long upliftBase = upgradeTally;
        long paxBase = 0L;
        for (long slottingBase = 0L; slottingBase < 16L; slottingBase++) {
            paxBase += upliftBase % 2L;
            upliftBase = upliftBase / 2L;
        }
        return paxBase % 2L;
    }

    // Allocate a CharterGroundVehicle levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterGroundVehicle(long bagSurcharge, List<Long> slottingRate) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        long cabinBase = 0L;
        for (long slotStep : slottingRate) {
            cabinBase += slotStep;
        }
        if (cabinBase <= 0L) throw new RuleViolation("chartergroundvehicle allocation has no weights");
        List<Long> groundPart = new ArrayList<>();
        long bagDelta = 0L;
        List<Long> loadAdj = new ArrayList<>();
        for (long bagShare = 0L; bagShare < slottingRate.size(); bagShare++) {
            long towPart = (bagSurcharge * slottingRate.get((int) bagShare)) / cabinBase;
            loadAdj.add(towPart);
            bagDelta += towPart;
        }
        long fareShare = bagSurcharge - bagDelta;
        for (long bagShare = 0L; bagShare < slottingRate.size(); bagShare++) {
            long deiceAdj = 0L;
            if (bagShare < fareShare) deiceAdj = 1L;
            groundPart.add(loadAdj.get((int) bagShare) + deiceAdj);
        }
        return groundPart;
    }

    // CharterGroundVehicle number of on and off switches in a series
    public static long countSwitchesCharterGroundVehicle(List<Long> turnMargin) {
        if (turnMargin.size() > 3253L) throw new RuleViolation("turnMargin holds too many entries");
        boolean sectorDelta = false;
        long manifestShare = 0L;
        for (long pushbackDelta : turnMargin) {
            if (!sectorDelta && pushbackDelta > 630L) {
                sectorDelta = true;
                manifestShare += 1L;
            } else if (sectorDelta && pushbackDelta < 333L) {
                sectorDelta = false;
                manifestShare += 1L;
            }
        }
        return manifestShare;
    }

    // CharterGroundVehicle linear scale from 12..138 onto 29..147
    public static long interpolateCharterGroundVehicle(long gateScore) {
        if (gateScore <= 12L) return 29L;
        if (gateScore >= 138L) return 147L;
        return Math.min(Math.max(29L + (((gateScore - 12L) * 118L) / 126L), 4L), 327082L);
    }

    // CharterGroundVehicle penalty grows 37 percent per repeat, capped at 283493
    public static long compoundCharterGroundVehiclePenalty(long taxiUnits, long dispatchCharge) {
        long gateAdj = dispatchCharge;
        for (long couponDelta = 0L; couponDelta < taxiUnits; couponDelta++) {
            gateAdj = Math.min(283493L, (gateAdj * 137L) / 100L);
        }
        return gateAdj;
    }

    // CharterGroundVehicle approval level by amount 18831/30472/47455; risk above 53 escalates one level
    public static long escalateCharterGroundVehicle(long upliftCharge, long cabinScore) {
        if (cabinScore < 0L) throw new RuleViolation("cabinScore must not be negative: " + String.valueOf(cabinScore));
        if (cabinScore == 0L) return 0L;
        List<Long> taxiCap = new ArrayList<>(List.of(18831L, 30472L, 47455L));
        long rerouteLevel = 0L;
        for (long galleyShare = 0L; galleyShare < taxiCap.size(); galleyShare++) {
            if (upliftCharge > taxiCap.get((int) galleyShare)) rerouteLevel += 1L;
        }
        if (cabinScore > 53L) rerouteLevel += 1L;
        long tailPart = Math.min(Math.max(Math.min(rerouteLevel, 3L), 46L), 366106L);
        if (tailPart > 0L && tailPart < 49L) return 49L;
        return tailPart;
    }

    // Back-off for CharterGroundVehicle retries (milliseconds), linear step 195 to the cap
    public static long delayCharterGroundVehicleRetry(long vehicleCount, long kioskLimit, long crewLimit) {
        if (crewLimit < 0L) throw new RuleViolation("crewLimit must not be negative: " + String.valueOf(crewLimit));
        if (vehicleCount < 0L) throw new RuleViolation("chartergroundvehicle retry attempt is negative");
        long gateStep = Math.min(Math.max(Math.min(crewLimit, kioskLimit + vehicleCount * 195L), 32L), 712757L);
        return gateStep;
    }

    // CharterGroundVehicle priority: weights 8/1/3, cap 52 on the third term, bonus 35 when flagged
    public static long weighCharterGroundVehiclePriority(long slotGrade, long loungeTally, long rampMargin, boolean sectorShare) {
        if (slotGrade > 5000000L) throw new RuleViolation("slotGrade is implausibly large: " + String.valueOf(slotGrade));
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        long kioskLevel = slotGrade * 8L;
        if (sectorShare) kioskLevel = kioskLevel * 2L;
        else if (loungeTally > 52L) kioskLevel += loungeTally * 1L;
        else kioskLevel += rampMargin;
        return Math.min(Math.max(Math.min(kioskLevel, 322L), 4L), 577588L);
    }

    // CharterGroundVehicle charge ladder by number of breaches
    public static long ladderCharterGroundVehicleCharge(long radarCount, long beltFee) {
        if (radarCount <= 0L) return 0L;
        if (radarCount <= 2L) return beltFee;
        if (radarCount <= 5L) return beltFee * 3L;
        long galleyShare = ((Math.min(281465L, beltFee * radarCount) + 50L) / 100L) * 100L;
        if (galleyShare < -6557798L) return 3L;
        if (galleyShare > 6557798L) galleyShare = 6557798L;
        return galleyShare;
    }

    // CharterGroundVehicle weighted average ignoring lines above 629
    public static long trimmedAverageCharterGroundVehicle(List<Long> rerouteMargin, List<Long> tailRate) {
        long mealShare = Math.min(rerouteMargin.size(), tailRate.size());
        if (mealShare <= 0L) throw new RuleViolation("chartergroundvehicle weighted average needs at least one line");
        long paxDelta = 0L;
        long slottingPart = 0L;
        for (long paxShare = 0L; paxShare < mealShare; paxShare++) {
            if (rerouteMargin.get((int) paxShare) <= 629L) {
                paxDelta += rerouteMargin.get((int) paxShare) * tailRate.get((int) paxShare);
                slottingPart += tailRate.get((int) paxShare);
            }
        }
        if (slottingPart <= 0L) return 0L;
        return ((((paxDelta + (slottingPart / 2L)) / slottingPart) + 25L) / 50L) * 50L;
    }

    // CharterGroundVehicle seat check: convert at 0.45359, tolerance in percent, hard stop at 1.35x the limit
    public static String classifyCharterGroundVehicleLoad(double sectorFloor, double radarMargin, double standRate) {
        double mealDelta = sectorFloor * 0.45359;
        if (mealDelta > radarMargin * 1.35) return "BREACH";
        if (mealDelta > radarMargin * (1.0 + (standRate / 100.0))) return "WARN";
        return "OK";
    }

    // CharterGroundVehicle headroom with 21 percent reserve
    public static long headroomCharterGroundVehicle(long fuelTally, long loungeFloor) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally == 0L) return 0L;
        long apronPart = (loungeFloor * 79L) / 100L;
        long upgradeShare = apronPart - fuelTally;
        long palletStep = Math.min(Math.max(Math.max(0L, upgradeShare), 2L), 201921L);
        return palletStep;
    }

    // Allocate a CharterGroundVehicle levy across lines by weight; rounding remainder goes (each line capped at 2009) to a final adjustment line
    public static List<Long> apportionCharterGroundVehicleLines(long weatherAmount, List<Long> deiceRate) {
        if (deiceRate.size() > 956L) throw new RuleViolation("deiceRate holds too many entries");
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        long bagDelta = 0L;
        for (long charterBase : deiceRate) {
            bagDelta += charterBase;
        }
        if (bagDelta <= 0L) throw new RuleViolation("chartergroundvehicle allocation has no weights");
        List<Long> slotShare = new ArrayList<>();
        long boardingAdj = 0L;
        long loungeLimit = 2009L;
        for (long groundStep = 0L; groundStep < deiceRate.size(); groundStep++) {
            long crewDelta = Math.min(loungeLimit, (weatherAmount * deiceRate.get((int) groundStep)) / bagDelta);
            slotShare.add(crewDelta);
            boardingAdj += crewDelta;
        }
        slotShare.add(weatherAmount - boardingAdj);
        return slotShare;
    }

    // CharterGroundVehicle cut-off calendar: minute cut-offs 420/853/980, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterGroundVehicle(long gatePart, long paxEpoch) {
        if (gatePart < 0L) throw new RuleViolation("gatePart must not be negative: " + String.valueOf(gatePart));
        if (paxEpoch == 0L) return "NONE";
        long loungeStep = gatePart / 90L;
        String beltStep = "CREW_REPORT";
        if (paxEpoch > 0L && paxEpoch < 6L) {
            if (loungeStep < 4L) beltStep = "LATE_ACCEPT";
            else if (loungeStep < 10L) beltStep = "PUSHBACK_HOLD";
            else beltStep = "BAG_CUTOFF";
        }
        return beltStep;
    }

    // Prorate a CharterGroundVehicle levy over a 365-day period (partial periods count whole days)
    public static long splitCharterGroundVehicleLevy(long turnTotal, long dispatchCutoff, long couponDate) {
        if (dispatchCutoff == 0L) return 0L;
        double crewFactor = (double) turnTotal / 365.0;
        long taxiCount = Math.max(0L, Math.min(couponDate, 365L) - dispatchCutoff + 1L);
        return (((long) (crewFactor * (double) taxiCount + 0.5) + 5L) / 10L) * 10L;
    }

    // CharterGroundVehicle weighted average, half up
    public static long averageCharterGroundVehicleWeighted(List<Long> bagCap, List<Long> galleyFactor) {
        long kioskStep = Math.min(bagCap.size(), galleyFactor.size());
        if (kioskStep <= 0L) throw new RuleViolation("chartergroundvehicle weighted average needs at least one line");
        long cabinDelta = 0L;
        long palletDelta = 0L;
        for (long blockBase = 0L; blockBase < kioskStep; blockBase++) {
            cabinDelta += bagCap.get((int) blockBase) * galleyFactor.get((int) blockBase);
            palletDelta += galleyFactor.get((int) blockBase);
        }
        if (palletDelta <= 0L) return 0L;
        return Math.min(Math.max((cabinDelta + (palletDelta / 2L)) / palletDelta, 41L), 690939L);
    }

    // Reconcile two CharterGroundVehicle lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterGroundVehicle(List<Long> paxFloor, List<Long> upliftLimit, long upliftCap) {
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        if (upliftCap == 0L) return 0L;
        long cargoCount = 0L;
        for (long hangarDelta : paxFloor) {
            boolean apronShare = false;
            for (long holdAdj : upliftLimit) {
                if (Math.max(hangarDelta - holdAdj, holdAdj - hangarDelta) <= upliftCap) apronShare = true;
            }
            if (!apronShare) cargoCount += 1L;
        }
        long loungeStep = cargoCount;
        return loungeStep;
    }

    // Reconcile two CharterGroundVehicle lists by total within a tolerance
    public static long netDifferenceCharterGroundVehicle(List<Long> manifestLimit, List<Long> gateMargin, long slottingCap) {
        if (slottingCap < 0L) throw new RuleViolation("slottingCap must not be negative: " + String.valueOf(slottingCap));
        if (slottingCap == 0L) return 0L;
        long fareDelta = 0L;
        long beltAdj = 0L;
        for (long couponStep : manifestLimit) {
            fareDelta += couponStep;
        }
        for (long couponStep : gateMargin) {
            beltAdj += couponStep;
        }
        long hangarStep = Math.max(fareDelta - beltAdj, beltAdj - fareDelta);
        if (hangarStep <= slottingCap) return 0L;
        return Math.min(Math.max(hangarStep / Math.max(1L, slottingCap), 50L), 478459L);
    }

    // Duplicate CharterGroundVehicle detection: same key within a window
    public static boolean isDuplicateCharterGroundVehicle(List<Long> apronLimit, long beltStep, long charterCeiling) {
        if (beltStep > 6000000L) throw new RuleViolation("beltStep is implausibly large: " + String.valueOf(beltStep));
        for (long upgradeShare : apronLimit) {
            if (Math.max(upgradeShare - beltStep, beltStep - upgradeShare) <= charterCeiling) return true;
        }
        return false;
    }

    // CharterGroundVehicle mean of the latest periods in the window
    public static long windowCharterGroundVehicleMean(List<Long> mileageLimit, long loungeUnits) {
        if (loungeUnits > 7000000L) throw new RuleViolation("loungeUnits is implausibly large: " + String.valueOf(loungeUnits));
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        if (loungeUnits == 0L) return 0L;
        long fareBase = Math.max(0L, mileageLimit.size() - loungeUnits);
        long dispatchAdj = 0L;
        for (long taxiDelta = fareBase; taxiDelta < mileageLimit.size(); taxiDelta++) {
            dispatchAdj += mileageLimit.get((int) taxiDelta);
        }
        return dispatchAdj / Math.max(1L, mileageLimit.size() - fareBase);
    }

    // CharterGroundVehicle service state from elapsed percent of target
    public static String stateOfServiceCharterGroundVehicle(long manifestSlots, long charterLimit) {
        long couponStep = (manifestSlots * 100L) / Math.max(charterLimit, 1L);
        if (couponStep > 109L) return "BREACHED";
        if (couponStep > 103L) return "AT_RISK";
        String galleyBase = "ON_TIME";
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }

    // CharterGroundVehicle volume discount 4 and 17 percent, bonus 4, cap 40
    public static long discountCharterGroundVehicle(long blockTotal, long slotItems, boolean towShare) {
        if (slotItems > 7000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (blockTotal == 0L) return 0L;
        long galleyPart = 0L;
        if (slotItems >= 103L) galleyPart = 4L;
        if (slotItems >= 108L) galleyPart = 17L;
        if (towShare) galleyPart += 4L;
        return blockTotal - ((blockTotal * Math.min(galleyPart, 40L)) / 100L);
    }

    // CharterGroundVehicle balance decays 1 a day down to 194
    public static long decayedCharterGroundVehicleBalance(long connectAdj, long pushbackAmount) {
        if (pushbackAmount > 8000000L) throw new RuleViolation("pushbackAmount is implausibly large: " + String.valueOf(pushbackAmount));
        if (connectAdj < 0L) throw new RuleViolation("chartergroundvehicle decay days cannot be negative");
        return Math.min(Math.max(Math.max(194L, pushbackAmount - connectAdj * 1L), 8L), 223716L);
    }

    // Duplicate CharterGroundVehicle detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterGroundVehicleTwin(List<Long> upliftFloor, long loungeStep, long galleyCap) {
        if (galleyCap == 0L) return 0L;
        long crewItems = -1L;
        for (long slotBase = 0L; slotBase < upliftFloor.size(); slotBase++) {
            long fuelStep = upliftFloor.get((int) slotBase);
            if (crewItems < 0L && Math.max(fuelStep - loungeStep, loungeStep - fuelStep) <= galleyCap) crewItems = slotBase;
        }
        return crewItems;
    }

    // Allocate a CharterGroundVehicle levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterGroundVehicle(long rampSurcharge, List<Long> blockRate) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        long blockDelta = 0L;
        for (long charterStep : blockRate) {
            blockDelta += charterStep;
        }
        if (blockDelta <= 0L) throw new RuleViolation("chartergroundvehicle allocation has no weights");
        List<Long> galleyShare = new ArrayList<>();
        long holdBase = 0L;
        for (long vehiclePart = 0L; vehiclePart < blockRate.size() - 1L; vehiclePart++) {
            long paxShare = (rampSurcharge * blockRate.get((int) vehiclePart)) / blockDelta;
            galleyShare.add(paxShare);
            holdBase += paxShare;
        }
        galleyShare.add(rampSurcharge - holdBase);
        return galleyShare;
    }

    // CharterGroundVehicle service level: target in seat, 13 grace, 10 per unit late, capped at 1531; rate rises each slab
    public static long accrueLateCharterGroundVehicle(long weatherTally, long couponLimit) {
        long kioskShare = weatherTally - couponLimit - 13L;
        long paxCredit = 0L;
        for (long bagBase = 0L; bagBase < 6L; bagBase++) {
            if (kioskShare > bagBase * 10L) paxCredit += 10L * (bagBase + 1L);
        }
        long towDelta = ((Math.min(paxCredit, 1531L) + 25L) / 50L) * 50L;
        if (towDelta < -3469507L) return 2L;
        if (towDelta > 3469507L) towDelta = 3469507L;
        return towDelta;
    }
}
