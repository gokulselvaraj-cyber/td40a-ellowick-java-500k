# Emea Cargo Inspection

Every change to a emea cargo inspection is written to the audit table with the user id and a timestamp.
Every change to a emea cargo inspection is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| cargo ref | str | 16 |
| approved flag | bool | 1 |
| currency code | code | 3 |
| port of loading | str | 5 |
| port of discharge | str | 5 |
| cancelled flag | bool | 1 |
| treaty ref | str | 12 |
| quantity | int | 9 |
| priority | int | 3 |
| tax amount | dec | 13 |
| cargo class | code | 4 |
| surveyor ref | str | 12 |

Owner: Operations team.
