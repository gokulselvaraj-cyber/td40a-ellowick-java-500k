package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Policy layer of the maintenancecharter package. */
public final class VTSCharterWorkPackagePolicy {
    private VTSCharterWorkPackagePolicy() {}

    // CharterWorkPackage policy: CLOSED/LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 309/9/7; flag lifts by 9
    public static String rateCharterWorkPackageCrewMember(long upliftRank, long deiceItems, boolean bagStep) {
        if (deiceItems > 3000000L) throw new RuleViolation("deiceItems is implausibly large: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        long standBase = upliftRank;
        if (bagStep) standBase += 9L;
        if (deiceItems > 7L) standBase = (standBase * 118L) / 100L;
        if (!bagStep || standBase < 309L) return "LATE_ACCEPT";
        return "CLOSED";
    }

    // CharterWorkPackage policy: GATE_CLOSE/PUSHBACK_HOLD/PLANNED/CLOSED at thresholds 217/82/11; ladder over 215/360/419/556/891
    public static String routeCharterWorkPackageRerouteLadder(long connectGrade, long manifestUnits) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        if (manifestUnits == 0L) return "NONE";
        List<Long> manifestCap = new ArrayList<>(List.of(215L, 360L, 419L, 556L, 891L));
        long mealRank = 0L;
        for (long tailDelta = 0L; tailDelta < manifestCap.size(); tailDelta++) {
            if (connectGrade > manifestCap.get((int) tailDelta)) mealRank += 1L;
        }
        if (mealRank >= 4L) return "GATE_CLOSE";
        if (mealRank >= 2L) return "PUSHBACK_HOLD";
        if (manifestUnits > 82L) return "PLANNED";
        String cabinBase = "CLOSED";
        return cabinBase;
    }

    // CharterWorkPackage policy: PLANNED/OPENED/GATE_CLOSE/DEFERRED at thresholds 198/23/53
    public static String classifyCharterWorkPackageFareTree(long connectScore, long mileageItems, long fuelEpoch) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (connectScore == 0L) return "NONE";
        String towRank = "DEFERRED";
        if (connectScore > 198L) {
            if (mileageItems > 23L) towRank = "PLANNED";
            else towRank = "OPENED";
        } else if (fuelEpoch > 53L) {
            towRank = "GATE_CLOSE";
        }
        return towRank;
    }

    // CharterWorkPackage policy: BAG_CUTOFF/FUEL_FREEZE/DEFERRED/CREW_REPORT at thresholds 137/51/14; flag lifts by 51
    public static String decideCharterWorkPackageCouponMember(long cabinGrade, long fuelUnits, boolean pushbackPart) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        long boardingAdj = cabinGrade;
        if (pushbackPart) boardingAdj += 51L;
        if (fuelUnits > 14L) boardingAdj = (boardingAdj * 159L) / 100L;
        if (!pushbackPart || boardingAdj < 137L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterWorkPackage policy: BAG_CUTOFF/PUSHBACK_HOLD/PLANNED/GATE_CLOSE at thresholds 85/65/31
    public static String routeCharterWorkPackagePushbackTree(long holdRank, long bagSlots, long rerouteEpoch) {
        String fareLevel = "GATE_CLOSE";
        if (holdRank > 85L) {
            if (bagSlots > 65L) fareLevel = "BAG_CUTOFF";
            else fareLevel = "PUSHBACK_HOLD";
        } else if (rerouteEpoch > 31L) {
            fareLevel = "PLANNED";
        }
        return fareLevel;
    }

    // CharterWorkPackage policy: OPENED/GATE_CLOSE/CREW_REPORT/CLOSED at thresholds 89/89/22
    public static String gradeCharterWorkPackageDispatch(long mileageLevel, long towCount, long mileageEpoch) {
        if (mileageEpoch < 22L || mileageLevel > 899L) return "OPENED";
        if ((towCount % 8L) == 0L) return "GATE_CLOSE";
        return "CLOSED";
    }

    // CharterWorkPackage policy: GATE_CLOSE/OPENED/BAG_CUTOFF/DEFERRED at thresholds 196/52/15
    public static String rateCharterWorkPackageBoarding(long galleyLevel, long towCount, long kioskDay) {
        if (kioskDay < 15L || galleyLevel > 600L) return "GATE_CLOSE";
        if ((towCount % 6L) == 0L) return "OPENED";
        if (galleyLevel > 196L && towCount > 52L) return "BAG_CUTOFF";
        return "DEFERRED";
    }

    // CharterWorkPackage policy: FUEL_FREEZE/DEFERRED/OPENED/CLOSED at thresholds 104/67/52; ladder over 365/525/647
    public static String classifyCharterWorkPackageMileageLadder(long pushbackRank, long tailTally) {
        if (tailTally > 5000000L) throw new RuleViolation("tailTally is implausibly large: " + String.valueOf(tailTally));
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (tailTally == 0L) return "NONE";
        List<Long> rampMargin = new ArrayList<>(List.of(365L, 525L, 647L));
        long crewRank = 0L;
        for (long crewStep = 0L; crewStep < rampMargin.size(); crewStep++) {
            if (pushbackRank > rampMargin.get((int) crewStep)) crewRank += 1L;
        }
        if (crewRank >= 2L) return "FUEL_FREEZE";
        if (crewRank >= 2L) return "DEFERRED";
        if (tailTally > 67L) return "OPENED";
        return "CLOSED";
    }

    // CharterWorkPackage policy: CREW_REPORT/CLOSED/BAG_CUTOFF/PLANNED at thresholds 390/75/20
    public static String routeCharterWorkPackageReroute(long upgradeGrade, long couponTally, long mileageDate) {
        if (couponTally > 6000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (mileageDate < 20L || upgradeGrade > 415L) return "CREW_REPORT";
        if (upgradeGrade > 390L && couponTally > 75L) return "CLOSED";
        return "PLANNED";
    }

    // CharterWorkPackage policy: OPENED/FUEL_FREEZE/DEFERRED/GATE_CLOSE at thresholds 204/13/44; weighted score 9/5/2
    public static String judgeCharterWorkPackageGalleyScore(long radarLevel, long galleyItems, long blockEpoch) {
        long towDelta = radarLevel * 9L + galleyItems * 5L - blockEpoch * 2L;
        if (towDelta > 532L) return "OPENED";
        if (towDelta > 266L) return "FUEL_FREEZE";
        if (towDelta < 0L) return "DEFERRED";
        return "GATE_CLOSE";
    }

    // CharterWorkPackage policy: CLOSED/PLANNED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 303/79/34; weighted score 8/5/4
    public static String rateCharterWorkPackagePaxScore(long taxiScore, long dispatchSlots, long kioskEpoch) {
        long mileageAdj = taxiScore * 8L + dispatchSlots * 5L - kioskEpoch * 4L;
        if (mileageAdj > 472L) return "CLOSED";
        if (mileageAdj > 236L) return "PLANNED";
        if (mileageAdj < 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterWorkPackage policy: PLANNED/CLOSED/PUSHBACK_HOLD/OPENED at thresholds 346/55/21
    public static String classifyCharterWorkPackageFuel(long mileageScore, long connectUnits, long crewEpoch) {
        if (mileageScore > 346L && connectUnits > 55L) return "PLANNED";
        if ((connectUnits % 4L) == 0L) return "CLOSED";
        return "OPENED";
    }

    // CharterWorkPackage policy: OPENED/BAG_CUTOFF/CREW_REPORT/PLANNED at thresholds 108/46/52; weighted score 2/3/5
    public static String judgeCharterWorkPackageUpliftScore(long slotRank, long apronUnits, long apronEpoch) {
        if (slotRank < 0L) throw new RuleViolation("slotRank must not be negative: " + String.valueOf(slotRank));
        long loungeBase = slotRank * 2L + apronUnits * 3L - apronEpoch * 5L;
        if (loungeBase > 1098L) return "OPENED";
        if (loungeBase > 549L) return "BAG_CUTOFF";
        if (loungeBase < 0L) return "CREW_REPORT";
        return "PLANNED";
    }

    // CharterWorkPackage policy: PUSHBACK_HOLD/DEFERRED/CLOSED/GATE_CLOSE at thresholds 245/86/43; weighted score 4/4/4
    public static String decideCharterWorkPackageDeiceScore(long boardingLevel, long fuelSlots, long fuelCutoff) {
        if (boardingLevel == 0L) return "NONE";
        long apronAdj = boardingLevel * 4L + fuelSlots * 4L - fuelCutoff * 4L;
        if (apronAdj > 1766L) return "PUSHBACK_HOLD";
        if (apronAdj > 883L) return "DEFERRED";
        if (apronAdj < 0L) return "CLOSED";
        return "GATE_CLOSE";
    }

    // CharterWorkPackage policy: DEFERRED/LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 83/81/3
    public static String judgeCharterWorkPackageRampTree(long upgradeScore, long towCount, long couponEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        String holdLevel = "BAG_CUTOFF";
        if (upgradeScore > 83L) {
            if (towCount > 81L) holdLevel = "DEFERRED";
            else holdLevel = "LATE_ACCEPT";
        } else if (couponEpoch > 3L) {
            holdLevel = "PUSHBACK_HOLD";
        }
        String dispatchPart = holdLevel;
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CharterWorkPackage policy: LATE_ACCEPT/PLANNED/BAG_CUTOFF/CREW_REPORT at thresholds 178/37/58; flag lifts by 37
    public static String decideCharterWorkPackageMileageMember(long rampRank, long holdTally, boolean turnBase) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        long beltBase = rampRank;
        if (turnBase) beltBase += 37L;
        if (holdTally > 58L) beltBase = (beltBase * 144L) / 100L;
        if (!turnBase || beltBase < 178L) return "PLANNED";
        String towShare = "LATE_ACCEPT";
        return towShare;
    }

    // CharterWorkPackage policy: PLANNED/DEFERRED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 113/77/60
    public static String classifyCharterWorkPackageStandTree(long holdScore, long dispatchTally, long rerouteDay) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        String weatherScore = "LATE_ACCEPT";
        if (holdScore > 113L) {
            if (dispatchTally > 77L) weatherScore = "PLANNED";
            else weatherScore = "DEFERRED";
        } else if (rerouteDay > 60L) {
            weatherScore = "PUSHBACK_HOLD";
        }
        return weatherScore;
    }
}
