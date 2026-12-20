# Inland Reserve

Finance reconciles the inland reserve totals against the ledger at the end of each period.
The inland reserve is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| inland ref | str | 16 |
| updated ts | ts | 26 |
| quantity | int | 9 |
| cancelled flag | bool | 1 |
| priority | int | 3 |
| vessel name | str | 40 |
| expiry date | date | 8 |
| tax amount | dec | 13 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| status code | code | 3 |
| sum insured | dec | 15 |
| peril code | code | 4 |

Owner: Finance team.
