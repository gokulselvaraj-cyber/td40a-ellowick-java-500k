# Liability Allocation

Finance reconciles the liability allocation totals against the ledger at the end of each period.
The nightly batch picks up open liability allocation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| liability ref | str | 12 |
| updated ts | ts | 26 |
| broker ref | str | 14 |
| quantity | int | 9 |
| contact email | str | 80 |
| lien flag | bool | 1 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| container count | int | 5 |

Owner: Reinsurance team.
