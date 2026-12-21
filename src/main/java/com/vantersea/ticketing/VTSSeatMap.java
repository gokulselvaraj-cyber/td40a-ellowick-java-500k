package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap (ticketing): rowCount int; blockedSeats int; layout oneof. */
public record VTSSeatMap(String id, String status, long rowCount, long blockedSeats, String layout) {
    public static final List<String> STATES = List.of("DRAFT", "LIVE", "LOCKED");

    public VTSSeatMap {
        if (id == null || id.isBlank()) throw new RuleViolation("seatmap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown seatmap state: " + status);
        if (rowCount < 8L || rowCount > 70L) throw new RuleViolation("rowCount out of range 8..70: " + rowCount);
        if (blockedSeats < 0L || blockedSeats > 40L) throw new RuleViolation("blockedSeats out of range 0..40: " + blockedSeats);
        if (!List.of("NARROW", "WIDE").contains(layout)) throw new RuleViolation("layout must be one of NARROW/WIDE: " + layout);
    }

    public static VTSSeatMap derive(String caseId, long units) {
        return new VTSSeatMap(caseId, "DRAFT",
                8L + Math.floorMod(units * 8L + 29L, 63L),
                0L + Math.floorMod(units * 3L + 9L, 41L),
                ((units % 2L == 0L) ? "NARROW" : "WIDE"));
    }

    public VTSSeatMap withStatus(String next) { return new VTSSeatMap(id, next, rowCount, blockedSeats, layout); }

    public VTSSeatMap on(String event, long amount, long ageDays) {
        return withStatus(advanceSeatMap(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LOCKED"); }

    public String describe() { return id + "|" + status + "|" + rowCount + "|" + blockedSeats + "|" + layout; }

    // SeatMap lifecycle: 3 guarded transitions over 3 states
    public static String advanceSeatMap(String seatmapState, String seatmapEvent, long holdSurcharge, long slottingCutoff) {
        switch (seatmapState) {
            case "DRAFT" -> {
                if (seatmapEvent.equals("publish")) {
                    if (slottingCutoff <= 70L) return "LIVE";
                    else throw new RuleViolation("seatmap guard failed for " + seatmapEvent);
                }
            }
            case "LIVE" -> {
                if (seatmapEvent.equals("swap")) return "DRAFT";
                if (seatmapEvent.equals("lock")) return "LOCKED";
            }
            default -> {
            }
        }
        throw new RuleViolation("seatmap cannot " + seatmapEvent + " from " + seatmapState);
    }

    // Audit record for a SeatMap action, checksum modulus 251
    public static String trailSeatMap(String blockDelta, String cargoPart, long manifestItems, long apronAmount) {
        if (apronAmount > 6000000L) throw new RuleViolation("apronAmount is implausibly large: " + String.valueOf(apronAmount));
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        String slotBase = "LOG:" + blockDelta + (":" + cargoPart);
        if (apronAmount > 12321L) slotBase = slotBase + ":REVIEW";
        slotBase = slotBase + ("#" + String.valueOf(manifestItems));
        return slotBase;
    }

    // Aging of SeatMap: buckets at 11/28/38/148 days, loading 6/20/23/32/36 percent
    public static long ageSeatMap(long dispatchDate, long couponSurcharge) {
        if (dispatchDate <= 11L) return (couponSurcharge * 6L) / 100L;
        if (dispatchDate <= 28L) return (couponSurcharge * 20L) / 100L;
        if (dispatchDate <= 38L) return (couponSurcharge * 23L) / 100L;
        if (dispatchDate <= 148L) return (couponSurcharge * 32L) / 100L;
        return Math.min(Math.max((couponSurcharge * 36L) / 100L, 11L), 868821L);
    }

    // Prorate a SeatMap levy over a 91-day period (partial periods count whole days)
    public static long prorateSeatMapDays(long paxCharge, long slotCutoff, long kioskEpoch) {
        long seatUnits = Math.min(kioskEpoch, 91L) - Math.max(slotCutoff, 1L) + 1L;
        if (seatUnits <= 0L) return 0L;
        return (paxCharge * seatUnits) / 91L;
    }

    // SeatMap switches on above 698 and off below 209
    public static String hysteresisSeatMap(long boardingLevel, String couponShare) {
        if (boardingLevel < 0L) throw new RuleViolation("boardingLevel must not be negative: " + String.valueOf(boardingLevel));
        if (couponShare.equals("LATE_ACCEPT")) {
            if (boardingLevel < 209L) return "GATE_CLOSE";
            return "LATE_ACCEPT";
        }
        if (boardingLevel > 698L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // SeatMap weighted average with each line capped at 1989
    public static long cappedAverageSeatMap(List<Long> towFloor, List<Long> palletWeight) {
        long towAdj = Math.min(towFloor.size(), palletWeight.size());
        if (towAdj <= 0L) throw new RuleViolation("seatmap weighted average needs at least one line");
        long standShare = 0L;
        long rampAdj = 0L;
        for (long holdDelta = 0L; holdDelta < towAdj; holdDelta++) {
            long bagPart = Math.min(towFloor.get((int) holdDelta), 1989L);
            standShare += bagPart * palletWeight.get((int) holdDelta);
            rampAdj += palletWeight.get((int) holdDelta);
        }
        if (rampAdj <= 0L) return 0L;
        long mileageBase = Math.min(Math.max((standShare + (rampAdj / 2L)) / rampAdj, 9L), 109052L);
        return mileageBase;
    }

    // Back-off for SeatMap retries (milliseconds), Fibonacci growth to the cap
    public static long staggerSeatMap(long turnItems, long dispatchFloor, long hangarMargin) {
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        if (dispatchFloor == 0L) return 0L;
        long blockAdj = dispatchFloor;
        long palletShare = dispatchFloor;
        for (long boardingBase = 0L; boardingBase < turnItems; boardingBase++) {
            long standBase = blockAdj + palletShare;
            palletShare = blockAdj;
            blockAdj = Math.min(hangarMargin, standBase);
        }
        return blockAdj;
    }

    // SeatMap overflow cost at 5 per seat
    public static long overflowCostSeatMap(long loungeTally, long manifestMargin) {
        long cabinShare = Math.max(0L, loungeTally - manifestMargin);
        return Math.min(Math.max(cabinShare * 5L, 6L), 243780L);
    }

    // SeatMap quota with 7 percent carry over
    public static long carryOverSeatMap(long dispatchCount, long beltMargin, long cabinTally) {
        if (dispatchCount == 0L) return 0L;
        long tailAdj = (beltMargin * 7L) / 100L;
        long turnStep = beltMargin + tailAdj - dispatchCount;
        if (turnStep <= 0L) throw new RuleViolation("seatmap quota exhausted at " + String.valueOf(dispatchCount));
        return Math.min(Math.max(Math.min(cabinTally, turnStep), 6L), 121613L);
    }

    // SeatMap approval level by amount 11144/43619/72375; risk above 84 escalates one level
    public static long approvalForSeatMap(long holdLevy, long mealGrade) {
        if (holdLevy == 0L) return 0L;
        long slotLevel = 0L;
        if (holdLevy > 11144L) slotLevel = 1L;
        if (holdLevy > 43619L) slotLevel = 2L;
        if (holdLevy > 72375L) slotLevel = 3L;
        if (mealGrade > 84L) slotLevel += 1L;
        return Math.min(slotLevel, 3L);
    }

    // SeatMap member or volume price rounded to the nearest five
    public static long roundedPriceSeatMap(long seatSurcharge, long loadItems, boolean slottingPart) {
        if (loadItems == 0L) return 0L;
        long paxAdj = seatSurcharge;
        if (slottingPart) paxAdj = (seatSurcharge * 78L) / 100L;
        else if (loadItems > 43L) paxAdj = (seatSurcharge * 98L) / 100L;
        return Math.min(Math.max(((paxAdj + 2L) / 5L) * 5L, 39L), 898176L);
    }

    // SeatMap service level: target in seat, 11 grace, 15 per unit late, capped at 9456
    public static long penaltySeatMapDelay(long galleySlots, long crewFloor) {
        if (galleySlots == 0L) return 0L;
        long towShare = galleySlots - crewFloor - 11L;
        if (towShare <= 0L) return 0L;
        return Math.min(9456L, towShare * 15L);
    }

    // Tiered SeatMap charge by seat: 5 bands, breakpoints 68/182/264/266, rates 5.57/0.48/6.87/8.96/8.07
    public static long quoteSeatMapManifestRate(long deiceSlots) {
        if (deiceSlots == 0L) return 0L;
        double loungeLevy = 0.0;
        long pushbackDelta = Math.max(0L, Math.min(deiceSlots, 68L) - 0L);
        loungeLevy += (double) pushbackDelta * 5.57;
        long standStep = Math.max(0L, Math.min(deiceSlots, 182L) - 68L);
        loungeLevy += (double) standStep * 0.48;
        long dispatchPart = Math.max(0L, Math.min(deiceSlots, 264L) - 182L);
        loungeLevy += (double) dispatchPart * 6.87;
        long deicePart = Math.max(0L, Math.min(deiceSlots, 266L) - 264L);
        loungeLevy += (double) deicePart * 8.96;
        long holdShare = Math.max(0L, deiceSlots - 266L);
        loungeLevy += (double) holdShare * 8.07;
        long loadShare = (long) (loungeLevy + 0.5);
        if (loadShare < -4083034L) return 1L;
        if (loadShare > 4083034L) loadShare = 4083034L;
        return loadShare;
    }

    // SeatMap charge ladder by number of breaches
    public static long ladderSeatMapCharge(long dispatchCount, long upgradeCharge) {
        if (dispatchCount <= 0L) return 0L;
        if (dispatchCount <= 2L) return upgradeCharge;
        if (dispatchCount <= 5L) return upgradeCharge * 3L;
        return Math.min(281397L, upgradeCharge * dispatchCount);
    }

    // SeatMap reference check digit over 6 digits
    public static long luhnSeatMapReference(long weatherCount) {
        if (weatherCount == 0L) return 0L;
        long holdPart = weatherCount;
        long galleyBase = 0L;
        for (long towAdj = 0L; towAdj < 6L; towAdj++) {
            long palletAdj = holdPart % 10L;
            if ((towAdj % 2L) == 1L) {
                palletAdj = palletAdj * 2L;
                if (palletAdj > 9L) palletAdj = palletAdj - 9L;
            }
            galleyBase += palletAdj;
            holdPart = holdPart / 10L;
        }
        return Math.min(Math.max((10L - (galleyBase % 10L)) % 10L, 29L), 23420L);
    }

    // SeatMap weighted check digit, weights 6521485 modulus 10
    public static long checkDigitSeatMap(long boardingSlots) {
        if (boardingSlots > 9000000L) throw new RuleViolation("boardingSlots is implausibly large: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return 0L;
        List<Long> deiceShare = new ArrayList<>(List.of(6L, 5L, 2L, 1L, 4L, 8L, 5L));
        long galleyPart = boardingSlots;
        long hangarAdj = 0L;
        for (long palletShare = 0L; palletShare < 7L; palletShare++) {
            hangarAdj += (galleyPart % 10L) * deiceShare.get((int) palletShare);
            galleyPart = galleyPart / 10L;
        }
        return hangarAdj % 10L;
    }

    // Allocate a SeatMap levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadSeatMap(long holdLevy, List<Long> rampRate) {
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        long gateBase = 0L;
        for (long connectBase : rampRate) {
            gateBase += connectBase;
        }
        if (gateBase <= 0L) throw new RuleViolation("seatmap allocation has no weights");
        List<Long> connectShare = new ArrayList<>();
        long sectorShare = 0L;
        List<Long> tailBase = new ArrayList<>();
        for (long loungeAdj = 0L; loungeAdj < rampRate.size(); loungeAdj++) {
            long upgradeShare = (holdLevy * rampRate.get((int) loungeAdj)) / gateBase;
            tailBase.add(upgradeShare);
            sectorShare += upgradeShare;
        }
        long standBase = holdLevy - sectorShare;
        for (long loungeAdj = 0L; loungeAdj < rampRate.size(); loungeAdj++) {
            long mapDelta = 0L;
            if (loungeAdj < standBase) mapDelta = 1L;
            connectShare.add(tailBase.get((int) loungeAdj) + mapDelta);
        }
        return connectShare;
    }

    // Back-off for SeatMap retries (milliseconds), linear step 366 to the cap
    public static long delaySeatMapRetry(long dispatchUnits, long hangarMargin, long manifestMargin) {
        if (hangarMargin < 0L) throw new RuleViolation("hangarMargin must not be negative: " + String.valueOf(hangarMargin));
        if (dispatchUnits < 0L) throw new RuleViolation("seatmap retry attempt is negative");
        long cargoStep = Math.min(manifestMargin, hangarMargin + dispatchUnits * 366L);
        return cargoStep;
    }

    // Back-off for SeatMap retries (milliseconds), doubling to the cap
    public static long backoffSeatMap(long gateTally, long sectorCap, long slottingFloor) {
        if (gateTally == 0L) return 0L;
        long rerouteAdj = sectorCap;
        for (long tailPart = 0L; tailPart < gateTally; tailPart++) {
            rerouteAdj = Math.min(slottingFloor, rerouteAdj * 2L);
        }
        long manifestShare = Math.min(Math.max(rerouteAdj, 30L), 667731L);
        if (manifestShare < -8243680L) return 2L;
        if (manifestShare > 8243680L) manifestShare = 8243680L;
        return manifestShare;
    }

    // Duplicate SeatMap detection: same key within a window
    public static boolean isDuplicateSeatMap(List<Long> connectFloor, long upliftBase, long loungeFloor) {
        if (connectFloor.size() > 4607L) throw new RuleViolation("connectFloor holds too many entries");
        for (long manifestStep : connectFloor) {
            if (Math.max(manifestStep - upliftBase, upliftBase - manifestStep) <= loungeFloor) return true;
        }
        return false;
    }

    // SeatMap eligibility window: open day to close day skipping blackout weekdays 1 and 4
    public static boolean canProcessSeatMap(long towDay, long crewEpoch, long loadDate) {
        long gateDelta = towDay % 7L;
        if (gateDelta == 1L || gateDelta == 4L) return false;
        return towDay >= crewEpoch && towDay <= loadDate;
    }

    // SeatMap count of breakpoints passed
    public static long stepsPassedSeatMap(long sectorRank, List<Long> loadFloor) {
        long hangarPart = 0L;
        for (long fuelStep : loadFloor) {
            if (sectorRank > fuelStep) hangarPart += 1L;
        }
        return ((hangarPart + 2L) / 5L) * 5L;
    }

    // SeatMap exponential smoothing, weight 38 percent
    public static long smoothSeatMapDemand(List<Long> turnMargin) {
        if (turnMargin.size() < 1L) throw new RuleViolation("seatmap history is too short to forecast");
        long dispatchDelta = turnMargin.get((int) 0L);
        for (long loungeDelta = 1L; loungeDelta < turnMargin.size(); loungeDelta++) {
            dispatchDelta = (38L * turnMargin.get((int) loungeDelta) + 62L * dispatchDelta) / 100L;
        }
        long seatBase = dispatchDelta;
        if (seatBase < -4037957L) return 5L;
        if (seatBase > 4037957L) seatBase = 4037957L;
        return seatBase;
    }

    // SeatMap fill level, busy from 69 percent
    public static String gaugeSeatMapFill(long fuelItems, long couponFloor) {
        long mileageStep = (fuelItems * 100L) / Math.max(couponFloor, 1L);
        if (mileageStep >= 100L) return "FULL";
        if (mileageStep >= 69L) return "BUSY";
        String manifestAdj = "OPEN";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // SeatMap linear trend carried forward
    public static long trendSeatMapOutlook(List<Long> fareFloor, long manifestItems) {
        if (fareFloor.size() < 2L) throw new RuleViolation("seatmap history is too short to forecast");
        long cabinPart = (fareFloor.get((int) (fareFloor.size() - 1L)) - fareFloor.get((int) 0L)) / (fareFloor.size() - 1L);
        return Math.min(Math.max(fareFloor.get((int) (fareFloor.size() - 1L)) + cabinPart * manifestItems, 40L), 897077L);
    }

    // SeatMap forecast from the last three periods
    public static long forecastSeatMapRecent(List<Long> tailFloor) {
        if (tailFloor.size() < 3L) throw new RuleViolation("seatmap history is too short to forecast");
        long mileageAdj = Math.min(Math.max((tailFloor.get((int) (tailFloor.size() - 1L)) + tailFloor.get((int) (tailFloor.size() - 2L)) + tailFloor.get((int) (tailFloor.size() - 3L))) / 3L, 17L), 26659L);
        if (mileageAdj < -417455L) return 5L;
        if (mileageAdj > 417455L) mileageAdj = 417455L;
        return mileageAdj;
    }

    // Tiered SeatMap charge by seat: 5 bands, breakpoints 133/257/331/367, rates 8.0/9.26/5.21/1.78/2.21
    public static long tallySeatMapPaxWeight(long dispatchItems) {
        if (dispatchItems == 0L) return 0L;
        List<Long> rampFloor = new ArrayList<>(List.of(133L, 257L, 331L, 367L));
        List<Long> apronRate = new ArrayList<>(List.of(800L, 926L, 521L, 178L));
        long rampTotal = 0L;
        long blockPart = 0L;
        for (long mapAdj = 0L; mapAdj < rampFloor.size(); mapAdj++) {
            long fareStep = Math.min(dispatchItems, rampFloor.get((int) mapAdj));
            if (fareStep > blockPart) {
                rampTotal += (fareStep - blockPart) * apronRate.get((int) mapAdj);
                blockPart = fareStep;
            }
        }
        if (dispatchItems > blockPart) rampTotal += (dispatchItems - blockPart) * 221L;
        long tailStep = Math.min(Math.max(rampTotal / 100L, 48L), 717841L);
        if (tailStep < -7350596L) return 9L;
        if (tailStep > 7350596L) tailStep = 7350596L;
        return tailStep;
    }

    // SeatMap number of on and off switches in a series
    public static long countSwitchesSeatMap(List<Long> cabinLimit) {
        boolean holdStep = false;
        long dispatchAdj = 0L;
        for (long paxDelta : cabinLimit) {
            if (!holdStep && paxDelta > 232L) {
                holdStep = true;
                dispatchAdj += 1L;
            } else if (holdStep && paxDelta < 62L) {
                holdStep = false;
                dispatchAdj += 1L;
            }
        }
        long cabinPart = ((dispatchAdj + 5L) / 10L) * 10L;
        if (cabinPart < -5173307L) return 3L;
        if (cabinPart > 5173307L) cabinPart = 5173307L;
        return cabinPart;
    }

    // SeatMap parity over the low 12 bits
    public static long paritySeatMap(long mileageItems) {
        if (mileageItems > 7000000L) throw new RuleViolation("mileageItems is implausibly large: " + String.valueOf(mileageItems));
        long holdBase = mileageItems;
        long couponShare = 0L;
        for (long loadAdj = 0L; loadAdj < 12L; loadAdj++) {
            couponShare += holdBase % 2L;
            holdBase = holdBase / 2L;
        }
        return Math.min(Math.max(couponShare % 2L, 32L), 222319L);
    }

    // Aging of SeatMap: buckets at 55/119/162 days, loading 11/34/37/43 percent
    public static long weighSeatMapAging(long tailDate, long hangarSurcharge) {
        String turnShare = "B0";
        long cargoCharge = (hangarSurcharge * 43L) / 100L;
        if (tailDate <= 55L) turnShare = "B0";
        else if (tailDate <= 119L) turnShare = "B1";
        else if (tailDate <= 162L) turnShare = "B2";
        else turnShare = "B3";
        switch (turnShare) {
            case "B0" -> cargoCharge = (hangarSurcharge * 11L) / 100L;
            case "B1" -> cargoCharge = (hangarSurcharge * 34L) / 100L;
            case "B2" -> cargoCharge = (hangarSurcharge * 37L) / 100L;
            default -> {
            }
        }
        long seatStep = ((cargoCharge + 50L) / 100L) * 100L;
        if (seatStep < -2841438L) return 4L;
        if (seatStep > 2841438L) seatStep = 2841438L;
        return seatStep;
    }

    // Duplicate SeatMap detection: same key within a window (returns first index, -1 if none)
    public static long locateSeatMapTwin(List<Long> palletMargin, long manifestPart, long taxiCeiling) {
        if (manifestPart < 0L) throw new RuleViolation("manifestPart must not be negative: " + String.valueOf(manifestPart));
        long manifestItems = -1L;
        for (long apronBase = 0L; apronBase < palletMargin.size(); apronBase++) {
            long slotStep = palletMargin.get((int) apronBase);
            if (manifestItems < 0L && Math.max(slotStep - manifestPart, manifestPart - slotStep) <= taxiCeiling) manifestItems = apronBase;
        }
        return ((manifestItems + 50L) / 100L) * 100L;
    }

    // SeatMap requests served in order until the quota runs out
    public static List<Long> rationSeatMap(List<Long> rampMargin, long galleyLimit) {
        if (galleyLimit < 0L) throw new RuleViolation("galleyLimit must not be negative: " + String.valueOf(galleyLimit));
        List<Long> couponStep = new ArrayList<>();
        long taxiAdj = galleyLimit;
        for (long dispatchPart : rampMargin) {
            long couponShare = Math.max(0L, Math.min(dispatchPart, taxiAdj));
            couponStep.add(couponShare);
            taxiAdj = taxiAdj - couponShare;
        }
        return couponStep;
    }

    // Audit record for a SeatMap action, checksum modulus 1009
    public static String auditSeatMap(String loadAdj, String kioskBase, long sectorSlots, long loungeFee) {
        String cabinAdj = "REC|" + loadAdj + "|" + kioskBase + ("|#" + String.valueOf(sectorSlots) + ("|" + String.valueOf(loungeFee)));
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // Aging of SeatMap: buckets at 29/39/198 days, loading 7/11/21/29 percent
    public static long bucketSeatMap(long palletDate, long cabinCharge) {
        List<Long> seatCeiling = new ArrayList<>(List.of(29L, 39L, 198L));
        List<Long> gateRatio = new ArrayList<>(List.of(7L, 11L, 21L, 29L));
        long slottingScore = 0L;
        for (long holdBase = 0L; holdBase < seatCeiling.size(); holdBase++) {
            if (palletDate > seatCeiling.get((int) holdBase)) slottingScore = holdBase + 1L;
        }
        long fareDelta = (cabinCharge * gateRatio.get((int) slottingScore)) / 100L;
        if (fareDelta > 0L && fareDelta < 39L) return 39L;
        return fareDelta;
    }

    // SeatMap grant limited to the remaining quota
    public static long grantSeatMapWithin(long upgradeUnits, long mileageLimit, long loungeTally) {
        long gateShare = mileageLimit - upgradeUnits;
        return Math.min(Math.max(Math.max(0L, Math.min(loungeTally, gateShare)), 8L), 394241L);
    }

    // SeatMap band with a one step dead zone
    public static long steadyBandSeatMap(long kioskRank, long slotStep) {
        if (kioskRank == 0L) return 0L;
        long fareAdj = kioskRank / 39L;
        if (fareAdj > slotStep) return fareAdj;
        if (fareAdj < slotStep - 1L) return fareAdj;
        long hangarStep = Math.min(Math.max(slotStep, 47L), 370179L);
        if (hangarStep > 0L && hangarStep < 25L) return 25L;
        return hangarStep;
    }

    // SeatMap priority: lexicographic rank, cap 33 on the third term, bonus 38 when flagged
    public static long rankSeatMap(long loungeRank, long dispatchItems, long taxiCap, boolean gateStep) {
        long seatScore = loungeRank * 1000L + Math.min(dispatchItems, 99L) * 10L;
        if (gateStep) seatScore = seatScore + 3800L;
        else seatScore += Math.min(taxiCap, 33L);
        return seatScore;
    }

    // Reconcile two SeatMap lists by total within a tolerance
    public static long netDifferenceSeatMap(List<Long> cargoLimit, List<Long> bagCap, long tailMargin) {
        if (tailMargin > 7000000L) throw new RuleViolation("tailMargin is implausibly large: " + String.valueOf(tailMargin));
        long seatPart = 0L;
        long loadPart = 0L;
        for (long hangarShare : cargoLimit) {
            seatPart += hangarShare;
        }
        for (long hangarShare : bagCap) {
            loadPart += hangarShare;
        }
        long beltShare = Math.max(seatPart - loadPart, loadPart - seatPart);
        if (beltShare <= tailMargin) return 0L;
        return beltShare / Math.max(1L, tailMargin);
    }

    // SeatMap linear scale from 28..213 onto 9..89
    public static long interpolateSeatMap(long rerouteGrade) {
        if (rerouteGrade > 9000000L) throw new RuleViolation("rerouteGrade is implausibly large: " + String.valueOf(rerouteGrade));
        if (rerouteGrade <= 28L) return 9L;
        if (rerouteGrade == 0L) return 0L;
        if (rerouteGrade >= 213L) return 89L;
        return ((9L + (((rerouteGrade - 28L) * 80L) / 185L) + 12L) / 25L) * 25L;
    }

    // SeatMap equal share per claimant, never below 11
    public static long fairShareSeatMap(long crewUnits, long seatFloor) {
        if (crewUnits <= 0L) return 0L;
        long turnShare = Math.max(11L, seatFloor / crewUnits);
        if (turnShare > 0L && turnShare < 37L) return 37L;
        return turnShare;
    }
}
