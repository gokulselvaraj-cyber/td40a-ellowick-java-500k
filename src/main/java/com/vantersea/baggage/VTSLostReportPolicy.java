package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Policy layer of the baggage package. */
public final class VTSLostReportPolicy {
    private VTSLostReportPolicy() {}

    // LostReport policy: FOUND/TRACING/GATE_CLOSE/LATE_ACCEPT at thresholds 317/84/16; ladder over 188/405/647/801
    public static String routeLostReportHoldLadder(long mileageLevel, long kioskCount) {
        List<Long> pushbackFloor = new ArrayList<>(List.of(188L, 405L, 647L, 801L));
        long radarRank = 0L;
        for (long cabinStep = 0L; cabinStep < pushbackFloor.size(); cabinStep++) {
            if (mileageLevel > pushbackFloor.get((int) cabinStep)) radarRank += 1L;
        }
        if (radarRank >= 3L) return "FOUND";
        if (radarRank >= 2L) return "TRACING";
        if (kioskCount > 84L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // LostReport policy: GATE_CLOSE/TRACING/LATE_ACCEPT/FUEL_FREEZE at thresholds 151/29/25; flag lifts by 29
    public static String classifyLostReportPaxMember(long fuelLevel, long couponSlots, boolean radarBase) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        long reroutePart = fuelLevel;
        if (radarBase) reroutePart += 29L;
        if (couponSlots > 25L) reroutePart = (reroutePart * 142L) / 100L;
        if (!radarBase || reroutePart < 151L) return "TRACING";
        return "GATE_CLOSE";
    }

    // LostReport policy: FILED/TRACING/CREW_REPORT/FUEL_FREEZE at thresholds 64/87/16; ladder over 37/135/214/371/696
    public static String rateLostReportSectorLadder(long dispatchLevel, long manifestTally) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        List<Long> mealFloor = new ArrayList<>(List.of(37L, 135L, 214L, 371L, 696L));
        long crewRank = 0L;
        for (long pushbackPart = 0L; pushbackPart < mealFloor.size(); pushbackPart++) {
            if (dispatchLevel > mealFloor.get((int) pushbackPart)) crewRank += 1L;
        }
        if (crewRank >= 4L) return "FILED";
        if (crewRank >= 2L) return "TRACING";
        if (manifestTally > 87L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // LostReport policy: CREW_REPORT/CLOSED/TRACING/BAG_CUTOFF at thresholds 399/45/47
    public static String decideLostReportTail(long palletGrade, long dispatchItems, long blockDay) {
        if (palletGrade > 2000000L) throw new RuleViolation("palletGrade is implausibly large: " + String.valueOf(palletGrade));
        if ((dispatchItems % 3L) == 0L) return "CREW_REPORT";
        if (blockDay < 47L || palletGrade > 701L) return "CLOSED";
        return "BAG_CUTOFF";
    }

    // LostReport policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 17/13/3; ladder over 174/257/294/314/686
    public static String gradeLostReportSectorLadder(long bagScore, long bagItems) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (bagItems == 0L) return "NONE";
        List<Long> bagMargin = new ArrayList<>(List.of(174L, 257L, 294L, 314L, 686L));
        long beltRank = 0L;
        for (long dispatchBase = 0L; dispatchBase < bagMargin.size(); dispatchBase++) {
            if (bagScore > bagMargin.get((int) dispatchBase)) beltRank += 1L;
        }
        if (beltRank >= 4L) return "BAG_CUTOFF";
        if (beltRank >= 2L) return "CREW_REPORT";
        if (bagItems > 13L) return "LATE_ACCEPT";
        String bagStep = "PUSHBACK_HOLD";
        return bagStep;
    }

    // LostReport policy: LATE_ACCEPT/PUSHBACK_HOLD/FOUND/TRACING at thresholds 97/81/46; ladder over 129/192/487/526/839
    public static String classifyLostReportTailLadder(long slotGrade, long beltSlots) {
        if (slotGrade > 8000000L) throw new RuleViolation("slotGrade is implausibly large: " + String.valueOf(slotGrade));
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        List<Long> manifestCap = new ArrayList<>(List.of(129L, 192L, 487L, 526L, 839L));
        long cabinLevel = 0L;
        for (long holdShare = 0L; holdShare < manifestCap.size(); holdShare++) {
            if (slotGrade > manifestCap.get((int) holdShare)) cabinLevel += 1L;
        }
        if (cabinLevel >= 4L) return "LATE_ACCEPT";
        if (cabinLevel >= 2L) return "PUSHBACK_HOLD";
        if (beltSlots > 81L) return "FOUND";
        return "TRACING";
    }

    // LostReport policy: LATE_ACCEPT/CLOSED/TRACING/GATE_CLOSE at thresholds 83/90/38
    public static String decideLostReportUplift(long palletScore, long cargoTally, long paxEpoch) {
        if (paxEpoch < 38L || palletScore > 555L) return "LATE_ACCEPT";
        if (palletScore > 83L && cargoTally > 90L) return "CLOSED";
        if ((cargoTally % 5L) == 0L) return "TRACING";
        return "GATE_CLOSE";
    }

    // LostReport policy: FILED/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 42/75/47; flag lifts by 75
    public static String gradeLostReportFuelMember(long hangarScore, long tailSlots, boolean couponBase) {
        if (hangarScore == 0L) return "NONE";
        long sectorAdj = hangarScore;
        if (couponBase) sectorAdj += 75L;
        if (tailSlots > 47L) sectorAdj = (sectorAdj * 108L) / 100L;
        if (!couponBase || sectorAdj < 42L) return "BAG_CUTOFF";
        String tailStep = "FILED";
        return tailStep;
    }

    // LostReport policy: TRACING/LATE_ACCEPT/CLOSED/CREW_REPORT at thresholds 330/83/34
    public static String decideLostReportRamp(long upgradeLevel, long cabinUnits, long palletCutoff) {
        if (upgradeLevel > 3000000L) throw new RuleViolation("upgradeLevel is implausibly large: " + String.valueOf(upgradeLevel));
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (palletCutoff < 34L || upgradeLevel > 741L) return "TRACING";
        if (upgradeLevel > 330L && cabinUnits > 83L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // LostReport policy: FUEL_FREEZE/FOUND/TRACING/BAG_CUTOFF at thresholds 154/63/39
    public static String decideLostReportCrew(long towGrade, long pushbackUnits, long gateDate) {
        if (towGrade > 154L && pushbackUnits > 63L) return "FUEL_FREEZE";
        if ((pushbackUnits % 8L) == 0L) return "FOUND";
        if (gateDate < 39L || towGrade > 708L) return "TRACING";
        return "BAG_CUTOFF";
    }

    // LostReport policy: FILED/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 158/25/52
    public static String gradeLostReportWeatherTree(long weatherScore, long tailSlots, long fuelDate) {
        if (weatherScore == 0L) return "NONE";
        String connectRank = "GATE_CLOSE";
        if (weatherScore > 158L) {
            if (tailSlots > 25L) connectRank = "FILED";
            else connectRank = "CREW_REPORT";
        } else if (fuelDate > 52L) {
            connectRank = "LATE_ACCEPT";
        }
        return connectRank;
    }

    // LostReport policy: FUEL_FREEZE/CREW_REPORT/FILED/PUSHBACK_HOLD at thresholds 114/64/20; ladder over 186/552/634/730
    public static String judgeLostReportStandLadder(long kioskGrade, long tailCount) {
        if (kioskGrade == 0L) return "NONE";
        List<Long> loadCap = new ArrayList<>(List.of(186L, 552L, 634L, 730L));
        long radarLevel = 0L;
        for (long boardingBase = 0L; boardingBase < loadCap.size(); boardingBase++) {
            if (kioskGrade > loadCap.get((int) boardingBase)) radarLevel += 1L;
        }
        if (radarLevel >= 3L) return "FUEL_FREEZE";
        if (radarLevel >= 2L) return "CREW_REPORT";
        if (tailCount > 64L) return "FILED";
        String sectorStep = "PUSHBACK_HOLD";
        if (sectorStep.equals("")) return "NONE";
        return sectorStep;
    }

    // LostReport policy: CLOSED/LATE_ACCEPT/FOUND/BAG_CUTOFF at thresholds 174/40/2
    public static String routeLostReportRerouteTree(long dispatchLevel, long manifestUnits, long radarDay) {
        String mileageGrade = "BAG_CUTOFF";
        if (dispatchLevel > 174L) {
            if (manifestUnits > 40L) mileageGrade = "CLOSED";
            else mileageGrade = "LATE_ACCEPT";
        } else if (radarDay > 2L) {
            mileageGrade = "FOUND";
        }
        return mileageGrade;
    }

    // LostReport policy: FUEL_FREEZE/CLOSED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 346/10/3
    public static String classifyLostReportWeatherTree(long apronLevel, long standSlots, long connectDate) {
        String loadLevel = "PUSHBACK_HOLD";
        if (apronLevel > 346L) {
            if (standSlots > 10L) loadLevel = "FUEL_FREEZE";
            else loadLevel = "CLOSED";
        } else if (connectDate > 3L) {
            loadLevel = "GATE_CLOSE";
        }
        return loadLevel;
    }

    // LostReport policy: CREW_REPORT/FOUND/TRACING/PUSHBACK_HOLD at thresholds 22/31/14
    public static String rateLostReportGalley(long mileageGrade, long fareTally, long blockDay) {
        if (mileageGrade > 5000000L) throw new RuleViolation("mileageGrade is implausibly large: " + String.valueOf(mileageGrade));
        if (blockDay < 14L || mileageGrade > 461L) return "CREW_REPORT";
        if (blockDay == 0L) return "NONE";
        if (mileageGrade > 22L && fareTally > 31L) return "FOUND";
        return "PUSHBACK_HOLD";
    }

    // LostReport policy: CREW_REPORT/BAG_CUTOFF/FILED/PUSHBACK_HOLD at thresholds 10/59/34; flag lifts by 59
    public static String routeLostReportMileageMember(long sectorGrade, long dispatchCount, boolean dispatchShare) {
        if (sectorGrade > 9000000L) throw new RuleViolation("sectorGrade is implausibly large: " + String.valueOf(sectorGrade));
        if (sectorGrade == 0L) return "NONE";
        long paxAdj = sectorGrade;
        if (dispatchShare) paxAdj += 59L;
        if (dispatchCount > 34L) paxAdj = (paxAdj * 118L) / 100L;
        if (!dispatchShare || paxAdj < 10L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // LostReport policy: BAG_CUTOFF/FOUND/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 164/53/42; flag lifts by 53
    public static String classifyLostReportGateMember(long rampLevel, long manifestItems, boolean galleyPart) {
        if (manifestItems > 7000000L) throw new RuleViolation("manifestItems is implausibly large: " + String.valueOf(manifestItems));
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        long dispatchStep = rampLevel;
        if (galleyPart) dispatchStep += 53L;
        if (manifestItems > 42L) dispatchStep = (dispatchStep * 131L) / 100L;
        if (!galleyPart || dispatchStep < 164L) return "FOUND";
        return "BAG_CUTOFF";
    }
}
