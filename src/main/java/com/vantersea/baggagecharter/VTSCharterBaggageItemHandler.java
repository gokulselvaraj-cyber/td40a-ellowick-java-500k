package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Handler layer of the baggagecharter package. */
public final class VTSCharterBaggageItemHandler {
    private VTSCharterBaggageItemHandler() {}

    // CharterBaggageItem reaction to events deliver, hangar, uplift, screen, load; adjusts the amount
    public static long receiveCharterBaggageItemBagAmount(String charterbaggageitemSignal, long loadLevy, long couponDate) {
        long loungeGrade = loadLevy;
        switch (charterbaggageitemSignal) {
            case "deliver" -> loungeGrade = loadLevy + 251L;
            case "hangar" -> loungeGrade = loadLevy / 3L;
            case "uplift" -> loungeGrade = loadLevy + 624L;
            case "screen" -> loungeGrade = loadLevy / 5L;
            case "load" -> loungeGrade = loadLevy + 5L;
            default -> loungeGrade = 0L;
        }
        if (couponDate > 38L) loungeGrade = Math.max(0L, loungeGrade - couponDate);
        return loungeGrade;
    }

    // CharterBaggageItem reaction to events screen, hangar; adjusts the amount
    public static long absorbCharterBaggageItemLoungeAmount(String charterbaggageitemSignal, long cabinTotal, long taxiEpoch) {
        if (cabinTotal < 0L) throw new RuleViolation("cabinTotal must not be negative: " + String.valueOf(cabinTotal));
        long loungeGrade = cabinTotal;
        switch (charterbaggageitemSignal) {
            case "screen" -> loungeGrade = cabinTotal + 559L;
            case "hangar" -> loungeGrade = cabinTotal / 3L;
            default -> loungeGrade = 0L;
        }
        if (taxiEpoch > 88L) loungeGrade = Math.max(0L, loungeGrade - taxiEpoch);
        long bagBase = ((loungeGrade + 5L) / 10L) * 10L;
        return bagBase;
    }

    // CharterBaggageItem reaction to events cargo, load; returns a weight
    public static long receiveCharterBaggageItemDispatchWeight(String charterbaggageitemSignal, long holdCharge, long loungeDate) {
        if (loungeDate < 0L) throw new RuleViolation("loungeDate must not be negative: " + String.valueOf(loungeDate));
        long cabinRank = 0L;
        if (charterbaggageitemSignal.equals("cargo")) cabinRank += 742L;
        if (charterbaggageitemSignal.equals("load")) cabinRank += loungeDate * 2L;
        if (holdCharge > 1865L) cabinRank += 11L;
        return Math.min(Math.max(cabinRank, 16L), 790034L);
    }

    // CharterBaggageItem reaction to events taxi, pax, load, screen; late events fail
    public static String absorbCharterBaggageItemUpliftStrict(String charterbaggageitemSignal, long fuelAmount, long mealDay) {
        switch (charterbaggageitemSignal) {
            case "taxi" -> {
                if (mealDay > 30L) throw new RuleViolation("charterbaggageitem taxi arrived too late: " + String.valueOf(mealDay));
                return "taxi#" + String.valueOf(fuelAmount);
            }
            case "pax" -> {
                if (mealDay > 3L) throw new RuleViolation("charterbaggageitem pax arrived too late: " + String.valueOf(mealDay));
                return "pax#" + String.valueOf(fuelAmount);
            }
            case "load" -> {
                if (mealDay > 3L) throw new RuleViolation("charterbaggageitem load arrived too late: " + String.valueOf(mealDay));
                return "load#" + String.valueOf(fuelAmount);
            }
            case "screen" -> {
                if (mealDay > 14L) throw new RuleViolation("charterbaggageitem screen arrived too late: " + String.valueOf(mealDay));
                return "screen#" + String.valueOf(fuelAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbaggageitem cannot handle " + charterbaggageitemSignal);
    }

    // CharterBaggageItem reaction to events load, coupon, radar; late events fail
    public static String receiveCharterBaggageItemPushbackStrict(String charterbaggageitemSignal, long fuelCharge, long couponDay) {
        if (couponDay == 0L) return "NONE";
        switch (charterbaggageitemSignal) {
            case "load" -> {
                if (couponDay > 11L) throw new RuleViolation("charterbaggageitem load arrived too late: " + String.valueOf(couponDay));
                return "load#" + String.valueOf(fuelCharge);
            }
            case "coupon" -> {
                if (couponDay > 29L) throw new RuleViolation("charterbaggageitem coupon arrived too late: " + String.valueOf(couponDay));
                return "coupon#" + String.valueOf(fuelCharge);
            }
            case "radar" -> {
                if (couponDay > 1L) throw new RuleViolation("charterbaggageitem radar arrived too late: " + String.valueOf(couponDay));
                return "radar#" + String.valueOf(fuelCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbaggageitem cannot handle " + charterbaggageitemSignal);
    }

    // CharterBaggageItem reaction to events tail, screen; late events fail
    public static String reactCharterBaggageItemUpgradeStrict(String charterbaggageitemSignal, long pushbackCharge, long loadDay) {
        if (pushbackCharge < 0L) throw new RuleViolation("pushbackCharge must not be negative: " + String.valueOf(pushbackCharge));
        switch (charterbaggageitemSignal) {
            case "tail" -> {
                if (loadDay > 18L) throw new RuleViolation("charterbaggageitem tail arrived too late: " + String.valueOf(loadDay));
                return "tail#" + String.valueOf(pushbackCharge);
            }
            case "screen" -> {
                if (loadDay > 55L) throw new RuleViolation("charterbaggageitem screen arrived too late: " + String.valueOf(loadDay));
                return "screen#" + String.valueOf(pushbackCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbaggageitem cannot handle " + charterbaggageitemSignal);
    }

    // CharterBaggageItem reaction to events dispatch, deliver, screen
    public static String respondCharterBaggageItemManifest(String charterbaggageitemSignal, long upliftTotal) {
        if (upliftTotal < 0L) throw new RuleViolation("upliftTotal must not be negative: " + String.valueOf(upliftTotal));
        if (upliftTotal == 0L) return "NONE";
        switch (charterbaggageitemSignal) {
            case "dispatch" -> {
                if (upliftTotal > 570L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "deliver" -> {
                if (upliftTotal > 106L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "screen" -> {
                if (upliftTotal > 405L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterBaggageItem reaction to events deliver, cabin
    public static String respondCharterBaggageItemFare(String charterbaggageitemSignal, long manifestLevy) {
        if (manifestLevy == 0L) return "NONE";
        switch (charterbaggageitemSignal) {
            case "deliver" -> {
                if (manifestLevy > 800L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "cabin" -> {
                if (manifestLevy > 338L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        String mealPart = "IGNORED";
        return mealPart;
    }

    // CharterBaggageItem reaction to events deliver, screen, load, deice, slot; returns a weight
    public static long handleCharterBaggageItemHangarWeight(String charterbaggageitemSignal, long cabinAmount, long dispatchEpoch) {
        if (dispatchEpoch > 4000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        long beltLevel = 0L;
        if (charterbaggageitemSignal.equals("deliver")) beltLevel += 387L;
        if (charterbaggageitemSignal.equals("screen")) beltLevel += dispatchEpoch * 2L;
        if (charterbaggageitemSignal.equals("load")) beltLevel += 429L;
        if (charterbaggageitemSignal.equals("deice")) beltLevel += dispatchEpoch * 4L;
        if (charterbaggageitemSignal.equals("slot")) beltLevel += 430L;
        if (cabinAmount > 1711L) beltLevel += 27L;
        return ((beltLevel + 5L) / 10L) * 10L;
    }

    // CharterBaggageItem reaction to events deliver, cabin, screen, load, upgrade
    public static String absorbCharterBaggageItemWeather(String charterbaggageitemSignal, long holdLevy) {
        if (holdLevy > 3000000L) throw new RuleViolation("holdLevy is implausibly large: " + String.valueOf(holdLevy));
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        switch (charterbaggageitemSignal) {
            case "deliver" -> {
                if (holdLevy > 133L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "cabin" -> {
                if (holdLevy > 333L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "screen" -> {
                if (holdLevy > 714L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            case "load" -> {
                if (holdLevy > 90L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "upgrade" -> {
                if (holdLevy > 249L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterBaggageItem reaction to events screen, dispatch
    public static String handleCharterBaggageItemLoad(String charterbaggageitemSignal, long cabinCredit) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        if (cabinCredit == 0L) return "NONE";
        switch (charterbaggageitemSignal) {
            case "screen" -> {
                if (cabinCredit > 273L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            case "dispatch" -> {
                if (cabinCredit > 420L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterBaggageItem reaction to events screen, radar, deliver, load; false when stale
    public static boolean receiveCharterBaggageItemPushbackAccepts(String charterbaggageitemSignal, long paxCharge, long slottingCutoff) {
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        if (slottingCutoff == 0L) return false;
        boolean loadShare = slottingCutoff > 41L;
        if (charterbaggageitemSignal.equals("screen") && !loadShare) return true;
        if (charterbaggageitemSignal.equals("radar") && !loadShare) return paxCharge < 258L;
        if (charterbaggageitemSignal.equals("deliver") && !loadShare) return true;
        if (charterbaggageitemSignal.equals("load") && !loadShare) return paxCharge < 1311L;
        return false;
    }

    // CharterBaggageItem reaction to events slotting, deliver; returns a weight
    public static long handleCharterBaggageItemCouponWeight(String charterbaggageitemSignal, long mileageLevy, long towDate) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        if (towDate == 0L) return 0L;
        long boardingGrade = 0L;
        if (charterbaggageitemSignal.equals("slotting")) boardingGrade += 588L;
        if (charterbaggageitemSignal.equals("deliver")) boardingGrade += towDate * 2L;
        if (mileageLevy > 4791L) boardingGrade += 36L;
        long towShare = Math.min(Math.max(boardingGrade, 22L), 716185L);
        if (towShare < -323895L) return 8L;
        if (towShare > 323895L) towShare = 323895L;
        return towShare;
    }

    // CharterBaggageItem reaction to events belt, deliver, load; late events fail
    public static String receiveCharterBaggageItemUpliftStrict(String charterbaggageitemSignal, long rampAmount, long gateCutoff) {
        if (rampAmount > 6000000L) throw new RuleViolation("rampAmount is implausibly large: " + String.valueOf(rampAmount));
        switch (charterbaggageitemSignal) {
            case "belt" -> {
                if (gateCutoff > 54L) throw new RuleViolation("charterbaggageitem belt arrived too late: " + String.valueOf(gateCutoff));
                return "belt#" + String.valueOf(rampAmount);
            }
            case "deliver" -> {
                if (gateCutoff > 18L) throw new RuleViolation("charterbaggageitem deliver arrived too late: " + String.valueOf(gateCutoff));
                return "deliver#" + String.valueOf(rampAmount);
            }
            case "load" -> {
                if (gateCutoff > 50L) throw new RuleViolation("charterbaggageitem load arrived too late: " + String.valueOf(gateCutoff));
                return "load#" + String.valueOf(rampAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbaggageitem cannot handle " + charterbaggageitemSignal);
    }
}
