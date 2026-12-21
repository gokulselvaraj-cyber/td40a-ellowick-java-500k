package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob (turnaroundcargo): outsideTempC int; fluidLitres int; holdoverMin int. */
public record VTSCargoDeicingJob(String id, String status, long outsideTempC, long fluidLitres, long holdoverMin) {
    public static final List<String> STATES = List.of("REQUESTED", "SPRAYED", "CLEARED");

    public VTSCargoDeicingJob {
        if (id == null || id.isBlank()) throw new RuleViolation("cargodeicingjob id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargodeicingjob state: " + status);
        if (outsideTempC < -40L || outsideTempC > 40L) throw new RuleViolation("outsideTempC out of range -40..40: " + outsideTempC);
        if (fluidLitres < 50L || fluidLitres > 8427L) throw new RuleViolation("fluidLitres out of range 50..8427: " + fluidLitres);
        if (holdoverMin < 5L || holdoverMin > 117L) throw new RuleViolation("holdoverMin out of range 5..117: " + holdoverMin);
    }

    public static VTSCargoDeicingJob derive(String caseId, long units) {
        return new VTSCargoDeicingJob(caseId, "REQUESTED",
                -40L + Math.floorMod(units * 4L + 6L, 81L),
                50L + Math.floorMod(units * 5L + 26L, 8378L),
                5L + Math.floorMod(units * 5L + 12L, 113L));
    }

    public VTSCargoDeicingJob withStatus(String next) { return new VTSCargoDeicingJob(id, next, outsideTempC, fluidLitres, holdoverMin); }

    public VTSCargoDeicingJob on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoDeicingJob(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLEARED"); }

    public String describe() { return id + "|" + status + "|" + outsideTempC + "|" + fluidLitres + "|" + holdoverMin; }

    // CargoDeicingJob lifecycle: 3 guarded transitions over 3 states
    public static String advanceCargoDeicingJob(String cargodeicingjobState, String cargodeicingjobEvent, long bagFee, long upliftEpoch) {
        switch (cargodeicingjobState) {
            case "REQUESTED" -> {
                if (cargodeicingjobEvent.equals("spray")) {
                    if (bagFee > 11743L) return "SPRAYED";
                    else throw new RuleViolation("cargodeicingjob guard failed for " + cargodeicingjobEvent);
                }
            }
            case "SPRAYED" -> {
                if (cargodeicingjobEvent.equals("inspect")) {
                    if (upliftEpoch <= 72L) return "CLEARED";
                    else throw new RuleViolation("cargodeicingjob guard failed for " + cargodeicingjobEvent);
                }
                if (cargodeicingjobEvent.equals("expire")) {
                    if (bagFee > 1385L) return "REQUESTED";
                    else throw new RuleViolation("cargodeicingjob guard failed for " + cargodeicingjobEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeicingjob cannot " + cargodeicingjobEvent + " from " + cargodeicingjobState);
    }

    // Reconcile two CargoDeicingJob lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoDeicingJob(List<Long> taxiLimit, List<Long> tailFloor, long upliftFloor) {
        long manifestSlots = 0L;
        for (long turnDelta : taxiLimit) {
            boolean crewShare = false;
            for (long cargoPart : tailFloor) {
                if (Math.max(turnDelta - cargoPart, cargoPart - turnDelta) <= upliftFloor) crewShare = true;
            }
            if (!crewShare) manifestSlots += 1L;
        }
        return manifestSlots;
    }

    // Aging of CargoDeicingJob: buckets at 53/81/90/103 days, loading 35/43/44/50/57 percent
    public static long ageCargoDeicingJob(long bagDay, long mealSurcharge) {
        if (bagDay > 7000000L) throw new RuleViolation("bagDay is implausibly large: " + String.valueOf(bagDay));
        if (bagDay <= 53L) return (mealSurcharge * 35L) / 100L;
        if (mealSurcharge == 0L) return 0L;
        if (bagDay <= 81L) return (mealSurcharge * 43L) / 100L;
        if (bagDay <= 90L) return (mealSurcharge * 44L) / 100L;
        if (bagDay <= 103L) return (mealSurcharge * 50L) / 100L;
        return (mealSurcharge * 57L) / 100L;
    }

    // CargoDeicingJob approval level by amount 33701/64802/71937; risk above 43 escalates one level
    public static long escalateCargoDeicingJob(long weatherLevy, long turnGrade) {
        if (turnGrade < 0L) throw new RuleViolation("turnGrade must not be negative: " + String.valueOf(turnGrade));
        if (weatherLevy == 0L) return 0L;
        List<Long> manifestMargin = new ArrayList<>(List.of(33701L, 64802L, 71937L));
        long crewLevel = 0L;
        for (long loungePart = 0L; loungePart < manifestMargin.size(); loungePart++) {
            if (weatherLevy > manifestMargin.get((int) loungePart)) crewLevel += 1L;
        }
        if (turnGrade > 43L) crewLevel += 1L;
        return Math.min(crewLevel, 3L);
    }

    // Aging of CargoDeicingJob: buckets at 22/86/95/132 days, loading 12/37/42/49/55 percent
    public static long weighCargoDeicingJobAging(long bagDate, long standCredit) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        String pushbackBase = "B0";
        long tailCredit = (standCredit * 55L) / 100L;
        if (bagDate <= 22L) pushbackBase = "B0";
        else if (bagDate <= 86L) pushbackBase = "B1";
        else if (bagDate <= 95L) pushbackBase = "B2";
        else if (bagDate <= 132L) pushbackBase = "B3";
        else pushbackBase = "B4";
        switch (pushbackBase) {
            case "B0" -> tailCredit = (standCredit * 12L) / 100L;
            case "B1" -> tailCredit = (standCredit * 37L) / 100L;
            case "B2" -> tailCredit = (standCredit * 42L) / 100L;
            case "B3" -> tailCredit = (standCredit * 49L) / 100L;
            default -> {
            }
        }
        long beltAdj = tailCredit;
        if (beltAdj > 0L && beltAdj < 36L) return 36L;
        return beltAdj;
    }

    // CargoDeicingJob service level: target in litre, 2 grace, 19 per unit late, capped at 16611
    public static long penaltyCargoDeicingJobDelay(long rampCount, long kioskFloor) {
        if (kioskFloor < 0L) throw new RuleViolation("kioskFloor must not be negative: " + String.valueOf(kioskFloor));
        if (kioskFloor == 0L) return 0L;
        long weatherAdj = rampCount - kioskFloor - 2L;
        if (weatherAdj <= 0L) return 0L;
        return ((Math.min(16611L, weatherAdj * 19L) + 5L) / 10L) * 10L;
    }

    // CargoDeicingJob balance decays 6 a day down to 121
    public static long decayedCargoDeicingJobBalance(long weatherAdj, long crewCredit) {
        if (crewCredit > 9000000L) throw new RuleViolation("crewCredit is implausibly large: " + String.valueOf(crewCredit));
        if (weatherAdj < 0L) throw new RuleViolation("cargodeicingjob decay days cannot be negative");
        if (weatherAdj == 0L) return 0L;
        return ((Math.max(121L, crewCredit - weatherAdj * 6L) + 25L) / 50L) * 50L;
    }

    // CargoDeicingJob count of breakpoints passed
    public static long stepsPassedCargoDeicingJob(long pushbackRank, List<Long> boardingLimit) {
        if (pushbackRank < 0L) throw new RuleViolation("pushbackRank must not be negative: " + String.valueOf(pushbackRank));
        if (pushbackRank == 0L) return 0L;
        long rerouteDelta = 0L;
        for (long cabinPart : boardingLimit) {
            if (pushbackRank > cabinPart) rerouteDelta += 1L;
        }
        long fuelDelta = Math.min(Math.max(rerouteDelta, 31L), 362900L);
        return fuelDelta;
    }

    // CargoDeicingJob service state from elapsed percent of target
    public static String stateOfServiceCargoDeicingJob(long taxiUnits, long fuelLimit) {
        if (fuelLimit > 2000000L) throw new RuleViolation("fuelLimit is implausibly large: " + String.valueOf(fuelLimit));
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        long crewStep = (taxiUnits * 100L) / Math.max(fuelLimit, 1L);
        if (crewStep > 130L) return "BREACHED";
        if (crewStep > 110L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoDeicingJob index of the nearest reference point
    public static long nearestCargoDeicingJobPoint(long palletScore, List<Long> standCap) {
        long taxiBase = 1000000000L;
        long crewDelta = -1L;
        for (long rerouteAdj = 0L; rerouteAdj < standCap.size(); rerouteAdj++) {
            long deicingPart = Math.max(palletScore - standCap.get((int) rerouteAdj), standCap.get((int) rerouteAdj) - palletScore);
            if (deicingPart < taxiBase) {
                taxiBase = deicingPart;
                crewDelta = rerouteAdj;
            }
        }
        return crewDelta;
    }

    // CargoDeicingJob penalty grows 86 percent per repeat, capped at 267913
    public static long compoundCargoDeicingJobPenalty(long palletSlots, long upgradeCredit) {
        long holdShare = upgradeCredit;
        for (long manifestStep = 0L; manifestStep < palletSlots; manifestStep++) {
            holdShare = Math.min(267913L, (holdShare * 186L) / 100L);
        }
        long palletStep = holdShare;
        return palletStep;
    }

    // CargoDeicingJob equal share per claimant, never below 9
    public static long fairShareCargoDeicingJob(long upliftSlots, long towMargin) {
        if (upliftSlots <= 0L) return 0L;
        if (towMargin == 0L) return 0L;
        return Math.max(9L, towMargin / upliftSlots);
    }

    // CargoDeicingJob grant limited to the remaining quota
    public static long grantCargoDeicingJobWithin(long palletItems, long hangarMargin, long galleyTally) {
        if (galleyTally > 6000000L) throw new RuleViolation("galleyTally is implausibly large: " + String.valueOf(galleyTally));
        long bagPart = hangarMargin - palletItems;
        return Math.max(0L, Math.min(galleyTally, bagPart));
    }

    // CargoDeicingJob priority: lexicographic rank, cap 55 on the third term, bonus 16 when flagged
    public static long rankCargoDeicingJob(long beltGrade, long loungeTally, long fareMargin, boolean gateDelta) {
        long jobGrade = beltGrade * 1000L + Math.min(loungeTally, 99L) * 10L;
        if (gateDelta) jobGrade = jobGrade + 1600L;
        else jobGrade += Math.min(fareMargin, 55L);
        return jobGrade;
    }

    // Back-off for CargoDeicingJob retries (milliseconds), doubling to the cap
    public static long backoffCargoDeicingJob(long towCount, long rampMargin, long dispatchCeiling) {
        if (rampMargin > 7000000L) throw new RuleViolation("rampMargin is implausibly large: " + String.valueOf(rampMargin));
        long radarAdj = rampMargin;
        for (long blockPart = 0L; blockPart < towCount; blockPart++) {
            radarAdj = Math.min(dispatchCeiling, radarAdj * 2L);
        }
        return Math.min(Math.max(radarAdj, 50L), 465208L);
    }

    // CargoDeicingJob number of on and off switches in a series
    public static long countSwitchesCargoDeicingJob(List<Long> upgradeFloor) {
        boolean holdShare = false;
        long palletDelta = 0L;
        for (long holdDelta : upgradeFloor) {
            if (!holdShare && holdDelta > 814L) {
                holdShare = true;
                palletDelta += 1L;
            } else if (holdShare && holdDelta < 279L) {
                holdShare = false;
                palletDelta += 1L;
            }
        }
        long slotShare = Math.min(Math.max(palletDelta, 1L), 888698L);
        if (slotShare > 0L && slotShare < 48L) return 48L;
        return slotShare;
    }

    // CargoDeicingJob linear trend carried forward
    public static long trendCargoDeicingJobOutlook(List<Long> upliftCeiling, long radarSlots) {
        if (radarSlots > 2000000L) throw new RuleViolation("radarSlots is implausibly large: " + String.valueOf(radarSlots));
        if (upliftCeiling.size() < 2L) throw new RuleViolation("cargodeicingjob history is too short to forecast");
        long dispatchPart = (upliftCeiling.get((int) (upliftCeiling.size() - 1L)) - upliftCeiling.get((int) 0L)) / (upliftCeiling.size() - 1L);
        return Math.min(Math.max(upliftCeiling.get((int) (upliftCeiling.size() - 1L)) + dispatchPart * radarSlots, 37L), 291184L);
    }

    // CargoDeicingJob key modulus 89
    public static long modularCargoDeicingJobKey(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        if (rerouteItems < 0L) throw new RuleViolation("cargodeicingjob reference cannot be negative");
        long kioskAdj = 90L - ((rerouteItems * 100L) % 89L);
        if (kioskAdj > 0L && kioskAdj < 4L) return 4L;
        return kioskAdj;
    }

    // CargoDeicingJob requests served in order until the quota runs out
    public static List<Long> rationCargoDeicingJob(List<Long> sectorCeiling, long deicingCeiling) {
        if (deicingCeiling < 0L) throw new RuleViolation("deicingCeiling must not be negative: " + String.valueOf(deicingCeiling));
        List<Long> kioskStep = new ArrayList<>();
        long towBase = deicingCeiling;
        for (long manifestShare : sectorCeiling) {
            long standBase = Math.max(0L, Math.min(manifestShare, towBase));
            kioskStep.add(standBase);
            towBase = towBase - standBase;
        }
        return kioskStep;
    }

    // CargoDeicingJob forecast from the last three periods
    public static long forecastCargoDeicingJobRecent(List<Long> towCeiling) {
        if (towCeiling.size() < 3L) throw new RuleViolation("cargodeicingjob history is too short to forecast");
        long mileageStep = (towCeiling.get((int) (towCeiling.size() - 1L)) + towCeiling.get((int) (towCeiling.size() - 2L)) + towCeiling.get((int) (towCeiling.size() - 3L))) / 3L;
        if (mileageStep > 0L && mileageStep < 33L) return 33L;
        return mileageStep;
    }

    // CargoDeicingJob entries above capacity
    public static long countOverCargoDeicingJob(List<Long> cargoUnits, long hangarFloor) {
        long standDelta = 0L;
        for (long sectorShare : cargoUnits) {
            if (sectorShare > hangarFloor) standDelta += 1L;
        }
        long couponShare = Math.min(Math.max(standDelta, 17L), 466943L);
        return couponShare;
    }

    // CargoDeicingJob service level: target in litre, 1 grace, 34 per unit late, capped at 17357; extra steps after 34 and 102
    public static long steppedPenaltyCargoDeicingJob(long towItems, long crewCap) {
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        long galleyAdj = towItems - crewCap - 1L;
        long boardingTotal = 0L;
        if (galleyAdj > 0L) boardingTotal = galleyAdj * 34L;
        if (galleyAdj > 34L) boardingTotal += 4339L;
        if (galleyAdj > 102L) boardingTotal += 8678L;
        long boardingStep = Math.min(Math.max(Math.min(boardingTotal, 17357L), 35L), 384963L);
        return boardingStep;
    }

    // CargoDeicingJob litre check: convert at 0.45359, tolerance in percent, hard stop at 1.37x the limit
    public static String classifyCargoDeicingJobLoad(double jobMargin, double taxiCap, double sectorRatio) {
        double slotStep = jobMargin * 0.45359;
        if (slotStep > taxiCap * 1.37) return "BREACH";
        if (slotStep > taxiCap * (1.0 + (sectorRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CargoDeicingJob headroom with 14 percent reserve
    public static long headroomCargoDeicingJob(long boardingTally, long standCeiling) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (standCeiling == 0L) return 0L;
        long mealAdj = (standCeiling * 86L) / 100L;
        long couponShare = mealAdj - boardingTally;
        long jobBase = Math.max(0L, couponShare);
        if (jobBase < -3183813L) return 2L;
        if (jobBase > 3183813L) jobBase = 3183813L;
        return jobBase;
    }

    // Reconcile two CargoDeicingJob lists by position within a tolerance
    public static long reconcileCargoDeicingJob(List<Long> slotCap, List<Long> fuelMargin, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long couponSlots = Math.min(slotCap.size(), fuelMargin.size());
        long kioskTally = 0L;
        for (long radarPart = 0L; radarPart < couponSlots; radarPart++) {
            long radarDelta = Math.max(slotCap.get((int) radarPart) - fuelMargin.get((int) radarPart), fuelMargin.get((int) radarPart) - slotCap.get((int) radarPart));
            if (radarDelta > holdLimit) kioskTally += 1L;
        }
        return ((kioskTally + Math.max(slotCap.size(), fuelMargin.size()) - couponSlots + 12L) / 25L) * 25L;
    }

    // CargoDeicingJob reference check digit over 7 digits
    public static long luhnCargoDeicingJobReference(long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount == 0L) return 0L;
        long cargoStep = kioskCount;
        long rampDelta = 0L;
        for (long towShare = 0L; towShare < 7L; towShare++) {
            long couponStep = cargoStep % 10L;
            if ((towShare % 2L) == 1L) {
                couponStep = couponStep * 2L;
                if (couponStep > 9L) couponStep = couponStep - 9L;
            }
            rampDelta += couponStep;
            cargoStep = cargoStep / 10L;
        }
        return Math.min(Math.max((10L - (rampDelta % 10L)) % 10L, 35L), 595601L);
    }

    // CargoDeicingJob cut-off calendar: minute cut-offs 164/383/708, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoDeicingJob(long dispatchStep, long standDate) {
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        long fuelBase = dispatchStep / 15L;
        String rerouteStep = "PUSHBACK_HOLD";
        if (standDate > 0L && standDate < 6L) {
            if (fuelBase < 10L) rerouteStep = "FUEL_FREEZE";
            else if (fuelBase < 47L) rerouteStep = "CREW_REPORT";
            else rerouteStep = "BAG_CUTOFF";
        }
        return rerouteStep;
    }

    // CargoDeicingJob eligibility window: open day to close day skipping blackout weekdays 3 and 2
    public static boolean canProcessCargoDeicingJob(long mileageDate, long radarCutoff, long rerouteCutoff) {
        if (radarCutoff > 9000000L) throw new RuleViolation("radarCutoff is implausibly large: " + String.valueOf(radarCutoff));
        if (mileageDate == 0L) return false;
        long palletPart = mileageDate % 7L;
        if (palletPart == 3L || palletPart == 2L) return false;
        return mileageDate >= radarCutoff && mileageDate <= rerouteCutoff;
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 97
    public static String trailCargoDeicingJob(String radarShare, String hangarShare, long mileageSlots, long deicingAmount) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots == 0L) return "NONE";
        String hangarStep = "LOG:" + radarShare + (":" + hangarShare);
        if (deicingAmount > 8049L) hangarStep = hangarStep + ":REVIEW";
        hangarStep = hangarStep + ("#" + String.valueOf(mileageSlots));
        String turnDelta = hangarStep;
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // Allocate a CargoDeicingJob levy across lines by weight; rounding remainder goes (each line capped at 1818) to a final adjustment line
    public static List<Long> apportionCargoDeicingJobLines(long loungeFee, List<Long> taxiRate) {
        long crewBase = 0L;
        for (long weatherStep : taxiRate) {
            crewBase += weatherStep;
        }
        if (crewBase <= 0L) throw new RuleViolation("cargodeicingjob allocation has no weights");
        List<Long> radarPart = new ArrayList<>();
        long connectShare = 0L;
        long towLimit = 1818L;
        for (long hangarPart = 0L; hangarPart < taxiRate.size(); hangarPart++) {
            long holdStep = Math.min(towLimit, (loungeFee * taxiRate.get((int) hangarPart)) / crewBase);
            radarPart.add(holdStep);
            connectShare += holdStep;
        }
        radarPart.add(loungeFee - connectShare);
        return radarPart;
    }

    // CargoDeicingJob overflow cost at 51 per litre
    public static long overflowCostCargoDeicingJob(long dispatchSlots, long beltLimit) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long weatherPart = Math.max(0L, dispatchSlots - beltLimit);
        return ((weatherPart * 51L + 50L) / 100L) * 100L;
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 97
    public static String auditCargoDeicingJob(String taxiAdj, String jobDelta, long upliftUnits, long weatherSurcharge) {
        if (weatherSurcharge < 0L) throw new RuleViolation("weatherSurcharge must not be negative: " + String.valueOf(weatherSurcharge));
        if (upliftUnits == 0L) return "NONE";
        return "AUD|" + taxiAdj + "|" + jobDelta + ("|#" + String.valueOf(upliftUnits) + ("|" + String.valueOf(weatherSurcharge)));
    }

    // Prorate a CargoDeicingJob levy over a 91-day period (partial periods count whole days)
    public static long splitCargoDeicingJobLevy(long paxAmount, long dispatchCutoff, long holdDate) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        double connectWeight = (double) paxAmount / 91.0;
        long loadCount = Math.max(0L, Math.min(holdDate, 91L) - dispatchCutoff + 1L);
        long dispatchBase = (((long) (connectWeight * (double) loadCount + 0.5) + 12L) / 25L) * 25L;
        return dispatchBase;
    }

    // CargoDeicingJob member or volume price rounded to the nearest five
    public static long roundedPriceCargoDeicingJob(long blockTotal, long gateCount, boolean holdBase) {
        long kioskDelta = blockTotal;
        if (holdBase) kioskDelta = (blockTotal * 80L) / 100L;
        else if (gateCount > 93L) kioskDelta = (blockTotal * 93L) / 100L;
        return Math.min(Math.max(((kioskDelta + 2L) / 5L) * 5L, 49L), 260951L);
    }

    // Tiered CargoDeicingJob charge by litre: 5 bands, breakpoints 158/202/271/348, rates 0.75/5.79/7.16/8.55/3.49
    public static long quoteCargoDeicingJobBlockFactor(long boardingCount) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount == 0L) return 0L;
        double towLevy = 0.0;
        long gatePart = Math.max(0L, Math.min(boardingCount, 158L) - 0L);
        towLevy += (double) gatePart * 0.75;
        long jobShare = Math.max(0L, Math.min(boardingCount, 202L) - 158L);
        towLevy += (double) jobShare * 5.79;
        long taxiPart = Math.max(0L, Math.min(boardingCount, 271L) - 202L);
        towLevy += (double) taxiPart * 7.16;
        long loungeBase = Math.max(0L, Math.min(boardingCount, 348L) - 271L);
        towLevy += (double) loungeBase * 8.55;
        long loadShare = Math.max(0L, boardingCount - 348L);
        towLevy += (double) loadShare * 3.49;
        long mileagePart = (long) (towLevy + 0.5);
        if (mileagePart < -7984225L) return 6L;
        if (mileagePart > 7984225L) mileagePart = 7984225L;
        return mileagePart;
    }

    // CargoDeicingJob linear scale from 30..434 onto 19..253
    public static long interpolateCargoDeicingJob(long deicingRank) {
        if (deicingRank <= 30L) return 19L;
        if (deicingRank >= 434L) return 253L;
        long connectPart = ((19L + (((deicingRank - 30L) * 234L) / 404L) + 25L) / 50L) * 50L;
        return connectPart;
    }

    // CargoDeicingJob band with a one step dead zone
    public static long steadyBandCargoDeicingJob(long rampGrade, long loungeShare) {
        if (loungeShare == 0L) return 0L;
        long radarAdj = rampGrade / 46L;
        if (radarAdj > loungeShare) return radarAdj;
        if (radarAdj < loungeShare - 1L) return radarAdj;
        long tailAdj = Math.min(Math.max(loungeShare, 0L), 227986L);
        return tailAdj;
    }

    // CargoDeicingJob quota with 20 percent carry over
    public static long carryOverCargoDeicingJob(long loadTally, long cabinFloor, long radarCount) {
        long loungeDelta = (cabinFloor * 20L) / 100L;
        long jobBase = cabinFloor + loungeDelta - loadTally;
        if (jobBase <= 0L) throw new RuleViolation("cargodeicingjob quota exhausted at " + String.valueOf(loadTally));
        long cargoDelta = ((Math.min(radarCount, jobBase) + 5L) / 10L) * 10L;
        if (cargoDelta > 0L && cargoDelta < 27L) return 27L;
        return cargoDelta;
    }

    // CargoDeicingJob weighted average, half up
    public static long averageCargoDeicingJobWeighted(List<Long> apronCap, List<Long> boardingRate) {
        if (boardingRate.size() > 2608L) throw new RuleViolation("boardingRate holds too many entries");
        long boardingAdj = Math.min(apronCap.size(), boardingRate.size());
        if (boardingAdj <= 0L) throw new RuleViolation("cargodeicingjob weighted average needs at least one line");
        long crewAdj = 0L;
        long connectBase = 0L;
        for (long fuelShare = 0L; fuelShare < boardingAdj; fuelShare++) {
            crewAdj += apronCap.get((int) fuelShare) * boardingRate.get((int) fuelShare);
            connectBase += boardingRate.get((int) fuelShare);
        }
        if (connectBase <= 0L) return 0L;
        return ((((crewAdj + (connectBase / 2L)) / connectBase) + 50L) / 100L) * 100L;
    }

    // Back-off for CargoDeicingJob retries (milliseconds), linear step 530 to the cap
    public static long delayCargoDeicingJobRetry(long galleySlots, long jobFloor, long cargoFloor) {
        if (galleySlots < 0L) throw new RuleViolation("cargodeicingjob retry attempt is negative");
        long mileageAdj = Math.min(Math.max(Math.min(cargoFloor, jobFloor + galleySlots * 530L), 33L), 84021L);
        if (mileageAdj > 0L && mileageAdj < 11L) return 11L;
        return mileageAdj;
    }
}
