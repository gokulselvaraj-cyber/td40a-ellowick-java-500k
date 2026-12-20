# Project Statement

The nightly batch picks up open project statement records and carries them into the bordereau extract.
Every change to a project statement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| project ref | str | 12 |
| line count | int | 5 |
| port of loading | str | 5 |
| container count | int | 5 |
| status code | code | 3 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| vessel name | str | 40 |

Owner: Operations team.
