# Emea Hull Reserve

Finance reconciles the emea hull reserve totals against the ledger at the end of each period.
Every change to a emea hull reserve is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| hull ref | str | 16 |
| gross amount | dec | 15 |
| vessel name | str | 40 |
| cancelled flag | bool | 1 |
| voyage ref | str | 16 |
| port of loading | str | 5 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| net amount | dec | 15 |

Owner: Claims team.
