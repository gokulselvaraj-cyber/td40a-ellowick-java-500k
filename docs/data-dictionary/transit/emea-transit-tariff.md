# Emea Transit Tariff

The nightly batch picks up open emea transit tariff records and carries them into the bordereau extract.
Finance reconciles the emea transit tariff totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| transit ref | str | 10 |
| gross amount | dec | 15 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| tax amount | dec | 13 |
| expiry date | date | 8 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| broker ref | str | 14 |
| created by | str | 12 |
| line count | int | 5 |

Owner: Underwriting team.
