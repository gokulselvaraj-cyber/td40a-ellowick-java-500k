# Inland Premium

The inland premium is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the inland premium totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| inland ref | str | 16 |
| deductible amount | dec | 15 |
| broker ref | str | 14 |
| effective date | date | 8 |
| currency code | code | 3 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |
| updated ts | ts | 26 |

Owner: Finance team.
