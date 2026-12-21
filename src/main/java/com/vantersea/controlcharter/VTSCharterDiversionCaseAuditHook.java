package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase AuditHook layer of the controlcharter package. */
public final class VTSCharterDiversionCaseAuditHook {
    private VTSCharterDiversionCaseAuditHook() {}

    // CharterDiversionCase audit severity, alert above 32568
    public static String severityCharterDiversionCasePax(String manifestDelta, long apronLevy, long weatherItems) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        String weatherGrade = "INFO";
        if (apronLevy > 32568L) weatherGrade = "ALERT";
        else if (apronLevy > 10856L) weatherGrade = "WARN";
        return weatherGrade + " " + (manifestDelta + (" #" + String.valueOf(weatherItems)));
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 997
    public static String trailCharterDiversionCaseFare(String rampPart, String gateAdj, long radarSlots, long rerouteSurcharge) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        String boardingPart = "TRL:" + rampPart + (":" + gateAdj);
        if (rerouteSurcharge > 37984L) boardingPart = boardingPart + ":REVIEW";
        boardingPart = boardingPart + ("#" + String.valueOf(radarSlots));
        return boardingPart;
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 101
    public static String stampCharterDiversionCaseDispatch(String cabinAdj, String weatherPart, long beltUnits, long palletSurcharge) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        long dispatchGrade = (beltUnits * 79L + palletSurcharge * 74L) % 101L;
        String cargoDelta = "TRL/" + weatherPart + ("/" + cabinAdj) + ("/chk" + String.valueOf(dispatchGrade));
        return cargoDelta;
    }

    // CharterDiversionCase audit checkpoint marker
    public static String checkpointCharterDiversionCaseTurn(String upgradeAdj, long deiceTally) {
        if (upgradeAdj.equals("")) throw new RuleViolation("charterdiversioncase audit needs an actor");
        long loadShare = deiceTally % 25L;
        if (loadShare == 0L) return "CHECKPOINT " + upgradeAdj;
        String manifestDelta = upgradeAdj + (" step " + String.valueOf(loadShare));
        return manifestDelta;
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 997
    public static String stampCharterDiversionCaseBoarding(String boardingStep, String blockDelta, long boardingItems, long upgradeSurcharge) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        long mileageGrade = (boardingItems * 20L + upgradeSurcharge * 28L) % 997L;
        return "AUD/" + blockDelta + ("/" + boardingStep) + ("/chk" + String.valueOf(mileageGrade));
    }

    // CharterDiversionCase audit checkpoint marker
    public static String checkpointCharterDiversionCaseConnect(String towPart, long rampSlots) {
        if (towPart.equals("")) throw new RuleViolation("charterdiversioncase audit needs an actor");
        if (rampSlots == 0L) return "NONE";
        long crewShare = rampSlots % 33L;
        if (crewShare == 0L) return "CHECKPOINT " + towPart;
        return towPart + (" step " + String.valueOf(crewShare));
    }

    // CharterDiversionCase audit severity, alert above 43070
    public static String severityCharterDiversionCaseBag(String standDelta, long upgradeCharge, long boardingItems) {
        if (upgradeCharge == 0L) return "NONE";
        String tailGrade = "INFO";
        if (upgradeCharge > 43070L) tailGrade = "ALERT";
        else if (upgradeCharge > 14356L) tailGrade = "WARN";
        String sectorDelta = tailGrade + " " + (standDelta + (" #" + String.valueOf(boardingItems)));
        return sectorDelta;
    }

    // CharterDiversionCase audit severity, alert above 38573
    public static String severityCharterDiversionCaseHangar(String dispatchShare, long taxiFee, long slotTally) {
        String beltLevel = "INFO";
        if (taxiFee > 38573L) beltLevel = "ALERT";
        else if (taxiFee > 12857L) beltLevel = "WARN";
        return beltLevel + " " + (dispatchShare + (" #" + String.valueOf(slotTally)));
    }
}
