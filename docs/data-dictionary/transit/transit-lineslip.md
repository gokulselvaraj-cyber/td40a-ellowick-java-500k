# Transit Lineslip

The transit lineslip is created when the broker binds cover and is closed once the final settlement is posted.
The transit lineslip is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| transit ref | str | 12 |
| settlement date | date | 8 |
| effective date | date | 8 |
| rate pct | dec | 7 |
| cargo class | code | 4 |
| port of loading | str | 5 |
| currency code | code | 3 |
| priority | int | 3 |
| created ts | ts | 26 |

Owner: Operations team.
