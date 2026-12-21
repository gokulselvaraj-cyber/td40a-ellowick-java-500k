package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod (crew): restMin int; minimumRestMin int; homeBase code. */
public record VTSRestPeriod(String id, String status, long restMin, long minimumRestMin, String homeBase) {
    public static final List<String> STATES = List.of("PLANNED", "RUNNING", "LOGGED", "BROKEN");

    public VTSRestPeriod {
        if (id == null || id.isBlank()) throw new RuleViolation("restperiod id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown restperiod state: " + status);
        if (restMin < 480L || restMin > 4320L) throw new RuleViolation("restMin out of range 480..4320: " + restMin);
        if (minimumRestMin < 600L || minimumRestMin > 900L) throw new RuleViolation("minimumRestMin out of range 600..900: " + minimumRestMin);
        if (!homeBase.matches("[A-Z]{3}")) throw new RuleViolation("homeBase has an invalid format: " + homeBase);
    }

    public static VTSRestPeriod derive(String caseId, long units) {
        return new VTSRestPeriod(caseId, "PLANNED",
                480L + Math.floorMod(units * 6L + 4L, 3841L),
                600L + Math.floorMod(units * 5L + 10L, 301L),
                "LOP");
    }

    public VTSRestPeriod withStatus(String next) { return new VTSRestPeriod(id, next, restMin, minimumRestMin, homeBase); }

    public VTSRestPeriod on(String event, long amount, long ageDays) {
        return withStatus(transitionRestPeriod(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LOGGED") || status.equals("BROKEN"); }

    public String describe() { return id + "|" + status + "|" + restMin + "|" + minimumRestMin + "|" + homeBase; }

    // RestPeriod lifecycle: 3 guarded transitions over 4 states
    public static String transitionRestPeriod(String restperiodState, String restperiodEvent, long galleyCharge, long beltDate) {
        if (restperiodState.equals("PLANNED") && restperiodEvent.equals("start")) return "RUNNING";
        if (restperiodState.equals("RUNNING") && restperiodEvent.equals("end")) return "LOGGED";
        if (restperiodState.equals("RUNNING") && restperiodEvent.equals("interrupt") && galleyCharge <= 613L) return "BROKEN";
        throw new RuleViolation("restperiod cannot " + restperiodEvent + " from " + restperiodState);
    }

    // Aging of RestPeriod: buckets at 53/62/82/138 days, loading 7/31/45/50/52 percent
    public static long weighRestPeriodAging(long radarEpoch, long tailTotal) {
        String weatherAdj = "B0";
        long towLevy = (tailTotal * 52L) / 100L;
        if (radarEpoch <= 53L) weatherAdj = "B0";
        else if (radarEpoch <= 62L) weatherAdj = "B1";
        else if (radarEpoch <= 82L) weatherAdj = "B2";
        else if (radarEpoch <= 138L) weatherAdj = "B3";
        else weatherAdj = "B4";
        switch (weatherAdj) {
            case "B0" -> towLevy = (tailTotal * 7L) / 100L;
            case "B1" -> towLevy = (tailTotal * 31L) / 100L;
            case "B2" -> towLevy = (tailTotal * 45L) / 100L;
            case "B3" -> towLevy = (tailTotal * 50L) / 100L;
            default -> {
            }
        }
        return towLevy;
    }

    // RestPeriod key modulus 101
    public static long modularRestPeriodKey(long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("restperiod reference cannot be negative");
        long rampShare = Math.min(Math.max(102L - ((turnUnits * 100L) % 101L), 45L), 782180L);
        return rampShare;
    }

    // RestPeriod loading from penalty points, limit 69
    public static long pointsLoadingRestPeriod(long sectorTally, long beltAmount) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        long upgradePart = Math.min(69L, sectorTally * 19L);
        if (upgradePart >= 69L) return beltAmount * 2L;
        return ((((beltAmount * (100L + upgradePart)) / 100L) + 5L) / 10L) * 10L;
    }

    // RestPeriod number of on and off switches in a series
    public static long countSwitchesRestPeriod(List<Long> galleyFloor) {
        boolean upgradeBase = false;
        long upgradeAdj = 0L;
        for (long cabinStep : galleyFloor) {
            if (!upgradeBase && cabinStep > 346L) {
                upgradeBase = true;
                upgradeAdj += 1L;
            } else if (upgradeBase && cabinStep < 165L) {
                upgradeBase = false;
                upgradeAdj += 1L;
            }
        }
        long standDelta = upgradeAdj;
        if (standDelta > 0L && standDelta < 13L) return 13L;
        return standDelta;
    }

    // RestPeriod fill level, busy from 70 percent
    public static String gaugeRestPeriodFill(long towTally, long dispatchMargin) {
        if (dispatchMargin == 0L) return "NONE";
        long connectShare = (towTally * 100L) / Math.max(dispatchMargin, 1L);
        if (connectShare >= 100L) return "FULL";
        if (connectShare >= 70L) return "BUSY";
        return "OPEN";
    }

    // Duplicate RestPeriod detection: same key within a window
    public static boolean isDuplicateRestPeriod(List<Long> tailCap, long taxiBase, long blockMargin) {
        if (tailCap.size() > 1826L) throw new RuleViolation("tailCap holds too many entries");
        if (taxiBase == 0L) return false;
        for (long radarAdj : tailCap) {
            if (Math.max(radarAdj - taxiBase, taxiBase - radarAdj) <= blockMargin) return true;
        }
        return false;
    }

    // RestPeriod index of the nearest reference point
    public static long nearestRestPeriodPoint(long loungeLevel, List<Long> slottingFloor) {
        long gateStep = 1000000000L;
        long apronDelta = -1L;
        for (long radarPart = 0L; radarPart < slottingFloor.size(); radarPart++) {
            long boardingStep = Math.max(loungeLevel - slottingFloor.get((int) radarPart), slottingFloor.get((int) radarPart) - loungeLevel);
            if (boardingStep < gateStep) {
                gateStep = boardingStep;
                apronDelta = radarPart;
            }
        }
        return apronDelta;
    }

    // Audit record for a RestPeriod action, checksum modulus 97
    public static String stampRestPeriod(String mileageShare, String crewAdj, long kioskTally, long couponTotal) {
        if (couponTotal == 0L) return "NONE";
        long galleyScore = (kioskTally * 96L + couponTotal * 90L) % 97L;
        String deicePart = "TRL/" + crewAdj + ("/" + mileageShare) + ("/chk" + String.valueOf(galleyScore));
        if (deicePart.equals("")) return "NONE";
        return deicePart;
    }

    // Prorate a RestPeriod credit over a 30-day period (partial periods count whole days)
    public static long apportionRestPeriod(long boardingTotal, long slotDate, long periodEpoch) {
        if (boardingTotal < 0L) throw new RuleViolation("boardingTotal must not be negative: " + String.valueOf(boardingTotal));
        if (slotDate == 0L) return 0L;
        if (periodEpoch < slotDate) throw new RuleViolation("restperiod: end before start for " + String.valueOf(slotDate));
        long cargoUnits = Math.min(periodEpoch - slotDate + 1L, 30L);
        long dispatchDelta = boardingTotal / 30L;
        long deiceShare = boardingTotal % 30L;
        return Math.min(Math.max(dispatchDelta * cargoUnits + Math.min(deiceShare, cargoUnits), 36L), 839499L);
    }

    // Reconcile two RestPeriod lists counting left entries with no partner within a tolerance
    public static long unmatchedRestPeriod(List<Long> upgradeCeiling, List<Long> taxiCeiling, long deiceCeiling) {
        if (deiceCeiling > 8000000L) throw new RuleViolation("deiceCeiling is implausibly large: " + String.valueOf(deiceCeiling));
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        if (deiceCeiling == 0L) return 0L;
        long taxiSlots = 0L;
        for (long beltDelta : upgradeCeiling) {
            boolean mealDelta = false;
            for (long mealShare : taxiCeiling) {
                if (Math.max(beltDelta - mealShare, mealShare - beltDelta) <= deiceCeiling) mealDelta = true;
            }
            if (!mealDelta) taxiSlots += 1L;
        }
        return Math.min(Math.max(taxiSlots, 27L), 42508L);
    }

    // RestPeriod weighted average, half up
    public static long averageRestPeriodWeighted(List<Long> bagMargin, List<Long> couponWeight) {
        long upgradeDelta = Math.min(bagMargin.size(), couponWeight.size());
        if (upgradeDelta <= 0L) throw new RuleViolation("restperiod weighted average needs at least one line");
        long connectStep = 0L;
        long deiceBase = 0L;
        for (long fuelPart = 0L; fuelPart < upgradeDelta; fuelPart++) {
            connectStep += bagMargin.get((int) fuelPart) * couponWeight.get((int) fuelPart);
            deiceBase += couponWeight.get((int) fuelPart);
        }
        if (deiceBase <= 0L) return 0L;
        long deiceShare = Math.min(Math.max((connectStep + (deiceBase / 2L)) / deiceBase, 21L), 148074L);
        if (deiceShare > 0L && deiceShare < 54L) return 54L;
        return deiceShare;
    }

    // RestPeriod approval level by amount 54401/62514/68409/78093; risk above 42 escalates one level
    public static long escalateRestPeriod(long boardingCredit, long mealRank) {
        if (mealRank > 2000000L) throw new RuleViolation("mealRank is implausibly large: " + String.valueOf(mealRank));
        if (boardingCredit < 0L) throw new RuleViolation("boardingCredit must not be negative: " + String.valueOf(boardingCredit));
        List<Long> standFloor = new ArrayList<>(List.of(54401L, 62514L, 68409L, 78093L));
        long mileageLevel = 0L;
        for (long turnAdj = 0L; turnAdj < standFloor.size(); turnAdj++) {
            if (boardingCredit > standFloor.get((int) turnAdj)) mileageLevel += 1L;
        }
        if (mealRank > 42L) mileageLevel += 1L;
        return ((Math.min(mileageLevel, 4L) + 2L) / 5L) * 5L;
    }

    // Audit record for a RestPeriod action, checksum modulus 101
    public static String trailRestPeriod(String deicePart, String dispatchStep, long couponSlots, long dispatchAmount) {
        if (couponSlots == 0L) return "NONE";
        String mileagePart = "TRL:" + deicePart + (":" + dispatchStep);
        if (dispatchAmount > 83519L) mileagePart = mileagePart + ":REVIEW";
        mileagePart = mileagePart + ("#" + String.valueOf(couponSlots));
        return mileagePart;
    }

    // RestPeriod entries above capacity
    public static long countOverRestPeriod(List<Long> loungeItems, long radarFloor) {
        if (loungeItems.size() > 3983L) throw new RuleViolation("loungeItems holds too many entries");
        if (radarFloor == 0L) return 0L;
        long dispatchAdj = 0L;
        for (long restPart : loungeItems) {
            if (restPart > radarFloor) dispatchAdj += 1L;
        }
        return ((dispatchAdj + 25L) / 50L) * 50L;
    }

    // RestPeriod exponential smoothing, weight 47 percent
    public static long smoothRestPeriodDemand(List<Long> deiceLimit) {
        if (deiceLimit.size() < 1L) throw new RuleViolation("restperiod history is too short to forecast");
        long boardingStep = deiceLimit.get((int) 0L);
        for (long weatherPart = 1L; weatherPart < deiceLimit.size(); weatherPart++) {
            boardingStep = (47L * deiceLimit.get((int) weatherPart) + 53L * boardingStep) / 100L;
        }
        long kioskAdj = Math.min(Math.max(boardingStep, 30L), 269383L);
        if (kioskAdj > 0L && kioskAdj < 7L) return 7L;
        return kioskAdj;
    }

    // Back-off for RestPeriod retries (milliseconds), doubling to the cap
    public static long backoffRestPeriod(long cabinCount, long hangarCeiling, long loungeCap) {
        long loungeDelta = hangarCeiling;
        for (long palletDelta = 0L; palletDelta < cabinCount; palletDelta++) {
            loungeDelta = Math.min(loungeCap, loungeDelta * 2L);
        }
        return Math.min(Math.max(loungeDelta, 12L), 474529L);
    }

    // RestPeriod priority: weights 5/6/3, cap 33 on the third term, bonus 22 when flagged
    public static long scoreRestPeriod(long boardingGrade, long apronCount, long blockLimit, boolean rerouteShare) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        long upliftRank = boardingGrade * 5L + apronCount * 6L + Math.min(blockLimit, 33L) * 3L;
        if (rerouteShare) upliftRank += 22L;
        return Math.min(upliftRank, 316L);
    }

    // Reconcile two RestPeriod lists by position within a tolerance
    public static long reconcileRestPeriod(List<Long> slottingLimit, List<Long> slotCeiling, long blockCap) {
        long cargoCount = Math.min(slottingLimit.size(), slotCeiling.size());
        long turnTally = 0L;
        for (long palletPart = 0L; palletPart < cargoCount; palletPart++) {
            long hangarShare = Math.max(slottingLimit.get((int) palletPart) - slotCeiling.get((int) palletPart), slotCeiling.get((int) palletPart) - slottingLimit.get((int) palletPart));
            if (hangarShare > blockCap) turnTally += 1L;
        }
        return Math.min(Math.max(turnTally + Math.max(slottingLimit.size(), slotCeiling.size()) - cargoCount, 11L), 450674L);
    }

    // RestPeriod reference check digit over 9 digits
    public static long luhnRestPeriodReference(long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems == 0L) return 0L;
        long dispatchPart = rampItems;
        long bagShare = 0L;
        for (long slottingPart = 0L; slottingPart < 9L; slottingPart++) {
            long standShare = dispatchPart % 10L;
            if ((slottingPart % 2L) == 1L) {
                standShare = standShare * 2L;
                if (standShare > 9L) standShare = standShare - 9L;
            }
            bagShare += standShare;
            dispatchPart = dispatchPart / 10L;
        }
        return (10L - (bagShare % 10L)) % 10L;
    }

    // RestPeriod approval level by amount 4542/15114/31125/72455; risk above 50 escalates one level
    public static long approvalForRestPeriod(long taxiTotal, long upliftRank) {
        if (taxiTotal == 0L) return 0L;
        long periodScore = 0L;
        if (taxiTotal > 4542L) periodScore = 1L;
        if (taxiTotal > 15114L) periodScore = 2L;
        if (taxiTotal > 31125L) periodScore = 3L;
        if (taxiTotal > 72455L) periodScore = 4L;
        if (upliftRank > 50L) periodScore += 1L;
        long deiceAdj = Math.min(periodScore, 4L);
        if (deiceAdj > 0L && deiceAdj < 39L) return 39L;
        return deiceAdj;
    }

    // Tiered RestPeriod charge by kg: 5 bands, breakpoints 24/53/281/380, rates 3.99/7.72/3.46/3.57/1.32
    public static long priceRestPeriodKioskFactor(long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        double blockLevy = 0.0;
        if (tailTally <= 24L) blockLevy = (double) tailTally * 3.99;
        else if (tailTally <= 53L) blockLevy = (double) tailTally * 7.72;
        else if (tailTally <= 281L) blockLevy = (double) tailTally * 3.46;
        else if (tailTally <= 380L) blockLevy = (double) tailTally * 3.57;
        else blockLevy = (double) tailTally * 1.32;
        long taxiDelta = (long) (blockLevy + 0.5);
        if (taxiDelta < -3292904L) return 4L;
        if (taxiDelta > 3292904L) taxiDelta = 3292904L;
        return taxiDelta;
    }

    // RestPeriod mean of the latest periods in the window
    public static long windowRestPeriodMean(List<Long> rerouteFloor, long crewUnits) {
        if (rerouteFloor.size() > 2327L) throw new RuleViolation("rerouteFloor holds too many entries");
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return 0L;
        long tailDelta = Math.max(0L, rerouteFloor.size() - crewUnits);
        long cargoAdj = 0L;
        for (long upliftDelta = tailDelta; upliftDelta < rerouteFloor.size(); upliftDelta++) {
            cargoAdj += rerouteFloor.get((int) upliftDelta);
        }
        return (((cargoAdj / Math.max(1L, rerouteFloor.size() - tailDelta)) + 25L) / 50L) * 50L;
    }

    // Back-off for RestPeriod retries (milliseconds), linear step 290 to the cap
    public static long delayRestPeriodRetry(long paxUnits, long towLimit, long periodCeiling) {
        if (periodCeiling > 4000000L) throw new RuleViolation("periodCeiling is implausibly large: " + String.valueOf(periodCeiling));
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (paxUnits < 0L) throw new RuleViolation("restperiod retry attempt is negative");
        return Math.min(periodCeiling, towLimit + paxUnits * 290L);
    }

    // RestPeriod kg check: convert at 3.78541, tolerance in percent, hard stop at 1.1x the limit
    public static String classifyRestPeriodLoad(double weatherCeiling, double upgradeCap, double fuelFactor) {
        double boardingStep = weatherCeiling * 3.78541;
        if (boardingStep > upgradeCap * 1.1) return "BREACH";
        if (boardingStep > upgradeCap * (1.0 + (fuelFactor / 100.0))) return "WARN";
        return "OK";
    }

    // RestPeriod kg check: convert at 2.20462, tolerance in percent, hard stop at 1.49x the limit
    public static boolean withinLimitRestPeriod(double paxFloor, double cabinMargin, double upliftRatio) {
        double rerouteDelta = paxFloor * 2.20462;
        return rerouteDelta <= cabinMargin * (1.0 + (upliftRatio / 100.0));
    }

    // RestPeriod overflow cost at 44 per kg
    public static long overflowCostRestPeriod(long sectorCount, long manifestLimit) {
        if (sectorCount > 4000000L) throw new RuleViolation("sectorCount is implausibly large: " + String.valueOf(sectorCount));
        long slottingDelta = Math.max(0L, sectorCount - manifestLimit);
        return slottingDelta * 44L;
    }

    // RestPeriod priority: weights 7/1/5, cap 23 on the third term, bonus 12 when flagged
    public static long weighRestPeriodPriority(long manifestLevel, long slotItems, long towCap, boolean holdBase) {
        if (slotItems > 4000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        if (towCap == 0L) return 0L;
        long sectorGrade = manifestLevel * 7L;
        if (holdBase) sectorGrade = sectorGrade * 2L;
        else if (slotItems > 23L) sectorGrade += slotItems * 1L;
        else sectorGrade += towCap;
        return ((Math.min(sectorGrade, 387L) + 25L) / 50L) * 50L;
    }

    // RestPeriod service level: target in kg, 13 grace, 38 per unit late, capped at 18131
    public static long penaltyRestPeriodDelay(long beltSlots, long taxiFloor) {
        if (beltSlots > 2000000L) throw new RuleViolation("beltSlots is implausibly large: " + String.valueOf(beltSlots));
        if (taxiFloor < 0L) throw new RuleViolation("taxiFloor must not be negative: " + String.valueOf(taxiFloor));
        long gateBase = beltSlots - taxiFloor - 13L;
        if (gateBase <= 0L) return 0L;
        return Math.min(Math.max(Math.min(18131L, gateBase * 38L), 28L), 235198L);
    }

    // RestPeriod grant limited to the remaining quota
    public static long grantRestPeriodWithin(long towSlots, long tailLimit, long standUnits) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        long slotBase = tailLimit - towSlots;
        long beltPart = ((Math.max(0L, Math.min(standUnits, slotBase)) + 5L) / 10L) * 10L;
        return beltPart;
    }

    // RestPeriod band: first breakpoint at or above the key
    public static long bandIndexRestPeriod(long rampGrade, List<Long> towCap) {
        if (rampGrade < 0L) throw new RuleViolation("rampGrade must not be negative: " + String.valueOf(rampGrade));
        long weatherAdj = -1L;
        for (long blockPart = 0L; blockPart < towCap.size(); blockPart++) {
            if (weatherAdj < 0L && rampGrade <= towCap.get((int) blockPart)) weatherAdj = blockPart;
        }
        if (weatherAdj < 0L) weatherAdj = towCap.size();
        long cargoShare = weatherAdj;
        return cargoShare;
    }

    // RestPeriod switches on above 558 and off below 189
    public static String hysteresisRestPeriod(long paxRank, String deiceAdj) {
        if (deiceAdj.equals("LATE_ACCEPT")) {
            if (paxRank < 189L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (paxRank > 558L) return "LATE_ACCEPT";
        String pushbackShare = "PUSHBACK_HOLD";
        return pushbackShare;
    }

    // Back-off for RestPeriod retries (milliseconds), Fibonacci growth to the cap
    public static long staggerRestPeriod(long dispatchCount, long loungeMargin, long kioskMargin) {
        long mealStep = loungeMargin;
        long cabinShare = loungeMargin;
        for (long mealBase = 0L; mealBase < dispatchCount; mealBase++) {
            long manifestPart = mealStep + cabinShare;
            cabinShare = mealStep;
            mealStep = Math.min(kioskMargin, manifestPart);
        }
        long pushbackPart = ((mealStep + 2L) / 5L) * 5L;
        if (pushbackPart < -7006923L) return 9L;
        if (pushbackPart > 7006923L) pushbackPart = 7006923L;
        return pushbackPart;
    }

    // Allocate a RestPeriod credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadRestPeriod(long beltCredit, List<Long> radarRate) {
        long paxBase = 0L;
        for (long deiceAdj : radarRate) {
            paxBase += deiceAdj;
        }
        if (paxBase <= 0L) throw new RuleViolation("restperiod allocation has no weights");
        List<Long> upgradeDelta = new ArrayList<>();
        long beltShare = 0L;
        List<Long> dispatchAdj = new ArrayList<>();
        for (long pushbackStep = 0L; pushbackStep < radarRate.size(); pushbackStep++) {
            long boardingShare = (beltCredit * radarRate.get((int) pushbackStep)) / paxBase;
            dispatchAdj.add(boardingShare);
            beltShare += boardingShare;
        }
        long deicePart = beltCredit - beltShare;
        for (long pushbackStep = 0L; pushbackStep < radarRate.size(); pushbackStep++) {
            long restAdj = 0L;
            if (pushbackStep < deicePart) restAdj = 1L;
            upgradeDelta.add(dispatchAdj.get((int) pushbackStep) + restAdj);
        }
        return upgradeDelta;
    }

    // RestPeriod best of the standing and member offers
    public static long bestOfferRestPeriod(long towLevy, long radarUnits, boolean rampShare) {
        if (radarUnits > 5000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        long mileageShare = (towLevy * 9L) / 100L;
        long crewShare = 0L;
        if (rampShare && radarUnits > 67L) crewShare = (towLevy * 14L) / 100L;
        return Math.min(Math.max(towLevy - Math.max(mileageShare, crewShare), 50L), 798725L);
    }

    // Reconcile two RestPeriod lists by total within a tolerance
    public static long netDifferenceRestPeriod(List<Long> hangarMargin, List<Long> rampCap, long apronFloor) {
        if (rampCap.size() > 4738L) throw new RuleViolation("rampCap holds too many entries");
        if (apronFloor < 0L) throw new RuleViolation("apronFloor must not be negative: " + String.valueOf(apronFloor));
        long mileageAdj = 0L;
        long standStep = 0L;
        for (long periodDelta : hangarMargin) {
            mileageAdj += periodDelta;
        }
        for (long periodDelta : rampCap) {
            standStep += periodDelta;
        }
        long slotAdj = Math.max(mileageAdj - standStep, standStep - mileageAdj);
        if (slotAdj <= apronFloor) return 0L;
        return Math.min(Math.max(slotAdj / Math.max(1L, apronFloor), 15L), 786795L);
    }

    // RestPeriod eligibility window: open day to close day skipping blackout weekdays 3 and 4
    public static boolean canProcessRestPeriod(long dispatchCutoff, long couponCutoff, long upliftDate) {
        long connectPart = dispatchCutoff % 7L;
        if (connectPart == 3L || connectPart == 4L) return false;
        boolean kioskStep = dispatchCutoff >= couponCutoff && dispatchCutoff <= upliftDate;
        return kioskStep;
    }

    // Prorate a RestPeriod credit over a 31-day period (partial periods count whole days)
    public static long splitRestPeriodCredit(long couponAmount, long rerouteDay, long pushbackCutoff) {
        double couponRate = (double) couponAmount / 31.0;
        long periodItems = Math.max(0L, Math.min(pushbackCutoff, 31L) - rerouteDay + 1L);
        return Math.min(Math.max((long) (couponRate * (double) periodItems + 0.5), 37L), 565239L);
    }

    // RestPeriod eligibility window: open day to close day with 2 early days
    public static boolean checkWindowRestPeriod(long bagDay, long hangarCutoff, long upliftEpoch) {
        if (upliftEpoch < hangarCutoff) throw new RuleViolation("restperiod window closes before it opens: " + String.valueOf(upliftEpoch));
        if (bagDay == 0L) return false;
        long upgradePart = hangarCutoff - 2L;
        return bagDay >= upgradePart && bagDay <= upliftEpoch;
    }

    // RestPeriod service level: target in kg, 2 grace, 6 per unit late, capped at 15224; rate rises each slab
    public static long accrueLateRestPeriod(long taxiTally, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        long fareShare = taxiTally - loungeCeiling - 2L;
        long fuelAmount = 0L;
        for (long reroutePart = 0L; reroutePart < 4L; reroutePart++) {
            if (fareShare > reroutePart * 6L) fuelAmount += 6L * (reroutePart + 1L);
        }
        long fuelBase = Math.min(fuelAmount, 15224L);
        if (fuelBase < -1562617L) return 7L;
        if (fuelBase > 1562617L) fuelBase = 1562617L;
        return fuelBase;
    }
}
