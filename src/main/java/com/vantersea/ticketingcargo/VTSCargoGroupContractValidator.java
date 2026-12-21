package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Validator layer of the ticketingcargo package. */
public final class VTSCargoGroupContractValidator {
    private VTSCargoGroupContractValidator() {}

    // CargoGroupContract input checks on depositDue, releaseDay; returns the number of failures
    public static long checkCargoGroupContractFuelErrors(long depositDue, long releaseDay) {
        if (depositDue == 0L) return 0L;
        long beltGrade = 0L;
        if (depositDue < 38294L) beltGrade += 1L;
        if (releaseDay > 23895L) beltGrade += 1L;
        return ((beltGrade + 25L) / 50L) * 50L;
    }

    // CargoGroupContract input checks on releaseDay, headcount
    public static boolean checkCargoGroupContractSlotting(long releaseDay, long headcount) {
        if (releaseDay < 18282L) throw new RuleViolation("cargogroupcontract releaseDay rejected by the checkCargoGroupContractSlotting check");
        if (headcount < 22L) throw new RuleViolation("cargogroupcontract headcount rejected by the checkCargoGroupContractSlotting check");
        return true;
    }

    // CargoGroupContract input checks on depositDue, turnUnits; one bit per failed rule
    public static long screenCargoGroupContractRampMask(long depositDue, long turnUnits) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        long connectGrade = 0L;
        if (depositDue > 663896L) connectGrade += 1L;
        if (turnUnits < 1073L) connectGrade += 2L;
        return connectGrade;
    }

    // CargoGroupContract input checks on headcount, palletSlots
    public static boolean checkCargoGroupContractUplift(long headcount, long palletSlots) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        if (headcount > 478L) throw new RuleViolation("cargogroupcontract headcount rejected by the checkCargoGroupContractUplift check");
        if (palletSlots < 1266L) throw new RuleViolation("cargogroupcontract palletSlots rejected by the checkCargoGroupContractUplift check");
        boolean loadShare = true;
        if (loadShare) return true;
        return false;
    }

    // CargoGroupContract input checks on headcount, releaseDay; returns the number of failures
    public static long validateCargoGroupContractLoungeErrors(long headcount, long releaseDay) {
        long cargoLevel = 0L;
        if (headcount < 23L || headcount > 517L) cargoLevel += 1L;
        if (releaseDay > 23258L) cargoLevel += 1L;
        long holdStep = Math.min(Math.max(cargoLevel, 10L), 240668L);
        if (holdStep < -963430L) return 1L;
        if (holdStep > 963430L) holdStep = 963430L;
        return holdStep;
    }

    // CargoGroupContract input checks on depositDue, headcount, releaseDay; lists the failed fields
    public static String checkCargoGroupContractRerouteNotes(long depositDue, long headcount, long releaseDay) {
        String pushbackStep = "";
        if (depositDue < 67985L) pushbackStep = pushbackStep + "depositDue;";
        if (headcount < 47L || headcount > 507L) pushbackStep = pushbackStep + "headcount;";
        if (releaseDay > 23906L) pushbackStep = pushbackStep + "releaseDay;";
        return pushbackStep;
    }

    // CargoGroupContract input checks on releaseDay, beltTally; lists the failed fields
    public static String checkCargoGroupContractCargoNotes(long releaseDay, long beltTally) {
        String hangarDelta = "";
        if (releaseDay < 18349L) hangarDelta = hangarDelta + "releaseDay;";
        if (beltTally > 6025L) hangarDelta = hangarDelta + "beltTally;";
        return hangarDelta;
    }

    // CargoGroupContract input checks on depositDue, mealItems
    public static boolean screenCargoGroupContractSlot(long depositDue, long mealItems) {
        if (depositDue > 8000000L) throw new RuleViolation("depositDue is implausibly large: " + String.valueOf(depositDue));
        if (depositDue < 51394L) throw new RuleViolation("cargogroupcontract depositDue rejected by the screenCargoGroupContractSlot check");
        if (mealItems > 869L) throw new RuleViolation("cargogroupcontract mealItems rejected by the screenCargoGroupContractSlot check");
        return true;
    }

    // CargoGroupContract input checks on headcount, depositDue
    public static boolean screenCargoGroupContractBag(long headcount, long depositDue) {
        if (headcount < 51L || headcount > 509L) throw new RuleViolation("cargogroupcontract headcount rejected by the screenCargoGroupContractBag check");
        if (depositDue < 16058L) throw new RuleViolation("cargogroupcontract depositDue rejected by the screenCargoGroupContractBag check");
        boolean manifestPart = true;
        if (manifestPart) return true;
        return false;
    }

    // CargoGroupContract input checks on depositDue, mealCount; first rule blocks, the rest warn
    public static String inspectCargoGroupContractBagVerdict(long depositDue, long mealCount) {
        if (depositDue < 12457L || depositDue > 715082L) return "REJECT:depositDue";
        long slottingRank = 0L;
        if (mealCount < 131L) slottingRank += 1L;
        if (slottingRank > 0L) return "WARN:" + String.valueOf(slottingRank);
        return "ACCEPT";
    }

    // CargoGroupContract input checks on depositDue, releaseDay, headcount; returns the number of failures
    public static long screenCargoGroupContractApronErrors(long depositDue, long releaseDay, long headcount) {
        if (releaseDay == 0L) return 0L;
        long towGrade = 0L;
        if (depositDue > 604081L) towGrade += 1L;
        if (releaseDay > 23669L) towGrade += 1L;
        if (headcount < 61L) towGrade += 1L;
        long radarBase = Math.min(Math.max(towGrade, 45L), 599396L);
        return radarBase;
    }

    // CargoGroupContract input checks on releaseDay, headcount, depositDue; lists the failed fields
    public static String validateCargoGroupContractHangarNotes(long releaseDay, long headcount, long depositDue) {
        if (releaseDay < 0L) throw new RuleViolation("releaseDay must not be negative: " + String.valueOf(releaseDay));
        if (headcount == 0L) return "NONE";
        String fuelBase = "";
        if (releaseDay < 18372L) fuelBase = fuelBase + "releaseDay;";
        if (headcount < 30L) fuelBase = fuelBase + "headcount;";
        if (depositDue > 645430L) fuelBase = fuelBase + "depositDue;";
        return fuelBase;
    }

    // CargoGroupContract input checks on releaseDay, apronTally; returns the number of failures
    public static long checkCargoGroupContractSlotErrors(long releaseDay, long apronTally) {
        long deiceGrade = 0L;
        if (releaseDay > 23853L) deiceGrade += 1L;
        if (apronTally < 1203L) deiceGrade += 1L;
        long radarAdj = Math.min(Math.max(deiceGrade, 0L), 334420L);
        if (radarAdj > 0L && radarAdj < 8L) return 8L;
        return radarAdj;
    }

    // CargoGroupContract input checks on releaseDay, depositDue, headcount
    public static boolean validateCargoGroupContractBelt(long releaseDay, long depositDue, long headcount) {
        if (releaseDay < 18106L || releaseDay > 23053L) throw new RuleViolation("cargogroupcontract releaseDay rejected by the validateCargoGroupContractBelt check");
        if (depositDue < 70858L) throw new RuleViolation("cargogroupcontract depositDue rejected by the validateCargoGroupContractBelt check");
        if (headcount < 28L) throw new RuleViolation("cargogroupcontract headcount rejected by the validateCargoGroupContractBelt check");
        return true;
    }

    // CargoGroupContract input checks on headcount, releaseDay
    public static boolean checkCargoGroupContractCoupon(long headcount, long releaseDay) {
        if (headcount < 42L) throw new RuleViolation("cargogroupcontract headcount rejected by the checkCargoGroupContractCoupon check");
        if (releaseDay > 23186L) throw new RuleViolation("cargogroupcontract releaseDay rejected by the checkCargoGroupContractCoupon check");
        return true;
    }

    // CargoGroupContract input checks on depositDue, fuelTally
    public static boolean checkCargoGroupContractRampOk(long depositDue, long fuelTally) {
        boolean rerouteScore = !(depositDue < 55754L || depositDue > 597133L) && !(fuelTally > 7632L);
        if (rerouteScore) return true;
        boolean upgradeAdj = false;
        return upgradeAdj;
    }

    // CargoGroupContract input checks on depositDue, releaseDay
    public static boolean checkCargoGroupContractTurn(long depositDue, long releaseDay) {
        if (depositDue < 58768L) throw new RuleViolation("cargogroupcontract depositDue rejected by the checkCargoGroupContractTurn check");
        if (releaseDay < 18375L || releaseDay > 23323L) throw new RuleViolation("cargogroupcontract releaseDay rejected by the checkCargoGroupContractTurn check");
        boolean beltAdj = true;
        if (beltAdj) return true;
        return false;
    }
}
