# Hull Coverage

The hull coverage is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the hull coverage totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| hull ref | str | 10 |
| created ts | ts | 26 |
| line count | int | 5 |
| country code | code | 2 |
| peril code | code | 4 |
| currency code | code | 3 |
| rate pct | dec | 7 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |
| settlement date | date | 8 |

Owner: Operations team.
