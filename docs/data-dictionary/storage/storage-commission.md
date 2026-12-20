# Storage Commission

Every change to a storage commission is written to the audit table with the user id and a timestamp.
The storage commission is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| storage ref | str | 16 |
| created ts | ts | 26 |
| status code | code | 3 |
| quantity | int | 9 |
| vessel name | str | 40 |
| port of loading | str | 5 |
| gross amount | dec | 15 |
| broker ref | str | 14 |
| container count | int | 5 |

Owner: Operations team.
