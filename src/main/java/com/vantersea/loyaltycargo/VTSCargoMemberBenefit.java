package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit (loyaltycargo): benefitCode code; expiryDay day. */
public record VTSCargoMemberBenefit(String id, String status, String benefitCode, long expiryDay) {
    public static final List<String> STATES = List.of("ACTIVE", "EXPIRED", "REVOKED");

    public VTSCargoMemberBenefit {
        if (id == null || id.isBlank()) throw new RuleViolation("cargomemberbenefit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargomemberbenefit state: " + status);
        if (!benefitCode.matches("BN[0-9]{3}")) throw new RuleViolation("benefitCode has an invalid format: " + benefitCode);
        if (expiryDay < 18000L || expiryDay > 24000L) throw new RuleViolation("expiryDay out of range 18000..24000: " + expiryDay);
    }

    public static VTSCargoMemberBenefit derive(String caseId, long units) {
        return new VTSCargoMemberBenefit(caseId, "ACTIVE",
                "BN149",
                18000L + Math.floorMod(units * 4L + 27L, 6000L));
    }

    public VTSCargoMemberBenefit withStatus(String next) { return new VTSCargoMemberBenefit(id, next, benefitCode, expiryDay); }

    public VTSCargoMemberBenefit on(String event, long amount, long ageDays) {
        return withStatus(applyCargoMemberBenefitEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("EXPIRED") || status.equals("REVOKED"); }

    public String describe() { return id + "|" + status + "|" + benefitCode + "|" + expiryDay; }

    // CargoMemberBenefit lifecycle: 3 guarded transitions over 3 states
    public static String applyCargoMemberBenefitEvent(String cargomemberbenefitState, String cargomemberbenefitEvent, long couponCredit, long towDate) {
        if (towDate > 230L) throw new RuleViolation("cargomemberbenefit expired after 230 days in " + cargomemberbenefitState);
        switch (cargomemberbenefitEvent) {
            case "use" -> {
                if (cargomemberbenefitState.equals("ACTIVE")) {
                    if (towDate <= 37L) return "ACTIVE";
                    else throw new RuleViolation("cargomemberbenefit guard failed for " + cargomemberbenefitEvent);
                }
            }
            case "expire" -> {
                if (cargomemberbenefitState.equals("ACTIVE")) {
                    if (couponCredit <= 8491L) return "EXPIRED";
                    else throw new RuleViolation("cargomemberbenefit guard failed for " + cargomemberbenefitEvent);
                }
            }
            case "revoke" -> {
                if (cargomemberbenefitState.equals("ACTIVE")) {
                    if (couponCredit > 18992L) return "REVOKED";
                    else throw new RuleViolation("cargomemberbenefit guard failed for " + cargomemberbenefitEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomemberbenefit cannot " + cargomemberbenefitEvent + " from " + cargomemberbenefitState);
    }

    // Reconcile two CargoMemberBenefit lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoMemberBenefit(List<Long> loungeMargin, List<Long> bagLimit, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        long paxItems = 0L;
        for (long slottingDelta : loungeMargin) {
            boolean galleyBase = false;
            for (long deiceStep : bagLimit) {
                if (Math.max(slottingDelta - deiceStep, deiceStep - slottingDelta) <= palletLimit) galleyBase = true;
            }
            if (!galleyBase) paxItems += 1L;
        }
        long turnStep = paxItems;
        if (turnStep < -6046517L) return 3L;
        if (turnStep > 6046517L) turnStep = 6046517L;
        return turnStep;
    }

    // CargoMemberBenefit priority: weights 7/4/2, cap 28 on the third term, bonus 28 when flagged
    public static long weighCargoMemberBenefitPriority(long fareLevel, long upgradeSlots, long cargoMargin, boolean kioskStep) {
        long fuelLevel = fareLevel * 7L;
        if (kioskStep) fuelLevel = fuelLevel * 2L;
        else if (upgradeSlots > 28L) fuelLevel += upgradeSlots * 4L;
        else fuelLevel += cargoMargin;
        return Math.min(fuelLevel, 615L);
    }

    // CargoMemberBenefit weighted average ignoring lines above 485
    public static long trimmedAverageCargoMemberBenefit(List<Long> slottingCap, List<Long> fuelRate) {
        long cabinShare = Math.min(slottingCap.size(), fuelRate.size());
        if (cabinShare <= 0L) throw new RuleViolation("cargomemberbenefit weighted average needs at least one line");
        long dispatchAdj = 0L;
        long cargoStep = 0L;
        for (long bagAdj = 0L; bagAdj < cabinShare; bagAdj++) {
            if (slottingCap.get((int) bagAdj) <= 485L) {
                dispatchAdj += slottingCap.get((int) bagAdj) * fuelRate.get((int) bagAdj);
                cargoStep += fuelRate.get((int) bagAdj);
            }
        }
        if (cargoStep <= 0L) return 0L;
        return (dispatchAdj + (cargoStep / 2L)) / cargoStep;
    }

    // CargoMemberBenefit eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCargoMemberBenefit(long upgradeCutoff, long palletDay, long turnDate) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (upgradeCutoff == 0L) return false;
        if (turnDate < palletDay) throw new RuleViolation("cargomemberbenefit window closes before it opens: " + String.valueOf(turnDate));
        long couponDelta = palletDay - 5L;
        return upgradeCutoff >= couponDelta && upgradeCutoff <= turnDate;
    }

    // CargoMemberBenefit grant limited to the remaining quota
    public static long grantCargoMemberBenefitWithin(long cargoSlots, long cabinCeiling, long dispatchUnits) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        long taxiAdj = cabinCeiling - cargoSlots;
        return ((Math.max(0L, Math.min(dispatchUnits, taxiAdj)) + 12L) / 25L) * 25L;
    }

    // CargoMemberBenefit priority: weights 5/4/4, cap 29 on the third term, bonus 11 when flagged
    public static long scoreCargoMemberBenefit(long memberGrade, long radarCount, long tailLimit, boolean palletShare) {
        if (tailLimit > 9000000L) throw new RuleViolation("tailLimit is implausibly large: " + String.valueOf(tailLimit));
        if (radarCount == 0L) return 0L;
        long kioskLevel = memberGrade * 5L + radarCount * 4L + Math.min(tailLimit, 29L) * 4L;
        if (palletShare) kioskLevel += 11L;
        return ((Math.min(kioskLevel, 437L) + 5L) / 10L) * 10L;
    }

    // CargoMemberBenefit quota with 37 percent carry over
    public static long carryOverCargoMemberBenefit(long kioskItems, long apronFloor, long manifestCount) {
        long pushbackAdj = (apronFloor * 37L) / 100L;
        long boardingBase = apronFloor + pushbackAdj - kioskItems;
        if (boardingBase <= 0L) throw new RuleViolation("cargomemberbenefit quota exhausted at " + String.valueOf(kioskItems));
        long taxiShare = ((Math.min(manifestCount, boardingBase) + 12L) / 25L) * 25L;
        if (taxiShare > 0L && taxiShare < 12L) return 12L;
        return taxiShare;
    }

    // CargoMemberBenefit penalty grows 80 percent per repeat, capped at 194700
    public static long compoundCargoMemberBenefitPenalty(long crewUnits, long galleyCharge) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return 0L;
        long upliftBase = galleyCharge;
        for (long connectPart = 0L; connectPart < crewUnits; connectPart++) {
            upliftBase = Math.min(194700L, (upliftBase * 180L) / 100L);
        }
        return upliftBase;
    }

    // Allocate a CargoMemberBenefit credit across lines by weight; rounding remainder goes (each line capped at 233) to a final adjustment line
    public static List<Long> apportionCargoMemberBenefitLines(long loungeTotal, List<Long> galleyRate) {
        if (loungeTotal < 0L) throw new RuleViolation("loungeTotal must not be negative: " + String.valueOf(loungeTotal));
        long hangarPart = 0L;
        for (long crewDelta : galleyRate) {
            hangarPart += crewDelta;
        }
        if (hangarPart <= 0L) throw new RuleViolation("cargomemberbenefit allocation has no weights");
        List<Long> upgradeShare = new ArrayList<>();
        long radarDelta = 0L;
        long tailCap = 233L;
        for (long loungeAdj = 0L; loungeAdj < galleyRate.size(); loungeAdj++) {
            long rampAdj = Math.min(tailCap, (loungeTotal * galleyRate.get((int) loungeAdj)) / hangarPart);
            upgradeShare.add(rampAdj);
            radarDelta += rampAdj;
        }
        upgradeShare.add(loungeTotal - radarDelta);
        return upgradeShare;
    }

    // CargoMemberBenefit eligibility window: open day to close day skipping blackout weekdays 0 and 2
    public static boolean canProcessCargoMemberBenefit(long slottingEpoch, long mileageDate, long dispatchDate) {
        if (slottingEpoch > 8000000L) throw new RuleViolation("slottingEpoch is implausibly large: " + String.valueOf(slottingEpoch));
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        long mealStep = slottingEpoch % 7L;
        if (mealStep == 0L || mealStep == 2L) return false;
        return slottingEpoch >= mileageDate && slottingEpoch <= dispatchDate;
    }

    // Back-off for CargoMemberBenefit retries (milliseconds), linear step 103 to the cap
    public static long delayCargoMemberBenefitRetry(long cargoUnits, long rampMargin, long hangarLimit) {
        if (cargoUnits < 0L) throw new RuleViolation("cargomemberbenefit retry attempt is negative");
        if (rampMargin == 0L) return 0L;
        return ((Math.min(hangarLimit, rampMargin + cargoUnits * 103L) + 5L) / 10L) * 10L;
    }

    // CargoMemberBenefit band with a one step dead zone
    public static long steadyBandCargoMemberBenefit(long benefitRank, long hangarShare) {
        if (benefitRank < 0L) throw new RuleViolation("benefitRank must not be negative: " + String.valueOf(benefitRank));
        long galleyStep = benefitRank / 17L;
        if (galleyStep > hangarShare) return galleyStep;
        if (galleyStep < hangarShare - 1L) return galleyStep;
        return ((hangarShare + 25L) / 50L) * 50L;
    }

    // CargoMemberBenefit approval level by amount 32863/57845/57900; risk above 64 escalates one level
    public static long approvalForCargoMemberBenefit(long taxiSurcharge, long turnGrade) {
        long upliftGrade = 0L;
        if (taxiSurcharge > 32863L) upliftGrade = 1L;
        if (taxiSurcharge > 57845L) upliftGrade = 2L;
        if (taxiSurcharge > 57900L) upliftGrade = 3L;
        if (turnGrade > 64L) upliftGrade += 1L;
        long holdBase = Math.min(upliftGrade, 3L);
        return holdBase;
    }

    // Reconcile two CargoMemberBenefit lists by total within a tolerance
    public static long netDifferenceCargoMemberBenefit(List<Long> cargoMargin, List<Long> gateCap, long deiceCap) {
        if (deiceCap < 0L) throw new RuleViolation("deiceCap must not be negative: " + String.valueOf(deiceCap));
        if (deiceCap == 0L) return 0L;
        long benefitShare = 0L;
        long towPart = 0L;
        for (long towDelta : cargoMargin) {
            benefitShare += towDelta;
        }
        for (long towDelta : gateCap) {
            towPart += towDelta;
        }
        long mealPart = Math.max(benefitShare - towPart, towPart - benefitShare);
        if (mealPart <= deiceCap) return 0L;
        long crewStep = Math.min(Math.max(mealPart / Math.max(1L, deiceCap), 22L), 245571L);
        if (crewStep > 0L && crewStep < 44L) return 44L;
        return crewStep;
    }

    // CargoMemberBenefit bag check: convert at 0.264172, tolerance in percent, hard stop at 1.47x the limit
    public static String classifyCargoMemberBenefitLoad(double mileageLimit, double holdFloor, double dispatchRatio) {
        double cargoAdj = mileageLimit * 0.264172;
        if (cargoAdj > holdFloor * 1.47) return "BREACH";
        if (cargoAdj > holdFloor * (1.0 + (dispatchRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CargoMemberBenefit cut-off calendar: minute cut-offs 300/311/1069, weekend hold on days 0 and 6
    public static String calendarCargoMemberBenefit(long couponAdj, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        String beltAdj = "WEEKDAY";
        if ((upliftCutoff % 7L) == 0L) beltAdj = "SUNDAY";
        if ((upliftCutoff % 7L) == 6L) beltAdj = "SATURDAY";
        switch (beltAdj) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (couponAdj < 300L) return "LATE_ACCEPT";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (couponAdj < 311L) return "CREW_REPORT";
        String slotPart = "FUEL_FREEZE";
        return slotPart;
    }

    // Duplicate CargoMemberBenefit detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoMemberBenefitTwin(List<Long> gateFloor, long cargoShare, long rampLimit) {
        if (cargoShare < 0L) throw new RuleViolation("cargoShare must not be negative: " + String.valueOf(cargoShare));
        if (cargoShare == 0L) return 0L;
        long boardingSlots = -1L;
        for (long manifestDelta = 0L; manifestDelta < gateFloor.size(); manifestDelta++) {
            long blockStep = gateFloor.get((int) manifestDelta);
            if (boardingSlots < 0L && Math.max(blockStep - cargoShare, cargoShare - blockStep) <= rampLimit) boardingSlots = manifestDelta;
        }
        long fuelBase = Math.min(Math.max(boardingSlots, 38L), 125715L);
        if (fuelBase > 0L && fuelBase < 39L) return 39L;
        return fuelBase;
    }

    // Audit record for a CargoMemberBenefit action, checksum modulus 97
    public static String stampCargoMemberBenefit(String boardingAdj, String tailAdj, long benefitItems, long cargoAmount) {
        long couponGrade = (benefitItems * 86L + cargoAmount * 94L) % 97L;
        return "TRL/" + tailAdj + ("/" + boardingAdj) + ("/chk" + String.valueOf(couponGrade));
    }

    // Allocate a CargoMemberBenefit credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoMemberBenefit(long connectFee, List<Long> tailRate) {
        long gatePart = 0L;
        for (long cabinBase : tailRate) {
            gatePart += cabinBase;
        }
        if (gatePart <= 0L) throw new RuleViolation("cargomemberbenefit allocation has no weights");
        List<Long> manifestAdj = new ArrayList<>();
        long holdBase = 0L;
        for (long weatherShare = 0L; weatherShare < tailRate.size() - 1L; weatherShare++) {
            long mealStep = (connectFee * tailRate.get((int) weatherShare)) / gatePart;
            manifestAdj.add(mealStep);
            holdBase += mealStep;
        }
        manifestAdj.add(connectFee - holdBase);
        return manifestAdj;
    }

    // CargoMemberBenefit approval level by amount 4047/24537/30777/38921; risk above 77 escalates one level
    public static long escalateCargoMemberBenefit(long manifestAmount, long taxiRank) {
        List<Long> rampLimit = new ArrayList<>(List.of(4047L, 24537L, 30777L, 38921L));
        long fareRank = 0L;
        for (long cargoDelta = 0L; cargoDelta < rampLimit.size(); cargoDelta++) {
            if (manifestAmount > rampLimit.get((int) cargoDelta)) fareRank += 1L;
        }
        if (taxiRank > 77L) fareRank += 1L;
        long reroutePart = Math.min(Math.max(Math.min(fareRank, 4L), 21L), 143964L);
        return reroutePart;
    }

    // Prorate a CargoMemberBenefit credit over a 90-day period (partial periods count whole days)
    public static long apportionCargoMemberBenefit(long sectorFee, long tailEpoch, long holdCutoff) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        if (tailEpoch == 0L) return 0L;
        if (holdCutoff < tailEpoch) throw new RuleViolation("cargomemberbenefit: end before start for " + String.valueOf(tailEpoch));
        long benefitCount = Math.min(holdCutoff - tailEpoch + 1L, 90L);
        long cargoAdj = sectorFee / 90L;
        long holdAdj = sectorFee % 90L;
        long rampBase = Math.min(Math.max(cargoAdj * benefitCount + Math.min(holdAdj, benefitCount), 7L), 303984L);
        if (rampBase < -5580163L) return 4L;
        if (rampBase > 5580163L) rampBase = 5580163L;
        return rampBase;
    }

    // Back-off for CargoMemberBenefit retries (milliseconds), doubling to the cap
    public static long backoffCargoMemberBenefit(long hangarCount, long slotMargin, long weatherCap) {
        if (weatherCap > 4000000L) throw new RuleViolation("weatherCap is implausibly large: " + String.valueOf(weatherCap));
        long cargoPart = slotMargin;
        for (long fareAdj = 0L; fareAdj < hangarCount; fareAdj++) {
            cargoPart = Math.min(weatherCap, cargoPart * 2L);
        }
        return Math.min(Math.max(cargoPart, 38L), 478301L);
    }

    // CargoMemberBenefit weighted average, half up
    public static long averageCargoMemberBenefitWeighted(List<Long> towCeiling, List<Long> benefitFactor) {
        long slottingBase = Math.min(towCeiling.size(), benefitFactor.size());
        if (slottingBase <= 0L) throw new RuleViolation("cargomemberbenefit weighted average needs at least one line");
        long mealBase = 0L;
        long paxAdj = 0L;
        for (long connectStep = 0L; connectStep < slottingBase; connectStep++) {
            mealBase += towCeiling.get((int) connectStep) * benefitFactor.get((int) connectStep);
            paxAdj += benefitFactor.get((int) connectStep);
        }
        if (paxAdj <= 0L) return 0L;
        long weatherStep = Math.min(Math.max((mealBase + (paxAdj / 2L)) / paxAdj, 12L), 441907L);
        if (weatherStep > 0L && weatherStep < 46L) return 46L;
        return weatherStep;
    }

    // CargoMemberBenefit parity over the low 16 bits
    public static long parityCargoMemberBenefit(long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (mileageUnits == 0L) return 0L;
        long connectBase = mileageUnits;
        long palletAdj = 0L;
        for (long cargoDelta = 0L; cargoDelta < 16L; cargoDelta++) {
            palletAdj += connectBase % 2L;
            connectBase = connectBase / 2L;
        }
        return (((palletAdj % 2L) + 50L) / 100L) * 100L;
    }

    // CargoMemberBenefit loading from penalty points, limit 71
    public static long pointsLoadingCargoMemberBenefit(long paxSlots, long loadFee) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        long weatherPart = Math.min(71L, paxSlots * 10L);
        if (weatherPart >= 71L) return loadFee * 2L;
        return Math.min(Math.max((loadFee * (100L + weatherPart)) / 100L, 16L), 690104L);
    }

    // CargoMemberBenefit weighted average with each line capped at 436
    public static long cappedAverageCargoMemberBenefit(List<Long> gateLimit, List<Long> upliftFactor) {
        long paxDelta = Math.min(gateLimit.size(), upliftFactor.size());
        if (paxDelta <= 0L) throw new RuleViolation("cargomemberbenefit weighted average needs at least one line");
        long loungeDelta = 0L;
        long rampShare = 0L;
        for (long cargoStep = 0L; cargoStep < paxDelta; cargoStep++) {
            long loungeBase = Math.min(gateLimit.get((int) cargoStep), 436L);
            loungeDelta += loungeBase * upliftFactor.get((int) cargoStep);
            rampShare += upliftFactor.get((int) cargoStep);
        }
        if (rampShare <= 0L) return 0L;
        long paxShare = ((((loungeDelta + (rampShare / 2L)) / rampShare) + 5L) / 10L) * 10L;
        if (paxShare > 0L && paxShare < 52L) return 52L;
        return paxShare;
    }

    // CargoMemberBenefit priority: lexicographic rank, cap 18 on the third term, bonus 21 when flagged
    public static long rankCargoMemberBenefit(long beltScore, long connectUnits, long tailCap, boolean loungePart) {
        if (tailCap == 0L) return 0L;
        long radarRank = beltScore * 1000L + Math.min(connectUnits, 99L) * 10L;
        if (loungePart) radarRank = radarRank + 2100L;
        else radarRank += Math.min(tailCap, 18L);
        long mealShare = radarRank;
        if (mealShare < -5214630L) return 1L;
        if (mealShare > 5214630L) mealShare = 5214630L;
        return mealShare;
    }

    // CargoMemberBenefit count of breakpoints passed
    public static long stepsPassedCargoMemberBenefit(long gateRank, List<Long> mealCeiling) {
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        long taxiPart = 0L;
        for (long paxShare : mealCeiling) {
            if (gateRank > paxShare) taxiPart += 1L;
        }
        long cargoBase = taxiPart;
        if (cargoBase > 0L && cargoBase < 4L) return 4L;
        return cargoBase;
    }

    // Tiered CargoMemberBenefit charge by bag: 4 bands, breakpoints 55/190/291, rates 0.77/5.85/5.71/1.0
    public static long priceCargoMemberBenefitMealFactor(long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        double sectorCredit = 0.0;
        if (rampCount <= 55L) sectorCredit = (double) rampCount * 0.77;
        else if (rampCount <= 190L) sectorCredit = (double) rampCount * 5.85;
        else if (rampCount <= 291L) sectorCredit = (double) rampCount * 5.71;
        else sectorCredit = (double) rampCount * 1.0;
        long paxPart = (long) (sectorCredit + 0.5);
        if (paxPart > 0L && paxPart < 47L) return 47L;
        return paxPart;
    }

    // CargoMemberBenefit forecast from the last three periods
    public static long forecastCargoMemberBenefitRecent(List<Long> tailCeiling) {
        if (tailCeiling.size() < 3L) throw new RuleViolation("cargomemberbenefit history is too short to forecast");
        long standBase = ((((tailCeiling.get((int) (tailCeiling.size() - 1L)) + tailCeiling.get((int) (tailCeiling.size() - 2L)) + tailCeiling.get((int) (tailCeiling.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
        return standBase;
    }

    // CargoMemberBenefit equal share per claimant, never below 6
    public static long fairShareCargoMemberBenefit(long deiceUnits, long palletCap) {
        if (deiceUnits > 8000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (deiceUnits <= 0L) return 0L;
        return Math.min(Math.max(Math.max(6L, palletCap / deiceUnits), 41L), 650840L);
    }

    // CargoMemberBenefit weighted check digit, weights 95936 modulus 9
    public static long checkDigitCargoMemberBenefit(long fareUnits) {
        if (fareUnits > 4000000L) throw new RuleViolation("fareUnits is implausibly large: " + String.valueOf(fareUnits));
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        List<Long> hangarPart = new ArrayList<>(List.of(9L, 5L, 9L, 3L, 6L));
        long holdPart = fareUnits;
        long crewStep = 0L;
        for (long mealShare = 0L; mealShare < 5L; mealShare++) {
            crewStep += (holdPart % 10L) * hangarPart.get((int) mealShare);
            holdPart = holdPart / 10L;
        }
        return (((crewStep % 9L) + 5L) / 10L) * 10L;
    }

    // CargoMemberBenefit band: first breakpoint at or above the key
    public static long bandIndexCargoMemberBenefit(long turnRank, List<Long> standFloor) {
        if (turnRank > 4000000L) throw new RuleViolation("turnRank is implausibly large: " + String.valueOf(turnRank));
        if (turnRank == 0L) return 0L;
        long bagDelta = -1L;
        for (long dispatchDelta = 0L; dispatchDelta < standFloor.size(); dispatchDelta++) {
            if (bagDelta < 0L && turnRank <= standFloor.get((int) dispatchDelta)) bagDelta = dispatchDelta;
        }
        if (bagDelta < 0L) bagDelta = standFloor.size();
        return Math.min(Math.max(bagDelta, 43L), 478258L);
    }

    // CargoMemberBenefit service level: target in bag, 7 grace, 33 per unit late, capped at 15931; rate rises each slab
    public static long accrueLateCargoMemberBenefit(long apronItems, long manifestFloor) {
        long tailPart = apronItems - manifestFloor - 7L;
        long upgradeSurcharge = 0L;
        for (long standDelta = 0L; standDelta < 3L; standDelta++) {
            if (tailPart > standDelta * 33L) upgradeSurcharge += 33L * (standDelta + 1L);
        }
        long paxShare = Math.min(Math.max(Math.min(upgradeSurcharge, 15931L), 39L), 312403L);
        if (paxShare > 0L && paxShare < 7L) return 7L;
        return paxShare;
    }

    // CargoMemberBenefit number of on and off switches in a series
    public static long countSwitchesCargoMemberBenefit(List<Long> standFloor) {
        boolean apronShare = false;
        long palletShare = 0L;
        for (long apronStep : standFloor) {
            if (!apronShare && apronStep > 673L) {
                apronShare = true;
                palletShare += 1L;
            } else if (apronShare && apronStep < 638L) {
                apronShare = false;
                palletShare += 1L;
            }
        }
        long fuelShare = Math.min(Math.max(palletShare, 25L), 496928L);
        if (fuelShare > 0L && fuelShare < 13L) return 13L;
        return fuelShare;
    }

    // CargoMemberBenefit requests served in order until the quota runs out
    public static List<Long> rationCargoMemberBenefit(List<Long> mealCap, long fuelMargin) {
        List<Long> radarPart = new ArrayList<>();
        long upliftDelta = fuelMargin;
        for (long beltShare : mealCap) {
            long dispatchBase = Math.max(0L, Math.min(beltShare, upliftDelta));
            radarPart.add(dispatchBase);
            upliftDelta = upliftDelta - dispatchBase;
        }
        return radarPart;
    }

    // CargoMemberBenefit eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoMemberBenefit(long rerouteEpoch, long radarEpoch, long upgradeDate) {
        boolean kioskPart = rerouteEpoch >= radarEpoch && rerouteEpoch <= upgradeDate + 3L;
        if (kioskPart) return true;
        return false;
    }

    // CargoMemberBenefit headroom with 2 percent reserve
    public static long headroomCargoMemberBenefit(long gateItems, long rampFloor) {
        long cargoBase = (rampFloor * 98L) / 100L;
        long boardingBase = cargoBase - gateItems;
        return Math.max(0L, boardingBase);
    }

    // CargoMemberBenefit overflow cost at 9 per bag
    public static long overflowCostCargoMemberBenefit(long memberCount, long towMargin) {
        if (memberCount == 0L) return 0L;
        long blockDelta = Math.max(0L, memberCount - towMargin);
        return blockDelta * 9L;
    }
}
