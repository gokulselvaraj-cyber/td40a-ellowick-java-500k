# Marine Condition

Finance reconciles the marine condition totals against the ledger at the end of each period.
Every change to a marine condition is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| marine ref | str | 16 |
| quantity | int | 9 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| tax amount | dec | 13 |
| peril code | code | 4 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| country code | code | 2 |

Owner: Finance team.
