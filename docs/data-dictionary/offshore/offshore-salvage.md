# Offshore Salvage

Finance reconciles the offshore salvage totals against the ledger at the end of each period.
The offshore salvage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| offshore ref | str | 16 |
| quantity | int | 9 |
| gross weight kg | dec | 11 |
| peril code | code | 4 |
| voyage ref | str | 16 |
| insured name | str | 60 |
| country code | code | 2 |
| net amount | dec | 15 |
| remarks | str | 120 |
| tax amount | dec | 13 |
| priority | int | 3 |

Owner: Operations team.
