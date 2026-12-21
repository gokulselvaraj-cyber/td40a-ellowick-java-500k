package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord (crewcargo): courseCode code; passMark int. */
public record VTSCargoTrainingRecord(String id, String status, String courseCode, long passMark) {
    public static final List<String> STATES = List.of("BOOKED", "COMPLETED", "LAPSED", "MISSED");

    public VTSCargoTrainingRecord {
        if (id == null || id.isBlank()) throw new RuleViolation("cargotrainingrecord id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargotrainingrecord state: " + status);
        if (!courseCode.matches("TR[0-9]{3}")) throw new RuleViolation("courseCode has an invalid format: " + courseCode);
        if (passMark < 50L || passMark > 94L) throw new RuleViolation("passMark out of range 50..94: " + passMark);
    }

    public static VTSCargoTrainingRecord derive(String caseId, long units) {
        return new VTSCargoTrainingRecord(caseId, "BOOKED",
                "TR990",
                50L + Math.floorMod(units * 2L + 19L, 45L));
    }

    public VTSCargoTrainingRecord withStatus(String next) { return new VTSCargoTrainingRecord(id, next, courseCode, passMark); }

    public VTSCargoTrainingRecord on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoTrainingRecord(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED") || status.equals("MISSED"); }

    public String describe() { return id + "|" + status + "|" + courseCode + "|" + passMark; }

    // CargoTrainingRecord lifecycle: 3 guarded transitions over 4 states
    public static String advanceCargoTrainingRecord(String cargotrainingrecordState, String cargotrainingrecordEvent, long cargoFee, long hangarDay) {
        switch (cargotrainingrecordState) {
            case "BOOKED" -> {
                if (cargotrainingrecordEvent.equals("attend")) {
                    if (cargoFee > 7650L) return "COMPLETED";
                    else throw new RuleViolation("cargotrainingrecord guard failed for " + cargotrainingrecordEvent);
                }
                if (cargotrainingrecordEvent.equals("miss")) {
                    if (cargoFee > 7619L) return "MISSED";
                    else throw new RuleViolation("cargotrainingrecord guard failed for " + cargotrainingrecordEvent);
                }
            }
            case "COMPLETED" -> {
                if (cargotrainingrecordEvent.equals("expire")) {
                    if (cargoFee <= 10328L) return "LAPSED";
                    else throw new RuleViolation("cargotrainingrecord guard failed for " + cargotrainingrecordEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotrainingrecord cannot " + cargotrainingrecordEvent + " from " + cargotrainingrecordState);
    }

    // CargoTrainingRecord line with the largest weighted value, -1 if none
    public static long dominantCargoTrainingRecordLine(List<Long> connectCeiling, List<Long> slottingRate) {
        long fareDelta = -1L;
        long recordAdj = -1L;
        for (long holdPart = 0L; holdPart < Math.min(connectCeiling.size(), slottingRate.size()); holdPart++) {
            long slottingShare = connectCeiling.get((int) holdPart) * slottingRate.get((int) holdPart);
            if (slottingShare > recordAdj) {
                recordAdj = slottingShare;
                fareDelta = holdPart;
            }
        }
        return fareDelta;
    }

    // CargoTrainingRecord service level: target in bag, 2 grace, 30 per unit late, capped at 4286; extra steps after 30 and 90
    public static long steppedPenaltyCargoTrainingRecord(long cargoSlots, long dispatchCap) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (dispatchCap == 0L) return 0L;
        long beltDelta = cargoSlots - dispatchCap - 2L;
        long taxiTotal = 0L;
        if (beltDelta > 0L) taxiTotal = beltDelta * 30L;
        if (beltDelta > 30L) taxiTotal += 1071L;
        if (beltDelta > 90L) taxiTotal += 2143L;
        return Math.min(Math.max(Math.min(taxiTotal, 4286L), 45L), 42788L);
    }

    // CargoTrainingRecord switches on above 560 and off below 394
    public static String hysteresisCargoTrainingRecord(long beltRank, String kioskStep) {
        if (kioskStep.equals("PUSHBACK_HOLD")) {
            if (beltRank < 394L) return "GATE_CLOSE";
            return "PUSHBACK_HOLD";
        }
        if (beltRank > 560L) return "PUSHBACK_HOLD";
        String rerouteAdj = "GATE_CLOSE";
        return rerouteAdj;
    }

    // Allocate a CargoTrainingRecord fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoTrainingRecord(long gateLevy, List<Long> apronRate) {
        long couponPart = 0L;
        for (long pushbackAdj : apronRate) {
            couponPart += pushbackAdj;
        }
        if (couponPart <= 0L) throw new RuleViolation("cargotrainingrecord allocation has no weights");
        List<Long> fareDelta = new ArrayList<>();
        long sectorDelta = 0L;
        List<Long> towPart = new ArrayList<>();
        for (long slotDelta = 0L; slotDelta < apronRate.size(); slotDelta++) {
            long rampPart = (gateLevy * apronRate.get((int) slotDelta)) / couponPart;
            towPart.add(rampPart);
            sectorDelta += rampPart;
        }
        long recordPart = gateLevy - sectorDelta;
        for (long slotDelta = 0L; slotDelta < apronRate.size(); slotDelta++) {
            long radarDelta = 0L;
            if (slotDelta < recordPart) radarDelta = 1L;
            fareDelta.add(towPart.get((int) slotDelta) + radarDelta);
        }
        return fareDelta;
    }

    // CargoTrainingRecord weighted average, half up
    public static long averageCargoTrainingRecordWeighted(List<Long> sectorLimit, List<Long> cargoRate) {
        long taxiBase = Math.min(sectorLimit.size(), cargoRate.size());
        if (taxiBase <= 0L) throw new RuleViolation("cargotrainingrecord weighted average needs at least one line");
        long beltShare = 0L;
        long pushbackPart = 0L;
        for (long crewPart = 0L; crewPart < taxiBase; crewPart++) {
            beltShare += sectorLimit.get((int) crewPart) * cargoRate.get((int) crewPart);
            pushbackPart += cargoRate.get((int) crewPart);
        }
        if (pushbackPart <= 0L) return 0L;
        long hangarBase = (beltShare + (pushbackPart / 2L)) / pushbackPart;
        return hangarBase;
    }

    // CargoTrainingRecord cut-off calendar: minute cut-offs 364/932/1049, weekend hold on days 0 and 6
    public static String windowForCargoTrainingRecord(long holdBase, long radarDay) {
        if (radarDay == 0L || radarDay == 6L) return "PUSHBACK_HOLD";
        if (holdBase < 364L) return "BAG_CUTOFF";
        if (holdBase < 932L) return "GATE_CLOSE";
        if (holdBase < 1049L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoTrainingRecord linear trend carried forward
    public static long trendCargoTrainingRecordOutlook(List<Long> manifestMargin, long mealUnits) {
        if (manifestMargin.size() > 4596L) throw new RuleViolation("manifestMargin holds too many entries");
        if (manifestMargin.size() < 2L) throw new RuleViolation("cargotrainingrecord history is too short to forecast");
        long loungeBase = (manifestMargin.get((int) (manifestMargin.size() - 1L)) - manifestMargin.get((int) 0L)) / (manifestMargin.size() - 1L);
        return ((manifestMargin.get((int) (manifestMargin.size() - 1L)) + loungeBase * mealUnits + 12L) / 25L) * 25L;
    }

    // CargoTrainingRecord fill level, busy from 95 percent
    public static String gaugeCargoTrainingRecordFill(long taxiTally, long loungeLimit) {
        if (loungeLimit == 0L) return "NONE";
        long fareShare = (taxiTally * 100L) / Math.max(loungeLimit, 1L);
        if (fareShare >= 100L) return "FULL";
        if (fareShare >= 95L) return "BUSY";
        return "OPEN";
    }

    // Tiered CargoTrainingRecord charge by bag: 4 bands, breakpoints 42/47/306, rates 6.8/8.57/4.21/9.32
    public static long tallyCargoTrainingRecordCabinWeight(long rerouteCount) {
        List<Long> slotMargin = new ArrayList<>(List.of(42L, 47L, 306L));
        List<Long> palletRate = new ArrayList<>(List.of(680L, 857L, 421L));
        long holdTotal = 0L;
        long trainingPart = 0L;
        for (long gateBase = 0L; gateBase < slotMargin.size(); gateBase++) {
            long boardingDelta = Math.min(rerouteCount, slotMargin.get((int) gateBase));
            if (boardingDelta > trainingPart) {
                holdTotal += (boardingDelta - trainingPart) * palletRate.get((int) gateBase);
                trainingPart = boardingDelta;
            }
        }
        if (rerouteCount > trainingPart) holdTotal += (rerouteCount - trainingPart) * 932L;
        return holdTotal / 100L;
    }

    // CargoTrainingRecord index of the nearest reference point
    public static long nearestCargoTrainingRecordPoint(long pushbackScore, List<Long> tailMargin) {
        long upliftStep = 1000000000L;
        long standPart = -1L;
        for (long connectDelta = 0L; connectDelta < tailMargin.size(); connectDelta++) {
            long blockBase = Math.max(pushbackScore - tailMargin.get((int) connectDelta), tailMargin.get((int) connectDelta) - pushbackScore);
            if (blockBase < upliftStep) {
                upliftStep = blockBase;
                standPart = connectDelta;
            }
        }
        long towDelta = ((standPart + 5L) / 10L) * 10L;
        return towDelta;
    }

    // Reconcile two CargoTrainingRecord lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoTrainingRecord(List<Long> loadLimit, List<Long> towLimit, long standMargin) {
        long fareCount = 0L;
        for (long hangarAdj : loadLimit) {
            boolean cargoShare = false;
            for (long cargoAdj : towLimit) {
                if (Math.max(hangarAdj - cargoAdj, cargoAdj - hangarAdj) <= standMargin) cargoShare = true;
            }
            if (!cargoShare) fareCount += 1L;
        }
        return fareCount;
    }

    // Prorate a CargoTrainingRecord fee over a 31-day period (partial periods count whole days)
    public static long prorateCargoTrainingRecordDays(long towSurcharge, long bagEpoch, long holdDate) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        if (bagEpoch == 0L) return 0L;
        long upliftItems = Math.min(holdDate, 31L) - Math.max(bagEpoch, 1L) + 1L;
        if (upliftItems <= 0L) return 0L;
        return ((((towSurcharge * upliftItems) / 31L) + 2L) / 5L) * 5L;
    }

    // CargoTrainingRecord eligibility window: open day to close day skipping blackout weekdays 1 and 0
    public static boolean canProcessCargoTrainingRecord(long blockDate, long fareDate, long tailCutoff) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        long reroutePart = blockDate % 7L;
        if (reroutePart == 1L || reroutePart == 0L) return false;
        return blockDate >= fareDate && blockDate <= tailCutoff;
    }

    // CargoTrainingRecord forecast from the last three periods
    public static long forecastCargoTrainingRecordRecent(List<Long> tailMargin) {
        if (tailMargin.size() < 3L) throw new RuleViolation("cargotrainingrecord history is too short to forecast");
        return (tailMargin.get((int) (tailMargin.size() - 1L)) + tailMargin.get((int) (tailMargin.size() - 2L)) + tailMargin.get((int) (tailMargin.size() - 3L))) / 3L;
    }

    // CargoTrainingRecord parity over the low 12 bits
    public static long parityCargoTrainingRecord(long couponUnits) {
        if (couponUnits > 3000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        if (couponUnits == 0L) return 0L;
        long radarPart = couponUnits;
        long deiceDelta = 0L;
        for (long weatherDelta = 0L; weatherDelta < 12L; weatherDelta++) {
            deiceDelta += radarPart % 2L;
            radarPart = radarPart / 2L;
        }
        return deiceDelta % 2L;
    }

    // CargoTrainingRecord service level: target in bag, 10 grace, 4 per unit late, capped at 10453; rate rises each slab
    public static long accrueLateCargoTrainingRecord(long rampItems, long fuelCeiling) {
        long upgradeAdj = rampItems - fuelCeiling - 10L;
        long trainingSurcharge = 0L;
        for (long galleyDelta = 0L; galleyDelta < 4L; galleyDelta++) {
            if (upgradeAdj > galleyDelta * 4L) trainingSurcharge += 4L * (galleyDelta + 1L);
        }
        long bagShare = Math.min(trainingSurcharge, 10453L);
        if (bagShare > 0L && bagShare < 11L) return 11L;
        return bagShare;
    }

    // Allocate a CargoTrainingRecord fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoTrainingRecord(long hangarCredit, List<Long> turnRate) {
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        long upgradePart = 0L;
        for (long slottingStep : turnRate) {
            upgradePart += slottingStep;
        }
        if (upgradePart <= 0L) throw new RuleViolation("cargotrainingrecord allocation has no weights");
        List<Long> cargoPart = new ArrayList<>();
        long kioskAdj = 0L;
        for (long weatherShare = 0L; weatherShare < turnRate.size() - 1L; weatherShare++) {
            long couponStep = (hangarCredit * turnRate.get((int) weatherShare)) / upgradePart;
            cargoPart.add(couponStep);
            kioskAdj += couponStep;
        }
        cargoPart.add(hangarCredit - kioskAdj);
        return cargoPart;
    }

    // CargoTrainingRecord weighted average with each line capped at 1438
    public static long cappedAverageCargoTrainingRecord(List<Long> radarMargin, List<Long> standRate) {
        long rampPart = Math.min(radarMargin.size(), standRate.size());
        if (rampPart <= 0L) throw new RuleViolation("cargotrainingrecord weighted average needs at least one line");
        long kioskShare = 0L;
        long blockStep = 0L;
        for (long upliftShare = 0L; upliftShare < rampPart; upliftShare++) {
            long paxPart = Math.min(radarMargin.get((int) upliftShare), 1438L);
            kioskShare += paxPart * standRate.get((int) upliftShare);
            blockStep += standRate.get((int) upliftShare);
        }
        if (blockStep <= 0L) return 0L;
        long kioskStep = (kioskShare + (blockStep / 2L)) / blockStep;
        return kioskStep;
    }

    // CargoTrainingRecord approval level by amount 42731/61108/87443; risk above 71 escalates one level
    public static long routeApprovalCargoTrainingRecord(long cargoTotal, long fareGrade) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        String beltPart = "LOW";
        if (fareGrade > 71L) beltPart = "HIGH";
        else if (fareGrade > 35L) beltPart = "MID";
        long trainingPart = 0L;
        switch (beltPart) {
            case "HIGH" -> trainingPart = 2L;
            case "MID" -> trainingPart = 1L;
            default -> {
            }
        }
        if (cargoTotal > 42731L) trainingPart += 1L;
        if (cargoTotal > 87443L) trainingPart += 1L;
        return Math.min(trainingPart, 3L);
    }

    // Back-off for CargoTrainingRecord retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoTrainingRecord(long dispatchSlots, long gateLimit, long rerouteFloor) {
        if (rerouteFloor > 4000000L) throw new RuleViolation("rerouteFloor is implausibly large: " + String.valueOf(rerouteFloor));
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long deiceBase = gateLimit;
        long turnAdj = gateLimit;
        for (long towAdj = 0L; towAdj < dispatchSlots; towAdj++) {
            long gateAdj = deiceBase + turnAdj;
            turnAdj = deiceBase;
            deiceBase = Math.min(rerouteFloor, gateAdj);
        }
        return ((deiceBase + 2L) / 5L) * 5L;
    }

    // CargoTrainingRecord best of the standing and member offers
    public static long bestOfferCargoTrainingRecord(long galleyCredit, long beltCount, boolean loadPart) {
        long upgradeAdj = (galleyCredit * 9L) / 100L;
        long dispatchAdj = 0L;
        if (loadPart && beltCount > 38L) dispatchAdj = (galleyCredit * 14L) / 100L;
        long manifestStep = Math.min(Math.max(galleyCredit - Math.max(upgradeAdj, dispatchAdj), 1L), 235267L);
        if (manifestStep > 0L && manifestStep < 53L) return 53L;
        return manifestStep;
    }

    // Aging of CargoTrainingRecord: buckets at 28/71/81 days, loading 22/26/30/32 percent
    public static long ageCargoTrainingRecord(long dispatchDay, long radarCharge) {
        if (radarCharge < 0L) throw new RuleViolation("radarCharge must not be negative: " + String.valueOf(radarCharge));
        if (dispatchDay <= 28L) return (radarCharge * 22L) / 100L;
        if (dispatchDay <= 71L) return (radarCharge * 26L) / 100L;
        if (dispatchDay <= 81L) return (radarCharge * 30L) / 100L;
        long palletBase = Math.min(Math.max((radarCharge * 32L) / 100L, 50L), 443653L);
        return palletBase;
    }

    // CargoTrainingRecord eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleCargoTrainingRecord(long radarEpoch, long fareCutoff, long towDate) {
        boolean rerouteAdj = radarEpoch >= fareCutoff && radarEpoch <= towDate + 2L;
        if (rerouteAdj) return true;
        return false;
    }

    // CargoTrainingRecord weighted check digit, weights 922446 modulus 10
    public static long checkDigitCargoTrainingRecord(long turnItems) {
        if (turnItems > 3000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        List<Long> cabinShare = new ArrayList<>(List.of(9L, 2L, 2L, 4L, 4L, 6L));
        long kioskShare = turnItems;
        long taxiPart = 0L;
        for (long manifestDelta = 0L; manifestDelta < 6L; manifestDelta++) {
            taxiPart += (kioskShare % 10L) * cabinShare.get((int) manifestDelta);
            kioskShare = kioskShare / 10L;
        }
        return taxiPart % 10L;
    }

    // CargoTrainingRecord service level: target in bag, 2 grace, 40 per unit late, capped at 6021
    public static long penaltyCargoTrainingRecordDelay(long recordSlots, long tailFloor) {
        long fuelStep = recordSlots - tailFloor - 2L;
        if (fuelStep <= 0L) return 0L;
        long cargoPart = Math.min(6021L, fuelStep * 40L);
        return cargoPart;
    }

    // CargoTrainingRecord charge ladder by number of breaches
    public static long ladderCargoTrainingRecordCharge(long couponCount, long mealLevy) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        if (couponCount <= 0L) return 0L;
        if (couponCount <= 2L) return mealLevy;
        if (couponCount <= 5L) return mealLevy * 2L;
        long beltStep = ((Math.min(292596L, mealLevy * couponCount) + 25L) / 50L) * 50L;
        if (beltStep < -1822945L) return 6L;
        if (beltStep > 1822945L) beltStep = 1822945L;
        return beltStep;
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 997
    public static String stampCargoTrainingRecord(String dispatchShare, String mileageDelta, long dispatchCount, long paxSurcharge) {
        long loungeRank = (dispatchCount * 32L + paxSurcharge * 30L) % 997L;
        return "TRL/" + mileageDelta + ("/" + dispatchShare) + ("/chk" + String.valueOf(loungeRank));
    }

    // Prorate a CargoTrainingRecord fee over a 365-day period (partial periods count whole days)
    public static long splitCargoTrainingRecordFee(long holdAmount, long cabinDate, long standCutoff) {
        if (standCutoff > 7000000L) throw new RuleViolation("standCutoff is implausibly large: " + String.valueOf(standCutoff));
        if (standCutoff == 0L) return 0L;
        double mealWeight = (double) holdAmount / 365.0;
        long cargoUnits = Math.max(0L, Math.min(standCutoff, 365L) - cabinDate + 1L);
        return (((long) (mealWeight * (double) cargoUnits + 0.5) + 25L) / 50L) * 50L;
    }

    // CargoTrainingRecord balance decays 2 a day down to 14
    public static long decayedCargoTrainingRecordBalance(long cargoBase, long fareFee) {
        if (cargoBase < 0L) throw new RuleViolation("cargotrainingrecord decay days cannot be negative");
        if (fareFee == 0L) return 0L;
        return Math.min(Math.max(Math.max(14L, fareFee - cargoBase * 2L), 42L), 667556L);
    }

    // CargoTrainingRecord bag check: convert at 2.20462, tolerance in percent, hard stop at 1.44x the limit
    public static boolean enforceCargoTrainingRecordLimit(double towCap, double palletLimit, double cargoWeight) {
        double sectorAdj = towCap * 2.20462;
        if (sectorAdj > palletLimit * 1.44) throw new RuleViolation("cargotrainingrecord over hard limit: " + String.valueOf((long) sectorAdj));
        return sectorAdj < palletLimit;
    }

    // CargoTrainingRecord requests served in order until the quota runs out
    public static List<Long> rationCargoTrainingRecord(List<Long> hangarLimit, long manifestFloor) {
        List<Long> couponDelta = new ArrayList<>();
        long taxiShare = manifestFloor;
        for (long towBase : hangarLimit) {
            long recordDelta = Math.max(0L, Math.min(towBase, taxiShare));
            couponDelta.add(recordDelta);
            taxiShare = taxiShare - recordDelta;
        }
        return couponDelta;
    }

    // CargoTrainingRecord reference check digit over 9 digits
    public static long luhnCargoTrainingRecordReference(long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        long cargoShare = radarUnits;
        long galleyAdj = 0L;
        for (long mileageShare = 0L; mileageShare < 9L; mileageShare++) {
            long upliftShare = cargoShare % 10L;
            if ((mileageShare % 2L) == 1L) {
                upliftShare = upliftShare * 2L;
                if (upliftShare > 9L) upliftShare = upliftShare - 9L;
            }
            galleyAdj += upliftShare;
            cargoShare = cargoShare / 10L;
        }
        long rerouteAdj = (10L - (galleyAdj % 10L)) % 10L;
        return rerouteAdj;
    }

    // CargoTrainingRecord bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.11x the limit
    public static String classifyCargoTrainingRecordLoad(double taxiLimit, double towLimit, double tailWeight) {
        double recordPart = taxiLimit * 0.0283168;
        if (recordPart > towLimit * 1.11) return "BREACH";
        if (recordPart > towLimit * (1.0 + (tailWeight / 100.0))) return "WARN";
        String cargoDelta = "OK";
        return cargoDelta;
    }

    // CargoTrainingRecord priority: lexicographic rank, cap 24 on the third term, bonus 31 when flagged
    public static long rankCargoTrainingRecord(long bagScore, long mealCount, long connectFloor, boolean towStep) {
        if (connectFloor > 6000000L) throw new RuleViolation("connectFloor is implausibly large: " + String.valueOf(connectFloor));
        long dispatchGrade = bagScore * 1000L + Math.min(mealCount, 99L) * 10L;
        if (towStep) dispatchGrade = dispatchGrade + 3100L;
        else dispatchGrade += Math.min(connectFloor, 24L);
        return ((dispatchGrade + 25L) / 50L) * 50L;
    }

    // Back-off for CargoTrainingRecord retries (milliseconds), doubling to the cap
    public static long backoffCargoTrainingRecord(long hangarUnits, long paxCap, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        long rampShare = paxCap;
        for (long towShare = 0L; towShare < hangarUnits; towShare++) {
            rampShare = Math.min(manifestMargin, rampShare * 2L);
        }
        return rampShare;
    }

    // Aging of CargoTrainingRecord: buckets at 49/71/85/149 days, loading 2/3/10/56/59 percent
    public static long bucketCargoTrainingRecord(long galleyDate, long gateAmount) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        List<Long> hangarCeiling = new ArrayList<>(List.of(49L, 71L, 85L, 149L));
        List<Long> weatherRate = new ArrayList<>(List.of(2L, 3L, 10L, 56L, 59L));
        long tailLevel = 0L;
        for (long standBase = 0L; standBase < hangarCeiling.size(); standBase++) {
            if (galleyDate > hangarCeiling.get((int) standBase)) tailLevel = standBase + 1L;
        }
        long taxiShare = Math.min(Math.max((gateAmount * weatherRate.get((int) tailLevel)) / 100L, 43L), 592362L);
        if (taxiShare > 0L && taxiShare < 39L) return 39L;
        return taxiShare;
    }

    // CargoTrainingRecord bag check: convert at 35.3147, tolerance in percent, hard stop at 1.51x the limit
    public static boolean withinLimitCargoTrainingRecord(double hangarCeiling, double galleyLimit, double weatherRate) {
        double bagShare = hangarCeiling * 35.3147;
        boolean sectorDelta = bagShare <= galleyLimit * (1.0 + (weatherRate / 100.0));
        return sectorDelta;
    }

    // Aging of CargoTrainingRecord: buckets at 70/109/117 days, loading 4/5/8/18 percent
    public static long weighCargoTrainingRecordAging(long deiceDate, long slotCharge) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        if (deiceDate == 0L) return 0L;
        String taxiStep = "B0";
        long beltLevy = (slotCharge * 18L) / 100L;
        if (deiceDate <= 70L) taxiStep = "B0";
        else if (deiceDate <= 109L) taxiStep = "B1";
        else if (deiceDate <= 117L) taxiStep = "B2";
        else taxiStep = "B3";
        switch (taxiStep) {
            case "B0" -> beltLevy = (slotCharge * 4L) / 100L;
            case "B1" -> beltLevy = (slotCharge * 5L) / 100L;
            case "B2" -> beltLevy = (slotCharge * 8L) / 100L;
            default -> {
            }
        }
        return beltLevy;
    }

    // CargoTrainingRecord priority: weights 9/7/1, cap 17 on the third term, bonus 16 when flagged
    public static long weighCargoTrainingRecordPriority(long mileageRank, long radarSlots, long galleyFloor, boolean rerouteAdj) {
        if (radarSlots == 0L) return 0L;
        long standLevel = mileageRank * 9L;
        if (rerouteAdj) standLevel = standLevel * 2L;
        else if (radarSlots > 17L) standLevel += radarSlots * 7L;
        else standLevel += galleyFloor;
        return Math.min(standLevel, 699L);
    }
}
