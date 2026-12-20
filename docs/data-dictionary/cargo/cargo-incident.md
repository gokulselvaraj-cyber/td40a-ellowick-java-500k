# Cargo Incident

The cargo incident is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a cargo incident is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| cargo ref | str | 16 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| contact email | str | 80 |
| insured name | str | 60 |
| broker ref | str | 14 |
| treaty ref | str | 12 |
| created by | str | 12 |

Owner: Claims team.
