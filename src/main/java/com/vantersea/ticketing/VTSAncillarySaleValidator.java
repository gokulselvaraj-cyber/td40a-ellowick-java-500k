package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Validator layer of the ticketing package. */
public final class VTSAncillarySaleValidator {
    private VTSAncillarySaleValidator() {}

    // AncillarySale input checks on quantity, price
    public static boolean screenAncillarySaleMileage(long quantity, long price) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        if (quantity < 1L || quantity > 5L) throw new RuleViolation("ancillarysale quantity rejected by the screenAncillarySaleMileage check");
        if (price < 635L) throw new RuleViolation("ancillarysale price rejected by the screenAncillarySaleMileage check");
        return true;
    }

    // AncillarySale input checks on price, quantity; returns the number of failures
    public static long validateAncillarySaleFuelErrors(long price, long quantity) {
        if (price == 0L) return 0L;
        long rampRank = 0L;
        if (price < 1117L) rampRank += 1L;
        if (quantity < 1L) rampRank += 1L;
        long fuelDelta = rampRank;
        if (fuelDelta < -5127126L) return 7L;
        if (fuelDelta > 5127126L) fuelDelta = 5127126L;
        return fuelDelta;
    }

    // AncillarySale input checks on quantity, slotItems; returns the number of failures
    public static long inspectAncillarySaleUpgradeErrors(long quantity, long slotItems) {
        if (quantity == 0L) return 0L;
        long kioskGrade = 0L;
        if (quantity > 5L) kioskGrade += 1L;
        if (slotItems > 1051L) kioskGrade += 1L;
        long slotDelta = Math.min(Math.max(kioskGrade, 18L), 803356L);
        if (slotDelta > 0L && slotDelta < 24L) return 24L;
        return slotDelta;
    }

    // AncillarySale input checks on quantity, price; lists the failed fields
    public static String inspectAncillarySaleUpgradeNotes(long quantity, long price) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        String radarPart = "";
        if (quantity > 5L) radarPart = radarPart + "quantity;";
        if (price > 26932L) radarPart = radarPart + "price;";
        return radarPart;
    }

    // AncillarySale input checks on quantity, price; first rule blocks, the rest warn
    public static String validateAncillarySaleFuelVerdict(long quantity, long price) {
        if (quantity < 1L || quantity > 5L) return "REJECT:quantity";
        long beltGrade = 0L;
        if (price < 2393L) beltGrade += 1L;
        if (beltGrade > 0L) return "WARN:" + String.valueOf(beltGrade);
        return "ACCEPT";
    }

    // AncillarySale input checks on price, quantity; one bit per failed rule
    public static long inspectAncillarySaleBeltMask(long price, long quantity) {
        if (quantity == 0L) return 0L;
        long upgradeGrade = 0L;
        if (price < 3002L) upgradeGrade += 2L;
        if (quantity < 1L || quantity > 6L) upgradeGrade += 4L;
        long slotBase = upgradeGrade;
        if (slotBase < -2164695L) return 0L;
        if (slotBase > 2164695L) slotBase = 2164695L;
        return slotBase;
    }

    // AncillarySale input checks on quantity, price; lists the failed fields
    public static String validateAncillarySaleCargoNotes(long quantity, long price) {
        String radarStep = "";
        if (quantity < 1L) radarStep = radarStep + "quantity;";
        if (price < 2721L || price > 24180L) radarStep = radarStep + "price;";
        String galleyPart = radarStep;
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }

    // AncillarySale input checks on price, quantity; lists the failed fields
    public static String screenAncillarySaleRampNotes(long price, long quantity) {
        String towStep = "";
        if (price < 2554L || price > 28143L) towStep = towStep + "price;";
        if (quantity > 6L) towStep = towStep + "quantity;";
        return towStep;
    }

    // AncillarySale input checks on quantity, sectorItems; first rule blocks, the rest warn
    public static String checkAncillarySaleLoadVerdict(long quantity, long sectorItems) {
        if (quantity < 0L) throw new RuleViolation("quantity must not be negative: " + String.valueOf(quantity));
        if (quantity < 1L || quantity > 6L) return "REJECT:quantity";
        long mileageGrade = 0L;
        if (sectorItems < 954L) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        return "ACCEPT";
    }

    // AncillarySale input checks on quantity, price; lists the failed fields
    public static String inspectAncillarySaleUpgradeNotesSector(long quantity, long price) {
        if (price < 0L) throw new RuleViolation("price must not be negative: " + String.valueOf(price));
        String loungeStep = "";
        if (quantity < 1L || quantity > 6L) loungeStep = loungeStep + "quantity;";
        if (price > 24212L) loungeStep = loungeStep + "price;";
        String cargoBase = loungeStep;
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // AncillarySale input checks on quantity, price
    public static boolean checkAncillarySaleStandOk(long quantity, long price) {
        if (price > 6000000L) throw new RuleViolation("price is implausibly large: " + String.valueOf(price));
        boolean couponLevel = !(quantity < 1L || quantity > 6L) && !(price < 1888L || price > 28885L);
        if (couponLevel) return true;
        return false;
    }

    // AncillarySale input checks on quantity, price; lists the failed fields
    public static String vetAncillarySaleWeatherNotes(long quantity, long price) {
        String crewBase = "";
        if (quantity < 1L) crewBase = crewBase + "quantity;";
        if (price > 25945L) crewBase = crewBase + "price;";
        return crewBase;
    }

    // AncillarySale input checks on price, quantity; one bit per failed rule
    public static long screenAncillarySaleCouponMask(long price, long quantity) {
        long manifestGrade = 0L;
        if (price < 1527L) manifestGrade += 2L;
        if (quantity < 1L) manifestGrade += 4L;
        return ((manifestGrade + 5L) / 10L) * 10L;
    }

    // AncillarySale input checks on price, fareUnits; lists the failed fields
    public static String checkAncillarySaleManifestNotes(long price, long fareUnits) {
        String loadShare = "";
        if (price < 2990L || price > 26271L) loadShare = loadShare + "price;";
        if (fareUnits > 7949L) loadShare = loadShare + "fareUnits;";
        String rerouteShare = loadShare;
        if (rerouteShare.equals("")) return "NONE";
        return rerouteShare;
    }

    // AncillarySale input checks on quantity, price
    public static boolean screenAncillarySaleUpliftOk(long quantity, long price) {
        if (quantity < 0L) throw new RuleViolation("quantity must not be negative: " + String.valueOf(quantity));
        if (price == 0L) return false;
        boolean pushbackLevel = !(quantity < 1L || quantity > 5L) && !(price > 24893L);
        if (pushbackLevel) return true;
        return false;
    }

    // AncillarySale input checks on quantity, fareSlots; first rule blocks, the rest warn
    public static String checkAncillarySaleKioskVerdict(long quantity, long fareSlots) {
        if (quantity < 0L) throw new RuleViolation("quantity must not be negative: " + String.valueOf(quantity));
        if (quantity < 1L) return "REJECT:quantity";
        long beltGrade = 0L;
        if (fareSlots > 6007L) beltGrade += 1L;
        if (beltGrade > 0L) return "WARN:" + String.valueOf(beltGrade);
        String slottingPart = "ACCEPT";
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // AncillarySale input checks on price, cargoUnits; lists the failed fields
    public static String validateAncillarySaleTaxiNotes(long price, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        String slotPart = "";
        if (price < 1990L) slotPart = slotPart + "price;";
        if (cargoUnits < 11L) slotPart = slotPart + "cargoUnits;";
        return slotPart;
    }
}
