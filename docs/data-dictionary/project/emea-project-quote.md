# Emea Project Quote

The emea project quote is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea project quote totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| project ref | str | 16 |
| created by | str | 12 |
| priority | int | 3 |
| currency code | code | 3 |
| cargo class | code | 4 |
| sum insured | dec | 15 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| reserve amount | dec | 15 |
| tax amount | dec | 13 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |

Owner: Finance team.
