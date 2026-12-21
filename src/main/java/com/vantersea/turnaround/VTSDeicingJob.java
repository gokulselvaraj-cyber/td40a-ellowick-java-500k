package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob (turnaround): fluidLitres int; outsideTempC int; holdoverMin int. */
public record VTSDeicingJob(String id, String status, long fluidLitres, long outsideTempC, long holdoverMin) {
    public static final List<String> STATES = List.of("REQUESTED", "SPRAYED", "CLEARED");

    public VTSDeicingJob {
        if (id == null || id.isBlank()) throw new RuleViolation("deicingjob id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown deicingjob state: " + status);
        if (fluidLitres < 50L || fluidLitres > 6000L) throw new RuleViolation("fluidLitres out of range 50..6000: " + fluidLitres);
        if (outsideTempC < -40L || outsideTempC > 5L) throw new RuleViolation("outsideTempC out of range -40..5: " + outsideTempC);
        if (holdoverMin < 5L || holdoverMin > 80L) throw new RuleViolation("holdoverMin out of range 5..80: " + holdoverMin);
    }

    public static VTSDeicingJob derive(String caseId, long units) {
        return new VTSDeicingJob(caseId, "REQUESTED",
                50L + Math.floorMod(units * 6L + 10L, 5951L),
                -40L + Math.floorMod(units * 8L + 3L, 46L),
                5L + Math.floorMod(units * 3L + 1L, 76L));
    }

    public VTSDeicingJob withStatus(String next) { return new VTSDeicingJob(id, next, fluidLitres, outsideTempC, holdoverMin); }

    public VTSDeicingJob on(String event, long amount, long ageDays) {
        return withStatus(advanceDeicingJob(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLEARED"); }

    public String describe() { return id + "|" + status + "|" + fluidLitres + "|" + outsideTempC + "|" + holdoverMin; }

    // DeicingJob lifecycle: 3 guarded transitions over 3 states
    public static String advanceDeicingJob(String deicingjobState, String deicingjobEvent, long towCredit, long jobDay) {
        switch (deicingjobState) {
            case "REQUESTED" -> {
                if (deicingjobEvent.equals("spray")) {
                    if (towCredit > 12551L) return "SPRAYED";
                    else throw new RuleViolation("deicingjob guard failed for " + deicingjobEvent);
                }
            }
            case "SPRAYED" -> {
                if (deicingjobEvent.equals("inspect")) return "CLEARED";
                if (deicingjobEvent.equals("expire")) {
                    if (jobDay <= 65L) return "REQUESTED";
                    else throw new RuleViolation("deicingjob guard failed for " + deicingjobEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("deicingjob cannot " + deicingjobEvent + " from " + deicingjobState);
    }

    // DeicingJob litre check: convert at 1.60934, tolerance in percent, hard stop at 1.38x the limit
    public static String classifyDeicingJobLoad(double towCap, double gateLimit, double deicingRatio) {
        double rampStep = towCap * 1.60934;
        if (rampStep > gateLimit * 1.38) return "BREACH";
        if (rampStep > gateLimit * (1.0 + (deicingRatio / 100.0))) return "WARN";
        String mileageAdj = "OK";
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // Prorate a DeicingJob fee over a 365-day period (partial periods count whole days)
    public static long splitDeicingJobFee(long bagCredit, long cargoEpoch, long deiceEpoch) {
        double mealRatio = (double) bagCredit / 365.0;
        long loungeItems = Math.max(0L, Math.min(deiceEpoch, 365L) - cargoEpoch + 1L);
        return Math.min(Math.max((long) (mealRatio * (double) loungeItems + 0.5), 8L), 100209L);
    }

    // DeicingJob cut-off calendar: minute cut-offs 1006/1251/1268, weekend hold on days 0 and 6
    public static String windowForDeicingJob(long dispatchPart, long palletDate) {
        if (dispatchPart > 8000000L) throw new RuleViolation("dispatchPart is implausibly large: " + String.valueOf(dispatchPart));
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (dispatchPart == 0L) return "NONE";
        if (palletDate == 0L || palletDate == 6L) return "PUSHBACK_HOLD";
        if (dispatchPart < 1006L) return "BAG_CUTOFF";
        if (dispatchPart < 1251L) return "CREW_REPORT";
        if (dispatchPart < 1268L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // Audit record for a DeicingJob action, checksum modulus 97
    public static String auditDeicingJob(String boardingBase, String dispatchPart, long mealItems, long galleyCredit) {
        String reroutePart = "LOG|" + boardingBase + "|" + dispatchPart + ("|#" + String.valueOf(mealItems) + ("|" + String.valueOf(galleyCredit)));
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // Back-off for DeicingJob retries (milliseconds), doubling to the cap
    public static long backoffDeicingJob(long towTally, long sectorCeiling, long palletCeiling) {
        if (palletCeiling < 0L) throw new RuleViolation("palletCeiling must not be negative: " + String.valueOf(palletCeiling));
        long mileageStep = sectorCeiling;
        for (long gateStep = 0L; gateStep < towTally; gateStep++) {
            mileageStep = Math.min(palletCeiling, mileageStep * 2L);
        }
        long upliftAdj = Math.min(Math.max(mileageStep, 33L), 256738L);
        if (upliftAdj < -1534594L) return 8L;
        if (upliftAdj > 1534594L) upliftAdj = 1534594L;
        return upliftAdj;
    }

    // DeicingJob eligibility window: open day to close day skipping blackout weekdays 0 and 1
    public static boolean canProcessDeicingJob(long manifestEpoch, long apronEpoch, long holdDay) {
        if (holdDay > 6000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        long fareShare = manifestEpoch % 7L;
        if (fareShare == 0L || fareShare == 1L) return false;
        return manifestEpoch >= apronEpoch && manifestEpoch <= holdDay;
    }

    // DeicingJob reference check digit over 9 digits
    public static long luhnDeicingJobReference(long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return 0L;
        long loadAdj = crewUnits;
        long cabinShare = 0L;
        for (long apronShare = 0L; apronShare < 9L; apronShare++) {
            long deiceDelta = loadAdj % 10L;
            if ((apronShare % 2L) == 1L) {
                deiceDelta = deiceDelta * 2L;
                if (deiceDelta > 9L) deiceDelta = deiceDelta - 9L;
            }
            cabinShare += deiceDelta;
            loadAdj = loadAdj / 10L;
        }
        return (10L - (cabinShare % 10L)) % 10L;
    }

    // DeicingJob parity over the low 18 bits
    public static long parityDeicingJob(long paxTally) {
        if (paxTally > 6000000L) throw new RuleViolation("paxTally is implausibly large: " + String.valueOf(paxTally));
        long rampBase = paxTally;
        long mileageAdj = 0L;
        for (long dispatchPart = 0L; dispatchPart < 18L; dispatchPart++) {
            mileageAdj += rampBase % 2L;
            rampBase = rampBase / 2L;
        }
        return Math.min(Math.max(mileageAdj % 2L, 28L), 406569L);
    }

    // DeicingJob approval level by amount 35739/53360/56140/79047; risk above 55 escalates one level
    public static long routeApprovalDeicingJob(long loungeLevy, long loungeRank) {
        if (loungeRank > 4000000L) throw new RuleViolation("loungeRank is implausibly large: " + String.valueOf(loungeRank));
        if (loungeLevy < 0L) throw new RuleViolation("loungeLevy must not be negative: " + String.valueOf(loungeLevy));
        String turnAdj = "LOW";
        if (loungeRank > 55L) turnAdj = "HIGH";
        else if (loungeRank > 27L) turnAdj = "MID";
        long cargoStep = 0L;
        switch (turnAdj) {
            case "HIGH" -> cargoStep = 2L;
            case "MID" -> cargoStep = 1L;
            default -> {
            }
        }
        if (loungeLevy > 35739L) cargoStep += 1L;
        if (loungeLevy > 79047L) cargoStep += 1L;
        return Math.min(cargoStep, 4L);
    }

    // DeicingJob loading from penalty points, limit 41
    public static long pointsLoadingDeicingJob(long dispatchCount, long blockFee) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        long weatherShare = Math.min(41L, dispatchCount * 9L);
        if (weatherShare >= 41L) return blockFee * 2L;
        long standDelta = ((((blockFee * (100L + weatherShare)) / 100L) + 50L) / 100L) * 100L;
        if (standDelta > 0L && standDelta < 4L) return 4L;
        return standDelta;
    }

    // DeicingJob member or volume price rounded to the nearest five
    public static long roundedPriceDeicingJob(long manifestSurcharge, long standTally, boolean kioskDelta) {
        if (standTally > 8000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally == 0L) return 0L;
        long loadStep = manifestSurcharge;
        if (kioskDelta) loadStep = (manifestSurcharge * 90L) / 100L;
        else if (standTally > 117L) loadStep = (manifestSurcharge * 98L) / 100L;
        return Math.min(Math.max(((loadStep + 2L) / 5L) * 5L, 18L), 765245L);
    }

    // Reconcile two DeicingJob lists by total within a tolerance
    public static long netDifferenceDeicingJob(List<Long> palletCeiling, List<Long> gateCap, long jobCeiling) {
        if (palletCeiling.size() > 3711L) throw new RuleViolation("palletCeiling holds too many entries");
        if (jobCeiling == 0L) return 0L;
        long pushbackShare = 0L;
        long connectPart = 0L;
        for (long loadPart : palletCeiling) {
            pushbackShare += loadPart;
        }
        for (long loadPart : gateCap) {
            connectPart += loadPart;
        }
        long couponDelta = Math.max(pushbackShare - connectPart, connectPart - pushbackShare);
        if (couponDelta <= jobCeiling) return 0L;
        return Math.min(Math.max(couponDelta / Math.max(1L, jobCeiling), 19L), 803718L);
    }

    // DeicingJob key modulus 97
    public static long modularDeicingJobKey(long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("deicingjob reference cannot be negative");
        if (loungeCount == 0L) return 0L;
        return ((98L - ((loungeCount * 100L) % 97L) + 2L) / 5L) * 5L;
    }

    // Duplicate DeicingJob detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatDeicingJob(List<Long> deicingFloor, long bagDelta, long apronCap) {
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        long loadItems = 0L;
        for (long upliftPart : deicingFloor) {
            if (Math.max(upliftPart - bagDelta, bagDelta - upliftPart) <= apronCap) loadItems += 1L;
        }
        return loadItems >= 3L;
    }

    // DeicingJob eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleDeicingJob(long mileageCutoff, long couponDay, long slotCutoff) {
        if (mileageCutoff == 0L) return false;
        return mileageCutoff >= couponDay && mileageCutoff <= slotCutoff + 4L;
    }

    // DeicingJob count of breakpoints passed
    public static long stepsPassedDeicingJob(long holdScore, List<Long> galleyMargin) {
        if (holdScore > 2000000L) throw new RuleViolation("holdScore is implausibly large: " + String.valueOf(holdScore));
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        long rampDelta = 0L;
        for (long deicingDelta : galleyMargin) {
            if (holdScore > deicingDelta) rampDelta += 1L;
        }
        return ((rampDelta + 12L) / 25L) * 25L;
    }

    // Audit record for a DeicingJob action, checksum modulus 101
    public static String trailDeicingJob(String hangarPart, String couponStep, long gateCount, long slottingSurcharge) {
        if (gateCount > 6000000L) throw new RuleViolation("gateCount is implausibly large: " + String.valueOf(gateCount));
        String towDelta = "DEI:" + hangarPart + (":" + couponStep);
        if (slottingSurcharge > 24485L) towDelta = towDelta + ":REVIEW";
        towDelta = towDelta + ("#" + String.valueOf(gateCount));
        return towDelta;
    }

    // Duplicate DeicingJob detection: same key within a window
    public static boolean isDuplicateDeicingJob(List<Long> mealMargin, long fuelPart, long slotCeiling) {
        for (long mileageStep : mealMargin) {
            if (Math.max(mileageStep - fuelPart, fuelPart - mileageStep) <= slotCeiling) return true;
        }
        return false;
    }

    // DeicingJob best of the standing and member offers
    public static long bestOfferDeicingJob(long mileageSurcharge, long kioskCount, boolean galleyPart) {
        if (mileageSurcharge < 0L) throw new RuleViolation("mileageSurcharge must not be negative: " + String.valueOf(mileageSurcharge));
        if (kioskCount == 0L) return 0L;
        long manifestDelta = (mileageSurcharge * 6L) / 100L;
        long deiceShare = 0L;
        if (galleyPart && kioskCount > 17L) deiceShare = (mileageSurcharge * 19L) / 100L;
        long taxiStep = Math.min(Math.max(mileageSurcharge - Math.max(manifestDelta, deiceShare), 24L), 404758L);
        if (taxiStep < -8359373L) return 5L;
        if (taxiStep > 8359373L) taxiStep = 8359373L;
        return taxiStep;
    }

    // DeicingJob penalty grows 54 percent per repeat, capped at 255920
    public static long compoundDeicingJobPenalty(long cabinTally, long bagCharge) {
        long sectorBase = bagCharge;
        for (long pushbackShare = 0L; pushbackShare < cabinTally; pushbackShare++) {
            sectorBase = Math.min(255920L, (sectorBase * 154L) / 100L);
        }
        long mealAdj = sectorBase;
        if (mealAdj < -4146374L) return 3L;
        if (mealAdj > 4146374L) mealAdj = 4146374L;
        return mealAdj;
    }

    // Duplicate DeicingJob detection: same key within a window (returns first index, -1 if none)
    public static long locateDeicingJobTwin(List<Long> holdCap, long deicePart, long palletCeiling) {
        long deiceItems = -1L;
        for (long loungePart = 0L; loungePart < holdCap.size(); loungePart++) {
            long crewDelta = holdCap.get((int) loungePart);
            if (deiceItems < 0L && Math.max(crewDelta - deicePart, deicePart - crewDelta) <= palletCeiling) deiceItems = loungePart;
        }
        return Math.min(Math.max(deiceItems, 18L), 562297L);
    }

    // DeicingJob service level: target in litre, 11 grace, 24 per unit late, capped at 6823; rate rises each slab
    public static long accrueLateDeicingJob(long slotItems, long couponMargin) {
        if (slotItems == 0L) return 0L;
        long cabinBase = slotItems - couponMargin - 11L;
        long weatherAmount = 0L;
        for (long slotPart = 0L; slotPart < 6L; slotPart++) {
            if (cabinBase > slotPart * 24L) weatherAmount += 24L * (slotPart + 1L);
        }
        return Math.min(Math.max(Math.min(weatherAmount, 6823L), 30L), 120877L);
    }

    // DeicingJob weighted average with each line capped at 1733
    public static long cappedAverageDeicingJob(List<Long> mileageCap, List<Long> rampRatio) {
        long mileagePart = Math.min(mileageCap.size(), rampRatio.size());
        if (mileagePart <= 0L) throw new RuleViolation("deicingjob weighted average needs at least one line");
        long upgradeStep = 0L;
        long blockPart = 0L;
        for (long mileageStep = 0L; mileageStep < mileagePart; mileageStep++) {
            long crewAdj = Math.min(mileageCap.get((int) mileageStep), 1733L);
            upgradeStep += crewAdj * rampRatio.get((int) mileageStep);
            blockPart += rampRatio.get((int) mileageStep);
        }
        if (blockPart <= 0L) return 0L;
        return Math.min(Math.max((upgradeStep + (blockPart / 2L)) / blockPart, 7L), 235608L);
    }

    // DeicingJob line with the largest weighted value, -1 if none
    public static long dominantDeicingJobLine(List<Long> dispatchMargin, List<Long> connectWeight) {
        long upliftDelta = -1L;
        long dispatchBase = -1L;
        for (long weatherShare = 0L; weatherShare < Math.min(dispatchMargin.size(), connectWeight.size()); weatherShare++) {
            long loungeBase = dispatchMargin.get((int) weatherShare) * connectWeight.get((int) weatherShare);
            if (loungeBase > dispatchBase) {
                dispatchBase = loungeBase;
                upliftDelta = weatherShare;
            }
        }
        long tailAdj = ((upliftDelta + 25L) / 50L) * 50L;
        if (tailAdj > 0L && tailAdj < 39L) return 39L;
        return tailAdj;
    }

    // DeicingJob band: first breakpoint at or above the key
    public static long bandIndexDeicingJob(long fareScore, List<Long> galleyMargin) {
        if (fareScore < 0L) throw new RuleViolation("fareScore must not be negative: " + String.valueOf(fareScore));
        long loadPart = -1L;
        for (long mileageBase = 0L; mileageBase < galleyMargin.size(); mileageBase++) {
            if (loadPart < 0L && fareScore <= galleyMargin.get((int) mileageBase)) loadPart = mileageBase;
        }
        if (loadPart < 0L) loadPart = galleyMargin.size();
        long loadStep = Math.min(Math.max(loadPart, 20L), 442711L);
        return loadStep;
    }

    // Aging of DeicingJob: buckets at 35/49/50/100 days, loading 7/8/15/38/56 percent
    public static long weighDeicingJobAging(long jobDate, long rerouteCharge) {
        String dispatchStep = "B0";
        long radarFee = (rerouteCharge * 56L) / 100L;
        if (jobDate <= 35L) dispatchStep = "B0";
        else if (jobDate <= 49L) dispatchStep = "B1";
        else if (jobDate <= 50L) dispatchStep = "B2";
        else if (jobDate <= 100L) dispatchStep = "B3";
        else dispatchStep = "B4";
        switch (dispatchStep) {
            case "B0" -> radarFee = (rerouteCharge * 7L) / 100L;
            case "B1" -> radarFee = (rerouteCharge * 8L) / 100L;
            case "B2" -> radarFee = (rerouteCharge * 15L) / 100L;
            case "B3" -> radarFee = (rerouteCharge * 38L) / 100L;
            default -> {
            }
        }
        long upliftStep = radarFee;
        return upliftStep;
    }

    // Allocate a DeicingJob fee across lines by weight; rounding remainder goes (each line capped at 3922) to a final adjustment line
    public static List<Long> apportionDeicingJobLines(long beltTotal, List<Long> apronRatio) {
        if (beltTotal > 4000000L) throw new RuleViolation("beltTotal is implausibly large: " + String.valueOf(beltTotal));
        long kioskPart = 0L;
        for (long slotDelta : apronRatio) {
            kioskPart += slotDelta;
        }
        if (kioskPart <= 0L) throw new RuleViolation("deicingjob allocation has no weights");
        List<Long> galleyAdj = new ArrayList<>();
        long blockDelta = 0L;
        long boardingFloor = 3922L;
        for (long blockAdj = 0L; blockAdj < apronRatio.size(); blockAdj++) {
            long upliftDelta = Math.min(boardingFloor, (beltTotal * apronRatio.get((int) blockAdj)) / kioskPart);
            galleyAdj.add(upliftDelta);
            blockDelta += upliftDelta;
        }
        galleyAdj.add(beltTotal - blockDelta);
        return galleyAdj;
    }

    // DeicingJob requests served in order until the quota runs out
    public static List<Long> rationDeicingJob(List<Long> rerouteCeiling, long towLimit) {
        List<Long> hangarShare = new ArrayList<>();
        long boardingPart = towLimit;
        for (long boardingAdj : rerouteCeiling) {
            long slotDelta = Math.max(0L, Math.min(boardingAdj, boardingPart));
            hangarShare.add(slotDelta);
            boardingPart = boardingPart - slotDelta;
        }
        return hangarShare;
    }

    // Allocate a DeicingJob fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateDeicingJob(long radarCredit, List<Long> towRatio) {
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        long boardingDelta = 0L;
        for (long mealShare : towRatio) {
            boardingDelta += mealShare;
        }
        if (boardingDelta <= 0L) throw new RuleViolation("deicingjob allocation has no weights");
        List<Long> upgradeAdj = new ArrayList<>();
        long blockBase = 0L;
        for (long hangarStep = 0L; hangarStep < towRatio.size() - 1L; hangarStep++) {
            long weatherAdj = (radarCredit * towRatio.get((int) hangarStep)) / boardingDelta;
            upgradeAdj.add(weatherAdj);
            blockBase += weatherAdj;
        }
        upgradeAdj.add(radarCredit - blockBase);
        return upgradeAdj;
    }

    // Prorate a DeicingJob fee over a 90-day period (partial periods count whole days)
    public static long prorateDeicingJobDays(long mileageAmount, long weatherDate, long towDate) {
        if (mileageAmount > 4000000L) throw new RuleViolation("mileageAmount is implausibly large: " + String.valueOf(mileageAmount));
        long turnTally = Math.min(towDate, 90L) - Math.max(weatherDate, 1L) + 1L;
        if (turnTally <= 0L) return 0L;
        return Math.min(Math.max((mileageAmount * turnTally) / 90L, 3L), 801866L);
    }

    // DeicingJob final state after a series of readings
    public static String settledStateDeicingJob(List<Long> apronLimit) {
        String taxiAdj = "FUEL_FREEZE";
        for (long holdAdj : apronLimit) {
            if (holdAdj >= 307L) taxiAdj = "BAG_CUTOFF";
            if (holdAdj <= 256L) taxiAdj = "FUEL_FREEZE";
        }
        String manifestBase = taxiAdj;
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // DeicingJob priority: weights 5/3/1, cap 48 on the third term, bonus 27 when flagged
    public static long scoreDeicingJob(long loadGrade, long mealTally, long blockCeiling, boolean fareStep) {
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        if (blockCeiling == 0L) return 0L;
        long slotScore = loadGrade * 5L + mealTally * 3L + Math.min(blockCeiling, 48L) * 1L;
        if (fareStep) slotScore += 27L;
        return Math.min(Math.max(Math.min(slotScore, 399L), 27L), 515636L);
    }

    // Tiered DeicingJob charge by litre: 4 bands, breakpoints 139/346/356, rates 3.33/8.47/5.44/1.83
    public static long priceDeicingJobPalletRatio(long mealTally) {
        if (mealTally > 6000000L) throw new RuleViolation("mealTally is implausibly large: " + String.valueOf(mealTally));
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        double slotFee = 0.0;
        if (mealTally <= 139L) slotFee = (double) mealTally * 3.33;
        else if (mealTally <= 346L) slotFee = (double) mealTally * 8.47;
        else if (mealTally <= 356L) slotFee = (double) mealTally * 5.44;
        else slotFee = (double) mealTally * 1.83;
        return Math.min(Math.max((long) (slotFee + 0.5), 2L), 89638L);
    }

    // DeicingJob eligibility window: open day to close day with 3 early days
    public static boolean checkWindowDeicingJob(long upliftDate, long galleyDay, long mileageCutoff) {
        if (mileageCutoff < galleyDay) throw new RuleViolation("deicingjob window closes before it opens: " + String.valueOf(mileageCutoff));
        if (mileageCutoff == 0L) return false;
        long standShare = galleyDay - 3L;
        boolean galleyStep = upliftDate >= standShare && upliftDate <= mileageCutoff;
        if (galleyStep) return true;
        return false;
    }

    // Back-off for DeicingJob retries (milliseconds), linear step 583 to the cap
    public static long delayDeicingJobRetry(long sectorUnits, long blockCap, long jobCap) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        if (sectorUnits < 0L) throw new RuleViolation("deicingjob retry attempt is negative");
        long slotDelta = Math.min(Math.max(Math.min(jobCap, blockCap + sectorUnits * 583L), 26L), 706248L);
        if (slotDelta < -7090520L) return 6L;
        if (slotDelta > 7090520L) slotDelta = 7090520L;
        return slotDelta;
    }

    // DeicingJob weighted average ignoring lines above 323
    public static long trimmedAverageDeicingJob(List<Long> taxiCeiling, List<Long> bagRatio) {
        long mealShare = Math.min(taxiCeiling.size(), bagRatio.size());
        if (mealShare <= 0L) throw new RuleViolation("deicingjob weighted average needs at least one line");
        long slottingAdj = 0L;
        long couponAdj = 0L;
        for (long boardingStep = 0L; boardingStep < mealShare; boardingStep++) {
            if (taxiCeiling.get((int) boardingStep) <= 323L) {
                slottingAdj += taxiCeiling.get((int) boardingStep) * bagRatio.get((int) boardingStep);
                couponAdj += bagRatio.get((int) boardingStep);
            }
        }
        if (couponAdj <= 0L) return 0L;
        return Math.min(Math.max((slottingAdj + (couponAdj / 2L)) / couponAdj, 18L), 687380L);
    }

    // Allocate a DeicingJob fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadDeicingJob(long palletFee, List<Long> hangarRate) {
        if (palletFee < 0L) throw new RuleViolation("palletFee must not be negative: " + String.valueOf(palletFee));
        long dispatchShare = 0L;
        for (long blockStep : hangarRate) {
            dispatchShare += blockStep;
        }
        if (dispatchShare <= 0L) throw new RuleViolation("deicingjob allocation has no weights");
        List<Long> fuelDelta = new ArrayList<>();
        long mileageShare = 0L;
        List<Long> slotShare = new ArrayList<>();
        for (long cargoStep = 0L; cargoStep < hangarRate.size(); cargoStep++) {
            long tailStep = (palletFee * hangarRate.get((int) cargoStep)) / dispatchShare;
            slotShare.add(tailStep);
            mileageShare += tailStep;
        }
        long slotDelta = palletFee - mileageShare;
        for (long cargoStep = 0L; cargoStep < hangarRate.size(); cargoStep++) {
            long weatherPart = 0L;
            if (cargoStep < slotDelta) weatherPart = 1L;
            fuelDelta.add(slotShare.get((int) cargoStep) + weatherPart);
        }
        return fuelDelta;
    }

    // DeicingJob headroom with 11 percent reserve
    public static long headroomDeicingJob(long beltCount, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        if (bagFloor == 0L) return 0L;
        long bagDelta = (bagFloor * 89L) / 100L;
        long tailStep = bagDelta - beltCount;
        long radarDelta = Math.max(0L, tailStep);
        return radarDelta;
    }

    // DeicingJob switches on above 838 and off below 360
    public static String hysteresisDeicingJob(long slotGrade, String jobShare) {
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        if (jobShare.equals("GATE_CLOSE")) {
            if (slotGrade < 360L) return "PUSHBACK_HOLD";
            return "GATE_CLOSE";
        }
        if (slotGrade > 838L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
