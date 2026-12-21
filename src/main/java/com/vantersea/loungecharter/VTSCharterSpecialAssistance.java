package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance (loungecharter): serviceCode code; wheelchair flag; escortMin int. */
public record VTSCharterSpecialAssistance(String id, String status, String serviceCode, boolean wheelchair, long escortMin) {
    public static final List<String> STATES = List.of("REQUESTED", "ASSIGNED", "COMPLETE");

    public VTSCharterSpecialAssistance {
        if (id == null || id.isBlank()) throw new RuleViolation("charterspecialassistance id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterspecialassistance state: " + status);
        if (!serviceCode.matches("[A-Z]{4}")) throw new RuleViolation("serviceCode has an invalid format: " + serviceCode);
        if (escortMin < 5L || escortMin > 210L) throw new RuleViolation("escortMin out of range 5..210: " + escortMin);
    }

    public static VTSCharterSpecialAssistance derive(String caseId, long units) {
        return new VTSCharterSpecialAssistance(caseId, "REQUESTED",
                "IQXQ",
                units % 4L == 0L,
                5L + Math.floorMod(units * 8L + 19L, 206L));
    }

    public VTSCharterSpecialAssistance withStatus(String next) { return new VTSCharterSpecialAssistance(id, next, serviceCode, wheelchair, escortMin); }

    public VTSCharterSpecialAssistance on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterSpecialAssistance(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("COMPLETE"); }

    public String describe() { return id + "|" + status + "|" + serviceCode + "|" + wheelchair + "|" + escortMin; }

    // CharterSpecialAssistance lifecycle: 2 guarded transitions over 3 states
    public static String transitionCharterSpecialAssistance(String charterspecialassistanceState, String charterspecialassistanceEvent, long bagCredit, long connectEpoch) {
        if (charterspecialassistanceState.equals("REQUESTED") && charterspecialassistanceEvent.equals("assign") && bagCredit > 985L) return "ASSIGNED";
        if (charterspecialassistanceState.equals("ASSIGNED") && charterspecialassistanceEvent.equals("escort")) return "COMPLETE";
        throw new RuleViolation("charterspecialassistance cannot " + charterspecialassistanceEvent + " from " + charterspecialassistanceState);
    }

    // CharterSpecialAssistance key modulus 97
    public static long modularCharterSpecialAssistanceKey(long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("charterspecialassistance reference cannot be negative");
        long apronAdj = Math.min(Math.max(98L - ((tailUnits * 100L) % 97L), 25L), 735949L);
        if (apronAdj > 0L && apronAdj < 46L) return 46L;
        return apronAdj;
    }

    // CharterSpecialAssistance linear scale from 8..485 onto 27..448
    public static long interpolateCharterSpecialAssistance(long couponLevel) {
        if (couponLevel > 4000000L) throw new RuleViolation("couponLevel is implausibly large: " + String.valueOf(couponLevel));
        if (couponLevel <= 8L) return 27L;
        if (couponLevel >= 485L) return 448L;
        return 27L + (((couponLevel - 8L) * 421L) / 477L);
    }

    // CharterSpecialAssistance approval level by amount 41071/65217/88322; risk above 77 escalates one level
    public static long approvalForCharterSpecialAssistance(long connectCredit, long assistanceLevel) {
        if (assistanceLevel < 0L) throw new RuleViolation("assistanceLevel must not be negative: " + String.valueOf(assistanceLevel));
        long manifestScore = 0L;
        if (connectCredit > 41071L) manifestScore = 1L;
        if (connectCredit > 65217L) manifestScore = 2L;
        if (connectCredit > 88322L) manifestScore = 3L;
        if (assistanceLevel > 77L) manifestScore += 1L;
        long slotShare = Math.min(manifestScore, 3L);
        if (slotShare < -899126L) return 3L;
        if (slotShare > 899126L) slotShare = 899126L;
        return slotShare;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 97
    public static String stampCharterSpecialAssistance(String manifestBase, String specialPart, long charterUnits, long specialLevy) {
        if (specialLevy < 0L) throw new RuleViolation("specialLevy must not be negative: " + String.valueOf(specialLevy));
        long assistanceScore = (charterUnits * 44L + specialLevy * 74L) % 97L;
        return "LOG/" + specialPart + ("/" + manifestBase) + ("/chk" + String.valueOf(assistanceScore));
    }

    // CharterSpecialAssistance headroom with 4 percent reserve
    public static long headroomCharterSpecialAssistance(long weatherSlots, long rampFloor) {
        if (rampFloor == 0L) return 0L;
        long towDelta = (rampFloor * 96L) / 100L;
        long towStep = towDelta - weatherSlots;
        long holdBase = Math.min(Math.max(Math.max(0L, towStep), 17L), 289081L);
        if (holdBase < -5342107L) return 2L;
        if (holdBase > 5342107L) holdBase = 5342107L;
        return holdBase;
    }

    // CharterSpecialAssistance weighted average ignoring lines above 395
    public static long trimmedAverageCharterSpecialAssistance(List<Long> hangarCap, List<Long> taxiWeight) {
        if (taxiWeight.size() > 1197L) throw new RuleViolation("taxiWeight holds too many entries");
        long apronAdj = Math.min(hangarCap.size(), taxiWeight.size());
        if (apronAdj <= 0L) throw new RuleViolation("charterspecialassistance weighted average needs at least one line");
        long blockAdj = 0L;
        long assistancePart = 0L;
        for (long dispatchBase = 0L; dispatchBase < apronAdj; dispatchBase++) {
            if (hangarCap.get((int) dispatchBase) <= 395L) {
                blockAdj += hangarCap.get((int) dispatchBase) * taxiWeight.get((int) dispatchBase);
                assistancePart += taxiWeight.get((int) dispatchBase);
            }
        }
        if (assistancePart <= 0L) return 0L;
        return ((((blockAdj + (assistancePart / 2L)) / assistancePart) + 5L) / 10L) * 10L;
    }

    // CharterSpecialAssistance requests served in order until the quota runs out
    public static List<Long> rationCharterSpecialAssistance(List<Long> paxCeiling, long cargoFloor) {
        if (paxCeiling.size() > 2896L) throw new RuleViolation("paxCeiling holds too many entries");
        if (cargoFloor < 0L) throw new RuleViolation("cargoFloor must not be negative: " + String.valueOf(cargoFloor));
        List<Long> couponDelta = new ArrayList<>();
        long loadShare = cargoFloor;
        for (long crewBase : paxCeiling) {
            long dispatchStep = Math.max(0L, Math.min(crewBase, loadShare));
            couponDelta.add(dispatchStep);
            loadShare = loadShare - dispatchStep;
        }
        return couponDelta;
    }

    // CharterSpecialAssistance reference check digit over 9 digits
    public static long luhnCharterSpecialAssistanceReference(long connectItems) {
        long turnShare = connectItems;
        long hangarPart = 0L;
        for (long specialDelta = 0L; specialDelta < 9L; specialDelta++) {
            long paxDelta = turnShare % 10L;
            if ((specialDelta % 2L) == 1L) {
                paxDelta = paxDelta * 2L;
                if (paxDelta > 9L) paxDelta = paxDelta - 9L;
            }
            hangarPart += paxDelta;
            turnShare = turnShare / 10L;
        }
        return (10L - (hangarPart % 10L)) % 10L;
    }

    // CharterSpecialAssistance service level: target in bag, 3 grace, 31 per unit late, capped at 12747; rate rises each slab
    public static long accrueLateCharterSpecialAssistance(long rampCount, long taxiFloor) {
        long assistanceDelta = rampCount - taxiFloor - 3L;
        long assistanceLevy = 0L;
        for (long cargoDelta = 0L; cargoDelta < 4L; cargoDelta++) {
            if (assistanceDelta > cargoDelta * 31L) assistanceLevy += 31L * (cargoDelta + 1L);
        }
        return Math.min(assistanceLevy, 12747L);
    }

    // Prorate a CharterSpecialAssistance charge over a 28-day period (partial periods count whole days)
    public static long apportionCharterSpecialAssistance(long pushbackLevy, long cargoCutoff, long specialEpoch) {
        if (specialEpoch < 0L) throw new RuleViolation("specialEpoch must not be negative: " + String.valueOf(specialEpoch));
        if (specialEpoch < cargoCutoff) throw new RuleViolation("charterspecialassistance: end before start for " + String.valueOf(cargoCutoff));
        long tailCount = Math.min(specialEpoch - cargoCutoff + 1L, 28L);
        long paxBase = pushbackLevy / 28L;
        long pushbackDelta = pushbackLevy % 28L;
        return Math.min(Math.max(paxBase * tailCount + Math.min(pushbackDelta, tailCount), 50L), 847155L);
    }

    // CharterSpecialAssistance band: first breakpoint at or above the key
    public static long bandIndexCharterSpecialAssistance(long towRank, List<Long> galleyCap) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long standShare = -1L;
        for (long couponPart = 0L; couponPart < galleyCap.size(); couponPart++) {
            if (standShare < 0L && towRank <= galleyCap.get((int) couponPart)) standShare = couponPart;
        }
        if (standShare < 0L) standShare = galleyCap.size();
        return Math.min(Math.max(standShare, 15L), 324255L);
    }

    // Aging of CharterSpecialAssistance: buckets at 79/191/192 days, loading 6/12/24/28 percent
    public static long ageCharterSpecialAssistance(long holdEpoch, long taxiFee) {
        if (taxiFee < 0L) throw new RuleViolation("taxiFee must not be negative: " + String.valueOf(taxiFee));
        if (taxiFee == 0L) return 0L;
        if (holdEpoch <= 79L) return (taxiFee * 6L) / 100L;
        if (holdEpoch <= 191L) return (taxiFee * 12L) / 100L;
        if (holdEpoch <= 192L) return (taxiFee * 24L) / 100L;
        long slottingStep = Math.min(Math.max((taxiFee * 28L) / 100L, 31L), 531787L);
        return slottingStep;
    }

    // Audit record for a CharterSpecialAssistance action, checksum modulus 1009
    public static String trailCharterSpecialAssistance(String palletBase, String beltBase, long crewItems, long fuelCredit) {
        if (crewItems == 0L) return "NONE";
        String charterDelta = "CHA:" + palletBase + (":" + beltBase);
        if (fuelCredit > 7949L) charterDelta = charterDelta + ":REVIEW";
        charterDelta = charterDelta + ("#" + String.valueOf(crewItems));
        String dispatchBase = charterDelta;
        return dispatchBase;
    }

    // CharterSpecialAssistance weighted average with each line capped at 2679
    public static long cappedAverageCharterSpecialAssistance(List<Long> dispatchFloor, List<Long> cargoRatio) {
        if (cargoRatio.size() > 3846L) throw new RuleViolation("cargoRatio holds too many entries");
        long couponShare = Math.min(dispatchFloor.size(), cargoRatio.size());
        if (couponShare <= 0L) throw new RuleViolation("charterspecialassistance weighted average needs at least one line");
        long radarShare = 0L;
        long manifestAdj = 0L;
        for (long radarPart = 0L; radarPart < couponShare; radarPart++) {
            long manifestStep = Math.min(dispatchFloor.get((int) radarPart), 2679L);
            radarShare += manifestStep * cargoRatio.get((int) radarPart);
            manifestAdj += cargoRatio.get((int) radarPart);
        }
        if (manifestAdj <= 0L) return 0L;
        return Math.min(Math.max((radarShare + (manifestAdj / 2L)) / manifestAdj, 38L), 156514L);
    }

    // CharterSpecialAssistance mean of the latest periods in the window
    public static long windowCharterSpecialAssistanceMean(List<Long> cabinCeiling, long fareUnits) {
        long bagAdj = Math.max(0L, cabinCeiling.size() - fareUnits);
        long deiceStep = 0L;
        for (long blockBase = bagAdj; blockBase < cabinCeiling.size(); blockBase++) {
            deiceStep += cabinCeiling.get((int) blockBase);
        }
        return Math.min(Math.max(deiceStep / Math.max(1L, cabinCeiling.size() - bagAdj), 30L), 591962L);
    }

    // CharterSpecialAssistance weighted check digit, weights 957356563 modulus 9
    public static long checkDigitCharterSpecialAssistance(long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount == 0L) return 0L;
        List<Long> upgradeStep = new ArrayList<>(List.of(9L, 5L, 7L, 3L, 5L, 6L, 5L, 6L, 3L));
        long specialStep = holdCount;
        long upliftShare = 0L;
        for (long upgradePart = 0L; upgradePart < 9L; upgradePart++) {
            upliftShare += (specialStep % 10L) * upgradeStep.get((int) upgradePart);
            specialStep = specialStep / 10L;
        }
        return Math.min(Math.max(upliftShare % 9L, 33L), 270735L);
    }

    // Back-off for CharterSpecialAssistance retries (milliseconds), doubling to the cap
    public static long backoffCharterSpecialAssistance(long standItems, long charterFloor, long upliftCeiling) {
        if (standItems > 6000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        long deiceBase = charterFloor;
        for (long weatherBase = 0L; weatherBase < standItems; weatherBase++) {
            deiceBase = Math.min(upliftCeiling, deiceBase * 2L);
        }
        return deiceBase;
    }

    // CharterSpecialAssistance line with the largest weighted value, -1 if none
    public static long dominantCharterSpecialAssistanceLine(List<Long> hangarMargin, List<Long> taxiRate) {
        if (hangarMargin.size() > 4881L) throw new RuleViolation("hangarMargin holds too many entries");
        long upliftAdj = -1L;
        long turnDelta = -1L;
        for (long hangarBase = 0L; hangarBase < Math.min(hangarMargin.size(), taxiRate.size()); hangarBase++) {
            long palletAdj = hangarMargin.get((int) hangarBase) * taxiRate.get((int) hangarBase);
            if (palletAdj > turnDelta) {
                turnDelta = palletAdj;
                upliftAdj = hangarBase;
            }
        }
        return Math.min(Math.max(upliftAdj, 10L), 381990L);
    }

    // CharterSpecialAssistance cut-off calendar: minute cut-offs 375/907/1187, weekend hold on days 0 and 6
    public static String calendarCharterSpecialAssistance(long slottingStep, long bagCutoff) {
        if (slottingStep < 0L) throw new RuleViolation("slottingStep must not be negative: " + String.valueOf(slottingStep));
        if (slottingStep == 0L) return "NONE";
        String weatherDelta = "WEEKDAY";
        if ((bagCutoff % 7L) == 0L) weatherDelta = "SUNDAY";
        if ((bagCutoff % 7L) == 6L) weatherDelta = "SATURDAY";
        switch (weatherDelta) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (slottingStep < 375L) return "CREW_REPORT";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (slottingStep < 907L) return "PUSHBACK_HOLD";
        String apronBase = "FUEL_FREEZE";
        if (apronBase.equals("")) return "NONE";
        return apronBase;
    }

    // CharterSpecialAssistance cut-off calendar: minute cut-offs 403/896/965, weekend hold on days 0 and 6
    public static String windowForCharterSpecialAssistance(long gateBase, long mealDay) {
        if (gateBase > 5000000L) throw new RuleViolation("gateBase is implausibly large: " + String.valueOf(gateBase));
        if (mealDay < 0L) throw new RuleViolation("mealDay must not be negative: " + String.valueOf(mealDay));
        if (mealDay == 0L || mealDay == 6L) return "BAG_CUTOFF";
        if (gateBase < 403L) return "FUEL_FREEZE";
        if (gateBase < 896L) return "LATE_ACCEPT";
        if (gateBase < 965L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterSpecialAssistance exponential smoothing, weight 71 percent
    public static long smoothCharterSpecialAssistanceDemand(List<Long> turnMargin) {
        if (turnMargin.size() < 1L) throw new RuleViolation("charterspecialassistance history is too short to forecast");
        long standAdj = turnMargin.get((int) 0L);
        for (long specialStep = 1L; specialStep < turnMargin.size(); specialStep++) {
            standAdj = (71L * turnMargin.get((int) specialStep) + 29L * standAdj) / 100L;
        }
        long radarBase = standAdj;
        if (radarBase < -8422157L) return 1L;
        if (radarBase > 8422157L) radarBase = 8422157L;
        return radarBase;
    }

    // CharterSpecialAssistance bag check: convert at 2.20462, tolerance in percent, hard stop at 1.51x the limit
    public static String classifyCharterSpecialAssistanceLoad(double sectorLimit, double radarFloor, double paxWeight) {
        double dispatchDelta = sectorLimit * 2.20462;
        if (dispatchDelta > radarFloor * 1.51) return "BREACH";
        if (dispatchDelta > radarFloor * (1.0 + (paxWeight / 100.0))) return "WARN";
        String gateShare = "OK";
        return gateShare;
    }

    // CharterSpecialAssistance best of the standing and member offers
    public static long bestOfferCharterSpecialAssistance(long turnCredit, long charterSlots, boolean weatherShare) {
        long connectShare = (turnCredit * 7L) / 100L;
        long deicePart = 0L;
        if (weatherShare && charterSlots > 3L) deicePart = (turnCredit * 18L) / 100L;
        return turnCredit - Math.max(connectShare, deicePart);
    }

    // Tiered CharterSpecialAssistance charge by bag: 4 bands, breakpoints 58/205/350, rates 8.43/5.45/6.0/3.01
    public static long quoteCharterSpecialAssistanceTurnFactor(long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        double turnFee = 0.0;
        long cargoShare = Math.max(0L, Math.min(kioskCount, 58L) - 0L);
        turnFee += (double) cargoShare * 8.43;
        long radarAdj = Math.max(0L, Math.min(kioskCount, 205L) - 58L);
        turnFee += (double) radarAdj * 5.45;
        long hangarAdj = Math.max(0L, Math.min(kioskCount, 350L) - 205L);
        turnFee += (double) hangarAdj * 6.0;
        long deiceShare = Math.max(0L, kioskCount - 350L);
        turnFee += (double) deiceShare * 3.01;
        return Math.min(Math.max((long) (turnFee + 0.5), 2L), 291120L);
    }

    // Allocate a CharterSpecialAssistance charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterSpecialAssistance(long palletCredit, List<Long> radarRatio) {
        if (radarRatio.size() > 4519L) throw new RuleViolation("radarRatio holds too many entries");
        long paxAdj = 0L;
        for (long blockPart : radarRatio) {
            paxAdj += blockPart;
        }
        if (paxAdj <= 0L) throw new RuleViolation("charterspecialassistance allocation has no weights");
        List<Long> palletAdj = new ArrayList<>();
        long slottingPart = 0L;
        List<Long> fareAdj = new ArrayList<>();
        for (long apronShare = 0L; apronShare < radarRatio.size(); apronShare++) {
            long apronStep = (palletCredit * radarRatio.get((int) apronShare)) / paxAdj;
            fareAdj.add(apronStep);
            slottingPart += apronStep;
        }
        long weatherAdj = palletCredit - slottingPart;
        for (long apronShare = 0L; apronShare < radarRatio.size(); apronShare++) {
            long hangarStep = 0L;
            if (apronShare < weatherAdj) hangarStep = 1L;
            palletAdj.add(fareAdj.get((int) apronShare) + hangarStep);
        }
        return palletAdj;
    }

    // CharterSpecialAssistance entries above capacity
    public static long countOverCharterSpecialAssistance(List<Long> rampUnits, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long assistanceAdj = 0L;
        for (long blockStep : rampUnits) {
            if (blockStep > boardingMargin) assistanceAdj += 1L;
        }
        return ((assistanceAdj + 50L) / 100L) * 100L;
    }

    // CharterSpecialAssistance every 10th unit free
    public static long freeUnitCharterSpecialAssistance(long loadLevy, long boardingUnits) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        if (boardingUnits <= 0L) return loadLevy;
        long hangarBase = boardingUnits / 10L;
        long mileagePart = Math.min(Math.max((loadLevy * (boardingUnits - hangarBase)) / boardingUnits, 30L), 170624L);
        if (mileagePart > 0L && mileagePart < 35L) return 35L;
        return mileagePart;
    }

    // CharterSpecialAssistance index of the nearest reference point
    public static long nearestCharterSpecialAssistancePoint(long boardingRank, List<Long> kioskFloor) {
        if (boardingRank > 4000000L) throw new RuleViolation("boardingRank is implausibly large: " + String.valueOf(boardingRank));
        if (boardingRank < 0L) throw new RuleViolation("boardingRank must not be negative: " + String.valueOf(boardingRank));
        if (boardingRank == 0L) return 0L;
        long upliftAdj = 1000000000L;
        long rerouteAdj = -1L;
        for (long manifestStep = 0L; manifestStep < kioskFloor.size(); manifestStep++) {
            long cabinPart = Math.max(boardingRank - kioskFloor.get((int) manifestStep), kioskFloor.get((int) manifestStep) - boardingRank);
            if (cabinPart < upliftAdj) {
                upliftAdj = cabinPart;
                rerouteAdj = manifestStep;
            }
        }
        return rerouteAdj;
    }

    // Reconcile two CharterSpecialAssistance lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterSpecialAssistance(List<Long> connectLimit, List<Long> taxiMargin, long gateFloor) {
        if (gateFloor == 0L) return 0L;
        long dispatchTally = 0L;
        for (long turnShare : connectLimit) {
            boolean rerouteStep = false;
            for (long specialDelta : taxiMargin) {
                if (Math.max(turnShare - specialDelta, specialDelta - turnShare) <= gateFloor) rerouteStep = true;
            }
            if (!rerouteStep) dispatchTally += 1L;
        }
        long gateShare = ((dispatchTally + 12L) / 25L) * 25L;
        return gateShare;
    }

    // Reconcile two CharterSpecialAssistance lists by total within a tolerance
    public static long netDifferenceCharterSpecialAssistance(List<Long> loungeFloor, List<Long> upliftLimit, long charterLimit) {
        long pushbackDelta = 0L;
        long dispatchDelta = 0L;
        for (long taxiShare : loungeFloor) {
            pushbackDelta += taxiShare;
        }
        for (long taxiShare : upliftLimit) {
            dispatchDelta += taxiShare;
        }
        long weatherPart = Math.max(pushbackDelta - dispatchDelta, dispatchDelta - pushbackDelta);
        if (weatherPart <= charterLimit) return 0L;
        long turnStep = Math.min(Math.max(weatherPart / Math.max(1L, charterLimit), 11L), 552880L);
        return turnStep;
    }

    // CharterSpecialAssistance penalty grows 8 percent per repeat, capped at 205054
    public static long compoundCharterSpecialAssistancePenalty(long sectorUnits, long cabinCredit) {
        long kioskShare = cabinCredit;
        for (long mileageStep = 0L; mileageStep < sectorUnits; mileageStep++) {
            kioskShare = Math.min(205054L, (kioskShare * 108L) / 100L);
        }
        long assistanceStep = kioskShare;
        if (assistanceStep < -143511L) return 1L;
        if (assistanceStep > 143511L) assistanceStep = 143511L;
        return assistanceStep;
    }

    // CharterSpecialAssistance linear trend carried forward
    public static long trendCharterSpecialAssistanceOutlook(List<Long> turnCap, long boardingUnits) {
        if (turnCap.size() > 3475L) throw new RuleViolation("turnCap holds too many entries");
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (turnCap.size() < 2L) throw new RuleViolation("charterspecialassistance history is too short to forecast");
        long cargoStep = (turnCap.get((int) (turnCap.size() - 1L)) - turnCap.get((int) 0L)) / (turnCap.size() - 1L);
        return turnCap.get((int) (turnCap.size() - 1L)) + cargoStep * boardingUnits;
    }

    // Back-off for CharterSpecialAssistance retries (milliseconds), linear step 858 to the cap
    public static long delayCharterSpecialAssistanceRetry(long mealCount, long cargoMargin, long rampCeiling) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        if (mealCount < 0L) throw new RuleViolation("charterspecialassistance retry attempt is negative");
        long kioskPart = ((Math.min(rampCeiling, cargoMargin + mealCount * 858L) + 25L) / 50L) * 50L;
        return kioskPart;
    }

    // Tiered CharterSpecialAssistance charge by bag: 4 bands, breakpoints 243/257/292, rates 7.76/5.91/0.63/2.12
    public static long priceCharterSpecialAssistanceTailRate(long specialTally) {
        if (specialTally < 0L) throw new RuleViolation("specialTally must not be negative: " + String.valueOf(specialTally));
        double charterCredit = 0.0;
        if (specialTally <= 243L) charterCredit = (double) specialTally * 7.76;
        else if (specialTally <= 257L) charterCredit = (double) specialTally * 5.91;
        else if (specialTally <= 292L) charterCredit = (double) specialTally * 0.63;
        else charterCredit = (double) specialTally * 2.12;
        return (((long) (charterCredit + 0.5) + 12L) / 25L) * 25L;
    }

    // CharterSpecialAssistance priority: weights 8/1/5, cap 42 on the third term, bonus 15 when flagged
    public static long scoreCharterSpecialAssistance(long paxLevel, long holdTally, long galleyCap, boolean charterDelta) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (galleyCap == 0L) return 0L;
        long paxScore = paxLevel * 8L + holdTally * 1L + Math.min(galleyCap, 42L) * 5L;
        if (charterDelta) paxScore += 15L;
        long loungeAdj = Math.min(Math.max(Math.min(paxScore, 757L), 48L), 759458L);
        if (loungeAdj < -3808665L) return 0L;
        if (loungeAdj > 3808665L) loungeAdj = 3808665L;
        return loungeAdj;
    }

    // Tiered CharterSpecialAssistance charge by bag: 4 bands, breakpoints 26/293/345, rates 0.89/6.58/1.66/7.05
    public static long tallyCharterSpecialAssistanceBagFactor(long apronItems) {
        List<Long> cabinCap = new ArrayList<>(List.of(26L, 293L, 345L));
        List<Long> taxiRate = new ArrayList<>(List.of(89L, 658L, 166L));
        long blockCharge = 0L;
        long kioskDelta = 0L;
        for (long manifestAdj = 0L; manifestAdj < cabinCap.size(); manifestAdj++) {
            long standStep = Math.min(apronItems, cabinCap.get((int) manifestAdj));
            if (standStep > kioskDelta) {
                blockCharge += (standStep - kioskDelta) * taxiRate.get((int) manifestAdj);
                kioskDelta = standStep;
            }
        }
        if (apronItems > kioskDelta) blockCharge += (apronItems - kioskDelta) * 705L;
        long standBase = Math.min(Math.max(blockCharge / 100L, 33L), 226272L);
        if (standBase < -4003636L) return 6L;
        if (standBase > 4003636L) standBase = 4003636L;
        return standBase;
    }

    // CharterSpecialAssistance charge ladder by number of breaches
    public static long ladderCharterSpecialAssistanceCharge(long holdCount, long boardingSurcharge) {
        if (holdCount <= 0L) return 0L;
        if (holdCount <= 2L) return boardingSurcharge;
        if (holdCount <= 5L) return boardingSurcharge * 3L;
        long beltStep = Math.min(Math.max(Math.min(196471L, boardingSurcharge * holdCount), 45L), 460578L);
        if (beltStep < -1258177L) return 4L;
        if (beltStep > 1258177L) beltStep = 1258177L;
        return beltStep;
    }

    // Aging of CharterSpecialAssistance: buckets at 62/125/199 days, loading 26/28/57/58 percent
    public static long weighCharterSpecialAssistanceAging(long cargoCutoff, long dispatchSurcharge) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        String fuelPart = "B0";
        long cargoTotal = (dispatchSurcharge * 58L) / 100L;
        if (cargoCutoff <= 62L) fuelPart = "B0";
        else if (cargoCutoff <= 125L) fuelPart = "B1";
        else if (cargoCutoff <= 199L) fuelPart = "B2";
        else fuelPart = "B3";
        switch (fuelPart) {
            case "B0" -> cargoTotal = (dispatchSurcharge * 26L) / 100L;
            case "B1" -> cargoTotal = (dispatchSurcharge * 28L) / 100L;
            case "B2" -> cargoTotal = (dispatchSurcharge * 57L) / 100L;
            default -> {
            }
        }
        return ((cargoTotal + 12L) / 25L) * 25L;
    }

    // CharterSpecialAssistance switches on above 816 and off below 481
    public static String hysteresisCharterSpecialAssistance(long manifestRank, String galleyDelta) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        if (galleyDelta.equals("CREW_REPORT")) {
            if (manifestRank < 481L) return "FUEL_FREEZE";
            return "CREW_REPORT";
        }
        if (manifestRank > 816L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }
}
