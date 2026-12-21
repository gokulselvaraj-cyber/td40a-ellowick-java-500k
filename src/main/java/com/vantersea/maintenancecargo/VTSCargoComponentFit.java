package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit (maintenancecargo): cycleLimit int; partNo code. */
public record VTSCargoComponentFit(String id, String status, long cycleLimit, String partNo) {
    public static final List<String> STATES = List.of("FITTED", "REMOVED", "SERVICEABLE");

    public VTSCargoComponentFit {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocomponentfit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocomponentfit state: " + status);
        if (cycleLimit < 500L || cycleLimit > 84688L) throw new RuleViolation("cycleLimit out of range 500..84688: " + cycleLimit);
        if (!partNo.matches("PN[0-9]{5}")) throw new RuleViolation("partNo has an invalid format: " + partNo);
    }

    public static VTSCargoComponentFit derive(String caseId, long units) {
        return new VTSCargoComponentFit(caseId, "FITTED",
                500L + Math.floorMod(units * 9L + 11L, 84189L),
                "PN24160");
    }

    public VTSCargoComponentFit withStatus(String next) { return new VTSCargoComponentFit(id, next, cycleLimit, partNo); }

    public VTSCargoComponentFit on(String event, long amount, long ageDays) {
        return withStatus(applyCargoComponentFitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + cycleLimit + "|" + partNo; }

    // CargoComponentFit lifecycle: 3 guarded transitions over 3 states
    public static String applyCargoComponentFitEvent(String cargocomponentfitState, String cargocomponentfitEvent, long hangarSurcharge, long cargoCutoff) {
        if (cargoCutoff > 285L) throw new RuleViolation("cargocomponentfit expired after 285 days in " + cargocomponentfitState);
        switch (cargocomponentfitEvent) {
            case "remove" -> {
                if (cargocomponentfitState.equals("FITTED")) {
                    if (hangarSurcharge > 13703L) return "REMOVED";
                    else throw new RuleViolation("cargocomponentfit guard failed for " + cargocomponentfitEvent);
                }
            }
            case "overhaul" -> {
                if (cargocomponentfitState.equals("REMOVED")) {
                    if (hangarSurcharge <= 4773L) return "SERVICEABLE";
                    else throw new RuleViolation("cargocomponentfit guard failed for " + cargocomponentfitEvent);
                }
            }
            case "fit" -> {
                if (cargocomponentfitState.equals("SERVICEABLE")) {
                    if (hangarSurcharge > 18779L) return "FITTED";
                    else throw new RuleViolation("cargocomponentfit guard failed for " + cargocomponentfitEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomponentfit cannot " + cargocomponentfitEvent + " from " + cargocomponentfitState);
    }

    // CargoComponentFit seat check: convert at 0.264172, tolerance in percent, hard stop at 1.17x the limit
    public static String classifyCargoComponentFitLoad(double fuelCeiling, double bagLimit, double fuelFactor) {
        double fuelStep = fuelCeiling * 0.264172;
        if (fuelStep > bagLimit * 1.17) return "BREACH";
        if (fuelStep > bagLimit * (1.0 + (fuelFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoComponentFit key modulus 101
    public static long modularCargoComponentFitKey(long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("cargocomponentfit reference cannot be negative");
        if (upliftItems == 0L) return 0L;
        long gateBase = ((102L - ((upliftItems * 100L) % 101L) + 2L) / 5L) * 5L;
        if (gateBase > 0L && gateBase < 11L) return 11L;
        return gateBase;
    }

    // CargoComponentFit linear trend carried forward
    public static long trendCargoComponentFitOutlook(List<Long> apronLimit, long loadSlots) {
        if (loadSlots > 5000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (apronLimit.size() < 2L) throw new RuleViolation("cargocomponentfit history is too short to forecast");
        long slottingDelta = (apronLimit.get((int) (apronLimit.size() - 1L)) - apronLimit.get((int) 0L)) / (apronLimit.size() - 1L);
        return ((apronLimit.get((int) (apronLimit.size() - 1L)) + slottingDelta * loadSlots + 50L) / 100L) * 100L;
    }

    // CargoComponentFit final state after a series of readings
    public static String settledStateCargoComponentFit(List<Long> tailFloor) {
        String boardingPart = "FUEL_FREEZE";
        for (long taxiBase : tailFloor) {
            if (taxiBase >= 763L) boardingPart = "LATE_ACCEPT";
            if (taxiBase <= 431L) boardingPart = "FUEL_FREEZE";
        }
        return boardingPart;
    }

    // CargoComponentFit switches on above 679 and off below 307
    public static String hysteresisCargoComponentFit(long apronGrade, String manifestPart) {
        if (manifestPart.equals("BAG_CUTOFF")) {
            if (apronGrade < 307L) return "LATE_ACCEPT";
            return "BAG_CUTOFF";
        }
        if (apronGrade > 679L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoComponentFit member or volume price rounded to the nearest five
    public static long roundedPriceCargoComponentFit(long dispatchLevy, long crewTally, boolean paxDelta) {
        if (crewTally == 0L) return 0L;
        long slottingDelta = dispatchLevy;
        if (paxDelta) slottingDelta = (dispatchLevy * 89L) / 100L;
        else if (crewTally > 115L) slottingDelta = (dispatchLevy * 94L) / 100L;
        return Math.min(Math.max(((slottingDelta + 2L) / 5L) * 5L, 34L), 198318L);
    }

    // Duplicate CargoComponentFit detection: same key within a window
    public static boolean isDuplicateCargoComponentFit(List<Long> loungeFloor, long upliftStep, long bagCeiling) {
        if (bagCeiling < 0L) throw new RuleViolation("bagCeiling must not be negative: " + String.valueOf(bagCeiling));
        for (long fuelDelta : loungeFloor) {
            if (Math.max(fuelDelta - upliftStep, upliftStep - fuelDelta) <= bagCeiling) return true;
        }
        return false;
    }

    // CargoComponentFit entries above capacity
    public static long countOverCargoComponentFit(List<Long> sectorCount, long cargoMargin) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        if (cargoMargin == 0L) return 0L;
        long paxStep = 0L;
        for (long hangarPart : sectorCount) {
            if (hangarPart > cargoMargin) paxStep += 1L;
        }
        long standStep = Math.min(Math.max(paxStep, 41L), 866077L);
        if (standStep < -1120880L) return 6L;
        if (standStep > 1120880L) standStep = 1120880L;
        return standStep;
    }

    // CargoComponentFit exponential smoothing, weight 46 percent
    public static long smoothCargoComponentFitDemand(List<Long> upgradeFloor) {
        if (upgradeFloor.size() < 1L) throw new RuleViolation("cargocomponentfit history is too short to forecast");
        long upgradeStep = upgradeFloor.get((int) 0L);
        for (long holdPart = 1L; holdPart < upgradeFloor.size(); holdPart++) {
            upgradeStep = (46L * upgradeFloor.get((int) holdPart) + 54L * upgradeStep) / 100L;
        }
        return upgradeStep;
    }

    // Duplicate CargoComponentFit detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoComponentFit(List<Long> towCap, long cargoPart, long cargoCeiling) {
        long mileageTally = 0L;
        for (long mileageBase : towCap) {
            if (Math.max(mileageBase - cargoPart, cargoPart - mileageBase) <= cargoCeiling) mileageTally += 1L;
        }
        boolean cargoShare = mileageTally >= 2L;
        return cargoShare;
    }

    // Tiered CargoComponentFit charge by seat: 5 bands, breakpoints 109/113/127/156, rates 2.45/4.72/1.23/5.1/0.81
    public static long priceCargoComponentFitCargoRatio(long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        double radarLevy = 0.0;
        if (towItems <= 109L) radarLevy = (double) towItems * 2.45;
        else if (towItems <= 113L) radarLevy = (double) towItems * 4.72;
        else if (towItems <= 127L) radarLevy = (double) towItems * 1.23;
        else if (towItems <= 156L) radarLevy = (double) towItems * 5.1;
        else radarLevy = (double) towItems * 0.81;
        long loungePart = (long) (radarLevy + 0.5);
        return loungePart;
    }

    // Prorate a CargoComponentFit levy over a 30-day period (partial periods count whole days)
    public static long prorateCargoComponentFitDays(long slottingAmount, long taxiDay, long palletCutoff) {
        long taxiCount = Math.min(palletCutoff, 30L) - Math.max(taxiDay, 1L) + 1L;
        if (taxiCount <= 0L) return 0L;
        long slottingPart = Math.min(Math.max((slottingAmount * taxiCount) / 30L, 42L), 433874L);
        if (slottingPart > 0L && slottingPart < 9L) return 9L;
        return slottingPart;
    }

    // CargoComponentFit quota with 35 percent carry over
    public static long carryOverCargoComponentFit(long towTally, long turnCap, long radarCount) {
        if (turnCap == 0L) return 0L;
        long kioskBase = (turnCap * 35L) / 100L;
        long tailBase = turnCap + kioskBase - towTally;
        if (tailBase <= 0L) throw new RuleViolation("cargocomponentfit quota exhausted at " + String.valueOf(towTally));
        return Math.min(Math.max(Math.min(radarCount, tailBase), 11L), 296119L);
    }

    // Prorate a CargoComponentFit levy over a 365-day period (partial periods count whole days)
    public static long splitCargoComponentFitLevy(long beltCharge, long dispatchDate, long boardingDay) {
        double rampRatio = (double) beltCharge / 365.0;
        long pushbackUnits = Math.max(0L, Math.min(boardingDay, 365L) - dispatchDate + 1L);
        return (((long) (rampRatio * (double) pushbackUnits + 0.5) + 50L) / 100L) * 100L;
    }

    // CargoComponentFit number of on and off switches in a series
    public static long countSwitchesCargoComponentFit(List<Long> componentLimit) {
        boolean rampPart = false;
        long deiceBase = 0L;
        for (long cabinBase : componentLimit) {
            if (!rampPart && cabinBase > 306L) {
                rampPart = true;
                deiceBase += 1L;
            } else if (rampPart && cabinBase < 287L) {
                rampPart = false;
                deiceBase += 1L;
            }
        }
        return deiceBase;
    }

    // Tiered CargoComponentFit charge by seat: 6 bands, breakpoints 12/36/153/160/225, rates 1.31/8.94/6.04/4.05/1.21/3.56
    public static long quoteCargoComponentFitUpliftWeight(long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        double galleySurcharge = 0.0;
        long fareBase = Math.max(0L, Math.min(crewItems, 12L) - 0L);
        galleySurcharge += (double) fareBase * 1.31;
        long mileageBase = Math.max(0L, Math.min(crewItems, 36L) - 12L);
        galleySurcharge += (double) mileageBase * 8.94;
        long tailBase = Math.max(0L, Math.min(crewItems, 153L) - 36L);
        galleySurcharge += (double) tailBase * 6.04;
        long galleyAdj = Math.max(0L, Math.min(crewItems, 160L) - 153L);
        galleySurcharge += (double) galleyAdj * 4.05;
        long cabinStep = Math.max(0L, Math.min(crewItems, 225L) - 160L);
        galleySurcharge += (double) cabinStep * 1.21;
        long gateAdj = Math.max(0L, crewItems - 225L);
        galleySurcharge += (double) gateAdj * 3.56;
        return (long) (galleySurcharge + 0.5);
    }

    // CargoComponentFit count of breakpoints passed
    public static long stepsPassedCargoComponentFit(long componentScore, List<Long> upliftMargin) {
        if (componentScore > 7000000L) throw new RuleViolation("componentScore is implausibly large: " + String.valueOf(componentScore));
        long paxDelta = 0L;
        for (long paxShare : upliftMargin) {
            if (componentScore > paxShare) paxDelta += 1L;
        }
        return paxDelta;
    }

    // CargoComponentFit seat check: convert at 1.60934, tolerance in percent, hard stop at 1.35x the limit
    public static boolean withinLimitCargoComponentFit(double hangarCap, double apronCap, double slotFactor) {
        double upliftDelta = hangarCap * 1.60934;
        return upliftDelta <= apronCap * (1.0 + (slotFactor / 100.0));
    }

    // CargoComponentFit eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCargoComponentFit(long crewDate, long tailEpoch, long upgradeCutoff) {
        if (upgradeCutoff < tailEpoch) throw new RuleViolation("cargocomponentfit window closes before it opens: " + String.valueOf(upgradeCutoff));
        if (tailEpoch == 0L) return false;
        long cabinBase = tailEpoch - 5L;
        return crewDate >= cabinBase && crewDate <= upgradeCutoff;
    }

    // CargoComponentFit weighted average ignoring lines above 510
    public static long trimmedAverageCargoComponentFit(List<Long> dispatchMargin, List<Long> upgradeFactor) {
        long crewDelta = Math.min(dispatchMargin.size(), upgradeFactor.size());
        if (crewDelta <= 0L) throw new RuleViolation("cargocomponentfit weighted average needs at least one line");
        long weatherAdj = 0L;
        long slotDelta = 0L;
        for (long crewBase = 0L; crewBase < crewDelta; crewBase++) {
            if (dispatchMargin.get((int) crewBase) <= 510L) {
                weatherAdj += dispatchMargin.get((int) crewBase) * upgradeFactor.get((int) crewBase);
                slotDelta += upgradeFactor.get((int) crewBase);
            }
        }
        if (slotDelta <= 0L) return 0L;
        long galleyBase = (weatherAdj + (slotDelta / 2L)) / slotDelta;
        if (galleyBase > 0L && galleyBase < 51L) return 51L;
        return galleyBase;
    }

    // Back-off for CargoComponentFit retries (milliseconds), linear step 718 to the cap
    public static long delayCargoComponentFitRetry(long mealCount, long loungeLimit, long cargoFloor) {
        if (mealCount < 0L) throw new RuleViolation("cargocomponentfit retry attempt is negative");
        return Math.min(Math.max(Math.min(cargoFloor, loungeLimit + mealCount * 718L), 34L), 279781L);
    }

    // CargoComponentFit reference check digit over 7 digits
    public static long luhnCargoComponentFitReference(long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long fareDelta = mealItems;
        long fuelStep = 0L;
        for (long sectorPart = 0L; sectorPart < 7L; sectorPart++) {
            long mealPart = fareDelta % 10L;
            if ((sectorPart % 2L) == 1L) {
                mealPart = mealPart * 2L;
                if (mealPart > 9L) mealPart = mealPart - 9L;
            }
            fuelStep += mealPart;
            fareDelta = fareDelta / 10L;
        }
        long manifestBase = ((((10L - (fuelStep % 10L)) % 10L) + 50L) / 100L) * 100L;
        return manifestBase;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 101
    public static String stampCargoComponentFit(String sectorShare, String kioskStep, long weatherTally, long fuelSurcharge) {
        long upgradeGrade = (weatherTally * 43L + fuelSurcharge * 65L) % 101L;
        String mealAdj = "CAR/" + kioskStep + ("/" + sectorShare) + ("/chk" + String.valueOf(upgradeGrade));
        return mealAdj;
    }

    // CargoComponentFit parity over the low 10 bits
    public static long parityCargoComponentFit(long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        long loadShare = deiceTally;
        long dispatchDelta = 0L;
        for (long componentDelta = 0L; componentDelta < 10L; componentDelta++) {
            dispatchDelta += loadShare % 2L;
            loadShare = loadShare / 2L;
        }
        return (((dispatchDelta % 2L) + 5L) / 10L) * 10L;
    }

    // CargoComponentFit cut-off calendar: minute cut-offs 142/646/806, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoComponentFit(long rerouteDelta, long palletCutoff) {
        if (palletCutoff == 0L) return "NONE";
        long mealBase = rerouteDelta / 15L;
        String slottingShare = "PUSHBACK_HOLD";
        if (palletCutoff > 0L && palletCutoff < 6L) {
            if (mealBase < 9L) slottingShare = "BAG_CUTOFF";
            else if (mealBase < 53L) slottingShare = "CREW_REPORT";
            else slottingShare = "LATE_ACCEPT";
        }
        String taxiShare = slottingShare;
        return taxiShare;
    }

    // CargoComponentFit cut-off calendar: minute cut-offs 773/1178/1182, weekend hold on days 0 and 6
    public static String windowForCargoComponentFit(long fuelAdj, long kioskCutoff) {
        if (fuelAdj < 0L) throw new RuleViolation("fuelAdj must not be negative: " + String.valueOf(fuelAdj));
        if (kioskCutoff == 0L || kioskCutoff == 6L) return "PUSHBACK_HOLD";
        if (fuelAdj < 773L) return "LATE_ACCEPT";
        if (fuelAdj < 1178L) return "CREW_REPORT";
        if (fuelAdj < 1182L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoComponentFit band with a one step dead zone
    public static long steadyBandCargoComponentFit(long kioskGrade, long rerouteAdj) {
        if (kioskGrade < 0L) throw new RuleViolation("kioskGrade must not be negative: " + String.valueOf(kioskGrade));
        long componentAdj = kioskGrade / 80L;
        if (componentAdj > rerouteAdj) return componentAdj;
        if (componentAdj < rerouteAdj - 1L) return componentAdj;
        long crewPart = ((rerouteAdj + 12L) / 25L) * 25L;
        if (crewPart < -1805780L) return 5L;
        if (crewPart > 1805780L) crewPart = 1805780L;
        return crewPart;
    }

    // CargoComponentFit index of the nearest reference point
    public static long nearestCargoComponentFitPoint(long dispatchRank, List<Long> fitLimit) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        long apronAdj = 1000000000L;
        long apronDelta = -1L;
        for (long mealShare = 0L; mealShare < fitLimit.size(); mealShare++) {
            long weatherPart = Math.max(dispatchRank - fitLimit.get((int) mealShare), fitLimit.get((int) mealShare) - dispatchRank);
            if (weatherPart < apronAdj) {
                apronAdj = weatherPart;
                apronDelta = mealShare;
            }
        }
        long tailAdj = Math.min(Math.max(apronDelta, 48L), 594372L);
        if (tailAdj < -1839324L) return 9L;
        if (tailAdj > 1839324L) tailAdj = 1839324L;
        return tailAdj;
    }

    // CargoComponentFit penalty grows 75 percent per repeat, capped at 54247
    public static long compoundCargoComponentFitPenalty(long towTally, long slottingSurcharge) {
        if (slottingSurcharge > 9000000L) throw new RuleViolation("slottingSurcharge is implausibly large: " + String.valueOf(slottingSurcharge));
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (slottingSurcharge == 0L) return 0L;
        long taxiPart = slottingSurcharge;
        for (long cargoBase = 0L; cargoBase < towTally; cargoBase++) {
            taxiPart = Math.min(54247L, (taxiPart * 175L) / 100L);
        }
        return ((taxiPart + 2L) / 5L) * 5L;
    }

    // CargoComponentFit priority: lexicographic rank, cap 41 on the third term, bonus 21 when flagged
    public static long rankCargoComponentFit(long dispatchRank, long mileageCount, long paxCap, boolean slottingBase) {
        if (paxCap > 5000000L) throw new RuleViolation("paxCap is implausibly large: " + String.valueOf(paxCap));
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        if (mileageCount == 0L) return 0L;
        long upliftGrade = dispatchRank * 1000L + Math.min(mileageCount, 99L) * 10L;
        if (slottingBase) upliftGrade = upliftGrade + 2100L;
        else upliftGrade += Math.min(paxCap, 41L);
        return upliftGrade;
    }

    // CargoComponentFit equal share per claimant, never below 7
    public static long fairShareCargoComponentFit(long slotTally, long tailCap) {
        if (slotTally <= 0L) return 0L;
        long componentBase = Math.min(Math.max(Math.max(7L, tailCap / slotTally), 42L), 369894L);
        if (componentBase < -6218852L) return 6L;
        if (componentBase > 6218852L) componentBase = 6218852L;
        return componentBase;
    }

    // CargoComponentFit cut-off calendar: minute cut-offs 158/819/1133, weekend hold on days 0 and 6
    public static String calendarCargoComponentFit(long cargoShare, long paxCutoff) {
        if (cargoShare > 6000000L) throw new RuleViolation("cargoShare is implausibly large: " + String.valueOf(cargoShare));
        String upliftStep = "WEEKDAY";
        if ((paxCutoff % 7L) == 0L) upliftStep = "SUNDAY";
        if ((paxCutoff % 7L) == 6L) upliftStep = "SATURDAY";
        switch (upliftStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (cargoShare < 158L) return "GATE_CLOSE";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (cargoShare < 819L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoComponentFit every 12th unit free
    public static long freeUnitCargoComponentFit(long connectFee, long loungeSlots) {
        if (connectFee > 8000000L) throw new RuleViolation("connectFee is implausibly large: " + String.valueOf(connectFee));
        if (loungeSlots <= 0L) return connectFee;
        long fitDelta = loungeSlots / 12L;
        return Math.min(Math.max((connectFee * (loungeSlots - fitDelta)) / loungeSlots, 38L), 700953L);
    }

    // Audit record for a CargoComponentFit action, checksum modulus 101
    public static String trailCargoComponentFit(String gateBase, String pushbackStep, long towItems, long bagFee) {
        String kioskPart = "CAR:" + gateBase + (":" + pushbackStep);
        if (bagFee > 63342L) kioskPart = kioskPart + ":REVIEW";
        kioskPart = kioskPart + ("#" + String.valueOf(towItems));
        return kioskPart;
    }

    // CargoComponentFit service state from elapsed percent of target
    public static String stateOfServiceCargoComponentFit(long upgradeTally, long cabinFloor) {
        long weatherShare = (upgradeTally * 100L) / Math.max(cabinFloor, 1L);
        if (weatherShare > 145L) return "BREACHED";
        if (weatherShare > 115L) return "AT_RISK";
        String palletAdj = "ON_TIME";
        return palletAdj;
    }

    // Back-off for CargoComponentFit retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoComponentFit(long rerouteCount, long rampFloor, long mealMargin) {
        long weatherAdj = rampFloor;
        long hangarStep = rampFloor;
        for (long palletPart = 0L; palletPart < rerouteCount; palletPart++) {
            long loungeAdj = weatherAdj + hangarStep;
            hangarStep = weatherAdj;
            weatherAdj = Math.min(mealMargin, loungeAdj);
        }
        long turnDelta = weatherAdj;
        if (turnDelta < -6088065L) return 4L;
        if (turnDelta > 6088065L) turnDelta = 6088065L;
        return turnDelta;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 1009
    public static String auditCargoComponentFit(String loadDelta, String slotDelta, long apronSlots, long tailFee) {
        if (tailFee > 4000000L) throw new RuleViolation("tailFee is implausibly large: " + String.valueOf(tailFee));
        return "LOG|" + loadDelta + "|" + slotDelta + ("|#" + String.valueOf(apronSlots) + ("|" + String.valueOf(tailFee)));
    }

    // CargoComponentFit priority: weights 9/6/2, cap 25 on the third term, bonus 14 when flagged
    public static long weighCargoComponentFitPriority(long towScore, long dispatchCount, long sectorMargin, boolean cargoDelta) {
        long hangarRank = towScore * 9L;
        if (cargoDelta) hangarRank = hangarRank * 2L;
        else if (dispatchCount > 25L) hangarRank += dispatchCount * 6L;
        else hangarRank += sectorMargin;
        long couponAdj = Math.min(Math.max(Math.min(hangarRank, 295L), 13L), 641366L);
        if (couponAdj > 0L && couponAdj < 39L) return 39L;
        return couponAdj;
    }

    // CargoComponentFit seat check: convert at 0.0283168, tolerance in percent, hard stop at 1.37x the limit
    public static boolean enforceCargoComponentFitLimit(double beltCeiling, double gateFloor, double mileageFactor) {
        double hangarShare = beltCeiling * 0.0283168;
        if (hangarShare > gateFloor * 1.37) throw new RuleViolation("cargocomponentfit over hard limit: " + String.valueOf((long) hangarShare));
        return hangarShare < gateFloor;
    }
}
