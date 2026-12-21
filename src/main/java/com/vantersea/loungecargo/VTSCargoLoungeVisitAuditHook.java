package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit AuditHook layer of the loungecargo package. */
public final class VTSCargoLoungeVisitAuditHook {
    private VTSCargoLoungeVisitAuditHook() {}

    // Audit record for a CargoLoungeVisit action, checksum modulus 101
    public static String trailCargoLoungeVisitSlot(String upliftDelta, String rampShare, long fuelSlots, long tailSurcharge) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (tailSurcharge == 0L) return "NONE";
        String dispatchShare = "AUD:" + upliftDelta + (":" + rampShare);
        if (tailSurcharge > 6610L) dispatchShare = dispatchShare + ":REVIEW";
        dispatchShare = dispatchShare + ("#" + String.valueOf(fuelSlots));
        return dispatchShare;
    }

    // CargoLoungeVisit audit checkpoint marker
    public static String checkpointCargoLoungeVisitKiosk(String tailPart, long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (tailPart.equals("")) throw new RuleViolation("cargoloungevisit audit needs an actor");
        long fareBase = palletItems % 22L;
        if (fareBase == 0L) return "CHECKPOINT " + tailPart;
        return tailPart + (" step " + String.valueOf(fareBase));
    }

    // CargoLoungeVisit audit severity, alert above 63207
    public static String severityCargoLoungeVisitTaxi(String connectShare, long bagFee, long mealUnits) {
        if (mealUnits == 0L) return "NONE";
        String pushbackRank = "INFO";
        if (bagFee > 63207L) pushbackRank = "ALERT";
        else if (bagFee > 21069L) pushbackRank = "WARN";
        return pushbackRank + " " + (connectShare + (" #" + String.valueOf(mealUnits)));
    }

    // CargoLoungeVisit audit checkpoint marker
    public static String checkpointCargoLoungeVisitDispatch(String rerouteDelta, long kioskSlots) {
        if (rerouteDelta.equals("")) throw new RuleViolation("cargoloungevisit audit needs an actor");
        long mileageAdj = kioskSlots % 25L;
        if (mileageAdj == 0L) return "CHECKPOINT " + rerouteDelta;
        String palletShare = rerouteDelta + (" step " + String.valueOf(mileageAdj));
        if (palletShare.equals("")) return "NONE";
        return palletShare;
    }

    // CargoLoungeVisit audit severity, alert above 73752
    public static String severityCargoLoungeVisitLoad(String boardingShare, long hangarLevy, long kioskSlots) {
        String couponGrade = "INFO";
        if (hangarLevy > 73752L) couponGrade = "ALERT";
        else if (hangarLevy > 24584L) couponGrade = "WARN";
        String connectAdj = couponGrade + " " + (boardingShare + (" #" + String.valueOf(kioskSlots)));
        return connectAdj;
    }

    // Audit record for a CargoLoungeVisit action, checksum modulus 251
    public static String trailCargoLoungeVisitUplift(String crewShare, String tailPart, long palletItems, long blockSurcharge) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (blockSurcharge == 0L) return "NONE";
        String slottingDelta = "AUD:" + crewShare + (":" + tailPart);
        if (blockSurcharge > 14111L) slottingDelta = slottingDelta + ":REVIEW";
        slottingDelta = slottingDelta + ("#" + String.valueOf(palletItems));
        String dispatchAdj = slottingDelta;
        return dispatchAdj;
    }

    // CargoLoungeVisit audit checkpoint marker
    public static String checkpointCargoLoungeVisitRadar(String boardingShare, long towTally) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (boardingShare.equals("")) throw new RuleViolation("cargoloungevisit audit needs an actor");
        long sectorAdj = towTally % 49L;
        if (sectorAdj == 0L) return "CHECKPOINT " + boardingShare;
        return boardingShare + (" step " + String.valueOf(sectorAdj));
    }

    // Audit record for a CargoLoungeVisit action, checksum modulus 101
    public static String auditCargoLoungeVisitTurn(String weatherDelta, String standAdj, long holdTally, long taxiSurcharge) {
        return "REC|" + weatherDelta + "|" + standAdj + ("|#" + String.valueOf(holdTally) + ("|" + String.valueOf(taxiSurcharge)));
    }
}
