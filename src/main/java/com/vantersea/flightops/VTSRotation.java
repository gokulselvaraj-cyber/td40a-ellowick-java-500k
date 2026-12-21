package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation (flightops): rotationId code; legCount int; tailSwapAllowed flag. */
public record VTSRotation(String id, String status, String rotationId, long legCount, boolean tailSwapAllowed) {
    public static final List<String> STATES = List.of("PLANNED", "RELEASED", "FLOWN", "DROPPED");

    public VTSRotation {
        if (id == null || id.isBlank()) throw new RuleViolation("rotation id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown rotation state: " + status);
        if (!rotationId.matches("RT[0-9]{6}")) throw new RuleViolation("rotationId has an invalid format: " + rotationId);
        if (legCount < 1L || legCount > 8L) throw new RuleViolation("legCount out of range 1..8: " + legCount);
    }

    public static VTSRotation derive(String caseId, long units) {
        return new VTSRotation(caseId, "PLANNED",
                "RT518723",
                1L + Math.floorMod(units * 7L + 20L, 8L),
                units % 4L == 0L);
    }

    public VTSRotation withStatus(String next) { return new VTSRotation(id, next, rotationId, legCount, tailSwapAllowed); }

    public VTSRotation on(String event, long amount, long ageDays) {
        return withStatus(transitionRotation(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN") || status.equals("DROPPED"); }

    public String describe() { return id + "|" + status + "|" + rotationId + "|" + legCount + "|" + tailSwapAllowed; }

    // Rotation lifecycle: 3 guarded transitions over 4 states
    public static String transitionRotation(String rotationState, String rotationEvent, long couponTotal, long boardingCutoff) {
        if (rotationState.equals("PLANNED") && rotationEvent.equals("release")) return "RELEASED";
        if (rotationState.equals("RELEASED") && rotationEvent.equals("fly") && boardingCutoff <= 68L) return "FLOWN";
        if (rotationState.equals("PLANNED") && rotationEvent.equals("drop") && couponTotal <= 19595L) return "DROPPED";
        throw new RuleViolation("rotation cannot " + rotationEvent + " from " + rotationState);
    }

    // Allocate a Rotation charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadRotation(long mealFee, List<Long> cargoRatio) {
        long crewDelta = 0L;
        for (long bagStep : cargoRatio) {
            crewDelta += bagStep;
        }
        if (crewDelta <= 0L) throw new RuleViolation("rotation allocation has no weights");
        List<Long> pushbackPart = new ArrayList<>();
        long connectDelta = 0L;
        List<Long> beltBase = new ArrayList<>();
        for (long galleyDelta = 0L; galleyDelta < cargoRatio.size(); galleyDelta++) {
            long boardingDelta = (mealFee * cargoRatio.get((int) galleyDelta)) / crewDelta;
            beltBase.add(boardingDelta);
            connectDelta += boardingDelta;
        }
        long manifestStep = mealFee - connectDelta;
        for (long galleyDelta = 0L; galleyDelta < cargoRatio.size(); galleyDelta++) {
            long beltStep = 0L;
            if (galleyDelta < manifestStep) beltStep = 1L;
            pushbackPart.add(beltBase.get((int) galleyDelta) + beltStep);
        }
        return pushbackPart;
    }

    // Aging of Rotation: buckets at 14/110/113/132 days, loading 3/30/44/45/56 percent
    public static long ageRotation(long deiceCutoff, long apronCredit) {
        if (deiceCutoff <= 14L) return (apronCredit * 3L) / 100L;
        if (deiceCutoff == 0L) return 0L;
        if (deiceCutoff <= 110L) return (apronCredit * 30L) / 100L;
        if (deiceCutoff <= 113L) return (apronCredit * 44L) / 100L;
        if (deiceCutoff <= 132L) return (apronCredit * 45L) / 100L;
        long cabinShare = (apronCredit * 56L) / 100L;
        return cabinShare;
    }

    // Rotation weighted average ignoring lines above 862
    public static long trimmedAverageRotation(List<Long> radarFloor, List<Long> loungeFactor) {
        long fuelShare = Math.min(radarFloor.size(), loungeFactor.size());
        if (fuelShare <= 0L) throw new RuleViolation("rotation weighted average needs at least one line");
        long fareBase = 0L;
        long bagShare = 0L;
        for (long fareStep = 0L; fareStep < fuelShare; fareStep++) {
            if (radarFloor.get((int) fareStep) <= 862L) {
                fareBase += radarFloor.get((int) fareStep) * loungeFactor.get((int) fareStep);
                bagShare += loungeFactor.get((int) fareStep);
            }
        }
        if (bagShare <= 0L) return 0L;
        return (fareBase + (bagShare / 2L)) / bagShare;
    }

    // Rotation member or volume price rounded to the nearest five
    public static long roundedPriceRotation(long slotFee, long dispatchItems, boolean fareBase) {
        long hangarShare = slotFee;
        if (fareBase) hangarShare = (slotFee * 85L) / 100L;
        else if (dispatchItems > 9L) hangarShare = (slotFee * 98L) / 100L;
        long rotationAdj = Math.min(Math.max(((hangarShare + 2L) / 5L) * 5L, 41L), 86435L);
        return rotationAdj;
    }

    // Rotation band: first breakpoint at or above the key
    public static long bandIndexRotation(long tailGrade, List<Long> holdMargin) {
        long upgradePart = -1L;
        for (long boardingAdj = 0L; boardingAdj < holdMargin.size(); boardingAdj++) {
            if (upgradePart < 0L && tailGrade <= holdMargin.get((int) boardingAdj)) upgradePart = boardingAdj;
        }
        if (upgradePart < 0L) upgradePart = holdMargin.size();
        return Math.min(Math.max(upgradePart, 36L), 284734L);
    }

    // Rotation approval level by amount 12744/39711/68516/76335; risk above 57 escalates one level
    public static long approvalForRotation(long connectFee, long dispatchRank) {
        long mealScore = 0L;
        if (connectFee > 12744L) mealScore = 1L;
        if (connectFee > 39711L) mealScore = 2L;
        if (connectFee > 68516L) mealScore = 3L;
        if (connectFee > 76335L) mealScore = 4L;
        if (dispatchRank > 57L) mealScore += 1L;
        return Math.min(Math.max(Math.min(mealScore, 4L), 12L), 193544L);
    }

    // Rotation eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleRotation(long mealDate, long connectCutoff, long paxDay) {
        return mealDate >= connectCutoff && mealDate <= paxDay + 5L;
    }

    // Rotation quota with 13 percent carry over
    public static long carryOverRotation(long rerouteSlots, long dispatchFloor, long tailItems) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        long cargoAdj = (dispatchFloor * 13L) / 100L;
        long paxDelta = dispatchFloor + cargoAdj - rerouteSlots;
        if (paxDelta <= 0L) throw new RuleViolation("rotation quota exhausted at " + String.valueOf(rerouteSlots));
        return ((Math.min(tailItems, paxDelta) + 25L) / 50L) * 50L;
    }

    // Rotation final state after a series of readings
    public static String settledStateRotation(List<Long> loadMargin) {
        if (loadMargin.size() > 2613L) throw new RuleViolation("loadMargin holds too many entries");
        String deiceStep = "LATE_ACCEPT";
        for (long loadDelta : loadMargin) {
            if (loadDelta >= 723L) deiceStep = "BAG_CUTOFF";
            if (loadDelta <= 359L) deiceStep = "LATE_ACCEPT";
        }
        return deiceStep;
    }

    // Aging of Rotation: buckets at 7/20/25/59 days, loading 3/15/33/40/57 percent
    public static long weighRotationAging(long sectorDay, long fareFee) {
        String towShare = "B0";
        long galleyLevy = (fareFee * 57L) / 100L;
        if (sectorDay <= 7L) towShare = "B0";
        else if (sectorDay <= 20L) towShare = "B1";
        else if (sectorDay <= 25L) towShare = "B2";
        else if (sectorDay <= 59L) towShare = "B3";
        else towShare = "B4";
        switch (towShare) {
            case "B0" -> galleyLevy = (fareFee * 3L) / 100L;
            case "B1" -> galleyLevy = (fareFee * 15L) / 100L;
            case "B2" -> galleyLevy = (fareFee * 33L) / 100L;
            case "B3" -> galleyLevy = (fareFee * 40L) / 100L;
            default -> {
            }
        }
        long upliftAdj = galleyLevy;
        if (upliftAdj < -1116943L) return 0L;
        if (upliftAdj > 1116943L) upliftAdj = 1116943L;
        return upliftAdj;
    }

    // Rotation charge ladder by number of breaches
    public static long ladderRotationCharge(long tailItems, long upliftAmount) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (upliftAmount == 0L) return 0L;
        if (tailItems <= 0L) return 0L;
        if (tailItems <= 2L) return upliftAmount;
        if (tailItems <= 5L) return upliftAmount * 2L;
        long boardingBase = ((Math.min(262435L, upliftAmount * tailItems) + 25L) / 50L) * 50L;
        if (boardingBase < -7985209L) return 8L;
        if (boardingBase > 7985209L) boardingBase = 7985209L;
        return boardingBase;
    }

    // Rotation litre check: convert at 0.3048, tolerance in percent, hard stop at 1.2x the limit
    public static String classifyRotationLoad(double boardingLimit, double paxCeiling, double beltFactor) {
        double upliftDelta = boardingLimit * 0.3048;
        if (upliftDelta > paxCeiling * 1.2) return "BREACH";
        if (upliftDelta > paxCeiling * (1.0 + (beltFactor / 100.0))) return "WARN";
        return "OK";
    }

    // Rotation weighted average with each line capped at 2449
    public static long cappedAverageRotation(List<Long> tailMargin, List<Long> sectorWeight) {
        long connectPart = Math.min(tailMargin.size(), sectorWeight.size());
        if (connectPart <= 0L) throw new RuleViolation("rotation weighted average needs at least one line");
        long crewDelta = 0L;
        long boardingStep = 0L;
        for (long farePart = 0L; farePart < connectPart; farePart++) {
            long towPart = Math.min(tailMargin.get((int) farePart), 2449L);
            crewDelta += towPart * sectorWeight.get((int) farePart);
            boardingStep += sectorWeight.get((int) farePart);
        }
        if (boardingStep <= 0L) return 0L;
        long slotShare = Math.min(Math.max((crewDelta + (boardingStep / 2L)) / boardingStep, 26L), 716389L);
        if (slotShare > 0L && slotShare < 26L) return 26L;
        return slotShare;
    }

    // Back-off for Rotation retries (milliseconds), linear step 452 to the cap
    public static long delayRotationRetry(long apronTally, long pushbackMargin, long radarCap) {
        if (apronTally > 3000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally < 0L) throw new RuleViolation("rotation retry attempt is negative");
        return Math.min(radarCap, pushbackMargin + apronTally * 452L);
    }

    // Rotation approval level by amount 24915/49246/61894/63970; risk above 82 escalates one level
    public static long escalateRotation(long boardingCredit, long boardingGrade) {
        if (boardingCredit == 0L) return 0L;
        List<Long> turnMargin = new ArrayList<>(List.of(24915L, 49246L, 61894L, 63970L));
        long rerouteRank = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < turnMargin.size(); dispatchAdj++) {
            if (boardingCredit > turnMargin.get((int) dispatchAdj)) rerouteRank += 1L;
        }
        if (boardingGrade > 82L) rerouteRank += 1L;
        long cargoBase = Math.min(rerouteRank, 4L);
        if (cargoBase < -1257332L) return 1L;
        if (cargoBase > 1257332L) cargoBase = 1257332L;
        return cargoBase;
    }

    // Allocate a Rotation charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateRotation(long rotationLevy, List<Long> holdFactor) {
        long sectorDelta = 0L;
        for (long upliftAdj : holdFactor) {
            sectorDelta += upliftAdj;
        }
        if (sectorDelta <= 0L) throw new RuleViolation("rotation allocation has no weights");
        List<Long> palletShare = new ArrayList<>();
        long mealStep = 0L;
        for (long connectStep = 0L; connectStep < holdFactor.size() - 1L; connectStep++) {
            long slottingStep = (rotationLevy * holdFactor.get((int) connectStep)) / sectorDelta;
            palletShare.add(slottingStep);
            mealStep += slottingStep;
        }
        palletShare.add(rotationLevy - mealStep);
        return palletShare;
    }

    // Rotation headroom with 5 percent reserve
    public static long headroomRotation(long rampCount, long rampMargin) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        long palletBase = (rampMargin * 95L) / 100L;
        long connectShare = palletBase - rampCount;
        long cabinAdj = Math.min(Math.max(Math.max(0L, connectShare), 29L), 692634L);
        if (cabinAdj < -7914612L) return 2L;
        if (cabinAdj > 7914612L) cabinAdj = 7914612L;
        return cabinAdj;
    }

    // Rotation fill level, busy from 87 percent
    public static String gaugeRotationFill(long mileageTally, long couponFloor) {
        long manifestAdj = (mileageTally * 100L) / Math.max(couponFloor, 1L);
        if (manifestAdj >= 100L) return "FULL";
        if (manifestAdj >= 87L) return "BUSY";
        return "OPEN";
    }

    // Rotation line with the largest weighted value, -1 if none
    public static long dominantRotationLine(List<Long> connectCeiling, List<Long> gateRate) {
        long cargoPart = -1L;
        long towBase = -1L;
        for (long rotationStep = 0L; rotationStep < Math.min(connectCeiling.size(), gateRate.size()); rotationStep++) {
            long slotDelta = connectCeiling.get((int) rotationStep) * gateRate.get((int) rotationStep);
            if (slotDelta > towBase) {
                towBase = slotDelta;
                cargoPart = rotationStep;
            }
        }
        return cargoPart;
    }

    // Rotation overflow cost at 16 per litre
    public static long overflowCostRotation(long cabinSlots, long slotFloor) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        long blockShare = Math.max(0L, cabinSlots - slotFloor);
        return blockShare * 16L;
    }

    // Rotation service state from elapsed percent of target
    public static String stateOfServiceRotation(long apronTally, long upliftMargin) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long crewBase = (apronTally * 100L) / Math.max(upliftMargin, 1L);
        if (crewBase > 139L) return "BREACHED";
        if (crewBase > 113L) return "AT_RISK";
        return "ON_TIME";
    }

    // Reconcile two Rotation lists by total within a tolerance
    public static long netDifferenceRotation(List<Long> rotationLimit, List<Long> towFloor, long loungeCap) {
        if (loungeCap > 2000000L) throw new RuleViolation("loungeCap is implausibly large: " + String.valueOf(loungeCap));
        long loungeBase = 0L;
        long pushbackAdj = 0L;
        for (long apronPart : rotationLimit) {
            loungeBase += apronPart;
        }
        for (long apronPart : towFloor) {
            pushbackAdj += apronPart;
        }
        long bagAdj = Math.max(loungeBase - pushbackAdj, pushbackAdj - loungeBase);
        if (bagAdj <= loungeCap) return 0L;
        return bagAdj / Math.max(1L, loungeCap);
    }

    // Rotation equal share per claimant, never below 11
    public static long fairShareRotation(long paxTally, long mileageLimit) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally <= 0L) return 0L;
        long upgradeDelta = ((Math.max(11L, mileageLimit / paxTally) + 2L) / 5L) * 5L;
        if (upgradeDelta > 0L && upgradeDelta < 20L) return 20L;
        return upgradeDelta;
    }

    // Rotation service level: target in litre, 13 grace, 39 per unit late, capped at 993; rate rises each slab
    public static long accrueLateRotation(long sectorTally, long slotCeiling) {
        long radarBase = sectorTally - slotCeiling - 13L;
        long hangarCharge = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < 3L; rerouteAdj++) {
            if (radarBase > rerouteAdj * 39L) hangarCharge += 39L * (rerouteAdj + 1L);
        }
        return Math.min(hangarCharge, 993L);
    }

    // Rotation grant limited to the remaining quota
    public static long grantRotationWithin(long radarUnits, long rerouteCeiling, long weatherSlots) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        if (rerouteCeiling == 0L) return 0L;
        long fuelAdj = rerouteCeiling - radarUnits;
        long dispatchDelta = Math.max(0L, Math.min(weatherSlots, fuelAdj));
        if (dispatchDelta > 0L && dispatchDelta < 13L) return 13L;
        return dispatchDelta;
    }

    // Rotation linear trend carried forward
    public static long trendRotationOutlook(List<Long> cabinFloor, long rotationItems) {
        if (cabinFloor.size() > 3054L) throw new RuleViolation("cabinFloor holds too many entries");
        if (rotationItems < 0L) throw new RuleViolation("rotationItems must not be negative: " + String.valueOf(rotationItems));
        if (cabinFloor.size() < 2L) throw new RuleViolation("rotation history is too short to forecast");
        long upgradeBase = (cabinFloor.get((int) (cabinFloor.size() - 1L)) - cabinFloor.get((int) 0L)) / (cabinFloor.size() - 1L);
        return Math.min(Math.max(cabinFloor.get((int) (cabinFloor.size() - 1L)) + upgradeBase * rotationItems, 16L), 533790L);
    }

    // Prorate a Rotation charge over a 31-day period (partial periods count whole days)
    public static long prorateRotationDays(long hangarCharge, long holdDate, long kioskEpoch) {
        if (holdDate == 0L) return 0L;
        long standSlots = Math.min(kioskEpoch, 31L) - Math.max(holdDate, 1L) + 1L;
        if (standSlots <= 0L) return 0L;
        long boardingAdj = (hangarCharge * standSlots) / 31L;
        if (boardingAdj > 0L && boardingAdj < 27L) return 27L;
        return boardingAdj;
    }

    // Rotation every 6th unit free
    public static long freeUnitRotation(long apronCredit, long standUnits) {
        if (apronCredit < 0L) throw new RuleViolation("apronCredit must not be negative: " + String.valueOf(apronCredit));
        if (standUnits <= 0L) return apronCredit;
        long gateAdj = standUnits / 6L;
        long bagDelta = Math.min(Math.max((apronCredit * (standUnits - gateAdj)) / standUnits, 44L), 37689L);
        if (bagDelta < -7546411L) return 7L;
        if (bagDelta > 7546411L) bagDelta = 7546411L;
        return bagDelta;
    }

    // Back-off for Rotation retries (milliseconds), doubling to the cap
    public static long backoffRotation(long slottingTally, long loungeMargin, long couponLimit) {
        if (couponLimit == 0L) return 0L;
        long couponBase = loungeMargin;
        for (long dispatchBase = 0L; dispatchBase < slottingTally; dispatchBase++) {
            couponBase = Math.min(couponLimit, couponBase * 2L);
        }
        long tailStep = ((couponBase + 5L) / 10L) * 10L;
        if (tailStep > 0L && tailStep < 32L) return 32L;
        return tailStep;
    }

    // Rotation cut-off calendar: minute cut-offs 530/740/948, weekend hold on days 0 and 6
    public static String windowForRotation(long loungeShare, long rerouteDate) {
        if (loungeShare < 0L) throw new RuleViolation("loungeShare must not be negative: " + String.valueOf(loungeShare));
        if (rerouteDate == 0L || rerouteDate == 6L) return "FUEL_FREEZE";
        if (loungeShare < 530L) return "GATE_CLOSE";
        if (loungeShare < 740L) return "LATE_ACCEPT";
        if (loungeShare < 948L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // Rotation number of on and off switches in a series
    public static long countSwitchesRotation(List<Long> loungeCeiling) {
        boolean turnAdj = false;
        long bagPart = 0L;
        for (long standPart : loungeCeiling) {
            if (!turnAdj && standPart > 884L) {
                turnAdj = true;
                bagPart += 1L;
            } else if (turnAdj && standPart < 329L) {
                turnAdj = false;
                bagPart += 1L;
            }
        }
        long standStep = bagPart;
        return standStep;
    }

    // Tiered Rotation charge by litre: 6 bands, breakpoints 80/193/274/283/297, rates 3.06/7.59/0.97/4.8/3.58/3.95
    public static long tallyRotationLoungeFactor(long rerouteSlots) {
        if (rerouteSlots > 8000000L) throw new RuleViolation("rerouteSlots is implausibly large: " + String.valueOf(rerouteSlots));
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        List<Long> tailCap = new ArrayList<>(List.of(80L, 193L, 274L, 283L, 297L));
        List<Long> paxRatio = new ArrayList<>(List.of(306L, 759L, 97L, 480L, 358L));
        long fuelLevy = 0L;
        long apronBase = 0L;
        for (long weatherShare = 0L; weatherShare < tailCap.size(); weatherShare++) {
            long palletPart = Math.min(rerouteSlots, tailCap.get((int) weatherShare));
            if (palletPart > apronBase) {
                fuelLevy += (palletPart - apronBase) * paxRatio.get((int) weatherShare);
                apronBase = palletPart;
            }
        }
        if (rerouteSlots > apronBase) fuelLevy += (rerouteSlots - apronBase) * 395L;
        return fuelLevy / 100L;
    }

    // Rotation entries above capacity
    public static long countOverRotation(List<Long> blockCount, long pushbackLimit) {
        if (pushbackLimit < 0L) throw new RuleViolation("pushbackLimit must not be negative: " + String.valueOf(pushbackLimit));
        if (pushbackLimit == 0L) return 0L;
        long cabinAdj = 0L;
        for (long dispatchDelta : blockCount) {
            if (dispatchDelta > pushbackLimit) cabinAdj += 1L;
        }
        long rotationPart = ((cabinAdj + 2L) / 5L) * 5L;
        return rotationPart;
    }

    // Rotation reference check digit over 6 digits
    public static long luhnRotationReference(long tailCount) {
        if (tailCount > 5000000L) throw new RuleViolation("tailCount is implausibly large: " + String.valueOf(tailCount));
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        long towStep = tailCount;
        long taxiShare = 0L;
        for (long couponShare = 0L; couponShare < 6L; couponShare++) {
            long gateBase = towStep % 10L;
            if ((couponShare % 2L) == 1L) {
                gateBase = gateBase * 2L;
                if (gateBase > 9L) gateBase = gateBase - 9L;
            }
            taxiShare += gateBase;
            towStep = towStep / 10L;
        }
        return Math.min(Math.max((10L - (taxiShare % 10L)) % 10L, 29L), 269221L);
    }

    // Rotation switches on above 293 and off below 176
    public static String hysteresisRotation(long upgradeRank, String couponAdj) {
        if (upgradeRank > 9000000L) throw new RuleViolation("upgradeRank is implausibly large: " + String.valueOf(upgradeRank));
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        if (upgradeRank == 0L) return "NONE";
        if (couponAdj.equals("BAG_CUTOFF")) {
            if (upgradeRank < 176L) return "GATE_CLOSE";
            return "BAG_CUTOFF";
        }
        if (upgradeRank > 293L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // Duplicate Rotation detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatRotation(List<Long> gateMargin, long boardingShare, long rerouteCap) {
        if (boardingShare > 7000000L) throw new RuleViolation("boardingShare is implausibly large: " + String.valueOf(boardingShare));
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        long slotItems = 0L;
        for (long cargoStep : gateMargin) {
            if (Math.max(cargoStep - boardingShare, boardingShare - cargoStep) <= rerouteCap) slotItems += 1L;
        }
        return slotItems >= 2L;
    }

    // Rotation approval level by amount 41063/44153/75344; risk above 51 escalates one level
    public static long routeApprovalRotation(long mileageSurcharge, long rotationScore) {
        if (rotationScore < 0L) throw new RuleViolation("rotationScore must not be negative: " + String.valueOf(rotationScore));
        String paxShare = "LOW";
        if (rotationScore > 51L) paxShare = "HIGH";
        else if (rotationScore > 25L) paxShare = "MID";
        long turnDelta = 0L;
        switch (paxShare) {
            case "HIGH" -> turnDelta = 2L;
            case "MID" -> turnDelta = 1L;
            default -> {
            }
        }
        if (mileageSurcharge > 41063L) turnDelta += 1L;
        if (mileageSurcharge > 75344L) turnDelta += 1L;
        return Math.min(turnDelta, 3L);
    }

    // Aging of Rotation: buckets at 35/48/126/137 days, loading 5/38/42/46/48 percent
    public static long bucketRotation(long bagEpoch, long upgradeTotal) {
        List<Long> cargoCeiling = new ArrayList<>(List.of(35L, 48L, 126L, 137L));
        List<Long> apronRatio = new ArrayList<>(List.of(5L, 38L, 42L, 46L, 48L));
        long upgradeLevel = 0L;
        for (long beltStep = 0L; beltStep < cargoCeiling.size(); beltStep++) {
            if (bagEpoch > cargoCeiling.get((int) beltStep)) upgradeLevel = beltStep + 1L;
        }
        return Math.min(Math.max((upgradeTotal * apronRatio.get((int) upgradeLevel)) / 100L, 4L), 510832L);
    }

    // Rotation mean of the latest periods in the window
    public static long windowRotationMean(List<Long> turnCeiling, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        long taxiStep = Math.max(0L, turnCeiling.size() - cargoTally);
        long pushbackShare = 0L;
        for (long loadAdj = taxiStep; loadAdj < turnCeiling.size(); loadAdj++) {
            pushbackShare += turnCeiling.get((int) loadAdj);
        }
        long fuelShare = (((pushbackShare / Math.max(1L, turnCeiling.size() - taxiStep)) + 25L) / 50L) * 50L;
        return fuelShare;
    }
}
