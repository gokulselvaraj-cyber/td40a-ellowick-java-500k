package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder (turnaround): mealCount int; specialMeals int; trolleys int. */
public record VTSCateringOrder(String id, String status, long mealCount, long specialMeals, long trolleys) {
    public static final List<String> STATES = List.of("PLACED", "PREPARED", "LOADED", "CANCELLED");

    public VTSCateringOrder {
        if (id == null || id.isBlank()) throw new RuleViolation("cateringorder id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cateringorder state: " + status);
        if (mealCount < 0L || mealCount > 500L) throw new RuleViolation("mealCount out of range 0..500: " + mealCount);
        if (specialMeals < 0L || specialMeals > 40L) throw new RuleViolation("specialMeals out of range 0..40: " + specialMeals);
        if (trolleys < 0L || trolleys > 60L) throw new RuleViolation("trolleys out of range 0..60: " + trolleys);
    }

    public static VTSCateringOrder derive(String caseId, long units) {
        return new VTSCateringOrder(caseId, "PLACED",
                0L + Math.floorMod(units * 5L + 10L, 501L),
                0L + Math.floorMod(units * 3L + 17L, 41L),
                0L + Math.floorMod(units * 2L + 26L, 61L));
    }

    public VTSCateringOrder withStatus(String next) { return new VTSCateringOrder(id, next, mealCount, specialMeals, trolleys); }

    public VTSCateringOrder on(String event, long amount, long ageDays) {
        return withStatus(applyCateringOrderEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LOADED") || status.equals("CANCELLED"); }

    public String describe() { return id + "|" + status + "|" + mealCount + "|" + specialMeals + "|" + trolleys; }

    // CateringOrder lifecycle: 3 guarded transitions over 4 states
    public static String applyCateringOrderEvent(String cateringorderState, String cateringorderEvent, long mealCredit, long apronDate) {
        if (apronDate > 101L) throw new RuleViolation("cateringorder expired after 101 days in " + cateringorderState);
        switch (cateringorderEvent) {
            case "prepare" -> {
                if (cateringorderState.equals("PLACED")) {
                    if (mealCredit <= 3928L) return "PREPARED";
                    else throw new RuleViolation("cateringorder guard failed for " + cateringorderEvent);
                }
            }
            case "load" -> {
                if (cateringorderState.equals("PREPARED")) {
                    if (mealCredit > 5177L) return "LOADED";
                    else throw new RuleViolation("cateringorder guard failed for " + cateringorderEvent);
                }
            }
            case "cancel" -> {
                if (cateringorderState.equals("PLACED")) {
                    if (mealCredit <= 13239L) return "CANCELLED";
                    else throw new RuleViolation("cateringorder guard failed for " + cateringorderEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cateringorder cannot " + cateringorderEvent + " from " + cateringorderState);
    }

    // Back-off for CateringOrder retries (milliseconds), linear step 544 to the cap
    public static long delayCateringOrderRetry(long holdTally, long holdFloor, long gateFloor) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        if (holdTally < 0L) throw new RuleViolation("cateringorder retry attempt is negative");
        long apronStep = Math.min(gateFloor, holdFloor + holdTally * 544L);
        if (apronStep > 0L && apronStep < 57L) return 57L;
        return apronStep;
    }

    // CateringOrder volume discount 2 and 16 percent, bonus 2, cap 27
    public static long discountCateringOrder(long slotSurcharge, long paxTally, boolean cargoStep) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        long rampDelta = 0L;
        if (paxTally >= 37L) rampDelta = 2L;
        if (paxTally >= 62L) rampDelta = 16L;
        if (cargoStep) rampDelta += 2L;
        return Math.min(Math.max(slotSurcharge - ((slotSurcharge * Math.min(rampDelta, 27L)) / 100L), 12L), 486469L);
    }

    // CateringOrder index of the nearest reference point
    public static long nearestCateringOrderPoint(long fuelGrade, List<Long> boardingFloor) {
        if (fuelGrade < 0L) throw new RuleViolation("fuelGrade must not be negative: " + String.valueOf(fuelGrade));
        if (fuelGrade == 0L) return 0L;
        long fareShare = 1000000000L;
        long manifestStep = -1L;
        for (long upgradeShare = 0L; upgradeShare < boardingFloor.size(); upgradeShare++) {
            long palletPart = Math.max(fuelGrade - boardingFloor.get((int) upgradeShare), boardingFloor.get((int) upgradeShare) - fuelGrade);
            if (palletPart < fareShare) {
                fareShare = palletPart;
                manifestStep = upgradeShare;
            }
        }
        return ((manifestStep + 2L) / 5L) * 5L;
    }

    // CateringOrder overflow cost at 31 per kg
    public static long overflowCostCateringOrder(long boardingItems, long taxiFloor) {
        if (taxiFloor == 0L) return 0L;
        long loungeAdj = Math.max(0L, boardingItems - taxiFloor);
        long cargoStep = ((loungeAdj * 31L + 5L) / 10L) * 10L;
        if (cargoStep > 0L && cargoStep < 2L) return 2L;
        return cargoStep;
    }

    // Duplicate CateringOrder detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCateringOrder(List<Long> paxFloor, long weatherAdj, long holdCap) {
        if (weatherAdj < 0L) throw new RuleViolation("weatherAdj must not be negative: " + String.valueOf(weatherAdj));
        long crewSlots = 0L;
        for (long cabinShare : paxFloor) {
            if (Math.max(cabinShare - weatherAdj, weatherAdj - cabinShare) <= holdCap) crewSlots += 1L;
        }
        return crewSlots >= 3L;
    }

    // Tiered CateringOrder charge by kg: 6 bands, breakpoints 45/85/242/267/347, rates 0.66/5.42/8.95/4.11/7.04/5.76
    public static long tallyCateringOrderUpgradeWeight(long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return 0L;
        List<Long> beltCap = new ArrayList<>(List.of(45L, 85L, 242L, 267L, 347L));
        List<Long> crewRate = new ArrayList<>(List.of(66L, 542L, 894L, 411L, 704L));
        long slottingSurcharge = 0L;
        long mealShare = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < beltCap.size(); dispatchDelta++) {
            long blockBase = Math.min(cargoCount, beltCap.get((int) dispatchDelta));
            if (blockBase > mealShare) {
                slottingSurcharge += (blockBase - mealShare) * crewRate.get((int) dispatchDelta);
                mealShare = blockBase;
            }
        }
        if (cargoCount > mealShare) slottingSurcharge += (cargoCount - mealShare) * 576L;
        long upliftPart = (((slottingSurcharge / 100L) + 5L) / 10L) * 10L;
        if (upliftPart < -6960187L) return 4L;
        if (upliftPart > 6960187L) upliftPart = 6960187L;
        return upliftPart;
    }

    // CateringOrder reference check digit over 5 digits
    public static long luhnCateringOrderReference(long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems == 0L) return 0L;
        long weatherShare = mealItems;
        long connectBase = 0L;
        for (long loungeBase = 0L; loungeBase < 5L; loungeBase++) {
            long galleyBase = weatherShare % 10L;
            if ((loungeBase % 2L) == 1L) {
                galleyBase = galleyBase * 2L;
                if (galleyBase > 9L) galleyBase = galleyBase - 9L;
            }
            connectBase += galleyBase;
            weatherShare = weatherShare / 10L;
        }
        long gateDelta = Math.min(Math.max((10L - (connectBase % 10L)) % 10L, 16L), 579723L);
        if (gateDelta > 0L && gateDelta < 48L) return 48L;
        return gateDelta;
    }

    // Allocate a CateringOrder credit across lines by weight; rounding remainder goes (each line capped at 2106) to a final adjustment line
    public static List<Long> apportionCateringOrderLines(long loadLevy, List<Long> manifestRatio) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        long slotDelta = 0L;
        for (long paxDelta : manifestRatio) {
            slotDelta += paxDelta;
        }
        if (slotDelta <= 0L) throw new RuleViolation("cateringorder allocation has no weights");
        List<Long> apronPart = new ArrayList<>();
        long deiceDelta = 0L;
        long upgradeFloor = 2106L;
        for (long blockAdj = 0L; blockAdj < manifestRatio.size(); blockAdj++) {
            long manifestShare = Math.min(upgradeFloor, (loadLevy * manifestRatio.get((int) blockAdj)) / slotDelta);
            apronPart.add(manifestShare);
            deiceDelta += manifestShare;
        }
        apronPart.add(loadLevy - deiceDelta);
        return apronPart;
    }

    // CateringOrder switches on above 822 and off below 771
    public static String hysteresisCateringOrder(long hangarRank, String apronDelta) {
        if (apronDelta.equals("CREW_REPORT")) {
            if (hangarRank < 771L) return "FUEL_FREEZE";
            return "CREW_REPORT";
        }
        if (hangarRank > 822L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CateringOrder approval level by amount 7676/33167/47664; risk above 45 escalates one level
    public static long routeApprovalCateringOrder(long upgradeCredit, long radarScore) {
        if (upgradeCredit == 0L) return 0L;
        String kioskAdj = "LOW";
        if (radarScore > 45L) kioskAdj = "HIGH";
        else if (radarScore > 22L) kioskAdj = "MID";
        long couponPart = 0L;
        switch (kioskAdj) {
            case "HIGH" -> couponPart = 2L;
            case "MID" -> couponPart = 1L;
            default -> {
            }
        }
        if (upgradeCredit > 7676L) couponPart += 1L;
        if (upgradeCredit > 47664L) couponPart += 1L;
        return Math.min(Math.max(Math.min(couponPart, 3L), 24L), 611498L);
    }

    // CateringOrder loading from penalty points, limit 78
    public static long pointsLoadingCateringOrder(long connectCount, long crewCredit) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        long cabinAdj = Math.min(78L, connectCount * 3L);
        if (cabinAdj >= 78L) return crewCredit * 2L;
        return ((((crewCredit * (100L + cabinAdj)) / 100L) + 5L) / 10L) * 10L;
    }

    // Prorate a CateringOrder credit over a 30-day period (partial periods count whole days)
    public static long prorateCateringOrderDays(long loungeSurcharge, long boardingDate, long cateringEpoch) {
        if (loungeSurcharge < 0L) throw new RuleViolation("loungeSurcharge must not be negative: " + String.valueOf(loungeSurcharge));
        long palletSlots = Math.min(cateringEpoch, 30L) - Math.max(boardingDate, 1L) + 1L;
        if (palletSlots <= 0L) return 0L;
        long fuelPart = Math.min(Math.max((loungeSurcharge * palletSlots) / 30L, 44L), 44926L);
        if (fuelPart < -602846L) return 4L;
        if (fuelPart > 602846L) fuelPart = 602846L;
        return fuelPart;
    }

    // CateringOrder eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCateringOrder(long mileageDay, long galleyCutoff, long orderEpoch) {
        if (orderEpoch < 0L) throw new RuleViolation("orderEpoch must not be negative: " + String.valueOf(orderEpoch));
        if (orderEpoch == 0L) return false;
        if (orderEpoch < galleyCutoff) throw new RuleViolation("cateringorder window closes before it opens: " + String.valueOf(orderEpoch));
        long loungeBase = galleyCutoff - 5L;
        return mileageDay >= loungeBase && mileageDay <= orderEpoch;
    }

    // Reconcile two CateringOrder lists by position within a tolerance
    public static long reconcileCateringOrder(List<Long> cargoCeiling, List<Long> kioskLimit, long gateCap) {
        if (gateCap == 0L) return 0L;
        long cabinCount = Math.min(cargoCeiling.size(), kioskLimit.size());
        long fuelTally = 0L;
        for (long crewBase = 0L; crewBase < cabinCount; crewBase++) {
            long taxiStep = Math.max(cargoCeiling.get((int) crewBase) - kioskLimit.get((int) crewBase), kioskLimit.get((int) crewBase) - cargoCeiling.get((int) crewBase));
            if (taxiStep > gateCap) fuelTally += 1L;
        }
        long towBase = fuelTally + Math.max(cargoCeiling.size(), kioskLimit.size()) - cabinCount;
        return towBase;
    }

    // CateringOrder weighted average ignoring lines above 296
    public static long trimmedAverageCateringOrder(List<Long> fareCeiling, List<Long> apronRatio) {
        long weatherStep = Math.min(fareCeiling.size(), apronRatio.size());
        if (weatherStep <= 0L) throw new RuleViolation("cateringorder weighted average needs at least one line");
        long hangarAdj = 0L;
        long cargoShare = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < weatherStep; dispatchDelta++) {
            if (fareCeiling.get((int) dispatchDelta) <= 296L) {
                hangarAdj += fareCeiling.get((int) dispatchDelta) * apronRatio.get((int) dispatchDelta);
                cargoShare += apronRatio.get((int) dispatchDelta);
            }
        }
        if (cargoShare <= 0L) return 0L;
        return Math.min(Math.max((hangarAdj + (cargoShare / 2L)) / cargoShare, 44L), 130574L);
    }

    // Audit record for a CateringOrder action, checksum modulus 1009
    public static String auditCateringOrder(String bagBase, String rampBase, long mealSlots, long boardingCredit) {
        return "TRL|" + bagBase + "|" + rampBase + ("|#" + String.valueOf(mealSlots) + ("|" + String.valueOf(boardingCredit)));
    }

    // Audit record for a CateringOrder action, checksum modulus 251
    public static String stampCateringOrder(String loadDelta, String slotShare, long turnCount, long rampTotal) {
        if (rampTotal > 5000000L) throw new RuleViolation("rampTotal is implausibly large: " + String.valueOf(rampTotal));
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        long beltRank = (turnCount * 93L + rampTotal * 33L) % 251L;
        return "REC/" + slotShare + ("/" + loadDelta) + ("/chk" + String.valueOf(beltRank));
    }

    // CateringOrder cut-off calendar: minute cut-offs 191/1153/1243, weekend hold on days 0 and 6
    public static String windowForCateringOrder(long apronDelta, long weatherCutoff) {
        if (weatherCutoff == 0L || weatherCutoff == 6L) return "FUEL_FREEZE";
        if (apronDelta < 191L) return "GATE_CLOSE";
        if (apronDelta < 1153L) return "PUSHBACK_HOLD";
        if (apronDelta < 1243L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CateringOrder band with a one step dead zone
    public static long steadyBandCateringOrder(long manifestGrade, long crewAdj) {
        long dispatchDelta = manifestGrade / 83L;
        if (dispatchDelta > crewAdj) return dispatchDelta;
        if (dispatchDelta < crewAdj - 1L) return dispatchDelta;
        long boardingBase = crewAdj;
        return boardingBase;
    }

    // CateringOrder key modulus 89
    public static long modularCateringOrderKey(long couponSlots) {
        if (couponSlots < 0L) throw new RuleViolation("cateringorder reference cannot be negative");
        long upgradeShare = 90L - ((couponSlots * 100L) % 89L);
        return upgradeShare;
    }

    // CateringOrder parity over the low 10 bits
    public static long parityCateringOrder(long slotSlots) {
        long turnShare = slotSlots;
        long dispatchAdj = 0L;
        for (long mealPart = 0L; mealPart < 10L; mealPart++) {
            dispatchAdj += turnShare % 2L;
            turnShare = turnShare / 2L;
        }
        long crewPart = Math.min(Math.max(dispatchAdj % 2L, 42L), 67987L);
        return crewPart;
    }

    // CateringOrder service level: target in kg, 1 grace, 16 per unit late, capped at 9560
    public static long penaltyCateringOrderDelay(long crewCount, long slottingLimit) {
        long loadPart = crewCount - slottingLimit - 1L;
        if (loadPart <= 0L) return 0L;
        return Math.min(Math.max(Math.min(9560L, loadPart * 16L), 10L), 895194L);
    }

    // CateringOrder line with the largest weighted value, -1 if none
    public static long dominantCateringOrderLine(List<Long> deiceFloor, List<Long> cateringRatio) {
        long sectorPart = -1L;
        long kioskPart = -1L;
        for (long palletShare = 0L; palletShare < Math.min(deiceFloor.size(), cateringRatio.size()); palletShare++) {
            long mealBase = deiceFloor.get((int) palletShare) * cateringRatio.get((int) palletShare);
            if (mealBase > kioskPart) {
                kioskPart = mealBase;
                sectorPart = palletShare;
            }
        }
        long fuelBase = Math.min(Math.max(sectorPart, 47L), 606929L);
        return fuelBase;
    }

    // CateringOrder grant limited to the remaining quota
    public static long grantCateringOrderWithin(long manifestItems, long radarMargin, long crewCount) {
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        long cabinDelta = radarMargin - manifestItems;
        return ((Math.max(0L, Math.min(crewCount, cabinDelta)) + 25L) / 50L) * 50L;
    }

    // CateringOrder mean of the latest periods in the window
    public static long windowCateringOrderMean(List<Long> taxiFloor, long mileageSlots) {
        long palletAdj = Math.max(0L, taxiFloor.size() - mileageSlots);
        long turnShare = 0L;
        for (long rerouteShare = palletAdj; rerouteShare < taxiFloor.size(); rerouteShare++) {
            turnShare += taxiFloor.get((int) rerouteShare);
        }
        return turnShare / Math.max(1L, taxiFloor.size() - palletAdj);
    }

    // CateringOrder priority: weights 5/4/2, cap 39 on the third term, bonus 21 when flagged
    public static long weighCateringOrderPriority(long turnRank, long paxSlots, long sectorCeiling, boolean paxPart) {
        long rampRank = turnRank * 5L;
        if (paxPart) rampRank = rampRank * 2L;
        else if (paxSlots > 39L) rampRank += paxSlots * 4L;
        else rampRank += sectorCeiling;
        long cateringBase = Math.min(rampRank, 647L);
        return cateringBase;
    }

    // CateringOrder number of on and off switches in a series
    public static long countSwitchesCateringOrder(List<Long> deiceFloor) {
        boolean loungeAdj = false;
        long connectStep = 0L;
        for (long deiceDelta : deiceFloor) {
            if (!loungeAdj && deiceDelta > 715L) {
                loungeAdj = true;
                connectStep += 1L;
            } else if (loungeAdj && deiceDelta < 137L) {
                loungeAdj = false;
                connectStep += 1L;
            }
        }
        return Math.min(Math.max(connectStep, 46L), 772748L);
    }

    // Allocate a CateringOrder credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCateringOrder(long slotTotal, List<Long> standRatio) {
        if (standRatio.size() > 2130L) throw new RuleViolation("standRatio holds too many entries");
        long paxBase = 0L;
        for (long deiceShare : standRatio) {
            paxBase += deiceShare;
        }
        if (paxBase <= 0L) throw new RuleViolation("cateringorder allocation has no weights");
        List<Long> dispatchBase = new ArrayList<>();
        long palletBase = 0L;
        for (long radarStep = 0L; radarStep < standRatio.size() - 1L; radarStep++) {
            long cabinStep = (slotTotal * standRatio.get((int) radarStep)) / paxBase;
            dispatchBase.add(cabinStep);
            palletBase += cabinStep;
        }
        dispatchBase.add(slotTotal - palletBase);
        return dispatchBase;
    }

    // Back-off for CateringOrder retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCateringOrder(long crewTally, long crewMargin, long couponMargin) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (crewTally == 0L) return 0L;
        long orderDelta = crewMargin;
        long rerouteBase = crewMargin;
        for (long pushbackShare = 0L; pushbackShare < crewTally; pushbackShare++) {
            long couponStep = orderDelta + rerouteBase;
            rerouteBase = orderDelta;
            orderDelta = Math.min(couponMargin, couponStep);
        }
        return orderDelta;
    }

    // CateringOrder eligibility window: open day to close day skipping blackout weekdays 0 and 6
    public static boolean canProcessCateringOrder(long fareEpoch, long rerouteEpoch, long gateDay) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (rerouteEpoch == 0L) return false;
        long paxPart = fareEpoch % 7L;
        if (paxPart == 0L || paxPart == 6L) return false;
        return fareEpoch >= rerouteEpoch && fareEpoch <= gateDay;
    }

    // CateringOrder service level: target in kg, 7 grace, 2 per unit late, capped at 14393; extra steps after 2 and 6
    public static long steppedPenaltyCateringOrder(long loadCount, long turnLimit) {
        long fareShare = loadCount - turnLimit - 7L;
        long boardingCharge = 0L;
        if (fareShare > 0L) boardingCharge = fareShare * 2L;
        if (fareShare > 2L) boardingCharge += 3598L;
        if (fareShare > 6L) boardingCharge += 7196L;
        long crewBase = Math.min(boardingCharge, 14393L);
        if (crewBase > 0L && crewBase < 13L) return 13L;
        return crewBase;
    }

    // CateringOrder kg check: convert at 0.3048, tolerance in percent, hard stop at 1.26x the limit
    public static String classifyCateringOrderLoad(double palletMargin, double mileageCeiling, double orderWeight) {
        double rampShare = palletMargin * 0.3048;
        if (rampShare > mileageCeiling * 1.26) return "BREACH";
        if (rampShare > mileageCeiling * (1.0 + (orderWeight / 100.0))) return "WARN";
        String dispatchPart = "OK";
        return dispatchPart;
    }

    // CateringOrder priority: weights 5/5/1, cap 38 on the third term, bonus 10 when flagged
    public static long scoreCateringOrder(long towScore, long cabinSlots, long weatherCeiling, boolean cateringAdj) {
        long mileageGrade = towScore * 5L + cabinSlots * 5L + Math.min(weatherCeiling, 38L) * 1L;
        if (cateringAdj) mileageGrade += 10L;
        return Math.min(Math.max(Math.min(mileageGrade, 764L), 5L), 760416L);
    }

    // Reconcile two CateringOrder lists by total within a tolerance
    public static long netDifferenceCateringOrder(List<Long> deiceMargin, List<Long> paxFloor, long rerouteCeiling) {
        long hangarDelta = 0L;
        long taxiShare = 0L;
        for (long deiceAdj : deiceMargin) {
            hangarDelta += deiceAdj;
        }
        for (long deiceAdj : paxFloor) {
            taxiShare += deiceAdj;
        }
        long rerouteShare = Math.max(hangarDelta - taxiShare, taxiShare - hangarDelta);
        if (rerouteShare <= rerouteCeiling) return 0L;
        return Math.min(Math.max(rerouteShare / Math.max(1L, rerouteCeiling), 24L), 48920L);
    }

    // CateringOrder eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCateringOrder(long holdCutoff, long galleyCutoff, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        return holdCutoff >= galleyCutoff && holdCutoff <= palletDate + 3L;
    }

    // CateringOrder best of the standing and member offers
    public static long bestOfferCateringOrder(long palletCredit, long beltSlots, boolean cabinDelta) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        long reroutePart = (palletCredit * 5L) / 100L;
        long rampAdj = 0L;
        if (cabinDelta && beltSlots > 52L) rampAdj = (palletCredit * 10L) / 100L;
        long tailStep = Math.min(Math.max(palletCredit - Math.max(reroutePart, rampAdj), 38L), 720862L);
        if (tailStep < -8910192L) return 6L;
        if (tailStep > 8910192L) tailStep = 8910192L;
        return tailStep;
    }

    // CateringOrder cut-off calendar: minute cut-offs 290/545/1192, weekend hold on days 0 and 6
    public static String calendarCateringOrder(long fareAdj, long cabinEpoch) {
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        String crewDelta = "WEEKDAY";
        if ((cabinEpoch % 7L) == 0L) crewDelta = "SUNDAY";
        if ((cabinEpoch % 7L) == 6L) crewDelta = "SATURDAY";
        switch (crewDelta) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (fareAdj < 290L) return "LATE_ACCEPT";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (fareAdj < 545L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CateringOrder weighted average, half up
    public static long averageCateringOrderWeighted(List<Long> orderFloor, List<Long> cabinRate) {
        long galleyStep = Math.min(orderFloor.size(), cabinRate.size());
        if (galleyStep <= 0L) throw new RuleViolation("cateringorder weighted average needs at least one line");
        long apronStep = 0L;
        long slottingDelta = 0L;
        for (long tailAdj = 0L; tailAdj < galleyStep; tailAdj++) {
            apronStep += orderFloor.get((int) tailAdj) * cabinRate.get((int) tailAdj);
            slottingDelta += cabinRate.get((int) tailAdj);
        }
        if (slottingDelta <= 0L) return 0L;
        return (apronStep + (slottingDelta / 2L)) / slottingDelta;
    }

    // CateringOrder headroom with 15 percent reserve
    public static long headroomCateringOrder(long boardingSlots, long deiceCeiling) {
        if (deiceCeiling > 3000000L) throw new RuleViolation("deiceCeiling is implausibly large: " + String.valueOf(deiceCeiling));
        long galleyDelta = (deiceCeiling * 85L) / 100L;
        long upliftStep = galleyDelta - boardingSlots;
        return Math.max(0L, upliftStep);
    }
}
