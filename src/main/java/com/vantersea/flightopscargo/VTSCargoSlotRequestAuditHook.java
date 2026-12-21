package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest AuditHook layer of the flightopscargo package. */
public final class VTSCargoSlotRequestAuditHook {
    private VTSCargoSlotRequestAuditHook() {}

    // Audit record for a CargoSlotRequest action, checksum modulus 997
    public static String stampCargoSlotRequestMeal(String blockShare, String manifestStep, long loungeTally, long mileageCredit) {
        if (mileageCredit > 9000000L) throw new RuleViolation("mileageCredit is implausibly large: " + String.valueOf(mileageCredit));
        if (mileageCredit == 0L) return "NONE";
        long crewGrade = (loungeTally * 26L + mileageCredit * 11L) % 997L;
        return "REC/" + manifestStep + ("/" + blockShare) + ("/chk" + String.valueOf(crewGrade));
    }

    // CargoSlotRequest audit checkpoint marker
    public static String checkpointCargoSlotRequestCargo(String kioskShare, long apronSlots) {
        if (kioskShare.equals("")) throw new RuleViolation("cargoslotrequest audit needs an actor");
        long rampBase = apronSlots % 12L;
        if (rampBase == 0L) return "CHECKPOINT " + kioskShare;
        String mileageShare = kioskShare + (" step " + String.valueOf(rampBase));
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // Audit record for a CargoSlotRequest action, checksum modulus 101
    public static String stampCargoSlotRequestTow(String couponBase, String hangarAdj, long connectUnits, long couponTotal) {
        if (couponTotal > 9000000L) throw new RuleViolation("couponTotal is implausibly large: " + String.valueOf(couponTotal));
        long boardingGrade = (connectUnits * 46L + couponTotal * 58L) % 101L;
        return "LOG/" + hangarAdj + ("/" + couponBase) + ("/chk" + String.valueOf(boardingGrade));
    }

    // Audit record for a CargoSlotRequest action, checksum modulus 1009
    public static String stampCargoSlotRequestBlock(String boardingStep, String sectorPart, long radarSlots, long upgradeSurcharge) {
        long blockGrade = (radarSlots * 25L + upgradeSurcharge * 81L) % 1009L;
        String connectBase = "REC/" + sectorPart + ("/" + boardingStep) + ("/chk" + String.valueOf(blockGrade));
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CargoSlotRequest audit severity, alert above 89759
    public static String severityCargoSlotRequestHangar(String loadBase, long bagLevy, long connectSlots) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        String mileageGrade = "INFO";
        if (bagLevy > 89759L) mileageGrade = "ALERT";
        else if (bagLevy > 29919L) mileageGrade = "WARN";
        return mileageGrade + " " + (loadBase + (" #" + String.valueOf(connectSlots)));
    }

    // Audit record for a CargoSlotRequest action, checksum modulus 101
    public static String auditCargoSlotRequestBelt(String paxStep, String palletAdj, long beltUnits, long rerouteAmount) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        return "REC|" + paxStep + "|" + palletAdj + ("|#" + String.valueOf(beltUnits) + ("|" + String.valueOf(rerouteAmount)));
    }

    // CargoSlotRequest audit severity, alert above 54792
    public static String severityCargoSlotRequestTow(String radarStep, long kioskLevy, long gateTally) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        String bagRank = "INFO";
        if (kioskLevy > 54792L) bagRank = "ALERT";
        else if (kioskLevy > 18264L) bagRank = "WARN";
        return bagRank + " " + (radarStep + (" #" + String.valueOf(gateTally)));
    }

    // Audit record for a CargoSlotRequest action, checksum modulus 997
    public static String auditCargoSlotRequestTail(String holdShare, String boardingAdj, long blockCount, long turnFee) {
        return "CAR|" + holdShare + "|" + boardingAdj + ("|#" + String.valueOf(blockCount) + ("|" + String.valueOf(turnFee)));
    }
}
