# Project Vessel

Every change to a project vessel is written to the audit table with the user id and a timestamp.
Every change to a project vessel is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| project ref | str | 12 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| port of loading | str | 5 |
| quantity | int | 9 |
| country code | code | 2 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| broker ref | str | 14 |
| settlement date | date | 8 |
| created by | str | 12 |
| port of discharge | str | 5 |

Owner: Operations team.
