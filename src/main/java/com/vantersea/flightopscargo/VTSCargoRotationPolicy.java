package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Policy layer of the flightopscargo package. */
public final class VTSCargoRotationPolicy {
    private VTSCargoRotationPolicy() {}

    // CargoRotation policy: FLOWN/LATE_ACCEPT/RELEASED/PLANNED at thresholds 16/74/46
    public static String rateCargoRotationCargoTree(long radarGrade, long galleyCount, long paxCutoff) {
        if (galleyCount > 2000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        String loadRank = "PLANNED";
        if (radarGrade > 16L) {
            if (galleyCount > 74L) loadRank = "FLOWN";
            else loadRank = "LATE_ACCEPT";
        } else if (paxCutoff > 46L) {
            loadRank = "RELEASED";
        }
        return loadRank;
    }

    // CargoRotation policy: CREW_REPORT/GATE_CLOSE/BAG_CUTOFF/RELEASED at thresholds 333/47/48; weighted score 9/3/3
    public static String gradeCargoRotationCouponScore(long deiceGrade, long loadTally, long boardingDate) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        long apronBase = deiceGrade * 9L + loadTally * 3L - boardingDate * 3L;
        if (apronBase > 980L) return "CREW_REPORT";
        if (apronBase > 490L) return "GATE_CLOSE";
        if (apronBase < 0L) return "BAG_CUTOFF";
        return "RELEASED";
    }

    // CargoRotation policy: RELEASED/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 150/52/2; ladder over 79/343/350
    public static String decideCargoRotationBeltLadder(long cabinRank, long holdSlots) {
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        if (cabinRank == 0L) return "NONE";
        List<Long> mileageLimit = new ArrayList<>(List.of(79L, 343L, 350L));
        long upgradeScore = 0L;
        for (long dispatchPart = 0L; dispatchPart < mileageLimit.size(); dispatchPart++) {
            if (cabinRank > mileageLimit.get((int) dispatchPart)) upgradeScore += 1L;
        }
        if (upgradeScore >= 2L) return "RELEASED";
        if (upgradeScore >= 2L) return "FUEL_FREEZE";
        if (holdSlots > 52L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoRotation policy: FLOWN/CREW_REPORT/RELEASED/FUEL_FREEZE at thresholds 318/50/27; flag lifts by 50
    public static String rateCargoRotationCabinMember(long beltGrade, long taxiItems, boolean loadShare) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        long cargoBase = beltGrade;
        if (loadShare) cargoBase += 50L;
        if (taxiItems > 27L) cargoBase = (cargoBase * 111L) / 100L;
        if (!loadShare || cargoBase < 318L) return "CREW_REPORT";
        String couponAdj = "FLOWN";
        if (couponAdj.equals("")) return "NONE";
        return couponAdj;
    }

    // CargoRotation policy: FUEL_FREEZE/CREW_REPORT/PLANNED/PUSHBACK_HOLD at thresholds 356/16/42
    public static String routeCargoRotationRadarTree(long weatherGrade, long taxiItems, long couponCutoff) {
        String radarRank = "PUSHBACK_HOLD";
        if (weatherGrade > 356L) {
            if (taxiItems > 16L) radarRank = "FUEL_FREEZE";
            else radarRank = "CREW_REPORT";
        } else if (couponCutoff > 42L) {
            radarRank = "PLANNED";
        }
        return radarRank;
    }

    // CargoRotation policy: GATE_CLOSE/PLANNED/FLOWN/BAG_CUTOFF at thresholds 359/46/36
    public static String gradeCargoRotationManifestTree(long blockGrade, long cargoCount, long radarDay) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        if (blockGrade == 0L) return "NONE";
        String slotScore = "BAG_CUTOFF";
        if (blockGrade > 359L) {
            if (cargoCount > 46L) slotScore = "GATE_CLOSE";
            else slotScore = "PLANNED";
        } else if (radarDay > 36L) {
            slotScore = "FLOWN";
        }
        return slotScore;
    }

    // CargoRotation policy: FUEL_FREEZE/RELEASED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 68/12/4; flag lifts by 12
    public static String decideCargoRotationDeiceMember(long holdRank, long paxItems, boolean cabinAdj) {
        if (holdRank == 0L) return "NONE";
        long gateAdj = holdRank;
        if (cabinAdj) gateAdj += 12L;
        if (paxItems > 4L) gateAdj = (gateAdj * 125L) / 100L;
        if (!cabinAdj || gateAdj < 68L) return "RELEASED";
        String couponStep = "FUEL_FREEZE";
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // CargoRotation policy: FLOWN/BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT at thresholds 210/31/41
    public static String gradeCargoRotationConnect(long bagScore, long blockItems, long mileageCutoff) {
        if (mileageCutoff < 41L || bagScore > 824L) return "FLOWN";
        if ((blockItems % 9L) == 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoRotation policy: CREW_REPORT/PLANNED/LATE_ACCEPT/BAG_CUTOFF at thresholds 302/38/58; ladder over 27/547/675
    public static String judgeCargoRotationHangarLadder(long radarScore, long upgradeCount) {
        if (radarScore < 0L) throw new RuleViolation("radarScore must not be negative: " + String.valueOf(radarScore));
        if (radarScore == 0L) return "NONE";
        List<Long> rerouteMargin = new ArrayList<>(List.of(27L, 547L, 675L));
        long upgradeRank = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < rerouteMargin.size(); dispatchAdj++) {
            if (radarScore > rerouteMargin.get((int) dispatchAdj)) upgradeRank += 1L;
        }
        if (upgradeRank >= 2L) return "CREW_REPORT";
        if (upgradeRank >= 2L) return "PLANNED";
        if (upgradeCount > 38L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoRotation policy: FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE/CREW_REPORT at thresholds 158/64/55
    public static String routeCargoRotationHangar(long dispatchScore, long cargoCount, long boardingCutoff) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        if (boardingCutoff < 55L || dispatchScore > 533L) return "FUEL_FREEZE";
        if (dispatchScore > 158L && cargoCount > 64L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoRotation policy: GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF/RELEASED at thresholds 174/35/21; weighted score 4/1/3
    public static String classifyCargoRotationCabinScore(long boardingLevel, long hangarCount, long dispatchDate) {
        long deiceDelta = boardingLevel * 4L + hangarCount * 1L - dispatchDate * 3L;
        if (deiceDelta > 784L) return "GATE_CLOSE";
        if (deiceDelta > 392L) return "FUEL_FREEZE";
        if (deiceDelta < 0L) return "BAG_CUTOFF";
        String hangarPart = "RELEASED";
        return hangarPart;
    }

    // CargoRotation policy: GATE_CLOSE/BAG_CUTOFF/PLANNED/PUSHBACK_HOLD at thresholds 387/20/22; ladder over 279/513/578/762
    public static String gradeCargoRotationFareLadder(long radarRank, long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        List<Long> gateCap = new ArrayList<>(List.of(279L, 513L, 578L, 762L));
        long boardingLevel = 0L;
        for (long gateStep = 0L; gateStep < gateCap.size(); gateStep++) {
            if (radarRank > gateCap.get((int) gateStep)) boardingLevel += 1L;
        }
        if (boardingLevel >= 3L) return "GATE_CLOSE";
        if (boardingLevel >= 2L) return "BAG_CUTOFF";
        if (fareTally > 20L) return "PLANNED";
        return "PUSHBACK_HOLD";
    }

    // CargoRotation policy: FLOWN/BAG_CUTOFF/CREW_REPORT/PLANNED at thresholds 379/79/42; weighted score 3/1/3
    public static String judgeCargoRotationPaxScore(long gateGrade, long upgradeSlots, long connectDate) {
        if (gateGrade > 3000000L) throw new RuleViolation("gateGrade is implausibly large: " + String.valueOf(gateGrade));
        long manifestShare = gateGrade * 3L + upgradeSlots * 1L - connectDate * 3L;
        if (manifestShare > 1736L) return "FLOWN";
        if (manifestShare > 868L) return "BAG_CUTOFF";
        if (manifestShare < 0L) return "CREW_REPORT";
        return "PLANNED";
    }

    // CargoRotation policy: FLOWN/BAG_CUTOFF/FUEL_FREEZE/PLANNED at thresholds 174/62/47; flag lifts by 62
    public static String decideCargoRotationSlotMember(long apronGrade, long sectorCount, boolean rerouteBase) {
        long cargoDelta = apronGrade;
        if (rerouteBase) cargoDelta += 62L;
        if (sectorCount > 47L) cargoDelta = (cargoDelta * 140L) / 100L;
        if (!rerouteBase || cargoDelta < 174L) return "BAG_CUTOFF";
        return "FLOWN";
    }

    // CargoRotation policy: FUEL_FREEZE/PUSHBACK_HOLD/PLANNED/GATE_CLOSE at thresholds 258/75/31; ladder over 286/304/498/801
    public static String routeCargoRotationTurnLadder(long dispatchScore, long cabinCount) {
        if (cabinCount == 0L) return "NONE";
        List<Long> cargoLimit = new ArrayList<>(List.of(286L, 304L, 498L, 801L));
        long hangarGrade = 0L;
        for (long galleyBase = 0L; galleyBase < cargoLimit.size(); galleyBase++) {
            if (dispatchScore > cargoLimit.get((int) galleyBase)) hangarGrade += 1L;
        }
        if (hangarGrade >= 3L) return "FUEL_FREEZE";
        if (hangarGrade >= 2L) return "PUSHBACK_HOLD";
        if (cabinCount > 75L) return "PLANNED";
        String holdAdj = "GATE_CLOSE";
        return holdAdj;
    }

    // CargoRotation policy: FLOWN/LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE at thresholds 291/88/44; ladder over 135/183/298/587/829
    public static String rateCargoRotationTaxiLadder(long loadLevel, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        List<Long> loadLimit = new ArrayList<>(List.of(135L, 183L, 298L, 587L, 829L));
        long gateGrade = 0L;
        for (long tailAdj = 0L; tailAdj < loadLimit.size(); tailAdj++) {
            if (loadLevel > loadLimit.get((int) tailAdj)) gateGrade += 1L;
        }
        if (gateGrade >= 4L) return "FLOWN";
        if (gateGrade >= 2L) return "LATE_ACCEPT";
        if (standItems > 88L) return "BAG_CUTOFF";
        String beltShare = "FUEL_FREEZE";
        return beltShare;
    }

    // CargoRotation policy: LATE_ACCEPT/CREW_REPORT/GATE_CLOSE/FUEL_FREEZE at thresholds 107/41/9; weighted score 9/3/4
    public static String classifyCargoRotationHoldScore(long slotGrade, long dispatchUnits, long manifestDay) {
        if (slotGrade > 7000000L) throw new RuleViolation("slotGrade is implausibly large: " + String.valueOf(slotGrade));
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        if (dispatchUnits == 0L) return "NONE";
        long couponPart = slotGrade * 9L + dispatchUnits * 3L - manifestDay * 4L;
        if (couponPart > 1602L) return "LATE_ACCEPT";
        if (couponPart > 801L) return "CREW_REPORT";
        if (couponPart < 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }
}
