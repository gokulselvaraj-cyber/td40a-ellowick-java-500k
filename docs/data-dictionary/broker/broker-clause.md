# Broker Clause

Finance reconciles the broker clause totals against the ledger at the end of each period.
The broker clause is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| broker ref | str | 10 |
| priority | int | 3 |
| insured name | str | 60 |
| quantity | int | 9 |
| status code | code | 3 |
| voyage ref | str | 16 |
| country code | code | 2 |
| line count | int | 5 |
| treaty ref | str | 12 |
| cargo class | code | 4 |
| tax amount | dec | 13 |

Owner: Finance team.
