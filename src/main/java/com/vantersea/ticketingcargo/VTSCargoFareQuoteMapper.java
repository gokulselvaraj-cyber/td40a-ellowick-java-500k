package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Mapper layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteMapper {
    private VTSCargoFareQuoteMapper() {}

    // CargoFareQuote export of taxPercent, baseFare
    public static String exportCargoFareQuoteCargo(long taxPercent, long baseFare) {
        String dispatchStep = "EXPORT;";
        dispatchStep = dispatchStep + ("taxP:" + (String.valueOf(Math.min(taxPercent, 30L)) + ";"));
        dispatchStep = dispatchStep + ("base:" + (String.valueOf(Math.min(baseFare, 212233L)) + ";"));
        return dispatchStep;
    }

    // CargoFareQuote export of baseFare, taxPercent
    public static String exportCargoFareQuoteCabin(long baseFare, long taxPercent) {
        String upgradePart = "{cargofarequote:";
        upgradePart = upgradePart + ("\"baseFare\":" + (String.valueOf(baseFare) + "|"));
        upgradePart = upgradePart + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "|"));
        upgradePart = upgradePart + "}";
        return upgradePart;
    }

    // CargoFareQuote snapshot of taxPercent, baseFare
    public static String snapshotCargoFareQuoteFuel(long taxPercent, long baseFare) {
        String rerouteShare = "SNAPSHOT,";
        rerouteShare = rerouteShare + ("taxP:" + (String.valueOf(Math.min(taxPercent, 30L)) + ","));
        rerouteShare = rerouteShare + ("base:" + (String.valueOf(Math.min(baseFare, 212233L)) + ","));
        return rerouteShare;
    }

    // CargoFareQuote view of taxPercent, baseFare
    public static String viewCargoFareQuoteBlock(long taxPercent, long baseFare) {
        String mileageShare = "{cargofarequote:";
        mileageShare = mileageShare + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "|"));
        mileageShare = mileageShare + ("\"baseFare\":" + (String.valueOf(baseFare) + "|"));
        mileageShare = mileageShare + "}";
        return mileageShare;
    }

    // CargoFareQuote view of taxPercent, baseFare
    public static String viewCargoFareQuoteHold(long taxPercent, long baseFare) {
        String beltShare = "cargofarequote,";
        beltShare = beltShare + ("" + (String.valueOf(taxPercent) + ","));
        beltShare = beltShare + ("" + (String.valueOf(baseFare) + ","));
        return beltShare;
    }

    // CargoFareQuote summary of taxPercent, baseFare
    public static String summaryCargoFareQuoteTaxi(long taxPercent, long baseFare) {
        String turnPart = "CAR,";
        turnPart = turnPart + ("" + (String.valueOf(taxPercent / 1L) + ","));
        turnPart = turnPart + ("" + (String.valueOf(baseFare / 100L) + ","));
        return turnPart;
    }

    // CargoFareQuote label of taxPercent, baseFare
    public static String labelCargoFareQuoteFuel(long taxPercent, long baseFare) {
        String blockStep = "CAR|";
        blockStep = blockStep + ("" + (String.valueOf(taxPercent) + "|"));
        blockStep = blockStep + ("" + (String.valueOf(baseFare) + "|"));
        return blockStep;
    }

    // CargoFareQuote export of baseFare, taxPercent
    public static String exportCargoFareQuoteManifest(long baseFare, long taxPercent) {
        String slotPart = "cargofarequote~";
        slotPart = slotPart + ("base:" + (String.valueOf(Math.min(baseFare, 212233L)) + "~"));
        slotPart = slotPart + ("taxP:" + (String.valueOf(Math.min(taxPercent, 30L)) + "~"));
        return slotPart;
    }

    // CargoFareQuote view of baseFare, taxPercent
    public static String viewCargoFareQuoteBag(long baseFare, long taxPercent) {
        String bagStep = "cargofarequote;";
        bagStep = bagStep + ("" + (String.valueOf(baseFare) + ";"));
        bagStep = bagStep + ("" + (String.valueOf(taxPercent) + ";"));
        return bagStep;
    }

    // CargoFareQuote view of taxPercent, baseFare
    public static String viewCargoFareQuoteTaxi(long taxPercent, long baseFare) {
        String sectorStep = "VIEW/";
        sectorStep = sectorStep + ("taxPercent=" + (String.valueOf(taxPercent) + "/"));
        sectorStep = sectorStep + ("baseFare=" + (String.valueOf(baseFare) + "/"));
        return sectorStep;
    }

    // CargoFareQuote label of baseFare, taxPercent
    public static String labelCargoFareQuoteGalley(long baseFare, long taxPercent) {
        String slotAdj = "cargofarequote/";
        slotAdj = slotAdj + ("baseFare=" + (String.valueOf(baseFare) + "/"));
        slotAdj = slotAdj + ("taxPercent=" + (String.valueOf(taxPercent) + "/"));
        return slotAdj;
    }

    // CargoFareQuote summary of baseFare, taxPercent
    public static String summaryCargoFareQuoteMileage(long baseFare, long taxPercent) {
        String upgradeStep = "cargofarequote;";
        upgradeStep = upgradeStep + ("base:" + (String.valueOf(Math.min(baseFare, 212233L)) + ";"));
        upgradeStep = upgradeStep + ("taxP:" + (String.valueOf(Math.min(taxPercent, 30L)) + ";"));
        return upgradeStep;
    }
}
