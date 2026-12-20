# Project Exposure

The nightly batch picks up open project exposure records and carries them into the bordereau extract.
Every change to a project exposure is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| project ref | str | 16 |
| gross weight kg | dec | 11 |
| currency code | code | 3 |
| broker ref | str | 14 |
| status code | code | 3 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| vessel name | str | 40 |

Owner: Operations team.
