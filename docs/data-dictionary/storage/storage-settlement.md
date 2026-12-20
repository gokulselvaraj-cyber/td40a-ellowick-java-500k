# Storage Settlement

Finance reconciles the storage settlement totals against the ledger at the end of each period.
The storage settlement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| storage ref | str | 16 |
| country code | code | 2 |
| line count | int | 5 |
| insured name | str | 60 |
| vessel name | str | 40 |
| container count | int | 5 |
| tax amount | dec | 13 |
| sum insured | dec | 15 |
| cargo class | code | 4 |
| quantity | int | 9 |
| port of loading | str | 5 |
| deductible amount | dec | 15 |
| treaty ref | str | 12 |

Owner: Operations team.
