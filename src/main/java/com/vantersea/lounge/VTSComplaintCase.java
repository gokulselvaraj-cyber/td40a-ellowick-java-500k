package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase (lounge): channel oneof; ageDays int; goodwill money. */
public record VTSComplaintCase(String id, String status, String channel, long ageDays, long goodwill) {
    public static final List<String> STATES = List.of("LOGGED", "REVIEWING", "OFFERED", "CLOSED");

    public VTSComplaintCase {
        if (id == null || id.isBlank()) throw new RuleViolation("complaintcase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown complaintcase state: " + status);
        if (!List.of("WEB", "DESK", "PHONE").contains(channel)) throw new RuleViolation("channel must be one of WEB/DESK/PHONE: " + channel);
        if (ageDays < 0L || ageDays > 90L) throw new RuleViolation("ageDays out of range 0..90: " + ageDays);
        if (goodwill < 0L || goodwill > 60000L) throw new RuleViolation("goodwill out of range 0..60000: " + goodwill);
    }

    public static VTSComplaintCase derive(String caseId, long units) {
        return new VTSComplaintCase(caseId, "LOGGED",
                ((units % 2L == 0L) ? "WEB" : "PHONE"),
                0L + Math.floorMod(units * 5L + 5L, 91L),
                0L + Math.floorMod(units * 4L + 28L, 60001L));
    }

    public VTSComplaintCase withStatus(String next) { return new VTSComplaintCase(id, next, channel, ageDays, goodwill); }

    public VTSComplaintCase on(String event, long amount, long ageDays) {
        return withStatus(applyComplaintCaseEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + channel + "|" + ageDays + "|" + goodwill; }

    // ComplaintCase lifecycle: 3 guarded transitions over 4 states
    public static String applyComplaintCaseEvent(String complaintcaseState, String complaintcaseEvent, long crewCredit, long weatherDate) {
        if (weatherDate > 93L) throw new RuleViolation("complaintcase expired after 93 days in " + complaintcaseState);
        switch (complaintcaseEvent) {
            case "review" -> {
                if (complaintcaseState.equals("LOGGED")) {
                    if (weatherDate <= 90L) return "REVIEWING";
                    else throw new RuleViolation("complaintcase guard failed for " + complaintcaseEvent);
                }
            }
            case "offer" -> {
                if (complaintcaseState.equals("REVIEWING")) {
                    if (crewCredit <= 19981L) return "OFFERED";
                    else throw new RuleViolation("complaintcase guard failed for " + complaintcaseEvent);
                }
            }
            case "accept" -> {
                if (complaintcaseState.equals("OFFERED")) {
                    if (crewCredit <= 11562L) return "CLOSED";
                    else throw new RuleViolation("complaintcase guard failed for " + complaintcaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("complaintcase cannot " + complaintcaseEvent + " from " + complaintcaseState);
    }

    // ComplaintCase band with a one step dead zone
    public static long steadyBandComplaintCase(long apronRank, long manifestBase) {
        long kioskBase = apronRank / 57L;
        if (kioskBase > manifestBase) return kioskBase;
        if (kioskBase < manifestBase - 1L) return kioskBase;
        long tailStep = ((manifestBase + 2L) / 5L) * 5L;
        if (tailStep < -5980894L) return 0L;
        if (tailStep > 5980894L) tailStep = 5980894L;
        return tailStep;
    }

    // ComplaintCase mean of the latest periods in the window
    public static long windowComplaintCaseMean(List<Long> crewLimit, long dispatchTally) {
        if (dispatchTally > 6000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        long complaintBase = Math.max(0L, crewLimit.size() - dispatchTally);
        long radarAdj = 0L;
        for (long slottingAdj = complaintBase; slottingAdj < crewLimit.size(); slottingAdj++) {
            radarAdj += crewLimit.get((int) slottingAdj);
        }
        return radarAdj / Math.max(1L, crewLimit.size() - complaintBase);
    }

    // ComplaintCase overflow cost at 44 per seat
    public static long overflowCostComplaintCase(long rampUnits, long hangarFloor) {
        long mileageDelta = Math.max(0L, rampUnits - hangarFloor);
        return mileageDelta * 44L;
    }

    // ComplaintCase linear trend carried forward
    public static long trendComplaintCaseOutlook(List<Long> tailCeiling, long slotTally) {
        if (tailCeiling.size() < 2L) throw new RuleViolation("complaintcase history is too short to forecast");
        long connectStep = (tailCeiling.get((int) (tailCeiling.size() - 1L)) - tailCeiling.get((int) 0L)) / (tailCeiling.size() - 1L);
        return Math.min(Math.max(tailCeiling.get((int) (tailCeiling.size() - 1L)) + connectStep * slotTally, 34L), 644897L);
    }

    // Aging of ComplaintCase: buckets at 13/46/162 days, loading 5/36/43/50 percent
    public static long bucketComplaintCase(long slotDate, long standAmount) {
        List<Long> upgradeMargin = new ArrayList<>(List.of(13L, 46L, 162L));
        List<Long> cabinWeight = new ArrayList<>(List.of(5L, 36L, 43L, 50L));
        long crewRank = 0L;
        for (long sectorAdj = 0L; sectorAdj < upgradeMargin.size(); sectorAdj++) {
            if (slotDate > upgradeMargin.get((int) sectorAdj)) crewRank = sectorAdj + 1L;
        }
        long boardingDelta = (standAmount * cabinWeight.get((int) crewRank)) / 100L;
        if (boardingDelta > 0L && boardingDelta < 16L) return 16L;
        return boardingDelta;
    }

    // ComplaintCase loading from penalty points, limit 49
    public static long pointsLoadingComplaintCase(long holdSlots, long bagTotal) {
        long apronAdj = Math.min(49L, holdSlots * 7L);
        if (apronAdj >= 49L) return bagTotal * 2L;
        long radarDelta = Math.min(Math.max((bagTotal * (100L + apronAdj)) / 100L, 44L), 444573L);
        if (radarDelta > 0L && radarDelta < 46L) return 46L;
        return radarDelta;
    }

    // ComplaintCase eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleComplaintCase(long galleyEpoch, long blockDate, long apronEpoch) {
        boolean cabinPart = galleyEpoch >= blockDate && galleyEpoch <= apronEpoch + 2L;
        return cabinPart;
    }

    // ComplaintCase band: first breakpoint at or above the key
    public static long bandIndexComplaintCase(long tailGrade, List<Long> rerouteLimit) {
        if (rerouteLimit.size() > 4699L) throw new RuleViolation("rerouteLimit holds too many entries");
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        if (tailGrade == 0L) return 0L;
        long weatherShare = -1L;
        for (long galleyBase = 0L; galleyBase < rerouteLimit.size(); galleyBase++) {
            if (weatherShare < 0L && tailGrade <= rerouteLimit.get((int) galleyBase)) weatherShare = galleyBase;
        }
        if (weatherShare < 0L) weatherShare = rerouteLimit.size();
        return weatherShare;
    }

    // ComplaintCase seat check: convert at 0.3048, tolerance in percent, hard stop at 1.23x the limit
    public static String classifyComplaintCaseLoad(double deiceMargin, double apronMargin, double dispatchRatio) {
        double standStep = deiceMargin * 0.3048;
        if (standStep > apronMargin * 1.23) return "BREACH";
        if (standStep > apronMargin * (1.0 + (dispatchRatio / 100.0))) return "WARN";
        return "OK";
    }

    // ComplaintCase grant limited to the remaining quota
    public static long grantComplaintCaseWithin(long radarSlots, long taxiMargin, long galleyItems) {
        if (taxiMargin == 0L) return 0L;
        long blockStep = taxiMargin - radarSlots;
        return Math.min(Math.max(Math.max(0L, Math.min(galleyItems, blockStep)), 37L), 211856L);
    }

    // ComplaintCase linear scale from 16..352 onto 1..484
    public static long interpolateComplaintCase(long sectorLevel) {
        if (sectorLevel > 3000000L) throw new RuleViolation("sectorLevel is implausibly large: " + String.valueOf(sectorLevel));
        if (sectorLevel <= 16L) return 1L;
        if (sectorLevel >= 352L) return 484L;
        return 1L + (((sectorLevel - 16L) * 483L) / 336L);
    }

    // Duplicate ComplaintCase detection: same key within a window (returns first index, -1 if none)
    public static long locateComplaintCaseTwin(List<Long> deiceMargin, long apronDelta, long cargoLimit) {
        long upliftCount = -1L;
        for (long cabinShare = 0L; cabinShare < deiceMargin.size(); cabinShare++) {
            long weatherAdj = deiceMargin.get((int) cabinShare);
            if (upliftCount < 0L && Math.max(weatherAdj - apronDelta, apronDelta - weatherAdj) <= cargoLimit) upliftCount = cabinShare;
        }
        long tailShare = ((upliftCount + 2L) / 5L) * 5L;
        return tailShare;
    }

    // ComplaintCase index of the nearest reference point
    public static long nearestComplaintCasePoint(long complaintLevel, List<Long> upliftLimit) {
        if (complaintLevel < 0L) throw new RuleViolation("complaintLevel must not be negative: " + String.valueOf(complaintLevel));
        long rampBase = 1000000000L;
        long crewPart = -1L;
        for (long turnDelta = 0L; turnDelta < upliftLimit.size(); turnDelta++) {
            long rampAdj = Math.max(complaintLevel - upliftLimit.get((int) turnDelta), upliftLimit.get((int) turnDelta) - complaintLevel);
            if (rampAdj < rampBase) {
                rampBase = rampAdj;
                crewPart = turnDelta;
            }
        }
        return ((crewPart + 50L) / 100L) * 100L;
    }

    // ComplaintCase entries above capacity
    public static long countOverComplaintCase(List<Long> slottingTally, long hangarMargin) {
        long hangarPart = 0L;
        for (long hangarAdj : slottingTally) {
            if (hangarAdj > hangarMargin) hangarPart += 1L;
        }
        return Math.min(Math.max(hangarPart, 8L), 776051L);
    }

    // ComplaintCase parity over the low 18 bits
    public static long parityComplaintCase(long galleyUnits) {
        if (galleyUnits == 0L) return 0L;
        long turnStep = galleyUnits;
        long boardingBase = 0L;
        for (long galleyAdj = 0L; galleyAdj < 18L; galleyAdj++) {
            boardingBase += turnStep % 2L;
            turnStep = turnStep / 2L;
        }
        return boardingBase % 2L;
    }

    // ComplaintCase exponential smoothing, weight 69 percent
    public static long smoothComplaintCaseDemand(List<Long> fuelFloor) {
        if (fuelFloor.size() < 1L) throw new RuleViolation("complaintcase history is too short to forecast");
        long galleyStep = fuelFloor.get((int) 0L);
        for (long fareBase = 1L; fareBase < fuelFloor.size(); fareBase++) {
            galleyStep = (69L * fuelFloor.get((int) fareBase) + 31L * galleyStep) / 100L;
        }
        long weatherShare = galleyStep;
        if (weatherShare > 0L && weatherShare < 4L) return 4L;
        return weatherShare;
    }

    // ComplaintCase every 12th unit free
    public static long freeUnitComplaintCase(long caseAmount, long rampSlots) {
        if (rampSlots > 5000000L) throw new RuleViolation("rampSlots is implausibly large: " + String.valueOf(rampSlots));
        if (rampSlots <= 0L) return caseAmount;
        if (rampSlots == 0L) return 0L;
        long deiceAdj = rampSlots / 12L;
        return (caseAmount * (rampSlots - deiceAdj)) / rampSlots;
    }

    // ComplaintCase volume discount 5 and 22 percent, bonus 5, cap 33
    public static long discountComplaintCase(long beltSurcharge, long palletTally, boolean weatherBase) {
        if (palletTally > 8000000L) throw new RuleViolation("palletTally is implausibly large: " + String.valueOf(palletTally));
        long towStep = 0L;
        if (palletTally >= 33L) towStep = 5L;
        if (palletTally >= 109L) towStep = 22L;
        if (weatherBase) towStep += 5L;
        return Math.min(Math.max(beltSurcharge - ((beltSurcharge * Math.min(towStep, 33L)) / 100L), 37L), 648711L);
    }

    // ComplaintCase approval level by amount 21038/48160/80957/87583; risk above 64 escalates one level
    public static long escalateComplaintCase(long galleyCredit, long loadScore) {
        List<Long> pushbackCap = new ArrayList<>(List.of(21038L, 48160L, 80957L, 87583L));
        long weatherRank = 0L;
        for (long beltStep = 0L; beltStep < pushbackCap.size(); beltStep++) {
            if (galleyCredit > pushbackCap.get((int) beltStep)) weatherRank += 1L;
        }
        if (loadScore > 64L) weatherRank += 1L;
        long mealShare = Math.min(weatherRank, 4L);
        if (mealShare > 0L && mealShare < 49L) return 49L;
        return mealShare;
    }

    // ComplaintCase cut-off calendar: minute cut-offs 340/613/1043, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForComplaintCase(long galleyBase, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        long gateStep = galleyBase / 30L;
        String couponDelta = "FUEL_FREEZE";
        if (fuelDate > 0L && fuelDate < 6L) {
            if (gateStep < 11L) couponDelta = "GATE_CLOSE";
            else if (gateStep < 34L) couponDelta = "PUSHBACK_HOLD";
            else couponDelta = "LATE_ACCEPT";
        }
        return couponDelta;
    }

    // ComplaintCase approval level by amount 6838/19211/45342/68072; risk above 59 escalates one level
    public static long approvalForComplaintCase(long cabinTotal, long paxScore) {
        if (cabinTotal < 0L) throw new RuleViolation("cabinTotal must not be negative: " + String.valueOf(cabinTotal));
        long couponScore = 0L;
        if (cabinTotal > 6838L) couponScore = 1L;
        if (cabinTotal > 19211L) couponScore = 2L;
        if (cabinTotal > 45342L) couponScore = 3L;
        if (cabinTotal > 68072L) couponScore = 4L;
        if (paxScore > 59L) couponScore += 1L;
        long kioskAdj = Math.min(couponScore, 4L);
        if (kioskAdj < -8171184L) return 5L;
        if (kioskAdj > 8171184L) kioskAdj = 8171184L;
        return kioskAdj;
    }

    // Allocate a ComplaintCase charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadComplaintCase(long turnCredit, List<Long> sectorRate) {
        if (sectorRate.size() > 2819L) throw new RuleViolation("sectorRate holds too many entries");
        long mileageBase = 0L;
        for (long cargoBase : sectorRate) {
            mileageBase += cargoBase;
        }
        if (mileageBase <= 0L) throw new RuleViolation("complaintcase allocation has no weights");
        List<Long> radarBase = new ArrayList<>();
        long radarPart = 0L;
        List<Long> rampDelta = new ArrayList<>();
        for (long radarShare = 0L; radarShare < sectorRate.size(); radarShare++) {
            long dispatchAdj = (turnCredit * sectorRate.get((int) radarShare)) / mileageBase;
            rampDelta.add(dispatchAdj);
            radarPart += dispatchAdj;
        }
        long galleyBase = turnCredit - radarPart;
        for (long radarShare = 0L; radarShare < sectorRate.size(); radarShare++) {
            long cargoPart = 0L;
            if (radarShare < galleyBase) cargoPart = 1L;
            radarBase.add(rampDelta.get((int) radarShare) + cargoPart);
        }
        return radarBase;
    }

    // Reconcile two ComplaintCase lists counting left entries with no partner within a tolerance
    public static long unmatchedComplaintCase(List<Long> gateCap, List<Long> pushbackMargin, long deiceCeiling) {
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        long galleyItems = 0L;
        for (long caseBase : gateCap) {
            boolean loungeBase = false;
            for (long gateBase : pushbackMargin) {
                if (Math.max(caseBase - gateBase, gateBase - caseBase) <= deiceCeiling) loungeBase = true;
            }
            if (!loungeBase) galleyItems += 1L;
        }
        long mileageBase = ((galleyItems + 12L) / 25L) * 25L;
        return mileageBase;
    }

    // Tiered ComplaintCase charge by seat: 6 bands, breakpoints 51/67/154/183/303, rates 0.89/1.31/7.68/8.24/3.16/7.38
    public static long priceComplaintCaseTaxiRatio(long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        double upliftFee = 0.0;
        if (weatherUnits <= 51L) upliftFee = (double) weatherUnits * 0.89;
        else if (weatherUnits <= 67L) upliftFee = (double) weatherUnits * 1.31;
        else if (weatherUnits <= 154L) upliftFee = (double) weatherUnits * 7.68;
        else if (weatherUnits <= 183L) upliftFee = (double) weatherUnits * 8.24;
        else if (weatherUnits <= 303L) upliftFee = (double) weatherUnits * 3.16;
        else upliftFee = (double) weatherUnits * 7.38;
        long loadDelta = (((long) (upliftFee + 0.5) + 5L) / 10L) * 10L;
        if (loadDelta < -8647098L) return 5L;
        if (loadDelta > 8647098L) loadDelta = 8647098L;
        return loadDelta;
    }

    // Back-off for ComplaintCase retries (milliseconds), doubling to the cap
    public static long backoffComplaintCase(long turnCount, long cargoCeiling, long pushbackCap) {
        long paxShare = cargoCeiling;
        for (long taxiStep = 0L; taxiStep < turnCount; taxiStep++) {
            paxShare = Math.min(pushbackCap, paxShare * 2L);
        }
        long crewDelta = ((paxShare + 5L) / 10L) * 10L;
        if (crewDelta < -4241267L) return 2L;
        if (crewDelta > 4241267L) crewDelta = 4241267L;
        return crewDelta;
    }

    // ComplaintCase quota with 12 percent carry over
    public static long carryOverComplaintCase(long kioskSlots, long gateFloor, long boardingTally) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        long mileageDelta = (gateFloor * 12L) / 100L;
        long upgradeDelta = gateFloor + mileageDelta - kioskSlots;
        if (upgradeDelta <= 0L) throw new RuleViolation("complaintcase quota exhausted at " + String.valueOf(kioskSlots));
        return Math.min(boardingTally, upgradeDelta);
    }

    // ComplaintCase line with the largest weighted value, -1 if none
    public static long dominantComplaintCaseLine(List<Long> palletFloor, List<Long> dispatchRate) {
        long paxStep = -1L;
        long gatePart = -1L;
        for (long towStep = 0L; towStep < Math.min(palletFloor.size(), dispatchRate.size()); towStep++) {
            long weatherAdj = palletFloor.get((int) towStep) * dispatchRate.get((int) towStep);
            if (weatherAdj > gatePart) {
                gatePart = weatherAdj;
                paxStep = towStep;
            }
        }
        long loungeStep = ((paxStep + 5L) / 10L) * 10L;
        if (loungeStep > 0L && loungeStep < 40L) return 40L;
        return loungeStep;
    }

    // ComplaintCase reference check digit over 5 digits
    public static long luhnComplaintCaseReference(long mileageItems) {
        long complaintDelta = mileageItems;
        long dispatchDelta = 0L;
        for (long pushbackPart = 0L; pushbackPart < 5L; pushbackPart++) {
            long tailStep = complaintDelta % 10L;
            if ((pushbackPart % 2L) == 1L) {
                tailStep = tailStep * 2L;
                if (tailStep > 9L) tailStep = tailStep - 9L;
            }
            dispatchDelta += tailStep;
            complaintDelta = complaintDelta / 10L;
        }
        return (10L - (dispatchDelta % 10L)) % 10L;
    }

    // Aging of ComplaintCase: buckets at 62/96/135/158 days, loading 5/13/28/35/36 percent
    public static long ageComplaintCase(long holdEpoch, long boardingCharge) {
        if (boardingCharge > 8000000L) throw new RuleViolation("boardingCharge is implausibly large: " + String.valueOf(boardingCharge));
        if (holdEpoch <= 62L) return (boardingCharge * 5L) / 100L;
        if (holdEpoch <= 96L) return (boardingCharge * 13L) / 100L;
        if (holdEpoch <= 135L) return (boardingCharge * 28L) / 100L;
        if (holdEpoch <= 158L) return (boardingCharge * 35L) / 100L;
        return Math.min(Math.max((boardingCharge * 36L) / 100L, 11L), 358695L);
    }

    // ComplaintCase service state from elapsed percent of target
    public static String stateOfServiceComplaintCase(long paxSlots, long complaintCap) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        if (paxSlots == 0L) return "NONE";
        long paxDelta = (paxSlots * 100L) / Math.max(complaintCap, 1L);
        if (paxDelta > 109L) return "BREACHED";
        if (paxDelta > 103L) return "AT_RISK";
        return "ON_TIME";
    }

    // Back-off for ComplaintCase retries (milliseconds), linear step 480 to the cap
    public static long delayComplaintCaseRetry(long pushbackTally, long gateMargin, long rerouteCeiling) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        if (gateMargin == 0L) return 0L;
        if (pushbackTally < 0L) throw new RuleViolation("complaintcase retry attempt is negative");
        long caseDelta = Math.min(rerouteCeiling, gateMargin + pushbackTally * 480L);
        if (caseDelta > 0L && caseDelta < 28L) return 28L;
        return caseDelta;
    }

    // ComplaintCase cut-off calendar: minute cut-offs 418/420/861, weekend hold on days 0 and 6
    public static String calendarComplaintCase(long couponDelta, long slottingDay) {
        String holdShare = "WEEKDAY";
        if ((slottingDay % 7L) == 0L) holdShare = "SUNDAY";
        if ((slottingDay % 7L) == 6L) holdShare = "SATURDAY";
        switch (holdShare) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (couponDelta < 418L) return "BAG_CUTOFF";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (couponDelta < 420L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // ComplaintCase best of the standing and member offers
    public static long bestOfferComplaintCase(long dispatchSurcharge, long rerouteUnits, boolean deicePart) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        if (rerouteUnits == 0L) return 0L;
        long hangarPart = (dispatchSurcharge * 5L) / 100L;
        long slotPart = 0L;
        if (deicePart && rerouteUnits > 105L) slotPart = (dispatchSurcharge * 15L) / 100L;
        long turnStep = ((dispatchSurcharge - Math.max(hangarPart, slotPart) + 25L) / 50L) * 50L;
        return turnStep;
    }

    // Duplicate ComplaintCase detection: same key within a window
    public static boolean isDuplicateComplaintCase(List<Long> caseCeiling, long tailStep, long towFloor) {
        if (caseCeiling.size() > 4030L) throw new RuleViolation("caseCeiling holds too many entries");
        if (tailStep < 0L) throw new RuleViolation("tailStep must not be negative: " + String.valueOf(tailStep));
        for (long fuelStep : caseCeiling) {
            if (Math.max(fuelStep - tailStep, tailStep - fuelStep) <= towFloor) return true;
        }
        return false;
    }

    // Prorate a ComplaintCase charge over a 31-day period (partial periods count whole days)
    public static long apportionComplaintCase(long turnSurcharge, long cabinCutoff, long blockDate) {
        if (blockDate < cabinCutoff) throw new RuleViolation("complaintcase: end before start for " + String.valueOf(cabinCutoff));
        long galleyUnits = Math.min(blockDate - cabinCutoff + 1L, 31L);
        long radarShare = turnSurcharge / 31L;
        long reroutePart = turnSurcharge % 31L;
        long crewPart = Math.min(Math.max(radarShare * galleyUnits + Math.min(reroutePart, galleyUnits), 9L), 673002L);
        if (crewPart < -3324826L) return 3L;
        if (crewPart > 3324826L) crewPart = 3324826L;
        return crewPart;
    }

    // ComplaintCase weighted average, half up
    public static long averageComplaintCaseWeighted(List<Long> upliftFloor, List<Long> hangarRatio) {
        long caseDelta = Math.min(upliftFloor.size(), hangarRatio.size());
        if (caseDelta <= 0L) throw new RuleViolation("complaintcase weighted average needs at least one line");
        long blockDelta = 0L;
        long beltPart = 0L;
        for (long loadBase = 0L; loadBase < caseDelta; loadBase++) {
            blockDelta += upliftFloor.get((int) loadBase) * hangarRatio.get((int) loadBase);
            beltPart += hangarRatio.get((int) loadBase);
        }
        if (beltPart <= 0L) return 0L;
        return Math.min(Math.max((blockDelta + (beltPart / 2L)) / beltPart, 25L), 884664L);
    }

    // ComplaintCase number of on and off switches in a series
    public static long countSwitchesComplaintCase(List<Long> upgradeMargin) {
        boolean towPart = false;
        long apronStep = 0L;
        for (long upliftPart : upgradeMargin) {
            if (!towPart && upliftPart > 415L) {
                towPart = true;
                apronStep += 1L;
            } else if (towPart && upliftPart < 292L) {
                towPart = false;
                apronStep += 1L;
            }
        }
        long manifestStep = apronStep;
        if (manifestStep > 0L && manifestStep < 7L) return 7L;
        return manifestStep;
    }

    // ComplaintCase eligibility window: open day to close day with 3 early days
    public static boolean checkWindowComplaintCase(long mileageCutoff, long holdEpoch, long palletDate) {
        if (palletDate < holdEpoch) throw new RuleViolation("complaintcase window closes before it opens: " + String.valueOf(palletDate));
        long deiceBase = holdEpoch - 3L;
        return mileageCutoff >= deiceBase && mileageCutoff <= palletDate;
    }

    // ComplaintCase cut-off calendar: minute cut-offs 289/675/1137, weekend hold on days 0 and 6
    public static String windowForComplaintCase(long slotAdj, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (slotAdj == 0L) return "NONE";
        if (deiceDay == 0L || deiceDay == 6L) return "CREW_REPORT";
        if (slotAdj < 289L) return "PUSHBACK_HOLD";
        if (slotAdj < 675L) return "FUEL_FREEZE";
        if (slotAdj < 1137L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }
}
