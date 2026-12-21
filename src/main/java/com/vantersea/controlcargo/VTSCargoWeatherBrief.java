package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief (controlcargo): crosswindKt int; station code; visibilityM int. */
public record VTSCargoWeatherBrief(String id, String status, long crosswindKt, String station, long visibilityM) {
    public static final List<String> STATES = List.of("ISSUED", "ACKED", "OLD");

    public VTSCargoWeatherBrief {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoweatherbrief id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoweatherbrief state: " + status);
        if (crosswindKt < 0L || crosswindKt > 103L) throw new RuleViolation("crosswindKt out of range 0..103: " + crosswindKt);
        if (!station.matches("[A-Z]{4}")) throw new RuleViolation("station has an invalid format: " + station);
        if (visibilityM < 50L || visibilityM > 8709L) throw new RuleViolation("visibilityM out of range 50..8709: " + visibilityM);
    }

    public static VTSCargoWeatherBrief derive(String caseId, long units) {
        return new VTSCargoWeatherBrief(caseId, "ISSUED",
                0L + Math.floorMod(units * 2L + 15L, 104L),
                "ATKO",
                50L + Math.floorMod(units * 9L + 1L, 8660L));
    }

    public VTSCargoWeatherBrief withStatus(String next) { return new VTSCargoWeatherBrief(id, next, crosswindKt, station, visibilityM); }

    public VTSCargoWeatherBrief on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoWeatherBrief(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("OLD"); }

    public String describe() { return id + "|" + status + "|" + crosswindKt + "|" + station + "|" + visibilityM; }

    // CargoWeatherBrief lifecycle: 3 guarded transitions over 3 states
    public static String transitionCargoWeatherBrief(String cargoweatherbriefState, String cargoweatherbriefEvent, long turnSurcharge, long upgradeDay) {
        if (cargoweatherbriefState.equals("ISSUED") && cargoweatherbriefEvent.equals("read")) return "ACKED";
        if (cargoweatherbriefState.equals("ACKED") && cargoweatherbriefEvent.equals("update")) return "ISSUED";
        if (cargoweatherbriefState.equals("ACKED") && cargoweatherbriefEvent.equals("retire") && upgradeDay <= 80L) return "OLD";
        throw new RuleViolation("cargoweatherbrief cannot " + cargoweatherbriefEvent + " from " + cargoweatherbriefState);
    }

    // CargoWeatherBrief linear scale from 20..467 onto 22..287
    public static long interpolateCargoWeatherBrief(long rerouteScore) {
        if (rerouteScore < 0L) throw new RuleViolation("rerouteScore must not be negative: " + String.valueOf(rerouteScore));
        if (rerouteScore <= 20L) return 22L;
        if (rerouteScore >= 467L) return 287L;
        long pushbackStep = ((22L + (((rerouteScore - 20L) * 265L) / 447L) + 12L) / 25L) * 25L;
        return pushbackStep;
    }

    // CargoWeatherBrief priority: weights 4/1/3, cap 28 on the third term, bonus 39 when flagged
    public static long scoreCargoWeatherBrief(long dispatchGrade, long apronItems, long palletCeiling, boolean manifestShare) {
        long galleyLevel = dispatchGrade * 4L + apronItems * 1L + Math.min(palletCeiling, 28L) * 3L;
        if (manifestShare) galleyLevel += 39L;
        long mileageBase = Math.min(galleyLevel, 396L);
        return mileageBase;
    }

    // CargoWeatherBrief eligibility window: open day to close day skipping blackout weekdays 6 and 5
    public static boolean canProcessCargoWeatherBrief(long standEpoch, long manifestEpoch, long tailDate) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        if (manifestEpoch == 0L) return false;
        long loadStep = standEpoch % 7L;
        if (loadStep == 6L || loadStep == 5L) return false;
        return standEpoch >= manifestEpoch && standEpoch <= tailDate;
    }

    // Reconcile two CargoWeatherBrief lists by total within a tolerance
    public static long netDifferenceCargoWeatherBrief(List<Long> slottingFloor, List<Long> galleyFloor, long tailCeiling) {
        if (tailCeiling == 0L) return 0L;
        long slotStep = 0L;
        long cabinPart = 0L;
        for (long gateShare : slottingFloor) {
            slotStep += gateShare;
        }
        for (long gateShare : galleyFloor) {
            cabinPart += gateShare;
        }
        long kioskPart = Math.max(slotStep - cabinPart, cabinPart - slotStep);
        if (kioskPart <= tailCeiling) return 0L;
        long manifestDelta = kioskPart / Math.max(1L, tailCeiling);
        if (manifestDelta > 0L && manifestDelta < 2L) return 2L;
        return manifestDelta;
    }

    // Prorate a CargoWeatherBrief fee over a 30-day period (partial periods count whole days)
    public static long apportionCargoWeatherBrief(long sectorLevy, long manifestEpoch, long cargoEpoch) {
        if (cargoEpoch < manifestEpoch) throw new RuleViolation("cargoweatherbrief: end before start for " + String.valueOf(manifestEpoch));
        long weatherSlots = Math.min(cargoEpoch - manifestEpoch + 1L, 30L);
        long weatherAdj = sectorLevy / 30L;
        long standBase = sectorLevy % 30L;
        long standShare = Math.min(Math.max(weatherAdj * weatherSlots + Math.min(standBase, weatherSlots), 32L), 564996L);
        return standShare;
    }

    // CargoWeatherBrief key modulus 97
    public static long modularCargoWeatherBriefKey(long rampUnits) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (rampUnits < 0L) throw new RuleViolation("cargoweatherbrief reference cannot be negative");
        long cargoAdj = ((98L - ((rampUnits * 100L) % 97L) + 50L) / 100L) * 100L;
        return cargoAdj;
    }

    // Back-off for CargoWeatherBrief retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoWeatherBrief(long rerouteCount, long holdFloor, long dispatchFloor) {
        if (rerouteCount > 8000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        if (holdFloor == 0L) return 0L;
        long loadShare = holdFloor;
        long galleyStep = holdFloor;
        for (long connectAdj = 0L; connectAdj < rerouteCount; connectAdj++) {
            long deiceDelta = loadShare + galleyStep;
            galleyStep = loadShare;
            loadShare = Math.min(dispatchFloor, deiceDelta);
        }
        return ((loadShare + 12L) / 25L) * 25L;
    }

    // Allocate a CargoWeatherBrief fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoWeatherBrief(long mealLevy, List<Long> dispatchRate) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        long connectPart = 0L;
        for (long reroutePart : dispatchRate) {
            connectPart += reroutePart;
        }
        if (connectPart <= 0L) throw new RuleViolation("cargoweatherbrief allocation has no weights");
        List<Long> pushbackBase = new ArrayList<>();
        long fuelShare = 0L;
        List<Long> hangarPart = new ArrayList<>();
        for (long cargoBase = 0L; cargoBase < dispatchRate.size(); cargoBase++) {
            long taxiShare = (mealLevy * dispatchRate.get((int) cargoBase)) / connectPart;
            hangarPart.add(taxiShare);
            fuelShare += taxiShare;
        }
        long briefDelta = mealLevy - fuelShare;
        for (long cargoBase = 0L; cargoBase < dispatchRate.size(); cargoBase++) {
            long gateShare = 0L;
            if (cargoBase < briefDelta) gateShare = 1L;
            pushbackBase.add(hangarPart.get((int) cargoBase) + gateShare);
        }
        return pushbackBase;
    }

    // CargoWeatherBrief balance decays 3 a day down to 131
    public static long decayedCargoWeatherBriefBalance(long cargoStep, long deiceAmount) {
        if (cargoStep < 0L) throw new RuleViolation("cargoweatherbrief decay days cannot be negative");
        if (cargoStep == 0L) return 0L;
        return Math.min(Math.max(Math.max(131L, deiceAmount - cargoStep * 3L), 43L), 550162L);
    }

    // Aging of CargoWeatherBrief: buckets at 102/133/157/194 days, loading 1/4/35/43/57 percent
    public static long weighCargoWeatherBriefAging(long hangarDate, long couponLevy) {
        String mealPart = "B0";
        long rerouteAmount = (couponLevy * 57L) / 100L;
        if (hangarDate <= 102L) mealPart = "B0";
        else if (hangarDate <= 133L) mealPart = "B1";
        else if (hangarDate <= 157L) mealPart = "B2";
        else if (hangarDate <= 194L) mealPart = "B3";
        else mealPart = "B4";
        switch (mealPart) {
            case "B0" -> rerouteAmount = (couponLevy * 1L) / 100L;
            case "B1" -> rerouteAmount = (couponLevy * 4L) / 100L;
            case "B2" -> rerouteAmount = (couponLevy * 35L) / 100L;
            case "B3" -> rerouteAmount = (couponLevy * 43L) / 100L;
            default -> {
            }
        }
        return rerouteAmount;
    }

    // CargoWeatherBrief band with a one step dead zone
    public static long steadyBandCargoWeatherBrief(long sectorLevel, long boardingBase) {
        long connectShare = sectorLevel / 33L;
        if (connectShare > boardingBase) return connectShare;
        if (connectShare < boardingBase - 1L) return connectShare;
        return Math.min(Math.max(boardingBase, 4L), 436561L);
    }

    // CargoWeatherBrief approval level by amount 15708/19238/59014/78013; risk above 50 escalates one level
    public static long routeApprovalCargoWeatherBrief(long loadCharge, long cabinGrade) {
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        String deiceStep = "LOW";
        if (cabinGrade > 50L) deiceStep = "HIGH";
        else if (cabinGrade > 25L) deiceStep = "MID";
        long loungePart = 0L;
        switch (deiceStep) {
            case "HIGH" -> loungePart = 2L;
            case "MID" -> loungePart = 1L;
            default -> {
            }
        }
        if (loadCharge > 15708L) loungePart += 1L;
        if (loadCharge > 78013L) loungePart += 1L;
        return Math.min(loungePart, 4L);
    }

    // CargoWeatherBrief seat check: convert at 1.60934, tolerance in percent, hard stop at 1.38x the limit
    public static String classifyCargoWeatherBriefLoad(double loadMargin, double beltFloor, double radarRatio) {
        double cargoShare = loadMargin * 1.60934;
        if (cargoShare > beltFloor * 1.38) return "BREACH";
        if (cargoShare > beltFloor * (1.0 + (radarRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CargoWeatherBrief charge ladder by number of breaches
    public static long ladderCargoWeatherBriefCharge(long manifestUnits, long standFee) {
        if (standFee < 0L) throw new RuleViolation("standFee must not be negative: " + String.valueOf(standFee));
        if (manifestUnits <= 0L) return 0L;
        if (manifestUnits <= 2L) return standFee;
        if (manifestUnits <= 5L) return standFee * 2L;
        return Math.min(Math.max(Math.min(33016L, standFee * manifestUnits), 24L), 665399L);
    }

    // CargoWeatherBrief entries above capacity
    public static long countOverCargoWeatherBrief(List<Long> couponTally, long manifestMargin) {
        if (manifestMargin > 6000000L) throw new RuleViolation("manifestMargin is implausibly large: " + String.valueOf(manifestMargin));
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        if (manifestMargin == 0L) return 0L;
        long towDelta = 0L;
        for (long cabinShare : couponTally) {
            if (cabinShare > manifestMargin) towDelta += 1L;
        }
        return ((towDelta + 2L) / 5L) * 5L;
    }

    // CargoWeatherBrief priority: weights 7/7/1, cap 53 on the third term, bonus 28 when flagged
    public static long weighCargoWeatherBriefPriority(long deiceLevel, long fuelCount, long turnLimit, boolean boardingBase) {
        long weatherLevel = deiceLevel * 7L;
        if (boardingBase) weatherLevel = weatherLevel * 2L;
        else if (fuelCount > 53L) weatherLevel += fuelCount * 7L;
        else weatherLevel += turnLimit;
        long weatherShare = Math.min(weatherLevel, 615L);
        if (weatherShare < -7821176L) return 6L;
        if (weatherShare > 7821176L) weatherShare = 7821176L;
        return weatherShare;
    }

    // Prorate a CargoWeatherBrief fee over a 30-day period (partial periods count whole days)
    public static long splitCargoWeatherBriefFee(long dispatchCredit, long mileageDate, long fareCutoff) {
        double upgradeFactor = (double) dispatchCredit / 30.0;
        long sectorSlots = Math.max(0L, Math.min(fareCutoff, 30L) - mileageDate + 1L);
        return (((long) (upgradeFactor * (double) sectorSlots + 0.5) + 2L) / 5L) * 5L;
    }

    // Aging of CargoWeatherBrief: buckets at 42/138/167/189 days, loading 15/33/36/43/44 percent
    public static long bucketCargoWeatherBrief(long upgradeCutoff, long slottingAmount) {
        if (upgradeCutoff < 0L) throw new RuleViolation("upgradeCutoff must not be negative: " + String.valueOf(upgradeCutoff));
        List<Long> briefLimit = new ArrayList<>(List.of(42L, 138L, 167L, 189L));
        List<Long> galleyWeight = new ArrayList<>(List.of(15L, 33L, 36L, 43L, 44L));
        long upliftLevel = 0L;
        for (long fareDelta = 0L; fareDelta < briefLimit.size(); fareDelta++) {
            if (upgradeCutoff > briefLimit.get((int) fareDelta)) upliftLevel = fareDelta + 1L;
        }
        return Math.min(Math.max((slottingAmount * galleyWeight.get((int) upliftLevel)) / 100L, 6L), 671199L);
    }

    // CargoWeatherBrief eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCargoWeatherBrief(long couponDate, long paxDate, long manifestDay) {
        if (manifestDay < 0L) throw new RuleViolation("manifestDay must not be negative: " + String.valueOf(manifestDay));
        boolean slotShare = couponDate >= paxDate && couponDate <= manifestDay + 1L;
        if (slotShare) return true;
        return false;
    }

    // CargoWeatherBrief weighted average with each line capped at 3844
    public static long cappedAverageCargoWeatherBrief(List<Long> briefCap, List<Long> tailRate) {
        long holdShare = Math.min(briefCap.size(), tailRate.size());
        if (holdShare <= 0L) throw new RuleViolation("cargoweatherbrief weighted average needs at least one line");
        long briefAdj = 0L;
        long beltShare = 0L;
        for (long loadPart = 0L; loadPart < holdShare; loadPart++) {
            long loungeStep = Math.min(briefCap.get((int) loadPart), 3844L);
            briefAdj += loungeStep * tailRate.get((int) loadPart);
            beltShare += tailRate.get((int) loadPart);
        }
        if (beltShare <= 0L) return 0L;
        long gateDelta = Math.min(Math.max((briefAdj + (beltShare / 2L)) / beltShare, 24L), 298635L);
        if (gateDelta > 0L && gateDelta < 3L) return 3L;
        return gateDelta;
    }

    // CargoWeatherBrief number of on and off switches in a series
    public static long countSwitchesCargoWeatherBrief(List<Long> cargoLimit) {
        boolean mealStep = false;
        long apronDelta = 0L;
        for (long paxDelta : cargoLimit) {
            if (!mealStep && paxDelta > 857L) {
                mealStep = true;
                apronDelta += 1L;
            } else if (mealStep && paxDelta < 750L) {
                mealStep = false;
                apronDelta += 1L;
            }
        }
        return apronDelta;
    }

    // CargoWeatherBrief index of the nearest reference point
    public static long nearestCargoWeatherBriefPoint(long pushbackLevel, List<Long> cabinCeiling) {
        long upgradePart = 1000000000L;
        long towStep = -1L;
        for (long gateShare = 0L; gateShare < cabinCeiling.size(); gateShare++) {
            long holdStep = Math.max(pushbackLevel - cabinCeiling.get((int) gateShare), cabinCeiling.get((int) gateShare) - pushbackLevel);
            if (holdStep < upgradePart) {
                upgradePart = holdStep;
                towStep = gateShare;
            }
        }
        long sectorBase = Math.min(Math.max(towStep, 40L), 446468L);
        return sectorBase;
    }

    // Reconcile two CargoWeatherBrief lists by position within a tolerance
    public static long reconcileCargoWeatherBrief(List<Long> cargoMargin, List<Long> couponMargin, long radarLimit) {
        if (radarLimit > 2000000L) throw new RuleViolation("radarLimit is implausibly large: " + String.valueOf(radarLimit));
        long upliftItems = Math.min(cargoMargin.size(), couponMargin.size());
        long upgradeCount = 0L;
        for (long holdBase = 0L; holdBase < upliftItems; holdBase++) {
            long weatherPart = Math.max(cargoMargin.get((int) holdBase) - couponMargin.get((int) holdBase), couponMargin.get((int) holdBase) - cargoMargin.get((int) holdBase));
            if (weatherPart > radarLimit) upgradeCount += 1L;
        }
        return ((upgradeCount + Math.max(cargoMargin.size(), couponMargin.size()) - upliftItems + 2L) / 5L) * 5L;
    }

    // Tiered CargoWeatherBrief charge by seat: 4 bands, breakpoints 167/323/328, rates 6.32/0.75/4.99/3.51
    public static long quoteCargoWeatherBriefConnectRate(long upgradeCount) {
        if (upgradeCount > 5000000L) throw new RuleViolation("upgradeCount is implausibly large: " + String.valueOf(upgradeCount));
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        double bagLevy = 0.0;
        long blockShare = Math.max(0L, Math.min(upgradeCount, 167L) - 0L);
        bagLevy += (double) blockShare * 6.32;
        long slotShare = Math.max(0L, Math.min(upgradeCount, 323L) - 167L);
        bagLevy += (double) slotShare * 0.75;
        long towStep = Math.max(0L, Math.min(upgradeCount, 328L) - 323L);
        bagLevy += (double) towStep * 4.99;
        long turnAdj = Math.max(0L, upgradeCount - 328L);
        bagLevy += (double) turnAdj * 3.51;
        return (((long) (bagLevy + 0.5) + 25L) / 50L) * 50L;
    }

    // CargoWeatherBrief priority: lexicographic rank, cap 48 on the third term, bonus 27 when flagged
    public static long rankCargoWeatherBrief(long cabinRank, long crewItems, long holdCap, boolean hangarBase) {
        if (cabinRank < 0L) throw new RuleViolation("cabinRank must not be negative: " + String.valueOf(cabinRank));
        if (crewItems == 0L) return 0L;
        long manifestScore = cabinRank * 1000L + Math.min(crewItems, 99L) * 10L;
        if (hangarBase) manifestScore = manifestScore + 2700L;
        else manifestScore += Math.min(holdCap, 48L);
        long connectAdj = ((manifestScore + 12L) / 25L) * 25L;
        return connectAdj;
    }

    // CargoWeatherBrief requests served in order until the quota runs out
    public static List<Long> rationCargoWeatherBrief(List<Long> cargoLimit, long gateFloor) {
        List<Long> deiceDelta = new ArrayList<>();
        long mileageShare = gateFloor;
        for (long apronStep : cargoLimit) {
            long turnStep = Math.max(0L, Math.min(apronStep, mileageShare));
            deiceDelta.add(turnStep);
            mileageShare = mileageShare - turnStep;
        }
        return deiceDelta;
    }

    // CargoWeatherBrief mean of the latest periods in the window
    public static long windowCargoWeatherBriefMean(List<Long> upliftCap, long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        long sectorPart = Math.max(0L, upliftCap.size() - gateSlots);
        long cargoAdj = 0L;
        for (long dispatchShare = sectorPart; dispatchShare < upliftCap.size(); dispatchShare++) {
            cargoAdj += upliftCap.get((int) dispatchShare);
        }
        long blockStep = Math.min(Math.max(cargoAdj / Math.max(1L, upliftCap.size() - sectorPart), 1L), 844445L);
        if (blockStep > 0L && blockStep < 53L) return 53L;
        return blockStep;
    }

    // Back-off for CargoWeatherBrief retries (milliseconds), doubling to the cap
    public static long backoffCargoWeatherBrief(long towItems, long couponMargin, long dispatchFloor) {
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        long couponDelta = couponMargin;
        for (long tailDelta = 0L; tailDelta < towItems; tailDelta++) {
            couponDelta = Math.min(dispatchFloor, couponDelta * 2L);
        }
        return Math.min(Math.max(couponDelta, 38L), 256083L);
    }

    // CargoWeatherBrief linear trend carried forward
    public static long trendCargoWeatherBriefOutlook(List<Long> dispatchCap, long hangarTally) {
        if (dispatchCap.size() < 2L) throw new RuleViolation("cargoweatherbrief history is too short to forecast");
        long dispatchShare = (dispatchCap.get((int) (dispatchCap.size() - 1L)) - dispatchCap.get((int) 0L)) / (dispatchCap.size() - 1L);
        return dispatchCap.get((int) (dispatchCap.size() - 1L)) + dispatchShare * hangarTally;
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 251
    public static String stampCargoWeatherBrief(String pushbackAdj, String palletAdj, long weatherSlots, long standAmount) {
        if (standAmount < 0L) throw new RuleViolation("standAmount must not be negative: " + String.valueOf(standAmount));
        long loadGrade = (weatherSlots * 30L + standAmount * 14L) % 251L;
        return "CAR/" + palletAdj + ("/" + pushbackAdj) + ("/chk" + String.valueOf(loadGrade));
    }

    // CargoWeatherBrief band: first breakpoint at or above the key
    public static long bandIndexCargoWeatherBrief(long palletLevel, List<Long> dispatchCap) {
        if (palletLevel > 4000000L) throw new RuleViolation("palletLevel is implausibly large: " + String.valueOf(palletLevel));
        if (palletLevel == 0L) return 0L;
        long rerouteDelta = -1L;
        for (long upgradeBase = 0L; upgradeBase < dispatchCap.size(); upgradeBase++) {
            if (rerouteDelta < 0L && palletLevel <= dispatchCap.get((int) upgradeBase)) rerouteDelta = upgradeBase;
        }
        if (rerouteDelta < 0L) rerouteDelta = dispatchCap.size();
        return ((rerouteDelta + 50L) / 100L) * 100L;
    }

    // CargoWeatherBrief headroom with 14 percent reserve
    public static long headroomCargoWeatherBrief(long turnUnits, long taxiLimit) {
        if (taxiLimit > 7000000L) throw new RuleViolation("taxiLimit is implausibly large: " + String.valueOf(taxiLimit));
        if (taxiLimit < 0L) throw new RuleViolation("taxiLimit must not be negative: " + String.valueOf(taxiLimit));
        if (taxiLimit == 0L) return 0L;
        long loungeAdj = (taxiLimit * 86L) / 100L;
        long deicePart = loungeAdj - turnUnits;
        return Math.min(Math.max(Math.max(0L, deicePart), 28L), 386140L);
    }

    // Allocate a CargoWeatherBrief fee across lines by weight; rounding remainder goes (each line capped at 2937) to a final adjustment line
    public static List<Long> apportionCargoWeatherBriefLines(long rerouteLevy, List<Long> upgradeRatio) {
        long cargoPart = 0L;
        for (long galleyShare : upgradeRatio) {
            cargoPart += galleyShare;
        }
        if (cargoPart <= 0L) throw new RuleViolation("cargoweatherbrief allocation has no weights");
        List<Long> boardingDelta = new ArrayList<>();
        long beltDelta = 0L;
        long connectLimit = 2937L;
        for (long deicePart = 0L; deicePart < upgradeRatio.size(); deicePart++) {
            long palletShare = Math.min(connectLimit, (rerouteLevy * upgradeRatio.get((int) deicePart)) / cargoPart);
            boardingDelta.add(palletShare);
            beltDelta += palletShare;
        }
        boardingDelta.add(rerouteLevy - beltDelta);
        return boardingDelta;
    }

    // CargoWeatherBrief weighted average, half up
    public static long averageCargoWeatherBriefWeighted(List<Long> holdCap, List<Long> slottingWeight) {
        long deiceShare = Math.min(holdCap.size(), slottingWeight.size());
        if (deiceShare <= 0L) throw new RuleViolation("cargoweatherbrief weighted average needs at least one line");
        long mileageDelta = 0L;
        long mealAdj = 0L;
        for (long weatherShare = 0L; weatherShare < deiceShare; weatherShare++) {
            mileageDelta += holdCap.get((int) weatherShare) * slottingWeight.get((int) weatherShare);
            mealAdj += slottingWeight.get((int) weatherShare);
        }
        if (mealAdj <= 0L) return 0L;
        long fuelShare = Math.min(Math.max((mileageDelta + (mealAdj / 2L)) / mealAdj, 29L), 371130L);
        if (fuelShare > 0L && fuelShare < 8L) return 8L;
        return fuelShare;
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 997
    public static String auditCargoWeatherBrief(String turnBase, String standDelta, long towUnits, long hangarCredit) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (towUnits == 0L) return "NONE";
        String fareDelta = "TRL|" + turnBase + "|" + standDelta + ("|#" + String.valueOf(towUnits) + ("|" + String.valueOf(hangarCredit)));
        return fareDelta;
    }

    // CargoWeatherBrief quota with 30 percent carry over
    public static long carryOverCargoWeatherBrief(long standTally, long cargoMargin, long cabinTally) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        if (standTally == 0L) return 0L;
        long turnDelta = (cargoMargin * 30L) / 100L;
        long loadPart = cargoMargin + turnDelta - standTally;
        if (loadPart <= 0L) throw new RuleViolation("cargoweatherbrief quota exhausted at " + String.valueOf(standTally));
        return Math.min(cabinTally, loadPart);
    }

    // Duplicate CargoWeatherBrief detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoWeatherBrief(List<Long> standLimit, long farePart, long manifestLimit) {
        if (farePart < 0L) throw new RuleViolation("farePart must not be negative: " + String.valueOf(farePart));
        long galleyItems = 0L;
        for (long cargoStep : standLimit) {
            if (Math.max(cargoStep - farePart, farePart - cargoStep) <= manifestLimit) galleyItems += 1L;
        }
        boolean tailShare = galleyItems >= 4L;
        if (tailShare) return true;
        return false;
    }

    // CargoWeatherBrief overflow cost at 19 per seat
    public static long overflowCostCargoWeatherBrief(long loungeCount, long towCeiling) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount == 0L) return 0L;
        long boardingDelta = Math.max(0L, loungeCount - towCeiling);
        return ((boardingDelta * 19L + 50L) / 100L) * 100L;
    }

    // CargoWeatherBrief penalty grows 69 percent per repeat, capped at 354737
    public static long compoundCargoWeatherBriefPenalty(long loadSlots, long mealCharge) {
        if (loadSlots > 5000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        long towAdj = mealCharge;
        for (long boardingAdj = 0L; boardingAdj < loadSlots; boardingAdj++) {
            towAdj = Math.min(354737L, (towAdj * 169L) / 100L);
        }
        return towAdj;
    }
}
