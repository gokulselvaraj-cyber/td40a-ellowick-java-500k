# Transit Statement

Every change to a transit statement is written to the audit table with the user id and a timestamp.
The transit statement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| transit ref | str | 10 |
| port of discharge | str | 5 |
| country code | code | 2 |
| broker ref | str | 14 |
| cancelled flag | bool | 1 |
| peril code | code | 4 |
| vessel name | str | 40 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| container count | int | 5 |
| status code | code | 3 |

Owner: Finance team.
