# Fleet Slip

The fleet slip is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the fleet slip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| fleet ref | str | 16 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| line count | int | 5 |
| container count | int | 5 |
| contact email | str | 80 |
| cargo class | code | 4 |
| effective date | date | 8 |
| surveyor ref | str | 12 |

Owner: Claims team.
