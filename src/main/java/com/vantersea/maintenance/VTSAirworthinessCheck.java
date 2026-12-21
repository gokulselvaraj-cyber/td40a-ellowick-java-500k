package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck (maintenance): checkType oneof; intervalHours int; overrunHours int. */
public record VTSAirworthinessCheck(String id, String status, String checkType, long intervalHours, long overrunHours) {
    public static final List<String> STATES = List.of("DUE", "INPROGRESS", "VALID");

    public VTSAirworthinessCheck {
        if (id == null || id.isBlank()) throw new RuleViolation("airworthinesscheck id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown airworthinesscheck state: " + status);
        if (!List.of("A", "B", "C").contains(checkType)) throw new RuleViolation("checkType must be one of A/B/C: " + checkType);
        if (intervalHours < 100L || intervalHours > 9000L) throw new RuleViolation("intervalHours out of range 100..9000: " + intervalHours);
        if (overrunHours < 0L || overrunHours > 60L) throw new RuleViolation("overrunHours out of range 0..60: " + overrunHours);
    }

    public static VTSAirworthinessCheck derive(String caseId, long units) {
        return new VTSAirworthinessCheck(caseId, "DUE",
                ((units % 2L == 0L) ? "A" : "C"),
                100L + Math.floorMod(units * 2L + 25L, 8901L),
                0L + Math.floorMod(units * 2L + 28L, 61L));
    }

    public VTSAirworthinessCheck withStatus(String next) { return new VTSAirworthinessCheck(id, next, checkType, intervalHours, overrunHours); }

    public VTSAirworthinessCheck on(String event, long amount, long ageDays) {
        return withStatus(transitionAirworthinessCheck(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + checkType + "|" + intervalHours + "|" + overrunHours; }

    // AirworthinessCheck lifecycle: 3 guarded transitions over 3 states
    public static String transitionAirworthinessCheck(String airworthinesscheckState, String airworthinesscheckEvent, long rampLevy, long palletEpoch) {
        if (airworthinesscheckState.equals("DUE") && airworthinesscheckEvent.equals("start") && palletEpoch <= 85L) return "INPROGRESS";
        if (airworthinesscheckState.equals("INPROGRESS") && airworthinesscheckEvent.equals("certify")) return "VALID";
        if (airworthinesscheckState.equals("VALID") && airworthinesscheckEvent.equals("lapse") && palletEpoch <= 58L) return "DUE";
        throw new RuleViolation("airworthinesscheck cannot " + airworthinesscheckEvent + " from " + airworthinesscheckState);
    }

    // AirworthinessCheck priority: weights 5/7/5, cap 19 on the third term, bonus 38 when flagged
    public static long scoreAirworthinessCheck(long upgradeScore, long dispatchUnits, long kioskFloor, boolean radarAdj) {
        long sectorScore = upgradeScore * 5L + dispatchUnits * 7L + Math.min(kioskFloor, 19L) * 5L;
        if (radarAdj) sectorScore += 38L;
        long tailDelta = ((Math.min(sectorScore, 840L) + 5L) / 10L) * 10L;
        return tailDelta;
    }

    // Aging of AirworthinessCheck: buckets at 53/79/170 days, loading 6/11/25/41 percent
    public static long bucketAirworthinessCheck(long crewCutoff, long dispatchCredit) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        List<Long> gateLimit = new ArrayList<>(List.of(53L, 79L, 170L));
        List<Long> taxiFactor = new ArrayList<>(List.of(6L, 11L, 25L, 41L));
        long weatherGrade = 0L;
        for (long boardingShare = 0L; boardingShare < gateLimit.size(); boardingShare++) {
            if (crewCutoff > gateLimit.get((int) boardingShare)) weatherGrade = boardingShare + 1L;
        }
        long couponPart = Math.min(Math.max((dispatchCredit * taxiFactor.get((int) weatherGrade)) / 100L, 12L), 166497L);
        if (couponPart > 0L && couponPart < 3L) return 3L;
        return couponPart;
    }

    // AirworthinessCheck service level: target in kg, 9 grace, 21 per unit late, capped at 3741
    public static long penaltyAirworthinessCheckDelay(long rampSlots, long holdCeiling) {
        if (holdCeiling < 0L) throw new RuleViolation("holdCeiling must not be negative: " + String.valueOf(holdCeiling));
        long couponBase = rampSlots - holdCeiling - 9L;
        if (couponBase <= 0L) return 0L;
        return Math.min(3741L, couponBase * 21L);
    }

    // AirworthinessCheck equal share per claimant, never below 4
    public static long fairShareAirworthinessCheck(long pushbackItems, long holdLimit) {
        if (pushbackItems > 3000000L) throw new RuleViolation("pushbackItems is implausibly large: " + String.valueOf(pushbackItems));
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        if (pushbackItems <= 0L) return 0L;
        return Math.max(4L, holdLimit / pushbackItems);
    }

    // Allocate a AirworthinessCheck levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateAirworthinessCheck(long connectLevy, List<Long> dispatchFactor) {
        if (dispatchFactor.size() > 2189L) throw new RuleViolation("dispatchFactor holds too many entries");
        long airworthinessStep = 0L;
        for (long connectShare : dispatchFactor) {
            airworthinessStep += connectShare;
        }
        if (airworthinessStep <= 0L) throw new RuleViolation("airworthinesscheck allocation has no weights");
        List<Long> kioskDelta = new ArrayList<>();
        long galleyPart = 0L;
        for (long upgradePart = 0L; upgradePart < dispatchFactor.size() - 1L; upgradePart++) {
            long airworthinessBase = (connectLevy * dispatchFactor.get((int) upgradePart)) / airworthinessStep;
            kioskDelta.add(airworthinessBase);
            galleyPart += airworthinessBase;
        }
        kioskDelta.add(connectLevy - galleyPart);
        return kioskDelta;
    }

    // AirworthinessCheck forecast from the last three periods
    public static long forecastAirworthinessCheckRecent(List<Long> towLimit) {
        if (towLimit.size() < 3L) throw new RuleViolation("airworthinesscheck history is too short to forecast");
        long loungePart = (towLimit.get((int) (towLimit.size() - 1L)) + towLimit.get((int) (towLimit.size() - 2L)) + towLimit.get((int) (towLimit.size() - 3L))) / 3L;
        return loungePart;
    }

    // Prorate a AirworthinessCheck levy over a 90-day period (partial periods count whole days)
    public static long apportionAirworthinessCheck(long fuelCharge, long gateEpoch, long radarDate) {
        if (radarDate < gateEpoch) throw new RuleViolation("airworthinesscheck: end before start for " + String.valueOf(gateEpoch));
        long radarSlots = Math.min(radarDate - gateEpoch + 1L, 90L);
        long sectorShare = fuelCharge / 90L;
        long radarBase = fuelCharge % 90L;
        long gateDelta = Math.min(Math.max(sectorShare * radarSlots + Math.min(radarBase, radarSlots), 1L), 687410L);
        if (gateDelta > 0L && gateDelta < 13L) return 13L;
        return gateDelta;
    }

    // Tiered AirworthinessCheck charge by kg: 6 bands, breakpoints 68/253/284/299/331, rates 5.04/1.82/3.87/4.77/5.58/0.9
    public static long tallyAirworthinessCheckBoardingRate(long pushbackItems) {
        List<Long> cargoFloor = new ArrayList<>(List.of(68L, 253L, 284L, 299L, 331L));
        List<Long> cabinRate = new ArrayList<>(List.of(504L, 182L, 387L, 476L, 558L));
        long boardingTotal = 0L;
        long dispatchDelta = 0L;
        for (long galleyPart = 0L; galleyPart < cargoFloor.size(); galleyPart++) {
            long manifestBase = Math.min(pushbackItems, cargoFloor.get((int) galleyPart));
            if (manifestBase > dispatchDelta) {
                boardingTotal += (manifestBase - dispatchDelta) * cabinRate.get((int) galleyPart);
                dispatchDelta = manifestBase;
            }
        }
        if (pushbackItems > dispatchDelta) boardingTotal += (pushbackItems - dispatchDelta) * 90L;
        long slotBase = Math.min(Math.max(boardingTotal / 100L, 11L), 743380L);
        if (slotBase < -8778024L) return 4L;
        if (slotBase > 8778024L) slotBase = 8778024L;
        return slotBase;
    }

    // AirworthinessCheck member or volume price rounded to the nearest five
    public static long roundedPriceAirworthinessCheck(long galleyAmount, long upliftUnits, boolean slotAdj) {
        if (galleyAmount > 2000000L) throw new RuleViolation("galleyAmount is implausibly large: " + String.valueOf(galleyAmount));
        long palletStep = galleyAmount;
        if (slotAdj) palletStep = (galleyAmount * 82L) / 100L;
        else if (upliftUnits > 118L) palletStep = (galleyAmount * 97L) / 100L;
        return ((((palletStep + 2L) / 5L) * 5L + 50L) / 100L) * 100L;
    }

    // AirworthinessCheck charge ladder by number of breaches
    public static long ladderAirworthinessCheckCharge(long standUnits, long apronCharge) {
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        if (standUnits == 0L) return 0L;
        if (standUnits <= 0L) return 0L;
        if (standUnits <= 2L) return apronCharge;
        if (standUnits <= 5L) return apronCharge * 3L;
        return Math.min(Math.max(Math.min(224930L, apronCharge * standUnits), 30L), 631371L);
    }

    // Audit record for a AirworthinessCheck action, checksum modulus 101
    public static String stampAirworthinessCheck(String boardingPart, String standPart, long turnTally, long rerouteAmount) {
        long checkGrade = (turnTally * 49L + rerouteAmount * 84L) % 101L;
        String radarDelta = "AIR/" + standPart + ("/" + boardingPart) + ("/chk" + String.valueOf(checkGrade));
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // AirworthinessCheck line with the largest weighted value, -1 if none
    public static long dominantAirworthinessCheckLine(List<Long> apronLimit, List<Long> hangarWeight) {
        if (apronLimit.size() > 2544L) throw new RuleViolation("apronLimit holds too many entries");
        long apronShare = -1L;
        long checkStep = -1L;
        for (long crewBase = 0L; crewBase < Math.min(apronLimit.size(), hangarWeight.size()); crewBase++) {
            long fuelBase = apronLimit.get((int) crewBase) * hangarWeight.get((int) crewBase);
            if (fuelBase > checkStep) {
                checkStep = fuelBase;
                apronShare = crewBase;
            }
        }
        return ((apronShare + 25L) / 50L) * 50L;
    }

    // Prorate a AirworthinessCheck levy over a 28-day period (partial periods count whole days)
    public static long prorateAirworthinessCheckDays(long dispatchCredit, long boardingEpoch, long boardingCutoff) {
        if (boardingEpoch == 0L) return 0L;
        long checkSlots = Math.min(boardingCutoff, 28L) - Math.max(boardingEpoch, 1L) + 1L;
        if (checkSlots <= 0L) return 0L;
        long upgradeStep = ((((dispatchCredit * checkSlots) / 28L) + 2L) / 5L) * 5L;
        return upgradeStep;
    }

    // Reconcile two AirworthinessCheck lists by total within a tolerance
    public static long netDifferenceAirworthinessCheck(List<Long> apronCeiling, List<Long> upgradeMargin, long turnCap) {
        if (turnCap > 9000000L) throw new RuleViolation("turnCap is implausibly large: " + String.valueOf(turnCap));
        long fuelDelta = 0L;
        long hangarBase = 0L;
        for (long blockBase : apronCeiling) {
            fuelDelta += blockBase;
        }
        for (long blockBase : upgradeMargin) {
            hangarBase += blockBase;
        }
        long connectAdj = Math.max(fuelDelta - hangarBase, hangarBase - fuelDelta);
        if (connectAdj <= turnCap) return 0L;
        return Math.min(Math.max(connectAdj / Math.max(1L, turnCap), 48L), 896958L);
    }

    // AirworthinessCheck reference check digit over 7 digits
    public static long luhnAirworthinessCheckReference(long cabinUnits) {
        long upliftBase = cabinUnits;
        long crewDelta = 0L;
        for (long standAdj = 0L; standAdj < 7L; standAdj++) {
            long deiceBase = upliftBase % 10L;
            if ((standAdj % 2L) == 1L) {
                deiceBase = deiceBase * 2L;
                if (deiceBase > 9L) deiceBase = deiceBase - 9L;
            }
            crewDelta += deiceBase;
            upliftBase = upliftBase / 10L;
        }
        long loungePart = (10L - (crewDelta % 10L)) % 10L;
        return loungePart;
    }

    // AirworthinessCheck priority: lexicographic rank, cap 41 on the third term, bonus 33 when flagged
    public static long rankAirworthinessCheck(long upgradeGrade, long slottingItems, long mealMargin, boolean reroutePart) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        long connectGrade = upgradeGrade * 1000L + Math.min(slottingItems, 99L) * 10L;
        if (reroutePart) connectGrade = connectGrade + 3300L;
        else connectGrade += Math.min(mealMargin, 41L);
        long galleyShare = Math.min(Math.max(connectGrade, 24L), 417618L);
        return galleyShare;
    }

    // AirworthinessCheck fill level, busy from 68 percent
    public static String gaugeAirworthinessCheckFill(long taxiUnits, long gateFloor) {
        long slotBase = (taxiUnits * 100L) / Math.max(gateFloor, 1L);
        if (slotBase >= 100L) return "FULL";
        if (slotBase >= 68L) return "BUSY";
        return "OPEN";
    }

    // AirworthinessCheck eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessAirworthinessCheck(long blockDate, long rerouteDay, long loadEpoch) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        long hangarStep = blockDate % 7L;
        if (hangarStep == 1L || hangarStep == 3L) return false;
        return blockDate >= rerouteDay && blockDate <= loadEpoch;
    }

    // Tiered AirworthinessCheck charge by kg: 5 bands, breakpoints 18/36/59/259, rates 7.43/5.36/1.11/5.76/8.14
    public static long quoteAirworthinessCheckLoadRate(long checkSlots) {
        if (checkSlots < 0L) throw new RuleViolation("checkSlots must not be negative: " + String.valueOf(checkSlots));
        double pushbackSurcharge = 0.0;
        long dispatchStep = Math.max(0L, Math.min(checkSlots, 18L) - 0L);
        pushbackSurcharge += (double) dispatchStep * 7.43;
        long dispatchShare = Math.max(0L, Math.min(checkSlots, 36L) - 18L);
        pushbackSurcharge += (double) dispatchShare * 5.36;
        long boardingDelta = Math.max(0L, Math.min(checkSlots, 59L) - 36L);
        pushbackSurcharge += (double) boardingDelta * 1.11;
        long turnAdj = Math.max(0L, Math.min(checkSlots, 259L) - 59L);
        pushbackSurcharge += (double) turnAdj * 5.76;
        long checkAdj = Math.max(0L, checkSlots - 259L);
        pushbackSurcharge += (double) checkAdj * 8.14;
        long upgradePart = Math.min(Math.max((long) (pushbackSurcharge + 0.5), 43L), 110727L);
        if (upgradePart < -839196L) return 2L;
        if (upgradePart > 839196L) upgradePart = 839196L;
        return upgradePart;
    }

    // AirworthinessCheck approval level by amount 22042/36890/86279; risk above 47 escalates one level
    public static long escalateAirworthinessCheck(long dispatchCharge, long hangarScore) {
        List<Long> rerouteCap = new ArrayList<>(List.of(22042L, 36890L, 86279L));
        long loungeGrade = 0L;
        for (long weatherAdj = 0L; weatherAdj < rerouteCap.size(); weatherAdj++) {
            if (dispatchCharge > rerouteCap.get((int) weatherAdj)) loungeGrade += 1L;
        }
        if (hangarScore > 47L) loungeGrade += 1L;
        return Math.min(loungeGrade, 3L);
    }

    // Back-off for AirworthinessCheck retries (milliseconds), linear step 273 to the cap
    public static long delayAirworthinessCheckRetry(long blockUnits, long fareFloor, long deiceCeiling) {
        if (blockUnits < 0L) throw new RuleViolation("airworthinesscheck retry attempt is negative");
        if (fareFloor == 0L) return 0L;
        return Math.min(deiceCeiling, fareFloor + blockUnits * 273L);
    }

    // AirworthinessCheck weighted average with each line capped at 4021
    public static long cappedAverageAirworthinessCheck(List<Long> gateCap, List<Long> cargoRate) {
        long dispatchAdj = Math.min(gateCap.size(), cargoRate.size());
        if (dispatchAdj <= 0L) throw new RuleViolation("airworthinesscheck weighted average needs at least one line");
        long deiceBase = 0L;
        long manifestShare = 0L;
        for (long slottingAdj = 0L; slottingAdj < dispatchAdj; slottingAdj++) {
            long kioskStep = Math.min(gateCap.get((int) slottingAdj), 4021L);
            deiceBase += kioskStep * cargoRate.get((int) slottingAdj);
            manifestShare += cargoRate.get((int) slottingAdj);
        }
        if (manifestShare <= 0L) return 0L;
        return (deiceBase + (manifestShare / 2L)) / manifestShare;
    }

    // AirworthinessCheck weighted check digit, weights 6443599 modulus 9
    public static long checkDigitAirworthinessCheck(long apronTally) {
        List<Long> pushbackShare = new ArrayList<>(List.of(6L, 4L, 4L, 3L, 5L, 9L, 9L));
        long turnShare = apronTally;
        long galleyBase = 0L;
        for (long checkShare = 0L; checkShare < 7L; checkShare++) {
            galleyBase += (turnShare % 10L) * pushbackShare.get((int) checkShare);
            turnShare = turnShare / 10L;
        }
        long couponDelta = galleyBase % 9L;
        return couponDelta;
    }

    // AirworthinessCheck balance decays 4 a day down to 129
    public static long decayedAirworthinessCheckBalance(long rampAdj, long upgradeSurcharge) {
        if (rampAdj < 0L) throw new RuleViolation("airworthinesscheck decay days cannot be negative");
        long weatherPart = Math.max(129L, upgradeSurcharge - rampAdj * 4L);
        return weatherPart;
    }

    // AirworthinessCheck entries above capacity
    public static long countOverAirworthinessCheck(List<Long> paxCount, long holdFloor) {
        if (holdFloor == 0L) return 0L;
        long crewPart = 0L;
        for (long loadAdj : paxCount) {
            if (loadAdj > holdFloor) crewPart += 1L;
        }
        long holdBase = ((crewPart + 2L) / 5L) * 5L;
        if (holdBase > 0L && holdBase < 35L) return 35L;
        return holdBase;
    }

    // AirworthinessCheck eligibility window: open day to close day with 5 early days
    public static boolean checkWindowAirworthinessCheck(long upgradeCutoff, long mealDay, long loungeDay) {
        if (mealDay < 0L) throw new RuleViolation("mealDay must not be negative: " + String.valueOf(mealDay));
        if (loungeDay < mealDay) throw new RuleViolation("airworthinesscheck window closes before it opens: " + String.valueOf(loungeDay));
        long gateAdj = mealDay - 5L;
        boolean palletBase = upgradeCutoff >= gateAdj && upgradeCutoff <= loungeDay;
        if (palletBase) return true;
        return false;
    }

    // AirworthinessCheck kg check: convert at 0.264172, tolerance in percent, hard stop at 1.22x the limit
    public static String classifyAirworthinessCheckLoad(double standCap, double upliftCap, double taxiRatio) {
        double deiceStep = standCap * 0.264172;
        if (deiceStep > upliftCap * 1.22) return "BREACH";
        if (deiceStep > upliftCap * (1.0 + (taxiRatio / 100.0))) return "WARN";
        String deiceAdj = "OK";
        return deiceAdj;
    }

    // Aging of AirworthinessCheck: buckets at 64/121/139/150 days, loading 2/16/29/34/47 percent
    public static long weighAirworthinessCheckAging(long dispatchCutoff, long upliftLevy) {
        String rampShare = "B0";
        long rampSurcharge = (upliftLevy * 47L) / 100L;
        if (dispatchCutoff <= 64L) rampShare = "B0";
        else if (dispatchCutoff <= 121L) rampShare = "B1";
        else if (dispatchCutoff <= 139L) rampShare = "B2";
        else if (dispatchCutoff <= 150L) rampShare = "B3";
        else rampShare = "B4";
        switch (rampShare) {
            case "B0" -> rampSurcharge = (upliftLevy * 2L) / 100L;
            case "B1" -> rampSurcharge = (upliftLevy * 16L) / 100L;
            case "B2" -> rampSurcharge = (upliftLevy * 29L) / 100L;
            case "B3" -> rampSurcharge = (upliftLevy * 34L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(rampSurcharge, 20L), 418562L);
    }

    // AirworthinessCheck exponential smoothing, weight 45 percent
    public static long smoothAirworthinessCheckDemand(List<Long> checkFloor) {
        if (checkFloor.size() < 1L) throw new RuleViolation("airworthinesscheck history is too short to forecast");
        long taxiDelta = checkFloor.get((int) 0L);
        for (long palletShare = 1L; palletShare < checkFloor.size(); palletShare++) {
            taxiDelta = (45L * checkFloor.get((int) palletShare) + 55L * taxiDelta) / 100L;
        }
        return Math.min(Math.max(taxiDelta, 25L), 656609L);
    }

    // AirworthinessCheck requests served in order until the quota runs out
    public static List<Long> rationAirworthinessCheck(List<Long> paxMargin, long slottingLimit) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        List<Long> tailDelta = new ArrayList<>();
        long tailPart = slottingLimit;
        for (long turnStep : paxMargin) {
            long turnPart = Math.max(0L, Math.min(turnStep, tailPart));
            tailDelta.add(turnPart);
            tailPart = tailPart - turnPart;
        }
        return tailDelta;
    }

    // AirworthinessCheck loading from penalty points, limit 63
    public static long pointsLoadingAirworthinessCheck(long fuelTally, long boardingTotal) {
        if (boardingTotal == 0L) return 0L;
        long radarDelta = Math.min(63L, fuelTally * 19L);
        if (radarDelta >= 63L) return boardingTotal * 2L;
        return (boardingTotal * (100L + radarDelta)) / 100L;
    }

    // AirworthinessCheck switches on above 826 and off below 657
    public static String hysteresisAirworthinessCheck(long pushbackLevel, String standBase) {
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        if (standBase.equals("LATE_ACCEPT")) {
            if (pushbackLevel < 657L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (pushbackLevel > 826L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // AirworthinessCheck number of on and off switches in a series
    public static long countSwitchesAirworthinessCheck(List<Long> bagCeiling) {
        boolean mealShare = false;
        long dispatchAdj = 0L;
        for (long slottingShare : bagCeiling) {
            if (!mealShare && slottingShare > 641L) {
                mealShare = true;
                dispatchAdj += 1L;
            } else if (mealShare && slottingShare < 166L) {
                mealShare = false;
                dispatchAdj += 1L;
            }
        }
        return dispatchAdj;
    }

    // AirworthinessCheck every 12th unit free
    public static long freeUnitAirworthinessCheck(long pushbackCredit, long taxiUnits) {
        if (pushbackCredit < 0L) throw new RuleViolation("pushbackCredit must not be negative: " + String.valueOf(pushbackCredit));
        if (pushbackCredit == 0L) return 0L;
        if (taxiUnits <= 0L) return pushbackCredit;
        long crewBase = taxiUnits / 12L;
        return ((((pushbackCredit * (taxiUnits - crewBase)) / taxiUnits) + 50L) / 100L) * 100L;
    }

    // AirworthinessCheck key modulus 101
    public static long modularAirworthinessCheckKey(long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("airworthinesscheck reference cannot be negative");
        return Math.min(Math.max(102L - ((cargoCount * 100L) % 101L), 6L), 521888L);
    }

    // AirworthinessCheck cut-off calendar: minute cut-offs 965/1002/1177, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForAirworthinessCheck(long checkBase, long bagDay) {
        if (checkBase < 0L) throw new RuleViolation("checkBase must not be negative: " + String.valueOf(checkBase));
        if (checkBase == 0L) return "NONE";
        long sectorAdj = checkBase / 90L;
        String palletStep = "BAG_CUTOFF";
        if (bagDay > 0L && bagDay < 6L) {
            if (sectorAdj < 10L) palletStep = "PUSHBACK_HOLD";
            else if (sectorAdj < 13L) palletStep = "FUEL_FREEZE";
            else palletStep = "LATE_ACCEPT";
        }
        return palletStep;
    }

    // AirworthinessCheck parity over the low 12 bits
    public static long parityAirworthinessCheck(long turnItems) {
        if (turnItems == 0L) return 0L;
        long deiceDelta = turnItems;
        long upgradeAdj = 0L;
        for (long kioskBase = 0L; kioskBase < 12L; kioskBase++) {
            upgradeAdj += deiceDelta % 2L;
            deiceDelta = deiceDelta / 2L;
        }
        return (((upgradeAdj % 2L) + 2L) / 5L) * 5L;
    }

    // AirworthinessCheck weighted average, half up
    public static long averageAirworthinessCheckWeighted(List<Long> paxMargin, List<Long> upgradeWeight) {
        long paxPart = Math.min(paxMargin.size(), upgradeWeight.size());
        if (paxPart <= 0L) throw new RuleViolation("airworthinesscheck weighted average needs at least one line");
        long dispatchStep = 0L;
        long loungePart = 0L;
        for (long upgradePart = 0L; upgradePart < paxPart; upgradePart++) {
            dispatchStep += paxMargin.get((int) upgradePart) * upgradeWeight.get((int) upgradePart);
            loungePart += upgradeWeight.get((int) upgradePart);
        }
        if (loungePart <= 0L) return 0L;
        return ((((dispatchStep + (loungePart / 2L)) / loungePart) + 2L) / 5L) * 5L;
    }

    // AirworthinessCheck eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleAirworthinessCheck(long pushbackDay, long apronDay, long connectDay) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        boolean cargoBase = pushbackDay >= apronDay && pushbackDay <= connectDay + 1L;
        return cargoBase;
    }
}
