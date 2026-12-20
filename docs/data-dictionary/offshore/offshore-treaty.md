# Offshore Treaty

The offshore treaty is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the offshore treaty totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| offshore ref | str | 10 |
| created ts | ts | 26 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| created by | str | 12 |
| quantity | int | 9 |
| country code | code | 2 |
| voyage ref | str | 16 |

Owner: Finance team.
