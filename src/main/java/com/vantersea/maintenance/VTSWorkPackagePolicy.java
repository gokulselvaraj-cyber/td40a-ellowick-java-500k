package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Policy layer of the maintenance package. */
public final class VTSWorkPackagePolicy {
    private VTSWorkPackagePolicy() {}

    // WorkPackage policy: OPENED/CLOSED/PUSHBACK_HOLD/CREW_REPORT at thresholds 310/84/31; ladder over 262/397/489/581/865
    public static String classifyWorkPackageDispatchLadder(long towRank, long crewSlots) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        List<Long> upgradeMargin = new ArrayList<>(List.of(262L, 397L, 489L, 581L, 865L));
        long cargoGrade = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < upgradeMargin.size(); dispatchDelta++) {
            if (towRank > upgradeMargin.get((int) dispatchDelta)) cargoGrade += 1L;
        }
        if (cargoGrade >= 4L) return "OPENED";
        if (cargoGrade >= 2L) return "CLOSED";
        if (crewSlots > 84L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // WorkPackage policy: PLANNED/BAG_CUTOFF/DEFERRED/CLOSED at thresholds 273/63/25; flag lifts by 63
    public static String rateWorkPackageHoldMember(long upgradeRank, long weatherCount, boolean kioskShare) {
        long cabinShare = upgradeRank;
        if (kioskShare) cabinShare += 63L;
        if (weatherCount > 25L) cabinShare = (cabinShare * 117L) / 100L;
        if (!kioskShare || cabinShare < 273L) return "BAG_CUTOFF";
        return "PLANNED";
    }

    // WorkPackage policy: PLANNED/GATE_CLOSE/CLOSED/CREW_REPORT at thresholds 324/29/24
    public static String judgeWorkPackageKiosk(long turnScore, long gateCount, long standDay) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        if ((gateCount % 5L) == 0L) return "PLANNED";
        if (turnScore > 324L && gateCount > 29L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // WorkPackage policy: CLOSED/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 347/60/30
    public static String rateWorkPackageCrew(long dispatchGrade, long couponSlots, long boardingDay) {
        if ((couponSlots % 8L) == 0L) return "CLOSED";
        if (boardingDay < 30L || dispatchGrade > 683L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // WorkPackage policy: LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE at thresholds 70/67/43
    public static String judgeWorkPackageTaxiTree(long bagGrade, long dispatchTally, long couponEpoch) {
        if (bagGrade > 2000000L) throw new RuleViolation("bagGrade is implausibly large: " + String.valueOf(bagGrade));
        if (bagGrade < 0L) throw new RuleViolation("bagGrade must not be negative: " + String.valueOf(bagGrade));
        String fuelScore = "FUEL_FREEZE";
        if (bagGrade > 70L) {
            if (dispatchTally > 67L) fuelScore = "LATE_ACCEPT";
            else fuelScore = "PUSHBACK_HOLD";
        } else if (couponEpoch > 43L) {
            fuelScore = "CREW_REPORT";
        }
        return fuelScore;
    }

    // WorkPackage policy: FUEL_FREEZE/PLANNED/OPENED/DEFERRED at thresholds 341/79/60
    public static String decideWorkPackageCabin(long couponLevel, long rerouteCount, long galleyCutoff) {
        if (galleyCutoff < 60L || couponLevel > 753L) return "FUEL_FREEZE";
        if (couponLevel == 0L) return "NONE";
        if ((rerouteCount % 4L) == 0L) return "PLANNED";
        return "DEFERRED";
    }

    // WorkPackage policy: CLOSED/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 394/54/50; ladder over 6/150/251/305/491
    public static String judgeWorkPackageGalleyLadder(long cargoLevel, long holdSlots) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        List<Long> pushbackCap = new ArrayList<>(List.of(6L, 150L, 251L, 305L, 491L));
        long deiceRank = 0L;
        for (long mileageDelta = 0L; mileageDelta < pushbackCap.size(); mileageDelta++) {
            if (cargoLevel > pushbackCap.get((int) mileageDelta)) deiceRank += 1L;
        }
        if (deiceRank >= 4L) return "CLOSED";
        if (deiceRank >= 2L) return "LATE_ACCEPT";
        if (holdSlots > 54L) return "PUSHBACK_HOLD";
        String mileagePart = "CREW_REPORT";
        return mileagePart;
    }

    // WorkPackage policy: GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 31/34/18; ladder over 63/578/592/754/810
    public static String rateWorkPackageTailLadder(long fareRank, long gateTally) {
        List<Long> pushbackCeiling = new ArrayList<>(List.of(63L, 578L, 592L, 754L, 810L));
        long manifestScore = 0L;
        for (long apronPart = 0L; apronPart < pushbackCeiling.size(); apronPart++) {
            if (fareRank > pushbackCeiling.get((int) apronPart)) manifestScore += 1L;
        }
        if (manifestScore >= 4L) return "GATE_CLOSE";
        if (manifestScore >= 2L) return "FUEL_FREEZE";
        if (gateTally > 34L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // WorkPackage policy: PUSHBACK_HOLD/BAG_CUTOFF/OPENED/LATE_ACCEPT at thresholds 392/51/6
    public static String gradeWorkPackageFareTree(long mealRank, long bagTally, long pushbackEpoch) {
        String blockScore = "LATE_ACCEPT";
        if (mealRank > 392L) {
            if (bagTally > 51L) blockScore = "PUSHBACK_HOLD";
            else blockScore = "BAG_CUTOFF";
        } else if (pushbackEpoch > 6L) {
            blockScore = "OPENED";
        }
        return blockScore;
    }

    // WorkPackage policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 286/40/44; flag lifts by 40
    public static String routeWorkPackageBeltMember(long rerouteGrade, long upgradeUnits, boolean cargoStep) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (rerouteGrade == 0L) return "NONE";
        long holdPart = rerouteGrade;
        if (cargoStep) holdPart += 40L;
        if (upgradeUnits > 44L) holdPart = (holdPart * 103L) / 100L;
        if (!cargoStep || holdPart < 286L) return "PUSHBACK_HOLD";
        String upliftShare = "BAG_CUTOFF";
        if (upliftShare.equals("")) return "NONE";
        return upliftShare;
    }

    // WorkPackage policy: CLOSED/PLANNED/CREW_REPORT/GATE_CLOSE at thresholds 303/11/8; flag lifts by 11
    public static String rateWorkPackageApronMember(long dispatchGrade, long paxCount, boolean standDelta) {
        long turnStep = dispatchGrade;
        if (standDelta) turnStep += 11L;
        if (paxCount > 8L) turnStep = (turnStep * 136L) / 100L;
        if (!standDelta || turnStep < 303L) return "PLANNED";
        return "CLOSED";
    }

    // WorkPackage policy: DEFERRED/LATE_ACCEPT/PUSHBACK_HOLD/OPENED at thresholds 367/34/58; flag lifts by 34
    public static String decideWorkPackageCrewMember(long apronLevel, long upgradeSlots, boolean cargoPart) {
        if (upgradeSlots == 0L) return "NONE";
        long gateAdj = apronLevel;
        if (cargoPart) gateAdj += 34L;
        if (upgradeSlots > 58L) gateAdj = (gateAdj * 138L) / 100L;
        if (!cargoPart || gateAdj < 367L) return "LATE_ACCEPT";
        String upgradeStep = "DEFERRED";
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // WorkPackage policy: PLANNED/BAG_CUTOFF/DEFERRED/CLOSED at thresholds 64/53/34; weighted score 6/7/1
    public static String routeWorkPackageBeltScore(long apronGrade, long rampTally, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        long weatherAdj = apronGrade * 6L + rampTally * 7L - rampCutoff * 1L;
        if (weatherAdj > 1384L) return "PLANNED";
        if (weatherAdj > 692L) return "BAG_CUTOFF";
        if (weatherAdj < 0L) return "DEFERRED";
        return "CLOSED";
    }

    // WorkPackage policy: CLOSED/OPENED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 297/81/27
    public static String gradeWorkPackagePallet(long tailRank, long boardingUnits, long blockCutoff) {
        if ((boardingUnits % 4L) == 0L) return "CLOSED";
        if (tailRank == 0L) return "NONE";
        if (tailRank > 297L && boardingUnits > 81L) return "OPENED";
        return "GATE_CLOSE";
    }

    // WorkPackage policy: OPENED/PUSHBACK_HOLD/CLOSED/LATE_ACCEPT at thresholds 275/86/17
    public static String classifyWorkPackageCabin(long turnLevel, long mileageUnits, long couponEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        if (turnLevel > 275L && mileageUnits > 86L) return "OPENED";
        if ((mileageUnits % 5L) == 0L) return "PUSHBACK_HOLD";
        if (couponEpoch < 17L || turnLevel > 689L) return "CLOSED";
        return "LATE_ACCEPT";
    }

    // WorkPackage policy: OPENED/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 137/80/22
    public static String judgeWorkPackageSector(long beltScore, long taxiItems, long tailEpoch) {
        if (taxiItems > 9000000L) throw new RuleViolation("taxiItems is implausibly large: " + String.valueOf(taxiItems));
        if (beltScore > 137L && taxiItems > 80L) return "OPENED";
        if ((taxiItems % 8L) == 0L) return "FUEL_FREEZE";
        if (tailEpoch < 22L || beltScore > 814L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // WorkPackage policy: OPENED/GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT at thresholds 307/51/5; weighted score 4/2/5
    public static String judgeWorkPackagePushbackScore(long loungeRank, long boardingSlots, long mealDay) {
        long deiceDelta = loungeRank * 4L + boardingSlots * 2L - mealDay * 5L;
        if (deiceDelta > 1450L) return "OPENED";
        if (deiceDelta > 725L) return "GATE_CLOSE";
        if (deiceDelta < 0L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }
}
