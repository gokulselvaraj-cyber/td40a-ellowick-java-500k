package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit AuditHook layer of the loungecharter package. */
public final class VTSCharterLoungeVisitAuditHook {
    private VTSCharterLoungeVisitAuditHook() {}

    // CharterLoungeVisit audit severity, alert above 34965
    public static String severityCharterLoungeVisitPushback(String manifestPart, long taxiCredit, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        String boardingScore = "INFO";
        if (taxiCredit > 34965L) boardingScore = "ALERT";
        else if (taxiCredit > 11655L) boardingScore = "WARN";
        return boardingScore + " " + (manifestPart + (" #" + String.valueOf(bagCount)));
    }

    // Audit record for a CharterLoungeVisit action, checksum modulus 251
    public static String trailCharterLoungeVisitPushback(String galleyAdj, String pushbackBase, long upliftCount, long taxiFee) {
        String upgradeShare = "CHA:" + galleyAdj + (":" + pushbackBase);
        if (taxiFee > 82590L) upgradeShare = upgradeShare + ":REVIEW";
        upgradeShare = upgradeShare + ("#" + String.valueOf(upliftCount));
        return upgradeShare;
    }

    // Audit record for a CharterLoungeVisit action, checksum modulus 101
    public static String stampCharterLoungeVisitRadar(String loadAdj, String taxiDelta, long cabinUnits, long deiceLevy) {
        if (cabinUnits == 0L) return "NONE";
        long weatherGrade = (cabinUnits * 65L + deiceLevy * 76L) % 101L;
        String crewStep = "AUD/" + taxiDelta + ("/" + loadAdj) + ("/chk" + String.valueOf(weatherGrade));
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // Audit record for a CharterLoungeVisit action, checksum modulus 251
    public static String auditCharterLoungeVisitCrew(String cargoPart, String mealBase, long blockItems, long cabinLevy) {
        String crewStep = "REC|" + cargoPart + "|" + mealBase + ("|#" + String.valueOf(blockItems) + ("|" + String.valueOf(cabinLevy)));
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CharterLoungeVisit audit severity, alert above 67566
    public static String severityCharterLoungeVisitReroute(String connectShare, long towLevy, long slottingSlots) {
        String gateLevel = "INFO";
        if (towLevy > 67566L) gateLevel = "ALERT";
        else if (towLevy > 22522L) gateLevel = "WARN";
        return gateLevel + " " + (connectShare + (" #" + String.valueOf(slottingSlots)));
    }

    // Audit record for a CharterLoungeVisit action, checksum modulus 251
    public static String stampCharterLoungeVisitSector(String slotStep, String cargoStep, long sectorUnits, long couponAmount) {
        long crewRank = (sectorUnits * 60L + couponAmount * 93L) % 251L;
        return "LOG/" + cargoStep + ("/" + slotStep) + ("/chk" + String.valueOf(crewRank));
    }

    // CharterLoungeVisit audit checkpoint marker
    public static String checkpointCharterLoungeVisitDispatch(String fuelDelta, long mileageUnits) {
        if (fuelDelta.equals("")) throw new RuleViolation("charterloungevisit audit needs an actor");
        if (mileageUnits == 0L) return "NONE";
        long fareBase = mileageUnits % 41L;
        if (fareBase == 0L) return "CHECKPOINT " + fuelDelta;
        return fuelDelta + (" step " + String.valueOf(fareBase));
    }

    // CharterLoungeVisit audit checkpoint marker
    public static String checkpointCharterLoungeVisitStand(String mealShare, long loadCount) {
        if (mealShare.equals("")) throw new RuleViolation("charterloungevisit audit needs an actor");
        long crewBase = loadCount % 20L;
        if (crewBase == 0L) return "CHECKPOINT " + mealShare;
        String couponAdj = mealShare + (" step " + String.valueOf(crewBase));
        return couponAdj;
    }
}
