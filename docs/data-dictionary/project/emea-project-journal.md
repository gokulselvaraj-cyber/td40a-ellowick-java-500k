# Emea Project Journal

Finance reconciles the emea project journal totals against the ledger at the end of each period.
The emea project journal is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| project ref | str | 16 |
| cargo class | code | 4 |
| priority | int | 3 |
| country code | code | 2 |
| rate pct | dec | 7 |
| created by | str | 12 |
| lien flag | bool | 1 |
| currency code | code | 3 |
| deductible amount | dec | 15 |

Owner: Finance team.
