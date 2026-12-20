# Cargo Inspection

Every change to a cargo inspection is written to the audit table with the user id and a timestamp.
The cargo inspection is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| cargo ref | str | 12 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| vessel name | str | 40 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| status code | code | 3 |
| port of loading | str | 5 |
| quantity | int | 9 |
| container count | int | 5 |

Owner: Operations team.
