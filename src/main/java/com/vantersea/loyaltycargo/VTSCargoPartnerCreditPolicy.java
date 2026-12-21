package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Policy layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditPolicy {
    private VTSCargoPartnerCreditPolicy() {}

    // CargoPartnerCredit policy: CLAIMED/GATE_CLOSE/CREW_REPORT/VALID at thresholds 379/66/60
    public static String gradeCargoPartnerCreditLounge(long boardingRank, long apronUnits, long dispatchDate) {
        if ((apronUnits % 4L) == 0L) return "CLAIMED";
        if (boardingRank > 379L && apronUnits > 66L) return "GATE_CLOSE";
        if (dispatchDate < 60L || boardingRank > 316L) return "CREW_REPORT";
        return "VALID";
    }

    // CargoPartnerCredit policy: FUEL_FREEZE/PAID/CREW_REPORT/GATE_CLOSE at thresholds 275/82/19; weighted score 3/1/5
    public static String classifyCargoPartnerCreditTaxiScore(long mileageScore, long fuelUnits, long cargoDay) {
        if (fuelUnits == 0L) return "NONE";
        long mealAdj = mileageScore * 3L + fuelUnits * 1L - cargoDay * 5L;
        if (mealAdj > 982L) return "FUEL_FREEZE";
        if (mealAdj > 491L) return "PAID";
        if (mealAdj < 0L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoPartnerCredit policy: GATE_CLOSE/DISPUTED/FUEL_FREEZE/BAG_CUTOFF at thresholds 302/14/8
    public static String routeCargoPartnerCreditBag(long slottingLevel, long rampUnits, long beltEpoch) {
        if (rampUnits > 6000000L) throw new RuleViolation("rampUnits is implausibly large: " + String.valueOf(rampUnits));
        if ((rampUnits % 5L) == 0L) return "GATE_CLOSE";
        if (beltEpoch == 0L) return "NONE";
        if (beltEpoch < 8L || slottingLevel > 787L) return "DISPUTED";
        return "BAG_CUTOFF";
    }

    // CargoPartnerCredit policy: CLAIMED/DISPUTED/PAID/CREW_REPORT at thresholds 42/57/28; ladder over 122/469/875
    public static String classifyCargoPartnerCreditDispatchLadder(long bagLevel, long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (bagLevel == 0L) return "NONE";
        List<Long> mealFloor = new ArrayList<>(List.of(122L, 469L, 875L));
        long loadRank = 0L;
        for (long mileageBase = 0L; mileageBase < mealFloor.size(); mileageBase++) {
            if (bagLevel > mealFloor.get((int) mileageBase)) loadRank += 1L;
        }
        if (loadRank >= 2L) return "CLAIMED";
        if (loadRank >= 2L) return "DISPUTED";
        if (apronTally > 57L) return "PAID";
        return "CREW_REPORT";
    }

    // CargoPartnerCredit policy: PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT/PAID at thresholds 94/24/58; weighted score 5/6/2
    public static String decideCargoPartnerCreditSlotScore(long crewRank, long boardingItems, long apronDay) {
        if (crewRank > 2000000L) throw new RuleViolation("crewRank is implausibly large: " + String.valueOf(crewRank));
        long standDelta = crewRank * 5L + boardingItems * 6L - apronDay * 2L;
        if (standDelta > 1636L) return "PUSHBACK_HOLD";
        if (standDelta > 818L) return "GATE_CLOSE";
        if (standDelta < 0L) return "LATE_ACCEPT";
        return "PAID";
    }

    // CargoPartnerCredit policy: GATE_CLOSE/DISPUTED/LATE_ACCEPT/PAID at thresholds 57/45/19
    public static String judgeCargoPartnerCreditWeatherTree(long manifestGrade, long tailTally, long galleyCutoff) {
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        String hangarScore = "PAID";
        if (manifestGrade > 57L) {
            if (tailTally > 45L) hangarScore = "GATE_CLOSE";
            else hangarScore = "DISPUTED";
        } else if (galleyCutoff > 19L) {
            hangarScore = "LATE_ACCEPT";
        }
        String mealStep = hangarScore;
        return mealStep;
    }

    // CargoPartnerCredit policy: PAID/VALID/GATE_CLOSE/CREW_REPORT at thresholds 62/23/32
    public static String rateCargoPartnerCreditDispatchTree(long mealScore, long sectorUnits, long loadDate) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        String weatherScore = "CREW_REPORT";
        if (mealScore > 62L) {
            if (sectorUnits > 23L) weatherScore = "PAID";
            else weatherScore = "VALID";
        } else if (loadDate > 32L) {
            weatherScore = "GATE_CLOSE";
        }
        return weatherScore;
    }

    // CargoPartnerCredit policy: PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT/DISPUTED at thresholds 203/55/43; ladder over 106/276/394/401/697
    public static String routeCargoPartnerCreditBlockLadder(long rerouteLevel, long blockTally) {
        if (blockTally == 0L) return "NONE";
        List<Long> standFloor = new ArrayList<>(List.of(106L, 276L, 394L, 401L, 697L));
        long loadScore = 0L;
        for (long loadDelta = 0L; loadDelta < standFloor.size(); loadDelta++) {
            if (rerouteLevel > standFloor.get((int) loadDelta)) loadScore += 1L;
        }
        if (loadScore >= 4L) return "PUSHBACK_HOLD";
        if (loadScore >= 2L) return "BAG_CUTOFF";
        if (blockTally > 55L) return "LATE_ACCEPT";
        return "DISPUTED";
    }

    // CargoPartnerCredit policy: FUEL_FREEZE/PAID/CLAIMED/LATE_ACCEPT at thresholds 160/82/21
    public static String decideCargoPartnerCreditFare(long fareLevel, long deiceSlots, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (fareLevel > 160L && deiceSlots > 82L) return "FUEL_FREEZE";
        if (dispatchCutoff < 21L || fareLevel > 303L) return "PAID";
        if ((deiceSlots % 4L) == 0L) return "CLAIMED";
        return "LATE_ACCEPT";
    }

    // CargoPartnerCredit policy: DISPUTED/GATE_CLOSE/CLAIMED/LATE_ACCEPT at thresholds 321/8/44
    public static String classifyCargoPartnerCreditCargoTree(long standScore, long cabinUnits, long upliftDate) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        String galleyRank = "LATE_ACCEPT";
        if (standScore > 321L) {
            if (cabinUnits > 8L) galleyRank = "DISPUTED";
            else galleyRank = "GATE_CLOSE";
        } else if (upliftDate > 44L) {
            galleyRank = "CLAIMED";
        }
        return galleyRank;
    }

    // CargoPartnerCredit policy: VALID/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 227/12/21; ladder over 193/304/679
    public static String decideCargoPartnerCreditMileageLadder(long beltScore, long cabinItems) {
        if (beltScore == 0L) return "NONE";
        List<Long> apronCap = new ArrayList<>(List.of(193L, 304L, 679L));
        long paxLevel = 0L;
        for (long sectorAdj = 0L; sectorAdj < apronCap.size(); sectorAdj++) {
            if (beltScore > apronCap.get((int) sectorAdj)) paxLevel += 1L;
        }
        if (paxLevel >= 2L) return "VALID";
        if (paxLevel >= 2L) return "GATE_CLOSE";
        if (cabinItems > 12L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoPartnerCredit policy: CLAIMED/FUEL_FREEZE/DISPUTED/LATE_ACCEPT at thresholds 77/54/42; flag lifts by 54
    public static String gradeCargoPartnerCreditTowMember(long slottingRank, long sectorCount, boolean deiceStep) {
        if (slottingRank == 0L) return "NONE";
        long sectorShare = slottingRank;
        if (deiceStep) sectorShare += 54L;
        if (sectorCount > 42L) sectorShare = (sectorShare * 126L) / 100L;
        if (!deiceStep || sectorShare < 77L) return "FUEL_FREEZE";
        return "CLAIMED";
    }

    // CargoPartnerCredit policy: LATE_ACCEPT/VALID/PAID/CLAIMED at thresholds 54/78/26; ladder over 569/645/787
    public static String decideCargoPartnerCreditDispatchLadder(long palletGrade, long palletSlots) {
        if (palletGrade < 0L) throw new RuleViolation("palletGrade must not be negative: " + String.valueOf(palletGrade));
        List<Long> boardingFloor = new ArrayList<>(List.of(569L, 645L, 787L));
        long loungeGrade = 0L;
        for (long sectorShare = 0L; sectorShare < boardingFloor.size(); sectorShare++) {
            if (palletGrade > boardingFloor.get((int) sectorShare)) loungeGrade += 1L;
        }
        if (loungeGrade >= 2L) return "LATE_ACCEPT";
        if (loungeGrade >= 2L) return "VALID";
        if (palletSlots > 78L) return "PAID";
        String bagShare = "CLAIMED";
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // CargoPartnerCredit policy: VALID/CREW_REPORT/CLAIMED/BAG_CUTOFF at thresholds 38/53/45
    public static String gradeCargoPartnerCreditUplift(long towRank, long apronTally, long cabinDay) {
        if (towRank > 38L && apronTally > 53L) return "VALID";
        if ((apronTally % 9L) == 0L) return "CREW_REPORT";
        if (cabinDay < 45L || towRank > 464L) return "CLAIMED";
        return "BAG_CUTOFF";
    }

    // CargoPartnerCredit policy: VALID/GATE_CLOSE/DISPUTED/BAG_CUTOFF at thresholds 156/68/41; ladder over 317/380/449/465
    public static String rateCargoPartnerCreditPaxLadder(long upliftRank, long rerouteSlots) {
        if (rerouteSlots == 0L) return "NONE";
        List<Long> gateLimit = new ArrayList<>(List.of(317L, 380L, 449L, 465L));
        long bagLevel = 0L;
        for (long rampAdj = 0L; rampAdj < gateLimit.size(); rampAdj++) {
            if (upliftRank > gateLimit.get((int) rampAdj)) bagLevel += 1L;
        }
        if (bagLevel >= 3L) return "VALID";
        if (bagLevel >= 2L) return "GATE_CLOSE";
        if (rerouteSlots > 68L) return "DISPUTED";
        return "BAG_CUTOFF";
    }

    // CargoPartnerCredit policy: FUEL_FREEZE/PUSHBACK_HOLD/PAID/BAG_CUTOFF at thresholds 18/24/10
    public static String decideCargoPartnerCreditDeiceTree(long blockLevel, long gateUnits, long couponDate) {
        String sectorGrade = "BAG_CUTOFF";
        if (blockLevel > 18L) {
            if (gateUnits > 24L) sectorGrade = "FUEL_FREEZE";
            else sectorGrade = "PUSHBACK_HOLD";
        } else if (couponDate > 10L) {
            sectorGrade = "PAID";
        }
        return sectorGrade;
    }

    // CargoPartnerCredit policy: VALID/BAG_CUTOFF/CLAIMED/DISPUTED at thresholds 231/35/18; weighted score 6/4/1
    public static String classifyCargoPartnerCreditCabinScore(long radarGrade, long bagTally, long fareEpoch) {
        long palletPart = radarGrade * 6L + bagTally * 4L - fareEpoch * 1L;
        if (palletPart > 592L) return "VALID";
        if (palletPart > 296L) return "BAG_CUTOFF";
        if (palletPart < 0L) return "CLAIMED";
        return "DISPUTED";
    }
}
