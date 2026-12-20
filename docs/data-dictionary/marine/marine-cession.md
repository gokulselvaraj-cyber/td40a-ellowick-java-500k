# Marine Cession

Finance reconciles the marine cession totals against the ledger at the end of each period.
Every change to a marine cession is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| marine ref | str | 10 |
| line count | int | 5 |
| created by | str | 12 |
| container count | int | 5 |
| rate pct | dec | 7 |
| contact email | str | 80 |
| port of discharge | str | 5 |
| remarks | str | 120 |
| peril code | code | 4 |

Owner: Finance team.
