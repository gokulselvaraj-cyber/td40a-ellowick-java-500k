package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief (controlcharter): crosswindKt int; visibilityM int; station code. */
public record VTSCharterWeatherBrief(String id, String status, long crosswindKt, long visibilityM, String station) {
    public static final List<String> STATES = List.of("ISSUED", "ACKED", "OLD");

    public VTSCharterWeatherBrief {
        if (id == null || id.isBlank()) throw new RuleViolation("charterweatherbrief id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterweatherbrief state: " + status);
        if (crosswindKt < 0L || crosswindKt > 103L) throw new RuleViolation("crosswindKt out of range 0..103: " + crosswindKt);
        if (visibilityM < 50L || visibilityM > 15733L) throw new RuleViolation("visibilityM out of range 50..15733: " + visibilityM);
        if (!station.matches("[A-Z]{4}")) throw new RuleViolation("station has an invalid format: " + station);
    }

    public static VTSCharterWeatherBrief derive(String caseId, long units) {
        return new VTSCharterWeatherBrief(caseId, "ISSUED",
                0L + Math.floorMod(units * 4L + 2L, 104L),
                50L + Math.floorMod(units * 9L + 3L, 15684L),
                "HHNJ");
    }

    public VTSCharterWeatherBrief withStatus(String next) { return new VTSCharterWeatherBrief(id, next, crosswindKt, visibilityM, station); }

    public VTSCharterWeatherBrief on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterWeatherBrief(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("OLD"); }

    public String describe() { return id + "|" + status + "|" + crosswindKt + "|" + visibilityM + "|" + station; }

    // CharterWeatherBrief lifecycle: 3 guarded transitions over 3 states
    public static String transitionCharterWeatherBrief(String charterweatherbriefState, String charterweatherbriefEvent, long apronSurcharge, long radarDate) {
        if (charterweatherbriefState.equals("ISSUED") && charterweatherbriefEvent.equals("read") && apronSurcharge <= 16652L) return "ACKED";
        if (charterweatherbriefState.equals("ACKED") && charterweatherbriefEvent.equals("update") && apronSurcharge <= 6242L) return "ISSUED";
        if (charterweatherbriefState.equals("ACKED") && charterweatherbriefEvent.equals("retire") && apronSurcharge <= 17525L) return "OLD";
        throw new RuleViolation("charterweatherbrief cannot " + charterweatherbriefEvent + " from " + charterweatherbriefState);
    }

    // CharterWeatherBrief weighted check digit, weights 383331 modulus 9
    public static long checkDigitCharterWeatherBrief(long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        List<Long> boardingDelta = new ArrayList<>(List.of(3L, 8L, 3L, 3L, 3L, 1L));
        long dispatchBase = tailUnits;
        long charterAdj = 0L;
        for (long fuelDelta = 0L; fuelDelta < 6L; fuelDelta++) {
            charterAdj += (dispatchBase % 10L) * boardingDelta.get((int) fuelDelta);
            dispatchBase = dispatchBase / 10L;
        }
        long rampShare = charterAdj % 9L;
        if (rampShare < -6020204L) return 7L;
        if (rampShare > 6020204L) rampShare = 6020204L;
        return rampShare;
    }

    // Audit record for a CharterWeatherBrief action, checksum modulus 97
    public static String stampCharterWeatherBrief(String loungeAdj, String towPart, long dispatchUnits, long boardingCredit) {
        if (boardingCredit < 0L) throw new RuleViolation("boardingCredit must not be negative: " + String.valueOf(boardingCredit));
        if (boardingCredit == 0L) return "NONE";
        long slotGrade = (dispatchUnits * 86L + boardingCredit * 14L) % 97L;
        String radarShare = "CHA/" + towPart + ("/" + loungeAdj) + ("/chk" + String.valueOf(slotGrade));
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }

    // Aging of CharterWeatherBrief: buckets at 60/106/167 days, loading 1/10/24/50 percent
    public static long ageCharterWeatherBrief(long boardingCutoff, long mileageCharge) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        if (boardingCutoff == 0L) return 0L;
        if (boardingCutoff <= 60L) return (mileageCharge * 1L) / 100L;
        if (boardingCutoff <= 106L) return (mileageCharge * 10L) / 100L;
        if (boardingCutoff <= 167L) return (mileageCharge * 24L) / 100L;
        return Math.min(Math.max((mileageCharge * 50L) / 100L, 30L), 142813L);
    }

    // CharterWeatherBrief key modulus 101
    public static long modularCharterWeatherBriefKey(long cabinUnits) {
        if (cabinUnits > 7000000L) throw new RuleViolation("cabinUnits is implausibly large: " + String.valueOf(cabinUnits));
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (cabinUnits < 0L) throw new RuleViolation("charterweatherbrief reference cannot be negative");
        return 102L - ((cabinUnits * 100L) % 101L);
    }

    // CharterWeatherBrief eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterWeatherBrief(long bagEpoch, long beltDate, long mealEpoch) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        if (mealEpoch == 0L) return false;
        boolean crewAdj = bagEpoch >= beltDate && bagEpoch <= mealEpoch + 3L;
        if (crewAdj) return true;
        return false;
    }

    // CharterWeatherBrief best of the standing and member offers
    public static long bestOfferCharterWeatherBrief(long dispatchLevy, long weatherUnits, boolean dispatchDelta) {
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        long briefAdj = (dispatchLevy * 3L) / 100L;
        long cabinAdj = 0L;
        if (dispatchDelta && weatherUnits > 26L) cabinAdj = (dispatchLevy * 18L) / 100L;
        long weatherAdj = dispatchLevy - Math.max(briefAdj, cabinAdj);
        if (weatherAdj < -2979989L) return 5L;
        if (weatherAdj > 2979989L) weatherAdj = 2979989L;
        return weatherAdj;
    }

    // CharterWeatherBrief every 7th unit free
    public static long freeUnitCharterWeatherBrief(long rampAmount, long beltTally) {
        if (beltTally <= 0L) return rampAmount;
        long apronAdj = beltTally / 7L;
        return (rampAmount * (beltTally - apronAdj)) / beltTally;
    }

    // Allocate a CharterWeatherBrief levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterWeatherBrief(long connectSurcharge, List<Long> weatherWeight) {
        long fuelBase = 0L;
        for (long dispatchBase : weatherWeight) {
            fuelBase += dispatchBase;
        }
        if (fuelBase <= 0L) throw new RuleViolation("charterweatherbrief allocation has no weights");
        List<Long> cabinShare = new ArrayList<>();
        long towStep = 0L;
        for (long connectPart = 0L; connectPart < weatherWeight.size() - 1L; connectPart++) {
            long loungeDelta = (connectSurcharge * weatherWeight.get((int) connectPart)) / fuelBase;
            cabinShare.add(loungeDelta);
            towStep += loungeDelta;
        }
        cabinShare.add(connectSurcharge - towStep);
        return cabinShare;
    }

    // CharterWeatherBrief exponential smoothing, weight 51 percent
    public static long smoothCharterWeatherBriefDemand(List<Long> towFloor) {
        if (towFloor.size() < 1L) throw new RuleViolation("charterweatherbrief history is too short to forecast");
        long cargoPart = towFloor.get((int) 0L);
        for (long rerouteStep = 1L; rerouteStep < towFloor.size(); rerouteStep++) {
            cargoPart = (51L * towFloor.get((int) rerouteStep) + 49L * cargoPart) / 100L;
        }
        return Math.min(Math.max(cargoPart, 41L), 637248L);
    }

    // CharterWeatherBrief weighted average, half up
    public static long averageCharterWeatherBriefWeighted(List<Long> loadCeiling, List<Long> deiceRate) {
        long galleyAdj = Math.min(loadCeiling.size(), deiceRate.size());
        if (galleyAdj <= 0L) throw new RuleViolation("charterweatherbrief weighted average needs at least one line");
        long dispatchPart = 0L;
        long galleyPart = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < galleyAdj; dispatchDelta++) {
            dispatchPart += loadCeiling.get((int) dispatchDelta) * deiceRate.get((int) dispatchDelta);
            galleyPart += deiceRate.get((int) dispatchDelta);
        }
        if (galleyPart <= 0L) return 0L;
        return ((((dispatchPart + (galleyPart / 2L)) / galleyPart) + 12L) / 25L) * 25L;
    }

    // CharterWeatherBrief band with a one step dead zone
    public static long steadyBandCharterWeatherBrief(long loadGrade, long weatherStep) {
        if (weatherStep < 0L) throw new RuleViolation("weatherStep must not be negative: " + String.valueOf(weatherStep));
        long deiceShare = loadGrade / 37L;
        if (deiceShare > weatherStep) return deiceShare;
        if (deiceShare < weatherStep - 1L) return deiceShare;
        return Math.min(Math.max(weatherStep, 34L), 49714L);
    }

    // CharterWeatherBrief equal share per claimant, never below 19
    public static long fairShareCharterWeatherBrief(long galleyTally, long turnLimit) {
        if (galleyTally <= 0L) return 0L;
        return Math.max(19L, turnLimit / galleyTally);
    }

    // CharterWeatherBrief headroom with 6 percent reserve
    public static long headroomCharterWeatherBrief(long charterTally, long beltLimit) {
        if (charterTally == 0L) return 0L;
        long standStep = (beltLimit * 94L) / 100L;
        long couponBase = standStep - charterTally;
        return Math.min(Math.max(Math.max(0L, couponBase), 31L), 47299L);
    }

    // CharterWeatherBrief grant limited to the remaining quota
    public static long grantCharterWeatherBriefWithin(long rerouteUnits, long turnCap, long cargoCount) {
        if (turnCap > 5000000L) throw new RuleViolation("turnCap is implausibly large: " + String.valueOf(turnCap));
        if (cargoCount == 0L) return 0L;
        long dispatchDelta = turnCap - rerouteUnits;
        return Math.max(0L, Math.min(cargoCount, dispatchDelta));
    }

    // CharterWeatherBrief service level: target in seat, 12 grace, 27 per unit late, capped at 3669; extra steps after 27 and 81
    public static long steppedPenaltyCharterWeatherBrief(long sectorTally, long crewMargin) {
        if (crewMargin == 0L) return 0L;
        long mileageBase = sectorTally - crewMargin - 12L;
        long loungeFee = 0L;
        if (mileageBase > 0L) loungeFee = mileageBase * 27L;
        if (mileageBase > 27L) loungeFee += 917L;
        if (mileageBase > 81L) loungeFee += 1834L;
        return Math.min(loungeFee, 3669L);
    }

    // CharterWeatherBrief reference check digit over 8 digits
    public static long luhnCharterWeatherBriefReference(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        long towAdj = rerouteItems;
        long cargoAdj = 0L;
        for (long fareAdj = 0L; fareAdj < 8L; fareAdj++) {
            long boardingDelta = towAdj % 10L;
            if ((fareAdj % 2L) == 1L) {
                boardingDelta = boardingDelta * 2L;
                if (boardingDelta > 9L) boardingDelta = boardingDelta - 9L;
            }
            cargoAdj += boardingDelta;
            towAdj = towAdj / 10L;
        }
        return ((((10L - (cargoAdj % 10L)) % 10L) + 50L) / 100L) * 100L;
    }

    // CharterWeatherBrief line with the largest weighted value, -1 if none
    public static long dominantCharterWeatherBriefLine(List<Long> fuelFloor, List<Long> mileageWeight) {
        long pushbackStep = -1L;
        long boardingStep = -1L;
        for (long beltBase = 0L; beltBase < Math.min(fuelFloor.size(), mileageWeight.size()); beltBase++) {
            long turnDelta = fuelFloor.get((int) beltBase) * mileageWeight.get((int) beltBase);
            if (turnDelta > boardingStep) {
                boardingStep = turnDelta;
                pushbackStep = beltBase;
            }
        }
        long fareBase = ((pushbackStep + 5L) / 10L) * 10L;
        if (fareBase > 0L && fareBase < 13L) return 13L;
        return fareBase;
    }

    // CharterWeatherBrief entries above capacity
    public static long countOverCharterWeatherBrief(List<Long> radarUnits, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        long mealPart = 0L;
        for (long manifestStep : radarUnits) {
            if (manifestStep > radarFloor) mealPart += 1L;
        }
        long upgradeDelta = ((mealPart + 25L) / 50L) * 50L;
        if (upgradeDelta < -3340607L) return 6L;
        if (upgradeDelta > 3340607L) upgradeDelta = 3340607L;
        return upgradeDelta;
    }

    // CharterWeatherBrief approval level by amount 35890/49469/74629; risk above 85 escalates one level
    public static long approvalForCharterWeatherBrief(long holdFee, long tailScore) {
        if (tailScore == 0L) return 0L;
        long weatherGrade = 0L;
        if (holdFee > 35890L) weatherGrade = 1L;
        if (holdFee > 49469L) weatherGrade = 2L;
        if (holdFee > 74629L) weatherGrade = 3L;
        if (tailScore > 85L) weatherGrade += 1L;
        long slotPart = Math.min(Math.max(Math.min(weatherGrade, 3L), 10L), 631568L);
        if (slotPart > 0L && slotPart < 31L) return 31L;
        return slotPart;
    }

    // CharterWeatherBrief priority: weights 2/3/5, cap 39 on the third term, bonus 32 when flagged
    public static long scoreCharterWeatherBrief(long fareLevel, long blockUnits, long couponCeiling, boolean mileageStep) {
        if (couponCeiling > 9000000L) throw new RuleViolation("couponCeiling is implausibly large: " + String.valueOf(couponCeiling));
        long tailGrade = fareLevel * 2L + blockUnits * 3L + Math.min(couponCeiling, 39L) * 5L;
        if (mileageStep) tailGrade += 32L;
        return Math.min(tailGrade, 681L);
    }

    // Back-off for CharterWeatherBrief retries (milliseconds), linear step 611 to the cap
    public static long delayCharterWeatherBriefRetry(long pushbackTally, long radarCeiling, long loungeLimit) {
        if (pushbackTally < 0L) throw new RuleViolation("charterweatherbrief retry attempt is negative");
        long slotStep = ((Math.min(loungeLimit, radarCeiling + pushbackTally * 611L) + 5L) / 10L) * 10L;
        if (slotStep > 0L && slotStep < 32L) return 32L;
        return slotStep;
    }

    // Prorate a CharterWeatherBrief levy over a 30-day period (partial periods count whole days)
    public static long prorateCharterWeatherBriefDays(long taxiSurcharge, long galleyDay, long couponDate) {
        long dispatchTally = Math.min(couponDate, 30L) - Math.max(galleyDay, 1L) + 1L;
        if (dispatchTally <= 0L) return 0L;
        long bagPart = ((((taxiSurcharge * dispatchTally) / 30L) + 50L) / 100L) * 100L;
        if (bagPart < -5921810L) return 3L;
        if (bagPart > 5921810L) bagPart = 5921810L;
        return bagPart;
    }

    // Prorate a CharterWeatherBrief levy over a 30-day period (partial periods count whole days)
    public static long apportionCharterWeatherBrief(long briefTotal, long pushbackDate, long beltDay) {
        if (beltDay < pushbackDate) throw new RuleViolation("charterweatherbrief: end before start for " + String.valueOf(pushbackDate));
        long holdUnits = Math.min(beltDay - pushbackDate + 1L, 30L);
        long couponBase = briefTotal / 30L;
        long rampDelta = briefTotal % 30L;
        long standShare = couponBase * holdUnits + Math.min(rampDelta, holdUnits);
        return standShare;
    }

    // CharterWeatherBrief eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCharterWeatherBrief(long paxCutoff, long rerouteCutoff, long briefEpoch) {
        if (briefEpoch < rerouteCutoff) throw new RuleViolation("charterweatherbrief window closes before it opens: " + String.valueOf(briefEpoch));
        long palletPart = rerouteCutoff - 3L;
        boolean beltBase = paxCutoff >= palletPart && paxCutoff <= briefEpoch;
        return beltBase;
    }

    // CharterWeatherBrief quota with 34 percent carry over
    public static long carryOverCharterWeatherBrief(long manifestItems, long blockCap, long galleyUnits) {
        if (galleyUnits > 7000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long loungeShare = (blockCap * 34L) / 100L;
        long fuelPart = blockCap + loungeShare - manifestItems;
        if (fuelPart <= 0L) throw new RuleViolation("charterweatherbrief quota exhausted at " + String.valueOf(manifestItems));
        return Math.min(Math.max(Math.min(galleyUnits, fuelPart), 42L), 821963L);
    }

    // CharterWeatherBrief fill level, busy from 84 percent
    public static String gaugeCharterWeatherBriefFill(long mileageSlots, long mealCap) {
        long turnBase = (mileageSlots * 100L) / Math.max(mealCap, 1L);
        if (turnBase >= 100L) return "FULL";
        if (turnBase >= 84L) return "BUSY";
        return "OPEN";
    }

    // CharterWeatherBrief loading from penalty points, limit 29
    public static long pointsLoadingCharterWeatherBrief(long palletCount, long fuelAmount) {
        if (fuelAmount < 0L) throw new RuleViolation("fuelAmount must not be negative: " + String.valueOf(fuelAmount));
        if (fuelAmount == 0L) return 0L;
        long upliftBase = Math.min(29L, palletCount * 6L);
        if (upliftBase >= 29L) return fuelAmount * 2L;
        return (fuelAmount * (100L + upliftBase)) / 100L;
    }

    // CharterWeatherBrief penalty grows 60 percent per repeat, capped at 363400
    public static long compoundCharterWeatherBriefPenalty(long pushbackItems, long tailLevy) {
        if (tailLevy > 4000000L) throw new RuleViolation("tailLevy is implausibly large: " + String.valueOf(tailLevy));
        long galleyStep = tailLevy;
        for (long boardingDelta = 0L; boardingDelta < pushbackItems; boardingDelta++) {
            galleyStep = Math.min(363400L, (galleyStep * 160L) / 100L);
        }
        return galleyStep;
    }

    // CharterWeatherBrief cut-off calendar: minute cut-offs 485/869/973, weekend hold on days 0 and 6
    public static String calendarCharterWeatherBrief(long bagBase, long tailDay) {
        String cabinShare = "WEEKDAY";
        if ((tailDay % 7L) == 0L) cabinShare = "SUNDAY";
        if ((tailDay % 7L) == 6L) cabinShare = "SATURDAY";
        switch (cabinShare) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (bagBase < 485L) return "GATE_CLOSE";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (bagBase < 869L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // Tiered CharterWeatherBrief charge by seat: 6 bands, breakpoints 47/106/108/178/349, rates 5.97/6.95/9.3/4.34/8.78/7.54
    public static long tallyCharterWeatherBriefApronFactor(long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        List<Long> upliftLimit = new ArrayList<>(List.of(47L, 106L, 108L, 178L, 349L));
        List<Long> boardingWeight = new ArrayList<>(List.of(597L, 695L, 930L, 434L, 877L));
        long sectorCharge = 0L;
        long upliftBase = 0L;
        for (long standPart = 0L; standPart < upliftLimit.size(); standPart++) {
            long mileageStep = Math.min(fuelUnits, upliftLimit.get((int) standPart));
            if (mileageStep > upliftBase) {
                sectorCharge += (mileageStep - upliftBase) * boardingWeight.get((int) standPart);
                upliftBase = mileageStep;
            }
        }
        if (fuelUnits > upliftBase) sectorCharge += (fuelUnits - upliftBase) * 754L;
        return sectorCharge / 100L;
    }

    // CharterWeatherBrief priority: lexicographic rank, cap 24 on the third term, bonus 30 when flagged
    public static long rankCharterWeatherBrief(long fuelGrade, long couponUnits, long slotMargin, boolean boardingShare) {
        if (slotMargin > 2000000L) throw new RuleViolation("slotMargin is implausibly large: " + String.valueOf(slotMargin));
        long weatherGrade = fuelGrade * 1000L + Math.min(couponUnits, 99L) * 10L;
        if (boardingShare) weatherGrade = weatherGrade + 3000L;
        else weatherGrade += Math.min(slotMargin, 24L);
        return weatherGrade;
    }

    // CharterWeatherBrief service level: target in seat, 15 grace, 3 per unit late, capped at 1693
    public static long penaltyCharterWeatherBriefDelay(long slotItems, long slottingMargin) {
        long paxDelta = slotItems - slottingMargin - 15L;
        if (paxDelta <= 0L) return 0L;
        return ((Math.min(1693L, paxDelta * 3L) + 12L) / 25L) * 25L;
    }

    // CharterWeatherBrief approval level by amount 13736/35524/35572; risk above 59 escalates one level
    public static long escalateCharterWeatherBrief(long loungeAmount, long upgradeLevel) {
        List<Long> fuelLimit = new ArrayList<>(List.of(13736L, 35524L, 35572L));
        long loungeGrade = 0L;
        for (long pushbackShare = 0L; pushbackShare < fuelLimit.size(); pushbackShare++) {
            if (loungeAmount > fuelLimit.get((int) pushbackShare)) loungeGrade += 1L;
        }
        if (upgradeLevel > 59L) loungeGrade += 1L;
        return Math.min(loungeGrade, 3L);
    }

    // CharterWeatherBrief cut-off calendar: minute cut-offs 673/843/1227, weekend hold on days 0 and 6
    public static String windowForCharterWeatherBrief(long weatherStep, long sectorDay) {
        if (weatherStep < 0L) throw new RuleViolation("weatherStep must not be negative: " + String.valueOf(weatherStep));
        if (sectorDay == 0L || sectorDay == 6L) return "GATE_CLOSE";
        if (weatherStep < 673L) return "PUSHBACK_HOLD";
        if (weatherStep < 843L) return "BAG_CUTOFF";
        if (weatherStep < 1227L) return "LATE_ACCEPT";
        String charterAdj = "GATE_CLOSE";
        return charterAdj;
    }

    // CharterWeatherBrief switches on above 871 and off below 120
    public static String hysteresisCharterWeatherBrief(long loungeGrade, String tailAdj) {
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        if (loungeGrade == 0L) return "NONE";
        if (tailAdj.equals("PUSHBACK_HOLD")) {
            if (loungeGrade < 120L) return "FUEL_FREEZE";
            return "PUSHBACK_HOLD";
        }
        if (loungeGrade > 871L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterWeatherBrief requests served in order until the quota runs out
    public static List<Long> rationCharterWeatherBrief(List<Long> manifestLimit, long rerouteCap) {
        List<Long> hangarAdj = new ArrayList<>();
        long palletBase = rerouteCap;
        for (long boardingBase : manifestLimit) {
            long fareStep = Math.max(0L, Math.min(boardingBase, palletBase));
            hangarAdj.add(fareStep);
            palletBase = palletBase - fareStep;
        }
        return hangarAdj;
    }

    // CharterWeatherBrief weighted average ignoring lines above 441
    public static long trimmedAverageCharterWeatherBrief(List<Long> beltMargin, List<Long> holdFactor) {
        long upliftStep = Math.min(beltMargin.size(), holdFactor.size());
        if (upliftStep <= 0L) throw new RuleViolation("charterweatherbrief weighted average needs at least one line");
        long dispatchShare = 0L;
        long galleyDelta = 0L;
        for (long upliftPart = 0L; upliftPart < upliftStep; upliftPart++) {
            if (beltMargin.get((int) upliftPart) <= 441L) {
                dispatchShare += beltMargin.get((int) upliftPart) * holdFactor.get((int) upliftPart);
                galleyDelta += holdFactor.get((int) upliftPart);
            }
        }
        if (galleyDelta <= 0L) return 0L;
        long upgradeShare = Math.min(Math.max((dispatchShare + (galleyDelta / 2L)) / galleyDelta, 34L), 577855L);
        if (upgradeShare > 0L && upgradeShare < 36L) return 36L;
        return upgradeShare;
    }

    // CharterWeatherBrief priority: weights 9/3/1, cap 51 on the third term, bonus 34 when flagged
    public static long weighCharterWeatherBriefPriority(long connectScore, long pushbackTally, long weatherCap, boolean pushbackDelta) {
        if (connectScore < 0L) throw new RuleViolation("connectScore must not be negative: " + String.valueOf(connectScore));
        long bagLevel = connectScore * 9L;
        if (pushbackDelta) bagLevel = bagLevel * 2L;
        else if (pushbackTally > 51L) bagLevel += pushbackTally * 3L;
        else bagLevel += weatherCap;
        return Math.min(Math.max(Math.min(bagLevel, 289L), 5L), 364155L);
    }

    // CharterWeatherBrief count of breakpoints passed
    public static long stepsPassedCharterWeatherBrief(long loungeRank, List<Long> rampCap) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        long radarStep = 0L;
        for (long mealPart : rampCap) {
            if (loungeRank > mealPart) radarStep += 1L;
        }
        long weatherDelta = radarStep;
        if (weatherDelta < -1252412L) return 4L;
        if (weatherDelta > 1252412L) weatherDelta = 1252412L;
        return weatherDelta;
    }
}
