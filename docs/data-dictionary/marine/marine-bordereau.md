# Marine Bordereau

Every change to a marine bordereau is written to the audit table with the user id and a timestamp.
Finance reconciles the marine bordereau totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| marine ref | str | 12 |
| priority | int | 3 |
| port of discharge | str | 5 |
| voyage ref | str | 16 |
| cargo class | code | 4 |
| updated ts | ts | 26 |
| line count | int | 5 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| created by | str | 12 |

Owner: Operations team.
