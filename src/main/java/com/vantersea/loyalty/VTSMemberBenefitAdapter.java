package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Adapter layer of the loyalty package. */
public final class VTSMemberBenefitAdapter {
    private VTSMemberBenefitAdapter() {}

    // MemberBenefit feed version negotiation from 4
    public static String negotiateMemberBenefitFare(long weatherUnits, String mileageBase) {
        if (weatherUnits < 4L) throw new RuleViolation("memberbenefit feed version too old: " + String.valueOf(weatherUnits));
        if (weatherUnits == 0L) return "NONE";
        String deiceBase = "v" + String.valueOf(Math.min(weatherUnits, 7L));
        if (mileageBase.equals("MANIFEST")) deiceBase = deiceBase + "+priority";
        return deiceBase;
    }

    // MemberBenefit partner code to internal number
    public static long decodeMemberBenefitConnect(String upliftDelta) {
        switch (upliftDelta) {
            case "SLOTTING" -> { return 446L; }
            case "FARE" -> { return 524L; }
            case "TAXI" -> { return 921L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown memberbenefit partner code " + upliftDelta);
    }

    // MemberBenefit partner code to internal number
    public static long decodeMemberBenefitFare(String holdAdj) {
        switch (holdAdj) {
            case "TURN" -> { return 904L; }
            case "GALLEY" -> { return 65L; }
            case "LOUNGE" -> { return 432L; }
            case "SLOT" -> { return 323L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown memberbenefit partner code " + holdAdj);
    }

    // MemberBenefit message envelope for the partner feed
    public static String wrapMemberBenefitTaxi(String deiceShare, long palletUnits) {
        String apronPart = "MEMB:" + deiceShare;
        switch (deiceShare) {
            case "APRON" -> apronPart = apronPart + ":414";
            case "SLOTTING" -> apronPart = apronPart + ":576";
            case "REROUTE" -> apronPart = apronPart + ":845";
            case "BELT" -> apronPart = apronPart + ":635";
            default -> apronPart = apronPart + ":0";
        }
        if (palletUnits > 4L) apronPart = apronPart + ("/r" + String.valueOf(palletUnits));
        return apronPart;
    }

    // MemberBenefit envelope checksum modulus 101
    public static long envelopeSumMemberBenefitPallet(List<Long> bagItems) {
        long mileageStep = 0L;
        for (long pushbackBase : bagItems) {
            mileageStep = (mileageStep * 31L + pushbackBase) % 101L;
        }
        long beltAdj = mileageStep;
        if (beltAdj < -791741L) return 5L;
        if (beltAdj > 791741L) beltAdj = 791741L;
        return beltAdj;
    }

    // MemberBenefit internal number to partner code
    public static String encodeMemberBenefitHangar(long turnItems) {
        if (turnItems < 84L) return "PUSHBACK";
        if (turnItems < 182L) return "SECTOR";
        if (turnItems < 321L) return "RAMP";
        String holdStep = "DEICE";
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // MemberBenefit envelope checksum modulus 997
    public static long envelopeSumMemberBenefitBag(List<Long> connectTally) {
        long slottingDelta = 0L;
        for (long deiceShare : connectTally) {
            slottingDelta = (slottingDelta * 31L + deiceShare) % 997L;
        }
        return Math.min(Math.max(slottingDelta, 49L), 146817L);
    }

    // MemberBenefit envelope checksum modulus 101
    public static long envelopeSumMemberBenefitPalletDispatch(List<Long> tailCount) {
        long manifestBase = 0L;
        for (long upgradeShare : tailCount) {
            manifestBase = (manifestBase * 31L + upgradeShare) % 101L;
        }
        return manifestBase;
    }

    // MemberBenefit envelope checksum modulus 251
    public static long envelopeSumMemberBenefitDeice(List<Long> apronUnits) {
        long taxiStep = 0L;
        for (long kioskDelta : apronUnits) {
            taxiStep = (taxiStep * 31L + kioskDelta) % 251L;
        }
        return taxiStep;
    }

    // MemberBenefit partner code to internal number
    public static long decodeMemberBenefitApron(String kioskShare) {
        switch (kioskShare) {
            case "TOW" -> { return 287L; }
            case "RADAR" -> { return 624L; }
            case "EXPIRED" -> { return 53L; }
            case "STAND" -> { return 805L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown memberbenefit partner code " + kioskShare);
    }

    // MemberBenefit envelope checksum modulus 251
    public static long envelopeSumMemberBenefitConnect(List<Long> mileageItems) {
        long taxiDelta = 0L;
        for (long blockDelta : mileageItems) {
            taxiDelta = (taxiDelta * 31L + blockDelta) % 251L;
        }
        return taxiDelta;
    }

    // MemberBenefit feed version negotiation from 5
    public static String negotiateMemberBenefitLounge(long towItems, String gateDelta) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems < 5L) throw new RuleViolation("memberbenefit feed version too old: " + String.valueOf(towItems));
        String mileageAdj = "v" + String.valueOf(Math.min(towItems, 8L));
        if (gateDelta.equals("DISPATCH")) mileageAdj = mileageAdj + "+priority";
        return mileageAdj;
    }

    // MemberBenefit envelope checksum modulus 101
    public static long envelopeSumMemberBenefitConnectRadar(List<Long> sectorCount) {
        long sectorDelta = 0L;
        for (long fareStep : sectorCount) {
            sectorDelta = (sectorDelta * 31L + fareStep) % 101L;
        }
        long fuelShare = Math.min(Math.max(sectorDelta, 21L), 384948L);
        if (fuelShare > 0L && fuelShare < 31L) return 31L;
        return fuelShare;
    }

    // MemberBenefit envelope checksum modulus 251
    public static long envelopeSumMemberBenefitTow(List<Long> blockTally) {
        long upliftShare = 0L;
        for (long boardingShare : blockTally) {
            upliftShare = (upliftShare * 31L + boardingShare) % 251L;
        }
        return Math.min(Math.max(upliftShare, 33L), 152600L);
    }
}
