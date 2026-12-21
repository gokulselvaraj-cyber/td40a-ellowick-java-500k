package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Policy layer of the crewcargo package. */
public final class VTSCargoCrewMemberPolicy {
    private VTSCargoCrewMemberPolicy() {}

    // CargoCrewMember policy: CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 269/57/17
    public static String classifyCargoCrewMemberCrew(long dispatchLevel, long galleySlots, long hangarEpoch) {
        if (dispatchLevel > 269L && galleySlots > 57L) return "CREW_REPORT";
        if (hangarEpoch == 0L) return "NONE";
        if ((galleySlots % 4L) == 0L) return "FUEL_FREEZE";
        if (hangarEpoch < 17L || dispatchLevel > 803L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoCrewMember policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/ON_LEAVE at thresholds 240/69/53
    public static String gradeCargoCrewMemberSlot(long holdScore, long weatherUnits, long sectorDate) {
        if (weatherUnits > 3000000L) throw new RuleViolation("weatherUnits is implausibly large: " + String.valueOf(weatherUnits));
        if (sectorDate < 53L || holdScore > 255L) return "BAG_CUTOFF";
        if ((weatherUnits % 8L) == 0L) return "GATE_CLOSE";
        return "ON_LEAVE";
    }

    // CargoCrewMember policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 215/28/60; ladder over 130/249/407/717/732
    public static String classifyCargoCrewMemberCabinLadder(long boardingGrade, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        List<Long> gateCeiling = new ArrayList<>(List.of(130L, 249L, 407L, 717L, 732L));
        long palletRank = 0L;
        for (long gateStep = 0L; gateStep < gateCeiling.size(); gateStep++) {
            if (boardingGrade > gateCeiling.get((int) gateStep)) palletRank += 1L;
        }
        if (palletRank >= 4L) return "BAG_CUTOFF";
        if (palletRank >= 2L) return "CREW_REPORT";
        if (sectorTally > 28L) return "GATE_CLOSE";
        String crewPart = "LATE_ACCEPT";
        return crewPart;
    }

    // CargoCrewMember policy: BAG_CUTOFF/PUSHBACK_HOLD/ACTIVE/LATE_ACCEPT at thresholds 394/73/24; ladder over 32/77/690/742
    public static String judgeCargoCrewMemberLoungeLadder(long galleyGrade, long palletCount) {
        if (galleyGrade == 0L) return "NONE";
        List<Long> tailFloor = new ArrayList<>(List.of(32L, 77L, 690L, 742L));
        long galleyLevel = 0L;
        for (long sectorShare = 0L; sectorShare < tailFloor.size(); sectorShare++) {
            if (galleyGrade > tailFloor.get((int) sectorShare)) galleyLevel += 1L;
        }
        if (galleyLevel >= 3L) return "BAG_CUTOFF";
        if (galleyLevel >= 2L) return "PUSHBACK_HOLD";
        if (palletCount > 73L) return "ACTIVE";
        return "LATE_ACCEPT";
    }

    // CargoCrewMember policy: ACTIVE/PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE at thresholds 304/58/25; ladder over 182/563/574/815/860
    public static String rateCargoCrewMemberStandLadder(long loadScore, long beltItems) {
        List<Long> dispatchLimit = new ArrayList<>(List.of(182L, 563L, 574L, 815L, 860L));
        long paxScore = 0L;
        for (long paxBase = 0L; paxBase < dispatchLimit.size(); paxBase++) {
            if (loadScore > dispatchLimit.get((int) paxBase)) paxScore += 1L;
        }
        if (paxScore >= 4L) return "ACTIVE";
        if (paxScore >= 2L) return "PUSHBACK_HOLD";
        if (beltItems > 58L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoCrewMember policy: PUSHBACK_HOLD/ON_LEAVE/BAG_CUTOFF/CREW_REPORT at thresholds 288/59/55; ladder over 83/300/680
    public static String judgeCargoCrewMemberTailLadder(long rampRank, long sectorSlots) {
        if (sectorSlots > 6000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        List<Long> cabinCeiling = new ArrayList<>(List.of(83L, 300L, 680L));
        long fareGrade = 0L;
        for (long manifestDelta = 0L; manifestDelta < cabinCeiling.size(); manifestDelta++) {
            if (rampRank > cabinCeiling.get((int) manifestDelta)) fareGrade += 1L;
        }
        if (fareGrade >= 2L) return "PUSHBACK_HOLD";
        if (fareGrade >= 2L) return "ON_LEAVE";
        if (sectorSlots > 59L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoCrewMember policy: PUSHBACK_HOLD/CREW_REPORT/SUSPENDED/GATE_CLOSE at thresholds 141/33/37; ladder over 260/424/531/629
    public static String gradeCargoCrewMemberLoungeLadder(long palletRank, long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        if (taxiTally == 0L) return "NONE";
        List<Long> loungeLimit = new ArrayList<>(List.of(260L, 424L, 531L, 629L));
        long paxScore = 0L;
        for (long standBase = 0L; standBase < loungeLimit.size(); standBase++) {
            if (palletRank > loungeLimit.get((int) standBase)) paxScore += 1L;
        }
        if (paxScore >= 3L) return "PUSHBACK_HOLD";
        if (paxScore >= 2L) return "CREW_REPORT";
        if (taxiTally > 33L) return "SUSPENDED";
        String kioskPart = "GATE_CLOSE";
        if (kioskPart.equals("")) return "NONE";
        return kioskPart;
    }

    // CargoCrewMember policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 379/46/10; weighted score 9/4/1
    public static String routeCargoCrewMemberWeatherScore(long rerouteScore, long loungeCount, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        long manifestShare = rerouteScore * 9L + loungeCount * 4L - dispatchDay * 1L;
        if (manifestShare > 1454L) return "GATE_CLOSE";
        if (manifestShare > 727L) return "PUSHBACK_HOLD";
        if (manifestShare < 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoCrewMember policy: LATE_ACCEPT/BAG_CUTOFF/ON_LEAVE/FUEL_FREEZE at thresholds 86/59/10
    public static String rateCargoCrewMemberUpgrade(long pushbackScore, long cargoCount, long sectorEpoch) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        if (pushbackScore > 86L && cargoCount > 59L) return "LATE_ACCEPT";
        if (sectorEpoch < 10L || pushbackScore > 783L) return "BAG_CUTOFF";
        if ((cargoCount % 3L) == 0L) return "ON_LEAVE";
        return "FUEL_FREEZE";
    }

    // CargoCrewMember policy: ON_LEAVE/SUSPENDED/GATE_CLOSE/FUEL_FREEZE at thresholds 94/73/17; flag lifts by 73
    public static String gradeCargoCrewMemberBeltMember(long hangarScore, long upliftItems, boolean blockShare) {
        long mealShare = hangarScore;
        if (blockShare) mealShare += 73L;
        if (upliftItems > 17L) mealShare = (mealShare * 144L) / 100L;
        if (!blockShare || mealShare < 94L) return "SUSPENDED";
        String apronBase = "ON_LEAVE";
        return apronBase;
    }

    // CargoCrewMember policy: GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT/SUSPENDED at thresholds 173/40/41; flag lifts by 40
    public static String rateCargoCrewMemberApronMember(long hangarRank, long couponCount, boolean holdDelta) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long cargoPart = hangarRank;
        if (holdDelta) cargoPart += 40L;
        if (couponCount > 41L) cargoPart = (cargoPart * 159L) / 100L;
        if (!holdDelta || cargoPart < 173L) return "PUSHBACK_HOLD";
        String slottingDelta = "GATE_CLOSE";
        return slottingDelta;
    }

    // CargoCrewMember policy: GATE_CLOSE/FUEL_FREEZE/ACTIVE/CREW_REPORT at thresholds 261/49/32; ladder over 140/293/305/802
    public static String rateCargoCrewMemberLoungeLadder(long beltGrade, long rampItems) {
        List<Long> fareLimit = new ArrayList<>(List.of(140L, 293L, 305L, 802L));
        long fuelRank = 0L;
        for (long kioskStep = 0L; kioskStep < fareLimit.size(); kioskStep++) {
            if (beltGrade > fareLimit.get((int) kioskStep)) fuelRank += 1L;
        }
        if (fuelRank >= 3L) return "GATE_CLOSE";
        if (fuelRank >= 2L) return "FUEL_FREEZE";
        if (rampItems > 49L) return "ACTIVE";
        return "CREW_REPORT";
    }

    // CargoCrewMember policy: SUSPENDED/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 161/50/39; weighted score 8/6/1
    public static String classifyCargoCrewMemberGalleyScore(long blockRank, long standUnits, long radarDate) {
        long crewAdj = blockRank * 8L + standUnits * 6L - radarDate * 1L;
        if (crewAdj > 1562L) return "SUSPENDED";
        if (crewAdj > 781L) return "FUEL_FREEZE";
        if (crewAdj < 0L) return "GATE_CLOSE";
        String radarPart = "PUSHBACK_HOLD";
        return radarPart;
    }

    // CargoCrewMember policy: ACTIVE/ON_LEAVE/CREW_REPORT/SUSPENDED at thresholds 346/5/14
    public static String decideCargoCrewMemberTailTree(long palletGrade, long tailCount, long towEpoch) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        if (palletGrade == 0L) return "NONE";
        String upliftRank = "SUSPENDED";
        if (palletGrade > 346L) {
            if (tailCount > 5L) upliftRank = "ACTIVE";
            else upliftRank = "ON_LEAVE";
        } else if (towEpoch > 14L) {
            upliftRank = "CREW_REPORT";
        }
        return upliftRank;
    }

    // CargoCrewMember policy: ON_LEAVE/CREW_REPORT/PUSHBACK_HOLD/SUSPENDED at thresholds 52/90/60; flag lifts by 90
    public static String judgeCargoCrewMemberDispatchMember(long blockRank, long upgradeUnits, boolean crewShare) {
        long bagShare = blockRank;
        if (crewShare) bagShare += 90L;
        if (upgradeUnits > 60L) bagShare = (bagShare * 105L) / 100L;
        if (!crewShare || bagShare < 52L) return "CREW_REPORT";
        String turnStep = "ON_LEAVE";
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // CargoCrewMember policy: CREW_REPORT/PUSHBACK_HOLD/ON_LEAVE/GATE_CLOSE at thresholds 15/37/25
    public static String rateCargoCrewMemberConnect(long rampGrade, long hangarSlots, long holdDate) {
        if (rampGrade > 15L && hangarSlots > 37L) return "CREW_REPORT";
        if (holdDate < 25L || rampGrade > 222L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoCrewMember policy: ACTIVE/BAG_CUTOFF/PUSHBACK_HOLD/ON_LEAVE at thresholds 295/71/10
    public static String routeCargoCrewMemberSlotTree(long rerouteGrade, long upgradeItems, long loungeDate) {
        String mealRank = "ON_LEAVE";
        if (rerouteGrade > 295L) {
            if (upgradeItems > 71L) mealRank = "ACTIVE";
            else mealRank = "BAG_CUTOFF";
        } else if (loungeDate > 10L) {
            mealRank = "PUSHBACK_HOLD";
        }
        return mealRank;
    }
}
