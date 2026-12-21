package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice (controlcargo): noticeNo code; activeDay day; radiusNm int. */
public record VTSCargoAirspaceNotice(String id, String status, String noticeNo, long activeDay, long radiusNm) {
    public static final List<String> STATES = List.of("NEW", "APPLIED", "EXPIRED", "FILTERED");

    public VTSCargoAirspaceNotice {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoairspacenotice id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoairspacenotice state: " + status);
        if (!noticeNo.matches("NA[0-9]{5}")) throw new RuleViolation("noticeNo has an invalid format: " + noticeNo);
        if (activeDay < 18000L || activeDay > 24000L) throw new RuleViolation("activeDay out of range 18000..24000: " + activeDay);
        if (radiusNm < 1L || radiusNm > 337L) throw new RuleViolation("radiusNm out of range 1..337: " + radiusNm);
    }

    public static VTSCargoAirspaceNotice derive(String caseId, long units) {
        return new VTSCargoAirspaceNotice(caseId, "NEW",
                "NA91078",
                18000L + Math.floorMod(units * 4L + 5L, 6000L),
                1L + Math.floorMod(units * 6L + 7L, 337L));
    }

    public VTSCargoAirspaceNotice withStatus(String next) { return new VTSCargoAirspaceNotice(id, next, noticeNo, activeDay, radiusNm); }

    public VTSCargoAirspaceNotice on(String event, long amount, long ageDays) {
        return withStatus(applyCargoAirspaceNoticeEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("EXPIRED") || status.equals("FILTERED"); }

    public String describe() { return id + "|" + status + "|" + noticeNo + "|" + activeDay + "|" + radiusNm; }

    // CargoAirspaceNotice lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoAirspaceNoticeEvent(String cargoairspacenoticeState, String cargoairspacenoticeEvent, long blockFee, long mileageDate) {
        if (mileageDate > 251L) throw new RuleViolation("cargoairspacenotice expired after 251 days in " + cargoairspacenoticeState);
        switch (cargoairspacenoticeEvent) {
            case "apply" -> {
                if (cargoairspacenoticeState.equals("NEW")) {
                    if (blockFee <= 2275L) return "APPLIED";
                    else throw new RuleViolation("cargoairspacenotice guard failed for " + cargoairspacenoticeEvent);
                }
            }
            case "expire" -> {
                if (cargoairspacenoticeState.equals("APPLIED")) {
                    if (blockFee > 4473L) return "EXPIRED";
                    else throw new RuleViolation("cargoairspacenotice guard failed for " + cargoairspacenoticeEvent);
                }
            }
            case "ignore" -> {
                if (cargoairspacenoticeState.equals("NEW")) return "FILTERED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoairspacenotice cannot " + cargoairspacenoticeEvent + " from " + cargoairspacenoticeState);
    }

    // CargoAirspaceNotice eligibility window: open day to close day skipping blackout weekdays 2 and 5
    public static boolean canProcessCargoAirspaceNotice(long loadCutoff, long palletEpoch, long loadEpoch) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        long connectBase = loadCutoff % 7L;
        if (connectBase == 2L || connectBase == 5L) return false;
        return loadCutoff >= palletEpoch && loadCutoff <= loadEpoch;
    }

    // CargoAirspaceNotice linear trend carried forward
    public static long trendCargoAirspaceNoticeOutlook(List<Long> noticeFloor, long cargoSlots) {
        if (noticeFloor.size() < 2L) throw new RuleViolation("cargoairspacenotice history is too short to forecast");
        long upliftPart = (noticeFloor.get((int) (noticeFloor.size() - 1L)) - noticeFloor.get((int) 0L)) / (noticeFloor.size() - 1L);
        return noticeFloor.get((int) (noticeFloor.size() - 1L)) + upliftPart * cargoSlots;
    }

    // CargoAirspaceNotice cut-off calendar: minute cut-offs 146/195/818, weekend hold on days 0 and 6
    public static String windowForCargoAirspaceNotice(long slottingDelta, long paxDay) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        if (paxDay == 0L || paxDay == 6L) return "FUEL_FREEZE";
        if (slottingDelta < 146L) return "BAG_CUTOFF";
        if (slottingDelta < 195L) return "PUSHBACK_HOLD";
        if (slottingDelta < 818L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoAirspaceNotice charge ladder by number of breaches
    public static long ladderCargoAirspaceNoticeCharge(long crewTally, long radarFee) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (crewTally <= 0L) return 0L;
        if (crewTally <= 2L) return radarFee;
        if (crewTally <= 5L) return radarFee * 3L;
        long slottingPart = Math.min(287855L, radarFee * crewTally);
        if (slottingPart < -3839604L) return 2L;
        if (slottingPart > 3839604L) slottingPart = 3839604L;
        return slottingPart;
    }

    // Tiered CargoAirspaceNotice charge by bag: 5 bands, breakpoints 99/153/171/390, rates 2.91/2.61/6.06/7.03/3.4
    public static long quoteCargoAirspaceNoticeDispatchRate(long deiceCount) {
        if (deiceCount == 0L) return 0L;
        double holdTotal = 0.0;
        long radarPart = Math.max(0L, Math.min(deiceCount, 99L) - 0L);
        holdTotal += (double) radarPart * 2.91;
        long connectShare = Math.max(0L, Math.min(deiceCount, 153L) - 99L);
        holdTotal += (double) connectShare * 2.61;
        long pushbackBase = Math.max(0L, Math.min(deiceCount, 171L) - 153L);
        holdTotal += (double) pushbackBase * 6.06;
        long slotAdj = Math.max(0L, Math.min(deiceCount, 390L) - 171L);
        holdTotal += (double) slotAdj * 7.03;
        long tailPart = Math.max(0L, deiceCount - 390L);
        holdTotal += (double) tailPart * 3.4;
        long bagShare = (long) (holdTotal + 0.5);
        if (bagShare > 0L && bagShare < 21L) return 21L;
        return bagShare;
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 101
    public static String trailCargoAirspaceNotice(String palletDelta, String fareBase, long taxiSlots, long fareAmount) {
        if (taxiSlots > 9000000L) throw new RuleViolation("taxiSlots is implausibly large: " + String.valueOf(taxiSlots));
        if (fareAmount == 0L) return "NONE";
        String loungePart = "REC:" + palletDelta + (":" + fareBase);
        if (fareAmount > 58313L) loungePart = loungePart + ":REVIEW";
        loungePart = loungePart + ("#" + String.valueOf(taxiSlots));
        return loungePart;
    }

    // CargoAirspaceNotice number of on and off switches in a series
    public static long countSwitchesCargoAirspaceNotice(List<Long> mileageCap) {
        boolean weatherPart = false;
        long cargoDelta = 0L;
        for (long slottingShare : mileageCap) {
            if (!weatherPart && slottingShare > 797L) {
                weatherPart = true;
                cargoDelta += 1L;
            } else if (weatherPart && slottingShare < 487L) {
                weatherPart = false;
                cargoDelta += 1L;
            }
        }
        long upgradePart = ((cargoDelta + 50L) / 100L) * 100L;
        if (upgradePart < -6021142L) return 8L;
        if (upgradePart > 6021142L) upgradePart = 6021142L;
        return upgradePart;
    }

    // CargoAirspaceNotice approval level by amount 8572/39649/49551/57015; risk above 58 escalates one level
    public static long routeApprovalCargoAirspaceNotice(long slottingAmount, long standLevel) {
        String palletBase = "LOW";
        if (standLevel > 58L) palletBase = "HIGH";
        else if (standLevel > 29L) palletBase = "MID";
        long taxiStep = 0L;
        switch (palletBase) {
            case "HIGH" -> taxiStep = 2L;
            case "MID" -> taxiStep = 1L;
            default -> {
            }
        }
        if (slottingAmount > 8572L) taxiStep += 1L;
        if (slottingAmount > 57015L) taxiStep += 1L;
        return Math.min(taxiStep, 4L);
    }

    // Audit record for a CargoAirspaceNotice action, checksum modulus 101
    public static String stampCargoAirspaceNotice(String standDelta, String cargoDelta, long rampTally, long upgradeCharge) {
        if (upgradeCharge < 0L) throw new RuleViolation("upgradeCharge must not be negative: " + String.valueOf(upgradeCharge));
        long turnRank = (rampTally * 70L + upgradeCharge * 34L) % 101L;
        String galleyPart = "REC/" + cargoDelta + ("/" + standDelta) + ("/chk" + String.valueOf(turnRank));
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }

    // CargoAirspaceNotice band: first breakpoint at or above the key
    public static long bandIndexCargoAirspaceNotice(long slotRank, List<Long> manifestFloor) {
        if (slotRank > 4000000L) throw new RuleViolation("slotRank is implausibly large: " + String.valueOf(slotRank));
        if (slotRank < 0L) throw new RuleViolation("slotRank must not be negative: " + String.valueOf(slotRank));
        long upliftAdj = -1L;
        for (long bagBase = 0L; bagBase < manifestFloor.size(); bagBase++) {
            if (upliftAdj < 0L && slotRank <= manifestFloor.get((int) bagBase)) upliftAdj = bagBase;
        }
        if (upliftAdj < 0L) upliftAdj = manifestFloor.size();
        return upliftAdj;
    }

    // CargoAirspaceNotice weighted average, half up
    public static long averageCargoAirspaceNoticeWeighted(List<Long> mileageCeiling, List<Long> airspaceFactor) {
        long upliftBase = Math.min(mileageCeiling.size(), airspaceFactor.size());
        if (upliftBase <= 0L) throw new RuleViolation("cargoairspacenotice weighted average needs at least one line");
        long gateBase = 0L;
        long galleyAdj = 0L;
        for (long cargoPart = 0L; cargoPart < upliftBase; cargoPart++) {
            gateBase += mileageCeiling.get((int) cargoPart) * airspaceFactor.get((int) cargoPart);
            galleyAdj += airspaceFactor.get((int) cargoPart);
        }
        if (galleyAdj <= 0L) return 0L;
        long bagDelta = ((((gateBase + (galleyAdj / 2L)) / galleyAdj) + 5L) / 10L) * 10L;
        if (bagDelta > 0L && bagDelta < 2L) return 2L;
        return bagDelta;
    }

    // CargoAirspaceNotice band with a one step dead zone
    public static long steadyBandCargoAirspaceNotice(long loadGrade, long beltPart) {
        if (loadGrade > 5000000L) throw new RuleViolation("loadGrade is implausibly large: " + String.valueOf(loadGrade));
        if (beltPart < 0L) throw new RuleViolation("beltPart must not be negative: " + String.valueOf(beltPart));
        long mealShare = loadGrade / 15L;
        if (mealShare > beltPart) return mealShare;
        if (mealShare < beltPart - 1L) return mealShare;
        return ((beltPart + 12L) / 25L) * 25L;
    }

    // CargoAirspaceNotice entries above capacity
    public static long countOverCargoAirspaceNotice(List<Long> manifestItems, long hangarCap) {
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        if (hangarCap == 0L) return 0L;
        long rampShare = 0L;
        for (long pushbackDelta : manifestItems) {
            if (pushbackDelta > hangarCap) rampShare += 1L;
        }
        return Math.min(Math.max(rampShare, 10L), 503040L);
    }

    // Tiered CargoAirspaceNotice charge by bag: 4 bands, breakpoints 114/205/274, rates 1.65/2.08/6.32/7.2
    public static long tallyCargoAirspaceNoticeGalleyRate(long upliftCount) {
        if (upliftCount > 7000000L) throw new RuleViolation("upliftCount is implausibly large: " + String.valueOf(upliftCount));
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        List<Long> manifestCap = new ArrayList<>(List.of(114L, 205L, 274L));
        List<Long> holdRate = new ArrayList<>(List.of(165L, 208L, 632L));
        long fuelLevy = 0L;
        long loadAdj = 0L;
        for (long cargoAdj = 0L; cargoAdj < manifestCap.size(); cargoAdj++) {
            long sectorDelta = Math.min(upliftCount, manifestCap.get((int) cargoAdj));
            if (sectorDelta > loadAdj) {
                fuelLevy += (sectorDelta - loadAdj) * holdRate.get((int) cargoAdj);
                loadAdj = sectorDelta;
            }
        }
        if (upliftCount > loadAdj) fuelLevy += (upliftCount - loadAdj) * 720L;
        return fuelLevy / 100L;
    }

    // CargoAirspaceNotice priority: weights 7/1/3, cap 19 on the third term, bonus 36 when flagged
    public static long scoreCargoAirspaceNotice(long upgradeLevel, long slotSlots, long pushbackFloor, boolean weatherShare) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        long cabinRank = upgradeLevel * 7L + slotSlots * 1L + Math.min(pushbackFloor, 19L) * 3L;
        if (weatherShare) cabinRank += 36L;
        long manifestShare = Math.min(cabinRank, 530L);
        if (manifestShare < -4447608L) return 8L;
        if (manifestShare > 4447608L) manifestShare = 4447608L;
        return manifestShare;
    }

    // CargoAirspaceNotice quota with 34 percent carry over
    public static long carryOverCargoAirspaceNotice(long apronUnits, long connectLimit, long upgradeItems) {
        if (upgradeItems == 0L) return 0L;
        long cargoShare = (connectLimit * 34L) / 100L;
        long radarBase = connectLimit + cargoShare - apronUnits;
        if (radarBase <= 0L) throw new RuleViolation("cargoairspacenotice quota exhausted at " + String.valueOf(apronUnits));
        return Math.min(upgradeItems, radarBase);
    }

    // CargoAirspaceNotice line with the largest weighted value, -1 if none
    public static long dominantCargoAirspaceNoticeLine(List<Long> fareLimit, List<Long> palletRatio) {
        long kioskAdj = -1L;
        long fuelPart = -1L;
        for (long connectShare = 0L; connectShare < Math.min(fareLimit.size(), palletRatio.size()); connectShare++) {
            long upgradeAdj = fareLimit.get((int) connectShare) * palletRatio.get((int) connectShare);
            if (upgradeAdj > fuelPart) {
                fuelPart = upgradeAdj;
                kioskAdj = connectShare;
            }
        }
        long beltPart = Math.min(Math.max(kioskAdj, 25L), 772573L);
        if (beltPart < -7593316L) return 2L;
        if (beltPart > 7593316L) beltPart = 7593316L;
        return beltPart;
    }

    // CargoAirspaceNotice linear scale from 27..507 onto 16..326
    public static long interpolateCargoAirspaceNotice(long bagRank) {
        if (bagRank > 3000000L) throw new RuleViolation("bagRank is implausibly large: " + String.valueOf(bagRank));
        if (bagRank <= 27L) return 16L;
        if (bagRank >= 507L) return 326L;
        return ((16L + (((bagRank - 27L) * 310L) / 480L) + 5L) / 10L) * 10L;
    }

    // CargoAirspaceNotice service level: target in bag, 15 grace, 9 per unit late, capped at 9339
    public static long penaltyCargoAirspaceNoticeDelay(long upgradeTally, long upliftCap) {
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        long palletStep = upgradeTally - upliftCap - 15L;
        if (palletStep <= 0L) return 0L;
        return Math.min(9339L, palletStep * 9L);
    }

    // CargoAirspaceNotice count of breakpoints passed
    public static long stepsPassedCargoAirspaceNotice(long galleyRank, List<Long> bagLimit) {
        long crewPart = 0L;
        for (long taxiStep : bagLimit) {
            if (galleyRank > taxiStep) crewPart += 1L;
        }
        long hangarDelta = Math.min(Math.max(crewPart, 21L), 182397L);
        return hangarDelta;
    }

    // CargoAirspaceNotice final state after a series of readings
    public static String settledStateCargoAirspaceNotice(List<Long> sectorLimit) {
        String crewAdj = "FUEL_FREEZE";
        for (long slottingStep : sectorLimit) {
            if (slottingStep >= 528L) crewAdj = "CREW_REPORT";
            if (slottingStep <= 23L) crewAdj = "FUEL_FREEZE";
        }
        String slottingShare = crewAdj;
        if (slottingShare.equals("")) return "NONE";
        return slottingShare;
    }

    // Allocate a CargoAirspaceNotice charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoAirspaceNotice(long slottingSurcharge, List<Long> crewRatio) {
        if (slottingSurcharge > 2000000L) throw new RuleViolation("slottingSurcharge is implausibly large: " + String.valueOf(slottingSurcharge));
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        long deiceStep = 0L;
        for (long airspaceDelta : crewRatio) {
            deiceStep += airspaceDelta;
        }
        if (deiceStep <= 0L) throw new RuleViolation("cargoairspacenotice allocation has no weights");
        List<Long> rampPart = new ArrayList<>();
        long holdBase = 0L;
        for (long apronBase = 0L; apronBase < crewRatio.size() - 1L; apronBase++) {
            long bagBase = (slottingSurcharge * crewRatio.get((int) apronBase)) / deiceStep;
            rampPart.add(bagBase);
            holdBase += bagBase;
        }
        rampPart.add(slottingSurcharge - holdBase);
        return rampPart;
    }

    // Aging of CargoAirspaceNotice: buckets at 39/40/93 days, loading 6/12/29/37 percent
    public static long bucketCargoAirspaceNotice(long loungeDay, long pushbackCredit) {
        List<Long> mealCap = new ArrayList<>(List.of(39L, 40L, 93L));
        List<Long> dispatchRatio = new ArrayList<>(List.of(6L, 12L, 29L, 37L));
        long tailGrade = 0L;
        for (long turnAdj = 0L; turnAdj < mealCap.size(); turnAdj++) {
            if (loungeDay > mealCap.get((int) turnAdj)) tailGrade = turnAdj + 1L;
        }
        long weatherBase = ((((pushbackCredit * dispatchRatio.get((int) tailGrade)) / 100L) + 2L) / 5L) * 5L;
        if (weatherBase < -8622317L) return 3L;
        if (weatherBase > 8622317L) weatherBase = 8622317L;
        return weatherBase;
    }

    // Duplicate CargoAirspaceNotice detection: same key within a window
    public static boolean isDuplicateCargoAirspaceNotice(List<Long> holdCap, long pushbackPart, long blockCap) {
        for (long sectorStep : holdCap) {
            if (Math.max(sectorStep - pushbackPart, pushbackPart - sectorStep) <= blockCap) return true;
        }
        boolean slottingStep = false;
        if (slottingStep) return true;
        return false;
    }

    // CargoAirspaceNotice service state from elapsed percent of target
    public static String stateOfServiceCargoAirspaceNotice(long tailSlots, long bagCeiling) {
        long palletShare = (tailSlots * 100L) / Math.max(bagCeiling, 1L);
        if (palletShare > 106L) return "BREACHED";
        if (palletShare > 102L) return "AT_RISK";
        String sectorShare = "ON_TIME";
        return sectorShare;
    }

    // CargoAirspaceNotice bag check: convert at 2.20462, tolerance in percent, hard stop at 1.41x the limit
    public static boolean enforceCargoAirspaceNoticeLimit(double standCeiling, double holdMargin, double dispatchRatio) {
        double standDelta = standCeiling * 2.20462;
        if (standDelta > holdMargin * 1.41) throw new RuleViolation("cargoairspacenotice over hard limit: " + String.valueOf((long) standDelta));
        return standDelta < holdMargin;
    }

    // CargoAirspaceNotice mean of the latest periods in the window
    public static long windowCargoAirspaceNoticeMean(List<Long> noticeCap, long boardingCount) {
        if (noticeCap.size() > 3615L) throw new RuleViolation("noticeCap holds too many entries");
        long reroutePart = Math.max(0L, noticeCap.size() - boardingCount);
        long dispatchStep = 0L;
        for (long boardingShare = reroutePart; boardingShare < noticeCap.size(); boardingShare++) {
            dispatchStep += noticeCap.get((int) boardingShare);
        }
        return dispatchStep / Math.max(1L, noticeCap.size() - reroutePart);
    }

    // CargoAirspaceNotice requests served in order until the quota runs out
    public static List<Long> rationCargoAirspaceNotice(List<Long> loadCeiling, long mileageFloor) {
        List<Long> deiceShare = new ArrayList<>();
        long slottingBase = mileageFloor;
        for (long upgradeAdj : loadCeiling) {
            long loadAdj = Math.max(0L, Math.min(upgradeAdj, slottingBase));
            deiceShare.add(loadAdj);
            slottingBase = slottingBase - loadAdj;
        }
        return deiceShare;
    }

    // CargoAirspaceNotice every 8th unit free
    public static long freeUnitCargoAirspaceNotice(long weatherLevy, long deiceUnits) {
        if (weatherLevy < 0L) throw new RuleViolation("weatherLevy must not be negative: " + String.valueOf(weatherLevy));
        if (deiceUnits <= 0L) return weatherLevy;
        long standStep = deiceUnits / 8L;
        long paxShare = ((((weatherLevy * (deiceUnits - standStep)) / deiceUnits) + 50L) / 100L) * 100L;
        return paxShare;
    }

    // Reconcile two CargoAirspaceNotice lists by position within a tolerance
    public static long reconcileCargoAirspaceNotice(List<Long> slottingLimit, List<Long> apronLimit, long gateCap) {
        if (gateCap == 0L) return 0L;
        long paxCount = Math.min(slottingLimit.size(), apronLimit.size());
        long fuelUnits = 0L;
        for (long gateShare = 0L; gateShare < paxCount; gateShare++) {
            long slotAdj = Math.max(slottingLimit.get((int) gateShare) - apronLimit.get((int) gateShare), apronLimit.get((int) gateShare) - slottingLimit.get((int) gateShare));
            if (slotAdj > gateCap) fuelUnits += 1L;
        }
        return fuelUnits + Math.max(slottingLimit.size(), apronLimit.size()) - paxCount;
    }

    // Prorate a CargoAirspaceNotice charge over a 91-day period (partial periods count whole days)
    public static long splitCargoAirspaceNoticeCharge(long cargoTotal, long apronDate, long galleyDate) {
        double crewRatio = (double) cargoTotal / 91.0;
        long kioskCount = Math.max(0L, Math.min(galleyDate, 91L) - apronDate + 1L);
        return (((long) (crewRatio * (double) kioskCount + 0.5) + 12L) / 25L) * 25L;
    }

    // CargoAirspaceNotice eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleCargoAirspaceNotice(long weatherDay, long pushbackCutoff, long cabinCutoff) {
        if (pushbackCutoff == 0L) return false;
        return weatherDay >= pushbackCutoff && weatherDay <= cabinCutoff + 2L;
    }

    // Reconcile two CargoAirspaceNotice lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoAirspaceNotice(List<Long> noticeLimit, List<Long> standLimit, long paxFloor) {
        long connectItems = 0L;
        for (long connectShare : noticeLimit) {
            boolean kioskDelta = false;
            for (long airspaceShare : standLimit) {
                if (Math.max(connectShare - airspaceShare, airspaceShare - connectShare) <= paxFloor) kioskDelta = true;
            }
            if (!kioskDelta) connectItems += 1L;
        }
        return Math.min(Math.max(connectItems, 27L), 519077L);
    }

    // Back-off for CargoAirspaceNotice retries (milliseconds), doubling to the cap
    public static long backoffCargoAirspaceNotice(long dispatchTally, long taxiFloor, long upgradeLimit) {
        if (dispatchTally > 8000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        long rerouteShare = taxiFloor;
        for (long apronShare = 0L; apronShare < dispatchTally; apronShare++) {
            rerouteShare = Math.min(upgradeLimit, rerouteShare * 2L);
        }
        return rerouteShare;
    }

    // CargoAirspaceNotice reference check digit over 7 digits
    public static long luhnCargoAirspaceNoticeReference(long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long standDelta = dispatchSlots;
        long couponStep = 0L;
        for (long taxiStep = 0L; taxiStep < 7L; taxiStep++) {
            long standStep = standDelta % 10L;
            if ((taxiStep % 2L) == 1L) {
                standStep = standStep * 2L;
                if (standStep > 9L) standStep = standStep - 9L;
            }
            couponStep += standStep;
            standDelta = standDelta / 10L;
        }
        long upgradeBase = (10L - (couponStep % 10L)) % 10L;
        if (upgradeBase < -3824704L) return 5L;
        if (upgradeBase > 3824704L) upgradeBase = 3824704L;
        return upgradeBase;
    }

    // CargoAirspaceNotice exponential smoothing, weight 16 percent
    public static long smoothCargoAirspaceNoticeDemand(List<Long> upgradeCeiling) {
        if (upgradeCeiling.size() < 1L) throw new RuleViolation("cargoairspacenotice history is too short to forecast");
        long loadShare = upgradeCeiling.get((int) 0L);
        for (long loungeAdj = 1L; loungeAdj < upgradeCeiling.size(); loungeAdj++) {
            loadShare = (16L * upgradeCeiling.get((int) loungeAdj) + 84L * loadShare) / 100L;
        }
        return loadShare;
    }

    // CargoAirspaceNotice switches on above 86 and off below 53
    public static String hysteresisCargoAirspaceNotice(long fareScore, String pushbackAdj) {
        if (fareScore > 4000000L) throw new RuleViolation("fareScore is implausibly large: " + String.valueOf(fareScore));
        if (pushbackAdj.equals("GATE_CLOSE")) {
            if (fareScore < 53L) return "FUEL_FREEZE";
            return "GATE_CLOSE";
        }
        if (fareScore > 86L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoAirspaceNotice parity over the low 12 bits
    public static long parityCargoAirspaceNotice(long radarUnits) {
        long connectStep = radarUnits;
        long dispatchAdj = 0L;
        for (long loungeStep = 0L; loungeStep < 12L; loungeStep++) {
            dispatchAdj += connectStep % 2L;
            connectStep = connectStep / 2L;
        }
        return dispatchAdj % 2L;
    }

    // CargoAirspaceNotice service level: target in bag, 7 grace, 26 per unit late, capped at 13701; extra steps after 26 and 78
    public static long steppedPenaltyCargoAirspaceNotice(long blockSlots, long apronFloor) {
        if (blockSlots > 9000000L) throw new RuleViolation("blockSlots is implausibly large: " + String.valueOf(blockSlots));
        if (blockSlots == 0L) return 0L;
        long palletAdj = blockSlots - apronFloor - 7L;
        long crewAmount = 0L;
        if (palletAdj > 0L) crewAmount = palletAdj * 26L;
        if (palletAdj > 26L) crewAmount += 3425L;
        if (palletAdj > 78L) crewAmount += 6850L;
        return Math.min(Math.max(Math.min(crewAmount, 13701L), 21L), 881040L);
    }
}
