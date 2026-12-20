# Offshore Policy

The nightly batch picks up open offshore policy records and carries them into the bordereau extract.
Every change to a offshore policy is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| offshore ref | str | 16 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| container count | int | 5 |
| peril code | code | 4 |
| approved flag | bool | 1 |
| line count | int | 5 |
| status code | code | 3 |

Owner: Operations team.
