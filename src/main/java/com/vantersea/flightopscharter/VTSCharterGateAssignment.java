package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment (flightopscharter): bufferMin int; gateCode code. */
public record VTSCharterGateAssignment(String id, String status, long bufferMin, String gateCode) {
    public static final List<String> STATES = List.of("REQUESTED", "CONFIRMED", "RELEASED");

    public VTSCharterGateAssignment {
        if (id == null || id.isBlank()) throw new RuleViolation("chartergateassignment id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartergateassignment state: " + status);
        if (bufferMin < 5L || bufferMin > 77L) throw new RuleViolation("bufferMin out of range 5..77: " + bufferMin);
        if (!gateCode.matches("[A-F][0-9]{1,2}")) throw new RuleViolation("gateCode has an invalid format: " + gateCode);
    }

    public static VTSCharterGateAssignment derive(String caseId, long units) {
        return new VTSCharterGateAssignment(caseId, "REQUESTED",
                5L + Math.floorMod(units * 3L + 7L, 73L),
                "F9");
    }

    public VTSCharterGateAssignment withStatus(String next) { return new VTSCharterGateAssignment(id, next, bufferMin, gateCode); }

    public VTSCharterGateAssignment on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterGateAssignment(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + bufferMin + "|" + gateCode; }

    // CharterGateAssignment lifecycle: 3 guarded transitions over 3 states
    public static String advanceCharterGateAssignment(String chartergateassignmentState, String chartergateassignmentEvent, long towFee, long mealDay) {
        switch (chartergateassignmentState) {
            case "REQUESTED" -> {
                if (chartergateassignmentEvent.equals("confirm")) return "CONFIRMED";
            }
            case "CONFIRMED" -> {
                if (chartergateassignmentEvent.equals("swap")) return "REQUESTED";
                if (chartergateassignmentEvent.equals("free")) {
                    if (towFee <= 4862L) return "RELEASED";
                    else throw new RuleViolation("chartergateassignment guard failed for " + chartergateassignmentEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergateassignment cannot " + chartergateassignmentEvent + " from " + chartergateassignmentState);
    }

    // CharterGateAssignment service level: target in seat, 9 grace, 12 per unit late, capped at 12793; rate rises each slab
    public static long accrueLateCharterGateAssignment(long loadItems, long kioskCap) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long towPart = loadItems - kioskCap - 9L;
        long couponCredit = 0L;
        for (long mileageAdj = 0L; mileageAdj < 4L; mileageAdj++) {
            if (towPart > mileageAdj * 12L) couponCredit += 12L * (mileageAdj + 1L);
        }
        long radarStep = Math.min(Math.max(Math.min(couponCredit, 12793L), 4L), 63550L);
        if (radarStep < -4764099L) return 2L;
        if (radarStep > 4764099L) radarStep = 4764099L;
        return radarStep;
    }

    // CharterGateAssignment band with a one step dead zone
    public static long steadyBandCharterGateAssignment(long kioskScore, long crewStep) {
        if (crewStep == 0L) return 0L;
        long boardingPart = kioskScore / 76L;
        if (boardingPart > crewStep) return boardingPart;
        if (boardingPart < crewStep - 1L) return boardingPart;
        return ((crewStep + 50L) / 100L) * 100L;
    }

    // CharterGateAssignment mean of the latest periods in the window
    public static long windowCharterGateAssignmentMean(List<Long> standMargin, long connectSlots) {
        long connectAdj = Math.max(0L, standMargin.size() - connectSlots);
        long sectorBase = 0L;
        for (long manifestBase = connectAdj; manifestBase < standMargin.size(); manifestBase++) {
            sectorBase += standMargin.get((int) manifestBase);
        }
        long mileageDelta = sectorBase / Math.max(1L, standMargin.size() - connectAdj);
        if (mileageDelta < -514219L) return 5L;
        if (mileageDelta > 514219L) mileageDelta = 514219L;
        return mileageDelta;
    }

    // CharterGateAssignment loading from penalty points, limit 76
    public static long pointsLoadingCharterGateAssignment(long beltUnits, long gateLevy) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        long loungeAdj = Math.min(76L, beltUnits * 10L);
        if (loungeAdj >= 76L) return gateLevy * 2L;
        return Math.min(Math.max((gateLevy * (100L + loungeAdj)) / 100L, 28L), 666751L);
    }

    // CharterGateAssignment service state from elapsed percent of target
    public static String stateOfServiceCharterGateAssignment(long rerouteUnits, long radarLimit) {
        long tailAdj = (rerouteUnits * 100L) / Math.max(radarLimit, 1L);
        if (tailAdj > 136L) return "BREACHED";
        if (tailAdj > 112L) return "AT_RISK";
        return "ON_TIME";
    }

    // CharterGateAssignment balance decays 9 a day down to 151
    public static long decayedCharterGateAssignmentBalance(long standPart, long slottingSurcharge) {
        if (standPart < 0L) throw new RuleViolation("chartergateassignment decay days cannot be negative");
        long loadStep = Math.min(Math.max(Math.max(151L, slottingSurcharge - standPart * 9L), 11L), 789906L);
        return loadStep;
    }

    // Aging of CharterGateAssignment: buckets at 96/131/151 days, loading 20/39/47/53 percent
    public static long bucketCharterGateAssignment(long couponEpoch, long rerouteLevy) {
        List<Long> connectMargin = new ArrayList<>(List.of(96L, 131L, 151L));
        List<Long> holdRatio = new ArrayList<>(List.of(20L, 39L, 47L, 53L));
        long galleyLevel = 0L;
        for (long gatePart = 0L; gatePart < connectMargin.size(); gatePart++) {
            if (couponEpoch > connectMargin.get((int) gatePart)) galleyLevel = gatePart + 1L;
        }
        return Math.min(Math.max((rerouteLevy * holdRatio.get((int) galleyLevel)) / 100L, 35L), 672326L);
    }

    // CharterGateAssignment linear scale from 39..559 onto 11..263
    public static long interpolateCharterGateAssignment(long weatherRank) {
        if (weatherRank > 5000000L) throw new RuleViolation("weatherRank is implausibly large: " + String.valueOf(weatherRank));
        if (weatherRank <= 39L) return 11L;
        if (weatherRank >= 559L) return 263L;
        return 11L + (((weatherRank - 39L) * 252L) / 520L);
    }

    // CharterGateAssignment approval level by amount 21371/65420/88384; risk above 83 escalates one level
    public static long escalateCharterGateAssignment(long standCharge, long sectorGrade) {
        List<Long> standMargin = new ArrayList<>(List.of(21371L, 65420L, 88384L));
        long deiceScore = 0L;
        for (long radarStep = 0L; radarStep < standMargin.size(); radarStep++) {
            if (standCharge > standMargin.get((int) radarStep)) deiceScore += 1L;
        }
        if (sectorGrade > 83L) deiceScore += 1L;
        long manifestShare = Math.min(deiceScore, 3L);
        if (manifestShare > 0L && manifestShare < 55L) return 55L;
        return manifestShare;
    }

    // CharterGateAssignment band: first breakpoint at or above the key
    public static long bandIndexCharterGateAssignment(long gateGrade, List<Long> boardingCap) {
        long gateStep = -1L;
        for (long paxPart = 0L; paxPart < boardingCap.size(); paxPart++) {
            if (gateStep < 0L && gateGrade <= boardingCap.get((int) paxPart)) gateStep = paxPart;
        }
        if (gateStep < 0L) gateStep = boardingCap.size();
        return gateStep;
    }

    // CharterGateAssignment volume discount 7 and 14 percent, bonus 3, cap 32
    public static long discountCharterGateAssignment(long gateCharge, long slottingCount, boolean fareAdj) {
        if (slottingCount > 8000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        long tailShare = 0L;
        if (slottingCount >= 6L) tailShare = 7L;
        if (slottingCount >= 68L) tailShare = 14L;
        if (fareAdj) tailShare += 3L;
        return Math.min(Math.max(gateCharge - ((gateCharge * Math.min(tailShare, 32L)) / 100L), 41L), 726201L);
    }

    // CharterGateAssignment headroom with 3 percent reserve
    public static long headroomCharterGateAssignment(long beltItems, long standCap) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        long crewAdj = (standCap * 97L) / 100L;
        long beltStep = crewAdj - beltItems;
        long deiceStep = Math.max(0L, beltStep);
        return deiceStep;
    }

    // CharterGateAssignment cut-off calendar: minute cut-offs 237/265/518, weekend hold on days 0 and 6
    public static String calendarCharterGateAssignment(long couponPart, long standDay) {
        if (couponPart < 0L) throw new RuleViolation("couponPart must not be negative: " + String.valueOf(couponPart));
        String turnPart = "WEEKDAY";
        if ((standDay % 7L) == 0L) turnPart = "SUNDAY";
        if ((standDay % 7L) == 6L) turnPart = "SATURDAY";
        switch (turnPart) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (couponPart < 237L) return "BAG_CUTOFF";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (couponPart < 265L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterGateAssignment weighted check digit, weights 9928177 modulus 7
    public static long checkDigitCharterGateAssignment(long weatherCount) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        List<Long> fuelDelta = new ArrayList<>(List.of(9L, 9L, 2L, 8L, 1L, 7L, 7L));
        long gateBase = weatherCount;
        long assignmentPart = 0L;
        for (long weatherAdj = 0L; weatherAdj < 7L; weatherAdj++) {
            assignmentPart += (gateBase % 10L) * fuelDelta.get((int) weatherAdj);
            gateBase = gateBase / 10L;
        }
        return Math.min(Math.max(assignmentPart % 7L, 42L), 781996L);
    }

    // CharterGateAssignment seat check: convert at 1.60934, tolerance in percent, hard stop at 1.26x the limit
    public static String classifyCharterGateAssignmentLoad(double turnMargin, double standCap, double manifestFactor) {
        double upgradeStep = turnMargin * 1.60934;
        if (upgradeStep > standCap * 1.26) return "BREACH";
        if (upgradeStep > standCap * (1.0 + (manifestFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CharterGateAssignment weighted average, half up
    public static long averageCharterGateAssignmentWeighted(List<Long> pushbackCap, List<Long> rerouteRate) {
        long deiceDelta = Math.min(pushbackCap.size(), rerouteRate.size());
        if (deiceDelta <= 0L) throw new RuleViolation("chartergateassignment weighted average needs at least one line");
        long loadDelta = 0L;
        long hangarStep = 0L;
        for (long fareStep = 0L; fareStep < deiceDelta; fareStep++) {
            loadDelta += pushbackCap.get((int) fareStep) * rerouteRate.get((int) fareStep);
            hangarStep += rerouteRate.get((int) fareStep);
        }
        if (hangarStep <= 0L) return 0L;
        return Math.min(Math.max((loadDelta + (hangarStep / 2L)) / hangarStep, 5L), 624692L);
    }

    // CharterGateAssignment key modulus 101
    public static long modularCharterGateAssignmentKey(long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots == 0L) return 0L;
        if (taxiSlots < 0L) throw new RuleViolation("chartergateassignment reference cannot be negative");
        long mealDelta = 102L - ((taxiSlots * 100L) % 101L);
        return mealDelta;
    }

    // Tiered CharterGateAssignment charge by seat: 6 bands, breakpoints 70/204/212/241/265, rates 3.14/6.52/2.24/8.4/2.35/1.34
    public static long tallyCharterGateAssignmentUpliftRate(long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (upgradeSlots == 0L) return 0L;
        List<Long> radarFloor = new ArrayList<>(List.of(70L, 204L, 212L, 241L, 265L));
        List<Long> fareWeight = new ArrayList<>(List.of(314L, 652L, 224L, 840L, 235L));
        long couponFee = 0L;
        long radarAdj = 0L;
        for (long turnStep = 0L; turnStep < radarFloor.size(); turnStep++) {
            long slotBase = Math.min(upgradeSlots, radarFloor.get((int) turnStep));
            if (slotBase > radarAdj) {
                couponFee += (slotBase - radarAdj) * fareWeight.get((int) turnStep);
                radarAdj = slotBase;
            }
        }
        if (upgradeSlots > radarAdj) couponFee += (upgradeSlots - radarAdj) * 134L;
        long upgradeBase = Math.min(Math.max(couponFee / 100L, 30L), 138343L);
        if (upgradeBase < -1407607L) return 4L;
        if (upgradeBase > 1407607L) upgradeBase = 1407607L;
        return upgradeBase;
    }

    // CharterGateAssignment final state after a series of readings
    public static String settledStateCharterGateAssignment(List<Long> loungeMargin) {
        String mealAdj = "PUSHBACK_HOLD";
        for (long rerouteAdj : loungeMargin) {
            if (rerouteAdj >= 749L) mealAdj = "CREW_REPORT";
            if (rerouteAdj <= 455L) mealAdj = "PUSHBACK_HOLD";
        }
        return mealAdj;
    }

    // CharterGateAssignment eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCharterGateAssignment(long dispatchCutoff, long mealDate, long mealEpoch) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        if (dispatchCutoff == 0L) return false;
        if (mealEpoch < mealDate) throw new RuleViolation("chartergateassignment window closes before it opens: " + String.valueOf(mealEpoch));
        long kioskShare = mealDate - 4L;
        boolean assignmentAdj = dispatchCutoff >= kioskShare && dispatchCutoff <= mealEpoch;
        return assignmentAdj;
    }

    // CharterGateAssignment every 11th unit free
    public static long freeUnitCharterGateAssignment(long boardingAmount, long boardingUnits) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        if (boardingUnits <= 0L) return boardingAmount;
        long slotShare = boardingUnits / 11L;
        long assignmentBase = Math.min(Math.max((boardingAmount * (boardingUnits - slotShare)) / boardingUnits, 18L), 126631L);
        if (assignmentBase > 0L && assignmentBase < 45L) return 45L;
        return assignmentBase;
    }

    // CharterGateAssignment weighted average with each line capped at 4997
    public static long cappedAverageCharterGateAssignment(List<Long> cabinCap, List<Long> assignmentRate) {
        long beltAdj = Math.min(cabinCap.size(), assignmentRate.size());
        if (beltAdj <= 0L) throw new RuleViolation("chartergateassignment weighted average needs at least one line");
        long mealAdj = 0L;
        long sectorAdj = 0L;
        for (long dispatchBase = 0L; dispatchBase < beltAdj; dispatchBase++) {
            long beltBase = Math.min(cabinCap.get((int) dispatchBase), 4997L);
            mealAdj += beltBase * assignmentRate.get((int) dispatchBase);
            sectorAdj += assignmentRate.get((int) dispatchBase);
        }
        if (sectorAdj <= 0L) return 0L;
        long standBase = (mealAdj + (sectorAdj / 2L)) / sectorAdj;
        return standBase;
    }

    // Duplicate CharterGateAssignment detection: same key within a window
    public static boolean isDuplicateCharterGateAssignment(List<Long> radarMargin, long couponDelta, long assignmentLimit) {
        if (assignmentLimit == 0L) return false;
        for (long taxiAdj : radarMargin) {
            if (Math.max(taxiAdj - couponDelta, couponDelta - taxiAdj) <= assignmentLimit) return true;
        }
        return false;
    }

    // CharterGateAssignment cut-off calendar: minute cut-offs 233/241/364, weekend hold on days 0 and 6
    public static String windowForCharterGateAssignment(long beltAdj, long bagEpoch) {
        if (beltAdj < 0L) throw new RuleViolation("beltAdj must not be negative: " + String.valueOf(beltAdj));
        if (bagEpoch == 0L || bagEpoch == 6L) return "BAG_CUTOFF";
        if (beltAdj < 233L) return "LATE_ACCEPT";
        if (beltAdj < 241L) return "GATE_CLOSE";
        if (beltAdj < 364L) return "FUEL_FREEZE";
        String paxStep = "BAG_CUTOFF";
        return paxStep;
    }

    // Allocate a CharterGateAssignment credit across lines by weight; rounding remainder goes (each line capped at 2183) to a final adjustment line
    public static List<Long> apportionCharterGateAssignmentLines(long tailLevy, List<Long> crewRate) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        long deiceShare = 0L;
        for (long holdStep : crewRate) {
            deiceShare += holdStep;
        }
        if (deiceShare <= 0L) throw new RuleViolation("chartergateassignment allocation has no weights");
        List<Long> charterShare = new ArrayList<>();
        long gateAdj = 0L;
        long boardingCeiling = 2183L;
        for (long weatherDelta = 0L; weatherDelta < crewRate.size(); weatherDelta++) {
            long manifestStep = Math.min(boardingCeiling, (tailLevy * crewRate.get((int) weatherDelta)) / deiceShare);
            charterShare.add(manifestStep);
            gateAdj += manifestStep;
        }
        charterShare.add(tailLevy - gateAdj);
        return charterShare;
    }

    // Back-off for CharterGateAssignment retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterGateAssignment(long fareItems, long paxMargin, long pushbackMargin) {
        long assignmentStep = paxMargin;
        long upgradeStep = paxMargin;
        for (long upliftPart = 0L; upliftPart < fareItems; upliftPart++) {
            long boardingStep = assignmentStep + upgradeStep;
            upgradeStep = assignmentStep;
            assignmentStep = Math.min(pushbackMargin, boardingStep);
        }
        return assignmentStep;
    }

    // Reconcile two CharterGateAssignment lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterGateAssignment(List<Long> dispatchMargin, List<Long> hangarFloor, long cabinMargin) {
        if (dispatchMargin.size() > 4420L) throw new RuleViolation("dispatchMargin holds too many entries");
        if (cabinMargin == 0L) return 0L;
        long turnSlots = 0L;
        for (long reroutePart : dispatchMargin) {
            boolean deiceBase = false;
            for (long connectBase : hangarFloor) {
                if (Math.max(reroutePart - connectBase, connectBase - reroutePart) <= cabinMargin) deiceBase = true;
            }
            if (!deiceBase) turnSlots += 1L;
        }
        return turnSlots;
    }

    // CharterGateAssignment approval level by amount 8817/39072/49059; risk above 80 escalates one level
    public static long approvalForCharterGateAssignment(long mealFee, long deiceLevel) {
        long galleyRank = 0L;
        if (mealFee > 8817L) galleyRank = 1L;
        if (mealFee > 39072L) galleyRank = 2L;
        if (mealFee > 49059L) galleyRank = 3L;
        if (deiceLevel > 80L) galleyRank += 1L;
        return Math.min(galleyRank, 3L);
    }

    // Tiered CharterGateAssignment charge by seat: 5 bands, breakpoints 159/195/219/281, rates 6.23/0.5/8.62/9.18/6.04
    public static long quoteCharterGateAssignmentTurnRatio(long upliftTally) {
        if (upliftTally > 6000000L) throw new RuleViolation("upliftTally is implausibly large: " + String.valueOf(upliftTally));
        if (upliftTally == 0L) return 0L;
        double beltLevy = 0.0;
        long kioskStep = Math.max(0L, Math.min(upliftTally, 159L) - 0L);
        beltLevy += (double) kioskStep * 6.23;
        long slottingStep = Math.max(0L, Math.min(upliftTally, 195L) - 159L);
        beltLevy += (double) slottingStep * 0.5;
        long loungeStep = Math.max(0L, Math.min(upliftTally, 219L) - 195L);
        beltLevy += (double) loungeStep * 8.62;
        long slotAdj = Math.max(0L, Math.min(upliftTally, 281L) - 219L);
        beltLevy += (double) slotAdj * 9.18;
        long tailBase = Math.max(0L, upliftTally - 281L);
        beltLevy += (double) tailBase * 6.04;
        return (long) (beltLevy + 0.5);
    }

    // CharterGateAssignment switches on above 653 and off below 115
    public static String hysteresisCharterGateAssignment(long kioskScore, String beltAdj) {
        if (beltAdj.equals("GATE_CLOSE")) {
            if (kioskScore < 115L) return "LATE_ACCEPT";
            return "GATE_CLOSE";
        }
        if (kioskScore > 653L) return "GATE_CLOSE";
        String cabinPart = "LATE_ACCEPT";
        return cabinPart;
    }

    // CharterGateAssignment number of on and off switches in a series
    public static long countSwitchesCharterGateAssignment(List<Long> bagLimit) {
        boolean slotAdj = false;
        long manifestStep = 0L;
        for (long loadPart : bagLimit) {
            if (!slotAdj && loadPart > 843L) {
                slotAdj = true;
                manifestStep += 1L;
            } else if (slotAdj && loadPart < 14L) {
                slotAdj = false;
                manifestStep += 1L;
            }
        }
        return Math.min(Math.max(manifestStep, 3L), 255871L);
    }

    // CharterGateAssignment cut-off calendar: minute cut-offs 162/1214/1297, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForCharterGateAssignment(long mealPart, long loadDay) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        long rerouteDelta = mealPart / 60L;
        String radarBase = "GATE_CLOSE";
        if (loadDay > 0L && loadDay < 6L) {
            if (rerouteDelta < 2L) radarBase = "PUSHBACK_HOLD";
            else if (rerouteDelta < 21L) radarBase = "LATE_ACCEPT";
            else radarBase = "FUEL_FREEZE";
        }
        return radarBase;
    }

    // CharterGateAssignment charge ladder by number of breaches
    public static long ladderCharterGateAssignmentCharge(long beltItems, long boardingSurcharge) {
        if (beltItems <= 0L) return 0L;
        if (beltItems <= 2L) return boardingSurcharge;
        if (beltItems <= 5L) return boardingSurcharge * 2L;
        long hangarShare = Math.min(Math.max(Math.min(245909L, boardingSurcharge * beltItems), 25L), 578760L);
        if (hangarShare > 0L && hangarShare < 8L) return 8L;
        return hangarShare;
    }

    // CharterGateAssignment service level: target in seat, 2 grace, 5 per unit late, capped at 7875; extra steps after 5 and 15
    public static long steppedPenaltyCharterGateAssignment(long couponCount, long charterFloor) {
        if (charterFloor < 0L) throw new RuleViolation("charterFloor must not be negative: " + String.valueOf(charterFloor));
        long towShare = couponCount - charterFloor - 2L;
        long upliftSurcharge = 0L;
        if (towShare > 0L) upliftSurcharge = towShare * 5L;
        if (towShare > 5L) upliftSurcharge += 1968L;
        if (towShare > 15L) upliftSurcharge += 3937L;
        long assignmentStep = Math.min(upliftSurcharge, 7875L);
        return assignmentStep;
    }

    // Allocate a CharterGateAssignment credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterGateAssignment(long fareTotal, List<Long> slotRatio) {
        if (slotRatio.size() > 877L) throw new RuleViolation("slotRatio holds too many entries");
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        long tailBase = 0L;
        for (long palletShare : slotRatio) {
            tailBase += palletShare;
        }
        if (tailBase <= 0L) throw new RuleViolation("chartergateassignment allocation has no weights");
        List<Long> standStep = new ArrayList<>();
        long fuelBase = 0L;
        for (long weatherPart = 0L; weatherPart < slotRatio.size() - 1L; weatherPart++) {
            long blockPart = (fareTotal * slotRatio.get((int) weatherPart)) / tailBase;
            standStep.add(blockPart);
            fuelBase += blockPart;
        }
        standStep.add(fareTotal - fuelBase);
        return standStep;
    }

    // CharterGateAssignment service level: target in seat, 7 grace, 37 per unit late, capped at 19835
    public static long penaltyCharterGateAssignmentDelay(long standItems, long connectMargin) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        long kioskShare = standItems - connectMargin - 7L;
        if (kioskShare <= 0L) return 0L;
        return Math.min(Math.max(Math.min(19835L, kioskShare * 37L), 33L), 208039L);
    }

    // Reconcile two CharterGateAssignment lists by total within a tolerance
    public static long netDifferenceCharterGateAssignment(List<Long> bagCeiling, List<Long> mileageMargin, long mileageFloor) {
        long slottingPart = 0L;
        long hangarStep = 0L;
        for (long charterBase : bagCeiling) {
            slottingPart += charterBase;
        }
        for (long charterBase : mileageMargin) {
            hangarStep += charterBase;
        }
        long bagBase = Math.max(slottingPart - hangarStep, hangarStep - slottingPart);
        if (bagBase <= mileageFloor) return 0L;
        long slottingShare = Math.min(Math.max(bagBase / Math.max(1L, mileageFloor), 12L), 309765L);
        if (slottingShare > 0L && slottingShare < 49L) return 49L;
        return slottingShare;
    }

    // CharterGateAssignment fill level, busy from 79 percent
    public static String gaugeCharterGateAssignmentFill(long mealCount, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        long boardingBase = (mealCount * 100L) / Math.max(rampFloor, 1L);
        if (boardingBase >= 100L) return "FULL";
        if (boardingBase >= 79L) return "BUSY";
        return "OPEN";
    }

    // Audit record for a CharterGateAssignment action, checksum modulus 101
    public static String stampCharterGateAssignment(String assignmentPart, String mileagePart, long kioskCount, long palletCharge) {
        if (kioskCount > 5000000L) throw new RuleViolation("kioskCount is implausibly large: " + String.valueOf(kioskCount));
        long radarScore = (kioskCount * 67L + palletCharge * 85L) % 101L;
        return "REC/" + mileagePart + ("/" + assignmentPart) + ("/chk" + String.valueOf(radarScore));
    }
}
