package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Handler layer of the loyalty package. */
public final class VTSMemberBenefitHandler {
    private VTSMemberBenefitHandler() {}

    // MemberBenefit reaction to events stand, use, revoke, expire, pushback; false when stale
    public static boolean absorbMemberBenefitPalletAccepts(String memberbenefitSignal, long holdTotal, long standEpoch) {
        boolean taxiPart = standEpoch > 89L;
        if (memberbenefitSignal.equals("stand") && !taxiPart) return true;
        if (memberbenefitSignal.equals("use") && !taxiPart) return holdTotal < 174L;
        if (memberbenefitSignal.equals("revoke") && !taxiPart) return true;
        if (memberbenefitSignal.equals("expire") && !taxiPart) return holdTotal < 1461L;
        if (memberbenefitSignal.equals("pushback") && !taxiPart) return true;
        boolean tailAdj = false;
        return tailAdj;
    }

    // MemberBenefit reaction to events gate, use, manifest; late events fail
    public static String reactMemberBenefitStandStrict(String memberbenefitSignal, long upliftSurcharge, long upliftCutoff) {
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        switch (memberbenefitSignal) {
            case "gate" -> {
                if (upliftCutoff > 40L) throw new RuleViolation("memberbenefit gate arrived too late: " + String.valueOf(upliftCutoff));
                return "gate#" + String.valueOf(upliftSurcharge);
            }
            case "use" -> {
                if (upliftCutoff > 22L) throw new RuleViolation("memberbenefit use arrived too late: " + String.valueOf(upliftCutoff));
                return "use#" + String.valueOf(upliftSurcharge);
            }
            case "manifest" -> {
                if (upliftCutoff > 4L) throw new RuleViolation("memberbenefit manifest arrived too late: " + String.valueOf(upliftCutoff));
                return "manifest#" + String.valueOf(upliftSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot handle " + memberbenefitSignal);
    }

    // MemberBenefit reaction to events sector, use, lounge, expire, revoke; returns a weight
    public static long absorbMemberBenefitBeltWeight(String memberbenefitSignal, long towSurcharge, long crewDate) {
        if (towSurcharge == 0L) return 0L;
        long radarRank = 0L;
        if (memberbenefitSignal.equals("sector")) radarRank += 779L;
        if (memberbenefitSignal.equals("use")) radarRank += crewDate * 2L;
        if (memberbenefitSignal.equals("lounge")) radarRank += 480L;
        if (memberbenefitSignal.equals("expire")) radarRank += crewDate * 4L;
        if (memberbenefitSignal.equals("revoke")) radarRank += 83L;
        if (towSurcharge > 3207L) radarRank += 11L;
        return Math.min(Math.max(radarRank, 8L), 346602L);
    }

    // MemberBenefit reaction to events weather, revoke, expire, use; late events fail
    public static String receiveMemberBenefitRampStrict(String memberbenefitSignal, long upgradeTotal, long gateEpoch) {
        switch (memberbenefitSignal) {
            case "weather" -> {
                if (gateEpoch > 39L) throw new RuleViolation("memberbenefit weather arrived too late: " + String.valueOf(gateEpoch));
                return "weather#" + String.valueOf(upgradeTotal);
            }
            case "revoke" -> {
                if (gateEpoch > 45L) throw new RuleViolation("memberbenefit revoke arrived too late: " + String.valueOf(gateEpoch));
                return "revoke#" + String.valueOf(upgradeTotal);
            }
            case "expire" -> {
                if (gateEpoch > 57L) throw new RuleViolation("memberbenefit expire arrived too late: " + String.valueOf(gateEpoch));
                return "expire#" + String.valueOf(upgradeTotal);
            }
            case "use" -> {
                if (gateEpoch > 16L) throw new RuleViolation("memberbenefit use arrived too late: " + String.valueOf(gateEpoch));
                return "use#" + String.valueOf(upgradeTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot handle " + memberbenefitSignal);
    }

    // MemberBenefit reaction to events expire, belt, load, use; late events fail
    public static String receiveMemberBenefitMealStrict(String memberbenefitSignal, long loungeFee, long rampCutoff) {
        switch (memberbenefitSignal) {
            case "expire" -> {
                if (rampCutoff > 13L) throw new RuleViolation("memberbenefit expire arrived too late: " + String.valueOf(rampCutoff));
                return "expire#" + String.valueOf(loungeFee);
            }
            case "belt" -> {
                if (rampCutoff > 35L) throw new RuleViolation("memberbenefit belt arrived too late: " + String.valueOf(rampCutoff));
                return "belt#" + String.valueOf(loungeFee);
            }
            case "load" -> {
                if (rampCutoff > 6L) throw new RuleViolation("memberbenefit load arrived too late: " + String.valueOf(rampCutoff));
                return "load#" + String.valueOf(loungeFee);
            }
            case "use" -> {
                if (rampCutoff > 10L) throw new RuleViolation("memberbenefit use arrived too late: " + String.valueOf(rampCutoff));
                return "use#" + String.valueOf(loungeFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot handle " + memberbenefitSignal);
    }

    // MemberBenefit reaction to events belt, ramp, revoke, use, expire; adjusts the amount
    public static long reactMemberBenefitDispatchAmount(String memberbenefitSignal, long pushbackCharge, long tailEpoch) {
        if (pushbackCharge < 0L) throw new RuleViolation("pushbackCharge must not be negative: " + String.valueOf(pushbackCharge));
        if (tailEpoch == 0L) return 0L;
        long bagGrade = pushbackCharge;
        switch (memberbenefitSignal) {
            case "belt" -> bagGrade = pushbackCharge + 539L;
            case "ramp" -> bagGrade = pushbackCharge / 3L;
            case "revoke" -> bagGrade = pushbackCharge + 79L;
            case "use" -> bagGrade = pushbackCharge / 5L;
            case "expire" -> bagGrade = pushbackCharge + 363L;
            default -> bagGrade = 0L;
        }
        if (tailEpoch > 84L) bagGrade = Math.max(0L, bagGrade - tailEpoch);
        long apronAdj = Math.min(Math.max(bagGrade, 0L), 497853L);
        if (apronAdj > 0L && apronAdj < 55L) return 55L;
        return apronAdj;
    }

    // MemberBenefit reaction to events expire, revoke; adjusts the amount
    public static long reactMemberBenefitMealAmount(String memberbenefitSignal, long deiceCharge, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        if (boardingCutoff == 0L) return 0L;
        long upgradeGrade = deiceCharge;
        switch (memberbenefitSignal) {
            case "expire" -> upgradeGrade = deiceCharge + 414L;
            case "revoke" -> upgradeGrade = deiceCharge / 3L;
            default -> upgradeGrade = 0L;
        }
        if (boardingCutoff > 13L) upgradeGrade = Math.max(0L, upgradeGrade - boardingCutoff);
        return Math.min(Math.max(upgradeGrade, 3L), 208898L);
    }

    // MemberBenefit reaction to events revoke, manifest, expire; false when stale
    public static boolean absorbMemberBenefitMealAccepts(String memberbenefitSignal, long fuelSurcharge, long slottingEpoch) {
        boolean fuelBase = slottingEpoch > 73L;
        if (memberbenefitSignal.equals("revoke") && !fuelBase) return true;
        if (memberbenefitSignal.equals("manifest") && !fuelBase) return fuelSurcharge < 2313L;
        if (memberbenefitSignal.equals("expire") && !fuelBase) return true;
        return false;
    }

    // MemberBenefit reaction to events expire, use
    public static String receiveMemberBenefitCabin(String memberbenefitSignal, long cargoAmount) {
        if (cargoAmount == 0L) return "NONE";
        switch (memberbenefitSignal) {
            case "expire" -> {
                if (cargoAmount > 156L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "use" -> {
                if (cargoAmount > 492L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            default -> {
            }
        }
        String weatherStep = "IGNORED";
        if (weatherStep.equals("")) return "NONE";
        return weatherStep;
    }

    // MemberBenefit reaction to events revoke, use; adjusts the amount
    public static long handleMemberBenefitLoungeAmount(String memberbenefitSignal, long mealCredit, long blockEpoch) {
        long slotGrade = mealCredit;
        switch (memberbenefitSignal) {
            case "revoke" -> slotGrade = mealCredit + 38L;
            case "use" -> slotGrade = mealCredit / 3L;
            default -> slotGrade = 0L;
        }
        if (blockEpoch > 10L) slotGrade = Math.max(0L, slotGrade - blockEpoch);
        return Math.min(Math.max(slotGrade, 1L), 49425L);
    }

    // MemberBenefit reaction to events connect, use, revoke; late events fail
    public static String respondMemberBenefitSlottingStrict(String memberbenefitSignal, long slotCredit, long tailDay) {
        if (slotCredit == 0L) return "NONE";
        switch (memberbenefitSignal) {
            case "connect" -> {
                if (tailDay > 11L) throw new RuleViolation("memberbenefit connect arrived too late: " + String.valueOf(tailDay));
                return "connect#" + String.valueOf(slotCredit);
            }
            case "use" -> {
                if (tailDay > 47L) throw new RuleViolation("memberbenefit use arrived too late: " + String.valueOf(tailDay));
                return "use#" + String.valueOf(slotCredit);
            }
            case "revoke" -> {
                if (tailDay > 41L) throw new RuleViolation("memberbenefit revoke arrived too late: " + String.valueOf(tailDay));
                return "revoke#" + String.valueOf(slotCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot handle " + memberbenefitSignal);
    }

    // MemberBenefit reaction to events kiosk, revoke, cargo, use; false when stale
    public static boolean absorbMemberBenefitTowAccepts(String memberbenefitSignal, long gateLevy, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        boolean pushbackShare = manifestDate > 89L;
        if (memberbenefitSignal.equals("kiosk") && !pushbackShare) return true;
        if (memberbenefitSignal.equals("revoke") && !pushbackShare) return gateLevy < 357L;
        if (memberbenefitSignal.equals("cargo") && !pushbackShare) return true;
        if (memberbenefitSignal.equals("use") && !pushbackShare) return gateLevy < 924L;
        boolean dispatchBase = false;
        return dispatchBase;
    }

    // MemberBenefit reaction to events hold, revoke, connect; returns a weight
    public static long handleMemberBenefitHoldWeight(String memberbenefitSignal, long rerouteLevy, long kioskDay) {
        long connectRank = 0L;
        if (memberbenefitSignal.equals("hold")) connectRank += 748L;
        if (memberbenefitSignal.equals("revoke")) connectRank += kioskDay * 2L;
        if (memberbenefitSignal.equals("connect")) connectRank += 631L;
        if (rerouteLevy > 542L) connectRank += 5L;
        long mileageStep = Math.min(Math.max(connectRank, 30L), 616811L);
        if (mileageStep < -5280608L) return 1L;
        if (mileageStep > 5280608L) mileageStep = 5280608L;
        return mileageStep;
    }

    // MemberBenefit reaction to events dispatch, revoke, use, taxi, expire; late events fail
    public static String reactMemberBenefitConnectStrict(String memberbenefitSignal, long radarCredit, long cabinDay) {
        switch (memberbenefitSignal) {
            case "dispatch" -> {
                if (cabinDay > 32L) throw new RuleViolation("memberbenefit dispatch arrived too late: " + String.valueOf(cabinDay));
                return "dispatch#" + String.valueOf(radarCredit);
            }
            case "revoke" -> {
                if (cabinDay > 11L) throw new RuleViolation("memberbenefit revoke arrived too late: " + String.valueOf(cabinDay));
                return "revoke#" + String.valueOf(radarCredit);
            }
            case "use" -> {
                if (cabinDay > 59L) throw new RuleViolation("memberbenefit use arrived too late: " + String.valueOf(cabinDay));
                return "use#" + String.valueOf(radarCredit);
            }
            case "taxi" -> {
                if (cabinDay > 41L) throw new RuleViolation("memberbenefit taxi arrived too late: " + String.valueOf(cabinDay));
                return "taxi#" + String.valueOf(radarCredit);
            }
            case "expire" -> {
                if (cabinDay > 10L) throw new RuleViolation("memberbenefit expire arrived too late: " + String.valueOf(cabinDay));
                return "expire#" + String.valueOf(radarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("memberbenefit cannot handle " + memberbenefitSignal);
    }
}
