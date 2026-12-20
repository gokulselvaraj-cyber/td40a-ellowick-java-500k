# Emea Offshore Commission

The emea offshore commission is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea offshore commission is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| offshore ref | str | 10 |
| voyage ref | str | 16 |
| net amount | dec | 15 |
| status code | code | 3 |
| approved flag | bool | 1 |
| line count | int | 5 |
| port of discharge | str | 5 |
| effective date | date | 8 |
| container count | int | 5 |
| priority | int | 3 |
| port of loading | str | 5 |
| treaty ref | str | 12 |

Owner: Reinsurance team.
