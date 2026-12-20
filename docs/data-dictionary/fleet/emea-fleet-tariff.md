# Emea Fleet Tariff

The nightly batch picks up open emea fleet tariff records and carries them into the bordereau extract.
Finance reconciles the emea fleet tariff totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| fleet ref | str | 16 |
| net amount | dec | 15 |
| reserve amount | dec | 15 |
| status code | code | 3 |
| expiry date | date | 8 |
| broker ref | str | 14 |
| port of loading | str | 5 |
| vessel name | str | 40 |
| rate pct | dec | 7 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |

Owner: Reinsurance team.
