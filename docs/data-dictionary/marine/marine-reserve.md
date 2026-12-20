# Marine Reserve

Every change to a marine reserve is written to the audit table with the user id and a timestamp.
Finance reconciles the marine reserve totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| marine ref | str | 16 |
| vessel name | str | 40 |
| status code | code | 3 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| cancelled flag | bool | 1 |
| rate pct | dec | 7 |
| lien flag | bool | 1 |

Owner: Finance team.
