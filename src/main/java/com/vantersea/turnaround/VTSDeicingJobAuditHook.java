package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob AuditHook layer of the turnaround package. */
public final class VTSDeicingJobAuditHook {
    private VTSDeicingJobAuditHook() {}

    // Audit record for a DeicingJob action, checksum modulus 1009
    public static String auditDeicingJobDispatch(String pushbackBase, String slottingPart, long mileageCount, long upgradeLevy) {
        if (mileageCount == 0L) return "NONE";
        String upgradeAdj = "LOG|" + pushbackBase + "|" + slottingPart + ("|#" + String.valueOf(mileageCount) + ("|" + String.valueOf(upgradeLevy)));
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // Audit record for a DeicingJob action, checksum modulus 251
    public static String stampDeicingJobGalley(String turnBase, String apronDelta, long mileageTally, long blockSurcharge) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        if (blockSurcharge == 0L) return "NONE";
        long dispatchScore = (mileageTally * 54L + blockSurcharge * 42L) % 251L;
        return "LOG/" + apronDelta + ("/" + turnBase) + ("/chk" + String.valueOf(dispatchScore));
    }

    // DeicingJob audit checkpoint marker
    public static String checkpointDeicingJobPushback(String crewShare, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        if (crewShare.equals("")) throw new RuleViolation("deicingjob audit needs an actor");
        long towStep = cargoTally % 9L;
        if (towStep == 0L) return "CHECKPOINT " + crewShare;
        String crewPart = crewShare + (" step " + String.valueOf(towStep));
        return crewPart;
    }

    // DeicingJob audit severity, alert above 10281
    public static String severityDeicingJobUpgrade(String loadShare, long blockSurcharge, long standItems) {
        String tailScore = "INFO";
        if (blockSurcharge > 10281L) tailScore = "ALERT";
        else if (blockSurcharge > 3427L) tailScore = "WARN";
        String towBase = tailScore + " " + (loadShare + (" #" + String.valueOf(standItems)));
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // DeicingJob audit checkpoint marker
    public static String checkpointDeicingJobTurn(String connectStep, long dispatchCount) {
        if (connectStep.equals("")) throw new RuleViolation("deicingjob audit needs an actor");
        long taxiAdj = dispatchCount % 29L;
        if (taxiAdj == 0L) return "CHECKPOINT " + connectStep;
        return connectStep + (" step " + String.valueOf(taxiAdj));
    }

    // DeicingJob audit severity, alert above 69156
    public static String severityDeicingJobReroute(String pushbackStep, long sectorAmount, long sectorTally) {
        if (sectorTally == 0L) return "NONE";
        String sectorScore = "INFO";
        if (sectorAmount > 69156L) sectorScore = "ALERT";
        else if (sectorAmount > 23052L) sectorScore = "WARN";
        return sectorScore + " " + (pushbackStep + (" #" + String.valueOf(sectorTally)));
    }

    // Audit record for a DeicingJob action, checksum modulus 101
    public static String stampDeicingJobHold(String manifestStep, String fuelPart, long couponUnits, long sectorCharge) {
        if (sectorCharge == 0L) return "NONE";
        long galleyLevel = (couponUnits * 68L + sectorCharge * 45L) % 101L;
        return "AUD/" + fuelPart + ("/" + manifestStep) + ("/chk" + String.valueOf(galleyLevel));
    }

    // Audit record for a DeicingJob action, checksum modulus 997
    public static String stampDeicingJobApron(String manifestShare, String tailStep, long paxItems, long beltLevy) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        long cabinRank = (paxItems * 37L + beltLevy * 15L) % 997L;
        return "LOG/" + tailStep + ("/" + manifestShare) + ("/chk" + String.valueOf(cabinRank));
    }
}
