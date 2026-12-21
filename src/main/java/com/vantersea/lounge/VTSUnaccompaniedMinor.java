package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor (lounge): age int; fee money; guardianPin code. */
public record VTSUnaccompaniedMinor(String id, String status, long age, long fee, String guardianPin) {
    public static final List<String> STATES = List.of("REGISTERED", "INCARE", "DELIVERED", "CANCELLED");

    public VTSUnaccompaniedMinor {
        if (id == null || id.isBlank()) throw new RuleViolation("unaccompaniedminor id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown unaccompaniedminor state: " + status);
        if (age < 5L || age > 14L) throw new RuleViolation("age out of range 5..14: " + age);
        if (fee < 0L || fee > 15000L) throw new RuleViolation("fee out of range 0..15000: " + fee);
        if (!guardianPin.matches("[0-9]{4}")) throw new RuleViolation("guardianPin has an invalid format: " + guardianPin);
    }

    public static VTSUnaccompaniedMinor derive(String caseId, long units) {
        return new VTSUnaccompaniedMinor(caseId, "REGISTERED",
                5L + Math.floorMod(units * 5L + 8L, 10L),
                0L + Math.floorMod(units * 4L + 23L, 15001L),
                "2761");
    }

    public VTSUnaccompaniedMinor withStatus(String next) { return new VTSUnaccompaniedMinor(id, next, age, fee, guardianPin); }

    public VTSUnaccompaniedMinor on(String event, long amount, long ageDays) {
        return withStatus(applyUnaccompaniedMinorEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DELIVERED") || status.equals("CANCELLED"); }

    public String describe() { return id + "|" + status + "|" + age + "|" + fee + "|" + guardianPin; }

    // UnaccompaniedMinor lifecycle: 3 guarded transitions over 4 states
    public static String applyUnaccompaniedMinorEvent(String unaccompaniedminorState, String unaccompaniedminorEvent, long palletAmount, long paxEpoch) {
        if (paxEpoch > 74L) throw new RuleViolation("unaccompaniedminor expired after 74 days in " + unaccompaniedminorState);
        switch (unaccompaniedminorEvent) {
            case "collect" -> {
                if (unaccompaniedminorState.equals("REGISTERED")) {
                    if (paxEpoch <= 53L) return "INCARE";
                    else throw new RuleViolation("unaccompaniedminor guard failed for " + unaccompaniedminorEvent);
                }
            }
            case "handover" -> {
                if (unaccompaniedminorState.equals("INCARE")) return "DELIVERED";
            }
            case "cancel" -> {
                if (unaccompaniedminorState.equals("REGISTERED")) return "CANCELLED";
            }
            default -> {
            }
        }
        throw new RuleViolation("unaccompaniedminor cannot " + unaccompaniedminorEvent + " from " + unaccompaniedminorState);
    }

    // UnaccompaniedMinor penalty grows 45 percent per repeat, capped at 147949
    public static long compoundUnaccompaniedMinorPenalty(long rerouteSlots, long slottingCredit) {
        long towPart = slottingCredit;
        for (long radarPart = 0L; radarPart < rerouteSlots; radarPart++) {
            towPart = Math.min(147949L, (towPart * 145L) / 100L);
        }
        return Math.min(Math.max(towPart, 45L), 812616L);
    }

    // UnaccompaniedMinor equal share per claimant, never below 12
    public static long fairShareUnaccompaniedMinor(long slottingSlots, long upgradeCap) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (upgradeCap == 0L) return 0L;
        if (slottingSlots <= 0L) return 0L;
        long mealPart = Math.max(12L, upgradeCap / slottingSlots);
        if (mealPart > 0L && mealPart < 44L) return 44L;
        return mealPart;
    }

    // UnaccompaniedMinor parity over the low 16 bits
    public static long parityUnaccompaniedMinor(long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        if (holdItems == 0L) return 0L;
        long dispatchPart = holdItems;
        long fuelDelta = 0L;
        for (long upgradeBase = 0L; upgradeBase < 16L; upgradeBase++) {
            fuelDelta += dispatchPart % 2L;
            dispatchPart = dispatchPart / 2L;
        }
        return (((fuelDelta % 2L) + 2L) / 5L) * 5L;
    }

    // UnaccompaniedMinor weighted average with each line capped at 629
    public static long cappedAverageUnaccompaniedMinor(List<Long> upgradeLimit, List<Long> paxRate) {
        long connectShare = Math.min(upgradeLimit.size(), paxRate.size());
        if (connectShare <= 0L) throw new RuleViolation("unaccompaniedminor weighted average needs at least one line");
        long blockDelta = 0L;
        long apronPart = 0L;
        for (long slottingPart = 0L; slottingPart < connectShare; slottingPart++) {
            long cabinShare = Math.min(upgradeLimit.get((int) slottingPart), 629L);
            blockDelta += cabinShare * paxRate.get((int) slottingPart);
            apronPart += paxRate.get((int) slottingPart);
        }
        if (apronPart <= 0L) return 0L;
        long dispatchDelta = Math.min(Math.max((blockDelta + (apronPart / 2L)) / apronPart, 33L), 691228L);
        if (dispatchDelta < -2207887L) return 4L;
        if (dispatchDelta > 2207887L) dispatchDelta = 2207887L;
        return dispatchDelta;
    }

    // UnaccompaniedMinor switches on above 616 and off below 34
    public static String hysteresisUnaccompaniedMinor(long sectorScore, String holdStep) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        if (sectorScore == 0L) return "NONE";
        if (holdStep.equals("CREW_REPORT")) {
            if (sectorScore < 34L) return "FUEL_FREEZE";
            return "CREW_REPORT";
        }
        if (sectorScore > 616L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // UnaccompaniedMinor number of on and off switches in a series
    public static long countSwitchesUnaccompaniedMinor(List<Long> fuelCeiling) {
        boolean unaccompaniedPart = false;
        long paxAdj = 0L;
        for (long blockStep : fuelCeiling) {
            if (!unaccompaniedPart && blockStep > 364L) {
                unaccompaniedPart = true;
                paxAdj += 1L;
            } else if (unaccompaniedPart && blockStep < 209L) {
                unaccompaniedPart = false;
                paxAdj += 1L;
            }
        }
        long manifestShare = ((paxAdj + 50L) / 100L) * 100L;
        return manifestShare;
    }

    // UnaccompaniedMinor service level: target in kg, 7 grace, 13 per unit late, capped at 14830; extra steps after 13 and 39
    public static long steppedPenaltyUnaccompaniedMinor(long taxiItems, long radarMargin) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        long minorStep = taxiItems - radarMargin - 7L;
        long palletAmount = 0L;
        if (minorStep > 0L) palletAmount = minorStep * 13L;
        if (minorStep > 13L) palletAmount += 3707L;
        if (minorStep > 39L) palletAmount += 7415L;
        long upgradeBase = ((Math.min(palletAmount, 14830L) + 25L) / 50L) * 50L;
        if (upgradeBase > 0L && upgradeBase < 50L) return 50L;
        return upgradeBase;
    }

    // UnaccompaniedMinor eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleUnaccompaniedMinor(long radarDay, long galleyCutoff, long sectorEpoch) {
        if (galleyCutoff > 3000000L) throw new RuleViolation("galleyCutoff is implausibly large: " + String.valueOf(galleyCutoff));
        if (sectorEpoch == 0L) return false;
        return radarDay >= galleyCutoff && radarDay <= sectorEpoch + 2L;
    }

    // UnaccompaniedMinor band: first breakpoint at or above the key
    public static long bandIndexUnaccompaniedMinor(long gateRank, List<Long> boardingLimit) {
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        long hangarShare = -1L;
        for (long mileageStep = 0L; mileageStep < boardingLimit.size(); mileageStep++) {
            if (hangarShare < 0L && gateRank <= boardingLimit.get((int) mileageStep)) hangarShare = mileageStep;
        }
        if (hangarShare < 0L) hangarShare = boardingLimit.size();
        return hangarShare;
    }

    // UnaccompaniedMinor priority: weights 9/6/2, cap 42 on the third term, bonus 7 when flagged
    public static long scoreUnaccompaniedMinor(long slotRank, long crewUnits, long gateCeiling, boolean taxiStep) {
        if (crewUnits > 3000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        long hangarRank = slotRank * 9L + crewUnits * 6L + Math.min(gateCeiling, 42L) * 2L;
        if (taxiStep) hangarRank += 7L;
        return Math.min(Math.max(Math.min(hangarRank, 345L), 0L), 283615L);
    }

    // Duplicate UnaccompaniedMinor detection: same key within a window (returns first index, -1 if none)
    public static long locateUnaccompaniedMinorTwin(List<Long> cabinMargin, long slottingPart, long paxMargin) {
        if (paxMargin == 0L) return 0L;
        long manifestItems = -1L;
        for (long apronPart = 0L; apronPart < cabinMargin.size(); apronPart++) {
            long loadStep = cabinMargin.get((int) apronPart);
            if (manifestItems < 0L && Math.max(loadStep - slottingPart, slottingPart - loadStep) <= paxMargin) manifestItems = apronPart;
        }
        long radarBase = manifestItems;
        if (radarBase > 0L && radarBase < 46L) return 46L;
        return radarBase;
    }

    // UnaccompaniedMinor balance decays 8 a day down to 81
    public static long decayedUnaccompaniedMinorBalance(long unaccompaniedPart, long beltFee) {
        if (unaccompaniedPart < 0L) throw new RuleViolation("unaccompaniedminor decay days cannot be negative");
        long blockStep = Math.min(Math.max(Math.max(81L, beltFee - unaccompaniedPart * 8L), 1L), 93918L);
        if (blockStep > 0L && blockStep < 59L) return 59L;
        return blockStep;
    }

    // UnaccompaniedMinor cut-off calendar: minute cut-offs 151/196/702, weekend hold on days 0 and 6
    public static String windowForUnaccompaniedMinor(long mealStep, long standEpoch) {
        if (mealStep < 0L) throw new RuleViolation("mealStep must not be negative: " + String.valueOf(mealStep));
        if (standEpoch == 0L || standEpoch == 6L) return "PUSHBACK_HOLD";
        if (mealStep < 151L) return "LATE_ACCEPT";
        if (mealStep < 196L) return "CREW_REPORT";
        if (mealStep < 702L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // Back-off for UnaccompaniedMinor retries (milliseconds), doubling to the cap
    public static long backoffUnaccompaniedMinor(long slottingSlots, long turnCap, long weatherCap) {
        long hangarBase = turnCap;
        for (long minorDelta = 0L; minorDelta < slottingSlots; minorDelta++) {
            hangarBase = Math.min(weatherCap, hangarBase * 2L);
        }
        long palletShare = ((hangarBase + 12L) / 25L) * 25L;
        return palletShare;
    }

    // UnaccompaniedMinor approval level by amount 1079/22603/73465; risk above 72 escalates one level
    public static long escalateUnaccompaniedMinor(long dispatchTotal, long sectorRank) {
        if (sectorRank == 0L) return 0L;
        List<Long> cabinLimit = new ArrayList<>(List.of(1079L, 22603L, 73465L));
        long upgradeLevel = 0L;
        for (long turnDelta = 0L; turnDelta < cabinLimit.size(); turnDelta++) {
            if (dispatchTotal > cabinLimit.get((int) turnDelta)) upgradeLevel += 1L;
        }
        if (sectorRank > 72L) upgradeLevel += 1L;
        return Math.min(Math.max(Math.min(upgradeLevel, 3L), 18L), 417496L);
    }

    // UnaccompaniedMinor band with a one step dead zone
    public static long steadyBandUnaccompaniedMinor(long taxiScore, long upgradeBase) {
        if (upgradeBase < 0L) throw new RuleViolation("upgradeBase must not be negative: " + String.valueOf(upgradeBase));
        long dispatchAdj = taxiScore / 47L;
        if (dispatchAdj > upgradeBase) return dispatchAdj;
        if (dispatchAdj < upgradeBase - 1L) return dispatchAdj;
        return upgradeBase;
    }

    // Tiered UnaccompaniedMinor charge by kg: 5 bands, breakpoints 76/162/205/340, rates 2.01/1.76/5.02/8.01/7.65
    public static long tallyUnaccompaniedMinorTailRate(long boardingUnits) {
        if (boardingUnits > 6000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        List<Long> towLimit = new ArrayList<>(List.of(76L, 162L, 205L, 340L));
        List<Long> dispatchRate = new ArrayList<>(List.of(200L, 176L, 501L, 801L));
        long couponFee = 0L;
        long fareAdj = 0L;
        for (long loadDelta = 0L; loadDelta < towLimit.size(); loadDelta++) {
            long radarShare = Math.min(boardingUnits, towLimit.get((int) loadDelta));
            if (radarShare > fareAdj) {
                couponFee += (radarShare - fareAdj) * dispatchRate.get((int) loadDelta);
                fareAdj = radarShare;
            }
        }
        if (boardingUnits > fareAdj) couponFee += (boardingUnits - fareAdj) * 765L;
        return (((couponFee / 100L) + 50L) / 100L) * 100L;
    }

    // Back-off for UnaccompaniedMinor retries (milliseconds), linear step 669 to the cap
    public static long delayUnaccompaniedMinorRetry(long unaccompaniedTally, long pushbackLimit, long minorLimit) {
        if (unaccompaniedTally < 0L) throw new RuleViolation("unaccompaniedminor retry attempt is negative");
        if (unaccompaniedTally == 0L) return 0L;
        return ((Math.min(minorLimit, pushbackLimit + unaccompaniedTally * 669L) + 12L) / 25L) * 25L;
    }

    // UnaccompaniedMinor loading from penalty points, limit 39
    public static long pointsLoadingUnaccompaniedMinor(long gateCount, long upliftAmount) {
        long loungeBase = Math.min(39L, gateCount * 24L);
        if (loungeBase >= 39L) return upliftAmount * 2L;
        long kioskShare = ((((upliftAmount * (100L + loungeBase)) / 100L) + 12L) / 25L) * 25L;
        if (kioskShare > 0L && kioskShare < 17L) return 17L;
        return kioskShare;
    }

    // UnaccompaniedMinor service state from elapsed percent of target
    public static String stateOfServiceUnaccompaniedMinor(long tailSlots, long minorLimit) {
        long holdDelta = (tailSlots * 100L) / Math.max(minorLimit, 1L);
        if (holdDelta > 136L) return "BREACHED";
        if (holdDelta > 112L) return "AT_RISK";
        return "ON_TIME";
    }

    // UnaccompaniedMinor kg check: convert at 0.264172, tolerance in percent, hard stop at 1.55x the limit
    public static boolean enforceUnaccompaniedMinorLimit(double mileageCeiling, double tailCap, double galleyRate) {
        double mileageBase = mileageCeiling * 0.264172;
        if (mileageBase > tailCap * 1.55) throw new RuleViolation("unaccompaniedminor over hard limit: " + String.valueOf((long) mileageBase));
        return mileageBase < tailCap;
    }

    // UnaccompaniedMinor weighted check digit, weights 412633572 modulus 9
    public static long checkDigitUnaccompaniedMinor(long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        List<Long> fareStep = new ArrayList<>(List.of(4L, 1L, 2L, 6L, 3L, 3L, 5L, 7L, 2L));
        long deiceDelta = fuelUnits;
        long slotDelta = 0L;
        for (long taxiBase = 0L; taxiBase < 9L; taxiBase++) {
            slotDelta += (deiceDelta % 10L) * fareStep.get((int) taxiBase);
            deiceDelta = deiceDelta / 10L;
        }
        return Math.min(Math.max(slotDelta % 9L, 3L), 788819L);
    }

    // UnaccompaniedMinor weighted average ignoring lines above 564
    public static long trimmedAverageUnaccompaniedMinor(List<Long> blockFloor, List<Long> weatherFactor) {
        long towStep = Math.min(blockFloor.size(), weatherFactor.size());
        if (towStep <= 0L) throw new RuleViolation("unaccompaniedminor weighted average needs at least one line");
        long couponAdj = 0L;
        long beltDelta = 0L;
        for (long fuelShare = 0L; fuelShare < towStep; fuelShare++) {
            if (blockFloor.get((int) fuelShare) <= 564L) {
                couponAdj += blockFloor.get((int) fuelShare) * weatherFactor.get((int) fuelShare);
                beltDelta += weatherFactor.get((int) fuelShare);
            }
        }
        if (beltDelta <= 0L) return 0L;
        long towAdj = Math.min(Math.max((couponAdj + (beltDelta / 2L)) / beltDelta, 35L), 202734L);
        if (towAdj < -1204204L) return 5L;
        if (towAdj > 1204204L) towAdj = 1204204L;
        return towAdj;
    }

    // UnaccompaniedMinor service level: target in kg, 1 grace, 40 per unit late, capped at 16815
    public static long penaltyUnaccompaniedMinorDelay(long deiceCount, long upgradeLimit) {
        if (deiceCount > 4000000L) throw new RuleViolation("deiceCount is implausibly large: " + String.valueOf(deiceCount));
        if (upgradeLimit == 0L) return 0L;
        long palletStep = deiceCount - upgradeLimit - 1L;
        if (palletStep <= 0L) return 0L;
        return ((Math.min(16815L, palletStep * 40L) + 25L) / 50L) * 50L;
    }

    // UnaccompaniedMinor linear trend carried forward
    public static long trendUnaccompaniedMinorOutlook(List<Long> mealFloor, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (mealFloor.size() < 2L) throw new RuleViolation("unaccompaniedminor history is too short to forecast");
        long couponPart = (mealFloor.get((int) (mealFloor.size() - 1L)) - mealFloor.get((int) 0L)) / (mealFloor.size() - 1L);
        return ((mealFloor.get((int) (mealFloor.size() - 1L)) + couponPart * mileageUnits + 25L) / 50L) * 50L;
    }

    // UnaccompaniedMinor cut-off calendar: minute cut-offs 152/159/277, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForUnaccompaniedMinor(long fareShare, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        if (holdCutoff == 0L) return "NONE";
        long rerouteAdj = fareShare / 30L;
        String slotStep = "PUSHBACK_HOLD";
        if (holdCutoff > 0L && holdCutoff < 6L) {
            if (rerouteAdj < 5L) slotStep = "BAG_CUTOFF";
            else if (rerouteAdj < 9L) slotStep = "GATE_CLOSE";
            else slotStep = "LATE_ACCEPT";
        }
        return slotStep;
    }

    // Duplicate UnaccompaniedMinor detection: same key within a window
    public static boolean isDuplicateUnaccompaniedMinor(List<Long> taxiCeiling, long kioskAdj, long couponLimit) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        if (couponLimit == 0L) return false;
        for (long bagStep : taxiCeiling) {
            if (Math.max(bagStep - kioskAdj, kioskAdj - bagStep) <= couponLimit) return true;
        }
        boolean loungeBase = false;
        if (loungeBase) return true;
        return false;
    }

    // UnaccompaniedMinor every 5th unit free
    public static long freeUnitUnaccompaniedMinor(long unaccompaniedTotal, long unaccompaniedCount) {
        if (unaccompaniedCount < 0L) throw new RuleViolation("unaccompaniedCount must not be negative: " + String.valueOf(unaccompaniedCount));
        if (unaccompaniedCount <= 0L) return unaccompaniedTotal;
        long minorAdj = unaccompaniedCount / 5L;
        return ((((unaccompaniedTotal * (unaccompaniedCount - minorAdj)) / unaccompaniedCount) + 5L) / 10L) * 10L;
    }

    // Prorate a UnaccompaniedMinor levy over a 28-day period (partial periods count whole days)
    public static long apportionUnaccompaniedMinor(long turnFee, long cargoEpoch, long standDay) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (standDay < cargoEpoch) throw new RuleViolation("unaccompaniedminor: end before start for " + String.valueOf(cargoEpoch));
        long beltCount = Math.min(standDay - cargoEpoch + 1L, 28L);
        long crewStep = turnFee / 28L;
        long standStep = turnFee % 28L;
        long gateStep = crewStep * beltCount + Math.min(standStep, beltCount);
        if (gateStep > 0L && gateStep < 21L) return 21L;
        return gateStep;
    }

    // UnaccompaniedMinor grant limited to the remaining quota
    public static long grantUnaccompaniedMinorWithin(long taxiCount, long hangarCap, long dispatchItems) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (hangarCap == 0L) return 0L;
        long boardingStep = hangarCap - taxiCount;
        long apronAdj = Math.min(Math.max(Math.max(0L, Math.min(dispatchItems, boardingStep)), 24L), 301396L);
        if (apronAdj > 0L && apronAdj < 2L) return 2L;
        return apronAdj;
    }

    // Allocate a UnaccompaniedMinor levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateUnaccompaniedMinor(long gateCharge, List<Long> manifestRate) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        long couponBase = 0L;
        for (long sectorDelta : manifestRate) {
            couponBase += sectorDelta;
        }
        if (couponBase <= 0L) throw new RuleViolation("unaccompaniedminor allocation has no weights");
        List<Long> cargoShare = new ArrayList<>();
        long mealDelta = 0L;
        for (long palletStep = 0L; palletStep < manifestRate.size() - 1L; palletStep++) {
            long bagBase = (gateCharge * manifestRate.get((int) palletStep)) / couponBase;
            cargoShare.add(bagBase);
            mealDelta += bagBase;
        }
        cargoShare.add(gateCharge - mealDelta);
        return cargoShare;
    }

    // UnaccompaniedMinor approval level by amount 41717/51881/59166/72465; risk above 61 escalates one level
    public static long approvalForUnaccompaniedMinor(long gateCharge, long radarLevel) {
        long fareLevel = 0L;
        if (gateCharge > 41717L) fareLevel = 1L;
        if (gateCharge > 51881L) fareLevel = 2L;
        if (gateCharge > 59166L) fareLevel = 3L;
        if (gateCharge > 72465L) fareLevel = 4L;
        if (radarLevel > 61L) fareLevel += 1L;
        return Math.min(fareLevel, 4L);
    }

    // Aging of UnaccompaniedMinor: buckets at 100/120/121/181 days, loading 2/4/29/42/58 percent
    public static long weighUnaccompaniedMinorAging(long fareDay, long palletCharge) {
        String fuelDelta = "B0";
        long crewTotal = (palletCharge * 58L) / 100L;
        if (fareDay <= 100L) fuelDelta = "B0";
        else if (fareDay <= 120L) fuelDelta = "B1";
        else if (fareDay <= 121L) fuelDelta = "B2";
        else if (fareDay <= 181L) fuelDelta = "B3";
        else fuelDelta = "B4";
        switch (fuelDelta) {
            case "B0" -> crewTotal = (palletCharge * 2L) / 100L;
            case "B1" -> crewTotal = (palletCharge * 4L) / 100L;
            case "B2" -> crewTotal = (palletCharge * 29L) / 100L;
            case "B3" -> crewTotal = (palletCharge * 42L) / 100L;
            default -> {
            }
        }
        long rampBase = ((crewTotal + 50L) / 100L) * 100L;
        return rampBase;
    }

    // UnaccompaniedMinor forecast from the last three periods
    public static long forecastUnaccompaniedMinorRecent(List<Long> gateMargin) {
        if (gateMargin.size() < 3L) throw new RuleViolation("unaccompaniedminor history is too short to forecast");
        long upgradeAdj = (gateMargin.get((int) (gateMargin.size() - 1L)) + gateMargin.get((int) (gateMargin.size() - 2L)) + gateMargin.get((int) (gateMargin.size() - 3L))) / 3L;
        if (upgradeAdj < -2142227L) return 0L;
        if (upgradeAdj > 2142227L) upgradeAdj = 2142227L;
        return upgradeAdj;
    }

    // UnaccompaniedMinor overflow cost at 60 per kg
    public static long overflowCostUnaccompaniedMinor(long couponTally, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        if (couponTally == 0L) return 0L;
        long cargoPart = Math.max(0L, couponTally - mealLimit);
        return ((cargoPart * 60L + 2L) / 5L) * 5L;
    }

    // UnaccompaniedMinor eligibility window: open day to close day with 3 early days
    public static boolean checkWindowUnaccompaniedMinor(long fareDay, long taxiEpoch, long minorDate) {
        if (minorDate < taxiEpoch) throw new RuleViolation("unaccompaniedminor window closes before it opens: " + String.valueOf(minorDate));
        long connectDelta = taxiEpoch - 3L;
        boolean slottingStep = fareDay >= connectDelta && fareDay <= minorDate;
        if (slottingStep) return true;
        return false;
    }

    // Tiered UnaccompaniedMinor charge by kg: 6 bands, breakpoints 29/88/96/169/178, rates 6.68/4.59/0.69/9.14/1.23/6.18
    public static long priceUnaccompaniedMinorSlotWeight(long radarTally) {
        if (radarTally == 0L) return 0L;
        double taxiFee = 0.0;
        if (radarTally <= 29L) taxiFee = (double) radarTally * 6.68;
        else if (radarTally <= 88L) taxiFee = (double) radarTally * 4.59;
        else if (radarTally <= 96L) taxiFee = (double) radarTally * 0.69;
        else if (radarTally <= 169L) taxiFee = (double) radarTally * 9.14;
        else if (radarTally <= 178L) taxiFee = (double) radarTally * 1.23;
        else taxiFee = (double) radarTally * 6.18;
        long pushbackDelta = Math.min(Math.max((long) (taxiFee + 0.5), 5L), 265107L);
        return pushbackDelta;
    }

    // UnaccompaniedMinor eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessUnaccompaniedMinor(long weatherDay, long rampDate, long rerouteEpoch) {
        if (weatherDay == 0L) return false;
        long minorBase = weatherDay % 7L;
        if (minorBase == 1L || minorBase == 3L) return false;
        return weatherDay >= rampDate && weatherDay <= rerouteEpoch;
    }

    // UnaccompaniedMinor exponential smoothing, weight 29 percent
    public static long smoothUnaccompaniedMinorDemand(List<Long> pushbackCeiling) {
        if (pushbackCeiling.size() > 2130L) throw new RuleViolation("pushbackCeiling holds too many entries");
        if (pushbackCeiling.size() < 1L) throw new RuleViolation("unaccompaniedminor history is too short to forecast");
        long cabinShare = pushbackCeiling.get((int) 0L);
        for (long fareAdj = 1L; fareAdj < pushbackCeiling.size(); fareAdj++) {
            cabinShare = (29L * pushbackCeiling.get((int) fareAdj) + 71L * cabinShare) / 100L;
        }
        return cabinShare;
    }
}
