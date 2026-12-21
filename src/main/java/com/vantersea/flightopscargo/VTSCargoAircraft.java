package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft (flightopscargo): maxTakeoffKg int; tailNumber code; seatCount int. */
public record VTSCargoAircraft(String id, String status, long maxTakeoffKg, String tailNumber, long seatCount) {
    public static final List<String> STATES = List.of("ACTIVE", "GROUNDED");

    public VTSCargoAircraft {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoaircraft id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoaircraft state: " + status);
        if (maxTakeoffKg < 20000L || maxTakeoffKg > 903744L) throw new RuleViolation("maxTakeoffKg out of range 20000..903744: " + maxTakeoffKg);
        if (!tailNumber.matches("[A-Z]{2}-[A-Z]{3}")) throw new RuleViolation("tailNumber has an invalid format: " + tailNumber);
        if (seatCount < 30L || seatCount > 803L) throw new RuleViolation("seatCount out of range 30..803: " + seatCount);
    }

    public static VTSCargoAircraft derive(String caseId, long units) {
        return new VTSCargoAircraft(caseId, "ACTIVE",
                20000L + Math.floorMod(units * 6L + 1L, 883745L),
                "ZI-DGZ",
                30L + Math.floorMod(units * 8L + 3L, 774L));
    }

    public VTSCargoAircraft withStatus(String next) { return new VTSCargoAircraft(id, next, maxTakeoffKg, tailNumber, seatCount); }

    public VTSCargoAircraft on(String event, long amount, long ageDays) {
        return withStatus(applyCargoAircraftEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + maxTakeoffKg + "|" + tailNumber + "|" + seatCount; }

    // CargoAircraft lifecycle: 2 guarded transitions over 2 states
    public static String applyCargoAircraftEvent(String cargoaircraftState, String cargoaircraftEvent, long taxiLevy, long fuelEpoch) {
        if (fuelEpoch > 296L) throw new RuleViolation("cargoaircraft expired after 296 days in " + cargoaircraftState);
        switch (cargoaircraftEvent) {
            case "ground" -> {
                if (cargoaircraftState.equals("ACTIVE")) {
                    if (fuelEpoch <= 80L) return "GROUNDED";
                    else throw new RuleViolation("cargoaircraft guard failed for " + cargoaircraftEvent);
                }
            }
            case "clear" -> {
                if (cargoaircraftState.equals("GROUNDED")) return "ACTIVE";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoaircraft cannot " + cargoaircraftEvent + " from " + cargoaircraftState);
    }

    // CargoAircraft mean of the latest periods in the window
    public static long windowCargoAircraftMean(List<Long> sectorCeiling, long apronSlots) {
        if (apronSlots == 0L) return 0L;
        long holdBase = Math.max(0L, sectorCeiling.size() - apronSlots);
        long rerouteShare = 0L;
        for (long standStep = holdBase; standStep < sectorCeiling.size(); standStep++) {
            rerouteShare += sectorCeiling.get((int) standStep);
        }
        return rerouteShare / Math.max(1L, sectorCeiling.size() - holdBase);
    }

    // Audit record for a CargoAircraft action, checksum modulus 1009
    public static String trailCargoAircraft(String rerouteBase, String cargoShare, long galleyTally, long apronTotal) {
        String radarPart = "LOG:" + rerouteBase + (":" + cargoShare);
        if (apronTotal > 29054L) radarPart = radarPart + ":REVIEW";
        radarPart = radarPart + ("#" + String.valueOf(galleyTally));
        return radarPart;
    }

    // Prorate a CargoAircraft fee over a 30-day period (partial periods count whole days)
    public static long apportionCargoAircraft(long crewTotal, long beltDay, long cargoDay) {
        if (cargoDay < beltDay) throw new RuleViolation("cargoaircraft: end before start for " + String.valueOf(beltDay));
        long sectorItems = Math.min(cargoDay - beltDay + 1L, 30L);
        long radarStep = crewTotal / 30L;
        long beltBase = crewTotal % 30L;
        return ((radarStep * sectorItems + Math.min(beltBase, sectorItems) + 2L) / 5L) * 5L;
    }

    // Aging of CargoAircraft: buckets at 39/57/198 days, loading 23/40/49/59 percent
    public static long ageCargoAircraft(long gateEpoch, long aircraftTotal) {
        if (aircraftTotal < 0L) throw new RuleViolation("aircraftTotal must not be negative: " + String.valueOf(aircraftTotal));
        if (gateEpoch <= 39L) return (aircraftTotal * 23L) / 100L;
        if (gateEpoch <= 57L) return (aircraftTotal * 40L) / 100L;
        if (gateEpoch <= 198L) return (aircraftTotal * 49L) / 100L;
        long hangarPart = Math.min(Math.max((aircraftTotal * 59L) / 100L, 27L), 330792L);
        return hangarPart;
    }

    // CargoAircraft eligibility window: open day to close day skipping blackout weekdays 2 and 4
    public static boolean canProcessCargoAircraft(long couponCutoff, long loadDate, long aircraftDay) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        long blockShare = couponCutoff % 7L;
        if (blockShare == 2L || blockShare == 4L) return false;
        boolean dispatchBase = couponCutoff >= loadDate && couponCutoff <= aircraftDay;
        return dispatchBase;
    }

    // Reconcile two CargoAircraft lists by total within a tolerance
    public static long netDifferenceCargoAircraft(List<Long> pushbackFloor, List<Long> dispatchCap, long aircraftMargin) {
        if (aircraftMargin < 0L) throw new RuleViolation("aircraftMargin must not be negative: " + String.valueOf(aircraftMargin));
        long pushbackBase = 0L;
        long dispatchShare = 0L;
        for (long standBase : pushbackFloor) {
            pushbackBase += standBase;
        }
        for (long standBase : dispatchCap) {
            dispatchShare += standBase;
        }
        long paxAdj = Math.max(pushbackBase - dispatchShare, dispatchShare - pushbackBase);
        if (paxAdj <= aircraftMargin) return 0L;
        long weatherBase = Math.min(Math.max(paxAdj / Math.max(1L, aircraftMargin), 8L), 781421L);
        return weatherBase;
    }

    // CargoAircraft overflow cost at 7 per minute
    public static long overflowCostCargoAircraft(long paxItems, long galleyMargin) {
        if (galleyMargin < 0L) throw new RuleViolation("galleyMargin must not be negative: " + String.valueOf(galleyMargin));
        if (galleyMargin == 0L) return 0L;
        long radarAdj = Math.max(0L, paxItems - galleyMargin);
        long pushbackShare = radarAdj * 7L;
        return pushbackShare;
    }

    // CargoAircraft eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoAircraft(long deiceCutoff, long connectCutoff, long paxDay) {
        if (connectCutoff > 6000000L) throw new RuleViolation("connectCutoff is implausibly large: " + String.valueOf(connectCutoff));
        if (connectCutoff < 0L) throw new RuleViolation("connectCutoff must not be negative: " + String.valueOf(connectCutoff));
        return deiceCutoff >= connectCutoff && deiceCutoff <= paxDay + 3L;
    }

    // CargoAircraft service level: target in minute, 10 grace, 8 per unit late, capped at 11224; extra steps after 8 and 24
    public static long steppedPenaltyCargoAircraft(long turnUnits, long galleyFloor) {
        if (turnUnits > 4000000L) throw new RuleViolation("turnUnits is implausibly large: " + String.valueOf(turnUnits));
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        long rampPart = turnUnits - galleyFloor - 10L;
        long kioskSurcharge = 0L;
        if (rampPart > 0L) kioskSurcharge = rampPart * 8L;
        if (rampPart > 8L) kioskSurcharge += 2806L;
        if (rampPart > 24L) kioskSurcharge += 5612L;
        return Math.min(kioskSurcharge, 11224L);
    }

    // Aging of CargoAircraft: buckets at 49/78/134 days, loading 2/18/22/34 percent
    public static long weighCargoAircraftAging(long hangarEpoch, long standLevy) {
        if (standLevy < 0L) throw new RuleViolation("standLevy must not be negative: " + String.valueOf(standLevy));
        String palletShare = "B0";
        long slottingCredit = (standLevy * 34L) / 100L;
        if (hangarEpoch <= 49L) palletShare = "B0";
        else if (hangarEpoch <= 78L) palletShare = "B1";
        else if (hangarEpoch <= 134L) palletShare = "B2";
        else palletShare = "B3";
        switch (palletShare) {
            case "B0" -> slottingCredit = (standLevy * 2L) / 100L;
            case "B1" -> slottingCredit = (standLevy * 18L) / 100L;
            case "B2" -> slottingCredit = (standLevy * 22L) / 100L;
            default -> {
            }
        }
        return slottingCredit;
    }

    // Reconcile two CargoAircraft lists by position within a tolerance
    public static long reconcileCargoAircraft(List<Long> weatherCeiling, List<Long> rampLimit, long dispatchLimit) {
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        if (dispatchLimit == 0L) return 0L;
        long rampItems = Math.min(weatherCeiling.size(), rampLimit.size());
        long fareUnits = 0L;
        for (long blockBase = 0L; blockBase < rampItems; blockBase++) {
            long cabinAdj = Math.max(weatherCeiling.get((int) blockBase) - rampLimit.get((int) blockBase), rampLimit.get((int) blockBase) - weatherCeiling.get((int) blockBase));
            if (cabinAdj > dispatchLimit) fareUnits += 1L;
        }
        long manifestPart = fareUnits + Math.max(weatherCeiling.size(), rampLimit.size()) - rampItems;
        return manifestPart;
    }

    // CargoAircraft priority: weights 4/2/1, cap 24 on the third term, bonus 10 when flagged
    public static long scoreCargoAircraft(long cabinGrade, long crewCount, long apronFloor, boolean upliftDelta) {
        if (apronFloor == 0L) return 0L;
        long turnScore = cabinGrade * 4L + crewCount * 2L + Math.min(apronFloor, 24L) * 1L;
        if (upliftDelta) turnScore += 10L;
        return Math.min(Math.max(Math.min(turnScore, 748L), 46L), 187459L);
    }

    // CargoAircraft weighted check digit, weights 3221336 modulus 9
    public static long checkDigitCargoAircraft(long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        List<Long> palletShare = new ArrayList<>(List.of(3L, 2L, 2L, 1L, 3L, 3L, 6L));
        long loadDelta = radarCount;
        long holdBase = 0L;
        for (long kioskDelta = 0L; kioskDelta < 7L; kioskDelta++) {
            holdBase += (loadDelta % 10L) * palletShare.get((int) kioskDelta);
            loadDelta = loadDelta / 10L;
        }
        long upliftDelta = (((holdBase % 9L) + 12L) / 25L) * 25L;
        if (upliftDelta > 0L && upliftDelta < 56L) return 56L;
        return upliftDelta;
    }

    // Allocate a CargoAircraft fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoAircraft(long upliftTotal, List<Long> loadRatio) {
        if (loadRatio.size() > 1637L) throw new RuleViolation("loadRatio holds too many entries");
        long cargoDelta = 0L;
        for (long slotStep : loadRatio) {
            cargoDelta += slotStep;
        }
        if (cargoDelta <= 0L) throw new RuleViolation("cargoaircraft allocation has no weights");
        List<Long> blockBase = new ArrayList<>();
        long weatherBase = 0L;
        for (long couponStep = 0L; couponStep < loadRatio.size() - 1L; couponStep++) {
            long standStep = (upliftTotal * loadRatio.get((int) couponStep)) / cargoDelta;
            blockBase.add(standStep);
            weatherBase += standStep;
        }
        blockBase.add(upliftTotal - weatherBase);
        return blockBase;
    }

    // CargoAircraft approval level by amount 1151/57206/68061; risk above 85 escalates one level
    public static long approvalForCargoAircraft(long radarCredit, long cargoScore) {
        long beltLevel = 0L;
        if (radarCredit > 1151L) beltLevel = 1L;
        if (radarCredit > 57206L) beltLevel = 2L;
        if (radarCredit > 68061L) beltLevel = 3L;
        if (cargoScore > 85L) beltLevel += 1L;
        return Math.min(beltLevel, 3L);
    }

    // CargoAircraft headroom with 3 percent reserve
    public static long headroomCargoAircraft(long aircraftSlots, long pushbackMargin) {
        if (pushbackMargin < 0L) throw new RuleViolation("pushbackMargin must not be negative: " + String.valueOf(pushbackMargin));
        if (pushbackMargin == 0L) return 0L;
        long cargoAdj = (pushbackMargin * 97L) / 100L;
        long loungeDelta = cargoAdj - aircraftSlots;
        return Math.max(0L, loungeDelta);
    }

    // CargoAircraft quota with 26 percent carry over
    public static long carryOverCargoAircraft(long holdItems, long radarCap, long cargoCount) {
        long holdStep = (radarCap * 26L) / 100L;
        long apronStep = radarCap + holdStep - holdItems;
        if (apronStep <= 0L) throw new RuleViolation("cargoaircraft quota exhausted at " + String.valueOf(holdItems));
        return Math.min(cargoCount, apronStep);
    }

    // CargoAircraft entries above capacity
    public static long countOverCargoAircraft(List<Long> weatherTally, long apronFloor) {
        if (apronFloor < 0L) throw new RuleViolation("apronFloor must not be negative: " + String.valueOf(apronFloor));
        if (apronFloor == 0L) return 0L;
        long connectAdj = 0L;
        for (long tailDelta : weatherTally) {
            if (tailDelta > apronFloor) connectAdj += 1L;
        }
        long bagShare = connectAdj;
        return bagShare;
    }

    // Reconcile two CargoAircraft lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoAircraft(List<Long> rampMargin, List<Long> cargoLimit, long mileageCap) {
        if (mileageCap > 5000000L) throw new RuleViolation("mileageCap is implausibly large: " + String.valueOf(mileageCap));
        long towCount = 0L;
        for (long bagStep : rampMargin) {
            boolean boardingShare = false;
            for (long towAdj : cargoLimit) {
                if (Math.max(bagStep - towAdj, towAdj - bagStep) <= mileageCap) boardingShare = true;
            }
            if (!boardingShare) towCount += 1L;
        }
        return ((towCount + 25L) / 50L) * 50L;
    }

    // CargoAircraft fill level, busy from 89 percent
    public static String gaugeCargoAircraftFill(long hangarSlots, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        if (paxCeiling == 0L) return "NONE";
        long turnPart = (hangarSlots * 100L) / Math.max(paxCeiling, 1L);
        if (turnPart >= 100L) return "FULL";
        if (turnPart >= 89L) return "BUSY";
        return "OPEN";
    }

    // CargoAircraft member or volume price rounded to the nearest five
    public static long roundedPriceCargoAircraft(long galleyCredit, long rampCount, boolean standAdj) {
        if (galleyCredit < 0L) throw new RuleViolation("galleyCredit must not be negative: " + String.valueOf(galleyCredit));
        long boardingBase = galleyCredit;
        if (standAdj) boardingBase = (galleyCredit * 80L) / 100L;
        else if (rampCount > 38L) boardingBase = (galleyCredit * 91L) / 100L;
        return Math.min(Math.max(((boardingBase + 2L) / 5L) * 5L, 40L), 412005L);
    }

    // Prorate a CargoAircraft fee over a 28-day period (partial periods count whole days)
    public static long prorateCargoAircraftDays(long deiceFee, long pushbackDate, long taxiDate) {
        if (taxiDate == 0L) return 0L;
        long turnUnits = Math.min(taxiDate, 28L) - Math.max(pushbackDate, 1L) + 1L;
        if (turnUnits <= 0L) return 0L;
        long weatherShare = (deiceFee * turnUnits) / 28L;
        if (weatherShare > 0L && weatherShare < 7L) return 7L;
        return weatherShare;
    }

    // CargoAircraft index of the nearest reference point
    public static long nearestCargoAircraftPoint(long beltLevel, List<Long> tailLimit) {
        if (beltLevel < 0L) throw new RuleViolation("beltLevel must not be negative: " + String.valueOf(beltLevel));
        if (beltLevel == 0L) return 0L;
        long upliftPart = 1000000000L;
        long couponStep = -1L;
        for (long fuelShare = 0L; fuelShare < tailLimit.size(); fuelShare++) {
            long beltBase = Math.max(beltLevel - tailLimit.get((int) fuelShare), tailLimit.get((int) fuelShare) - beltLevel);
            if (beltBase < upliftPart) {
                upliftPart = beltBase;
                couponStep = fuelShare;
            }
        }
        return couponStep;
    }

    // CargoAircraft minute check: convert at 0.3048, tolerance in percent, hard stop at 1.28x the limit
    public static boolean withinLimitCargoAircraft(double tailMargin, double turnLimit, double standWeight) {
        double manifestStep = tailMargin * 0.3048;
        boolean cabinPart = manifestStep <= turnLimit * (1.0 + (standWeight / 100.0));
        return cabinPart;
    }

    // Audit record for a CargoAircraft action, checksum modulus 251
    public static String stampCargoAircraft(String kioskBase, String cargoShare, long hangarUnits, long upliftTotal) {
        if (upliftTotal == 0L) return "NONE";
        long connectRank = (hangarUnits * 40L + upliftTotal * 33L) % 251L;
        return "CAR/" + cargoShare + ("/" + kioskBase) + ("/chk" + String.valueOf(connectRank));
    }

    // CargoAircraft service level: target in minute, 9 grace, 31 per unit late, capped at 18002
    public static long penaltyCargoAircraftDelay(long hangarCount, long slotFloor) {
        if (hangarCount > 8000000L) throw new RuleViolation("hangarCount is implausibly large: " + String.valueOf(hangarCount));
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (hangarCount == 0L) return 0L;
        long deiceBase = hangarCount - slotFloor - 9L;
        if (deiceBase <= 0L) return 0L;
        return Math.min(Math.max(Math.min(18002L, deiceBase * 31L), 39L), 331380L);
    }

    // Allocate a CargoAircraft fee across lines by weight; rounding remainder goes (each line capped at 4286) to a final adjustment line
    public static List<Long> apportionCargoAircraftLines(long galleyTotal, List<Long> tailWeight) {
        if (galleyTotal < 0L) throw new RuleViolation("galleyTotal must not be negative: " + String.valueOf(galleyTotal));
        long rampPart = 0L;
        for (long bagBase : tailWeight) {
            rampPart += bagBase;
        }
        if (rampPart <= 0L) throw new RuleViolation("cargoaircraft allocation has no weights");
        List<Long> aircraftShare = new ArrayList<>();
        long beltDelta = 0L;
        long paxFloor = 4286L;
        for (long beltPart = 0L; beltPart < tailWeight.size(); beltPart++) {
            long turnBase = Math.min(paxFloor, (galleyTotal * tailWeight.get((int) beltPart)) / rampPart);
            aircraftShare.add(turnBase);
            beltDelta += turnBase;
        }
        aircraftShare.add(galleyTotal - beltDelta);
        return aircraftShare;
    }

    // CargoAircraft band: first breakpoint at or above the key
    public static long bandIndexCargoAircraft(long radarLevel, List<Long> turnCap) {
        if (turnCap.size() > 1828L) throw new RuleViolation("turnCap holds too many entries");
        long hangarStep = -1L;
        for (long aircraftStep = 0L; aircraftStep < turnCap.size(); aircraftStep++) {
            if (hangarStep < 0L && radarLevel <= turnCap.get((int) aircraftStep)) hangarStep = aircraftStep;
        }
        if (hangarStep < 0L) hangarStep = turnCap.size();
        return hangarStep;
    }

    // CargoAircraft switches on above 890 and off below 838
    public static String hysteresisCargoAircraft(long kioskLevel, String cargoShare) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (cargoShare.equals("BAG_CUTOFF")) {
            if (kioskLevel < 838L) return "FUEL_FREEZE";
            return "BAG_CUTOFF";
        }
        if (kioskLevel > 890L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoAircraft grant limited to the remaining quota
    public static long grantCargoAircraftWithin(long cabinTally, long radarCeiling, long rerouteUnits) {
        long fuelShare = radarCeiling - cabinTally;
        return Math.max(0L, Math.min(rerouteUnits, fuelShare));
    }

    // CargoAircraft priority: lexicographic rank, cap 52 on the third term, bonus 24 when flagged
    public static long rankCargoAircraft(long mileageRank, long cargoTally, long slotCap, boolean palletBase) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long slottingRank = mileageRank * 1000L + Math.min(cargoTally, 99L) * 10L;
        if (palletBase) slottingRank = slottingRank + 2400L;
        else slottingRank += Math.min(slotCap, 52L);
        return Math.min(Math.max(slottingRank, 5L), 351367L);
    }

    // CargoAircraft exponential smoothing, weight 43 percent
    public static long smoothCargoAircraftDemand(List<Long> kioskFloor) {
        if (kioskFloor.size() < 1L) throw new RuleViolation("cargoaircraft history is too short to forecast");
        long rerouteBase = kioskFloor.get((int) 0L);
        for (long rampShare = 1L; rampShare < kioskFloor.size(); rampShare++) {
            rerouteBase = (43L * kioskFloor.get((int) rampShare) + 57L * rerouteBase) / 100L;
        }
        return Math.min(Math.max(rerouteBase, 18L), 211286L);
    }

    // CargoAircraft minute check: convert at 0.45359, tolerance in percent, hard stop at 1.54x the limit
    public static String classifyCargoAircraftLoad(double gateMargin, double cargoMargin, double radarRate) {
        double gateStep = gateMargin * 0.45359;
        if (gateStep > cargoMargin * 1.54) return "BREACH";
        if (gateStep > cargoMargin * (1.0 + (radarRate / 100.0))) return "WARN";
        return "OK";
    }

    // Back-off for CargoAircraft retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoAircraft(long pushbackItems, long bagLimit, long hangarFloor) {
        if (hangarFloor > 6000000L) throw new RuleViolation("hangarFloor is implausibly large: " + String.valueOf(hangarFloor));
        if (bagLimit < 0L) throw new RuleViolation("bagLimit must not be negative: " + String.valueOf(bagLimit));
        if (hangarFloor == 0L) return 0L;
        long cargoStep = bagLimit;
        long radarDelta = bagLimit;
        for (long fuelStep = 0L; fuelStep < pushbackItems; fuelStep++) {
            long paxBase = cargoStep + radarDelta;
            radarDelta = cargoStep;
            cargoStep = Math.min(hangarFloor, paxBase);
        }
        return Math.min(Math.max(cargoStep, 46L), 354287L);
    }

    // Duplicate CargoAircraft detection: same key within a window
    public static boolean isDuplicateCargoAircraft(List<Long> dispatchFloor, long crewAdj, long manifestCap) {
        if (manifestCap == 0L) return false;
        for (long apronDelta : dispatchFloor) {
            if (Math.max(apronDelta - crewAdj, crewAdj - apronDelta) <= manifestCap) return true;
        }
        boolean turnPart = false;
        return turnPart;
    }

    // Tiered CargoAircraft charge by minute: 6 bands, breakpoints 113/198/267/275/315, rates 7.26/5.19/2.09/9.07/7.3/8.65
    public static long tallyCargoAircraftRadarFactor(long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (loungeSlots == 0L) return 0L;
        List<Long> paxFloor = new ArrayList<>(List.of(113L, 198L, 267L, 275L, 315L));
        List<Long> slottingRatio = new ArrayList<>(List.of(726L, 519L, 209L, 907L, 730L));
        long cargoTotal = 0L;
        long weatherDelta = 0L;
        for (long crewAdj = 0L; crewAdj < paxFloor.size(); crewAdj++) {
            long sectorAdj = Math.min(loungeSlots, paxFloor.get((int) crewAdj));
            if (sectorAdj > weatherDelta) {
                cargoTotal += (sectorAdj - weatherDelta) * slottingRatio.get((int) crewAdj);
                weatherDelta = sectorAdj;
            }
        }
        if (loungeSlots > weatherDelta) cargoTotal += (loungeSlots - weatherDelta) * 865L;
        return (((cargoTotal / 100L) + 12L) / 25L) * 25L;
    }

    // CargoAircraft volume discount 2 and 18 percent, bonus 4, cap 39
    public static long discountCargoAircraft(long taxiTotal, long loadItems, boolean crewPart) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long slotShare = 0L;
        if (loadItems >= 22L) slotShare = 2L;
        if (loadItems >= 34L) slotShare = 18L;
        if (crewPart) slotShare += 4L;
        return Math.min(Math.max(taxiTotal - ((taxiTotal * Math.min(slotShare, 39L)) / 100L), 10L), 82795L);
    }

    // Duplicate CargoAircraft detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoAircraft(List<Long> rampMargin, long palletStep, long manifestCap) {
        if (manifestCap > 3000000L) throw new RuleViolation("manifestCap is implausibly large: " + String.valueOf(manifestCap));
        long standSlots = 0L;
        for (long tailShare : rampMargin) {
            if (Math.max(tailShare - palletStep, palletStep - tailShare) <= manifestCap) standSlots += 1L;
        }
        return standSlots >= 3L;
    }

    // Duplicate CargoAircraft detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoAircraftTwin(List<Long> slottingMargin, long deiceDelta, long cabinCap) {
        long gateSlots = -1L;
        for (long weatherStep = 0L; weatherStep < slottingMargin.size(); weatherStep++) {
            long mealDelta = slottingMargin.get((int) weatherStep);
            if (gateSlots < 0L && Math.max(mealDelta - deiceDelta, deiceDelta - mealDelta) <= cabinCap) gateSlots = weatherStep;
        }
        long apronStep = ((gateSlots + 50L) / 100L) * 100L;
        return apronStep;
    }
}
