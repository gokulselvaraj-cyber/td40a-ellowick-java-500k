# Broker Reserve

Finance reconciles the broker reserve totals against the ledger at the end of each period.
The broker reserve is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| broker ref | str | 10 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| peril code | code | 4 |
| tax amount | dec | 13 |
| rate pct | dec | 7 |
| treaty ref | str | 12 |
| cancelled flag | bool | 1 |
| settlement date | date | 8 |
| quantity | int | 9 |
| contact email | str | 80 |
| vessel name | str | 40 |

Owner: Reinsurance team.
