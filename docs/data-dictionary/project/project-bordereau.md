# Project Bordereau

The project bordereau is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a project bordereau is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| project ref | str | 12 |
| cancelled flag | bool | 1 |
| contact email | str | 80 |
| voyage ref | str | 16 |
| insured name | str | 60 |
| broker ref | str | 14 |
| remarks | str | 120 |
| deductible amount | dec | 15 |

Owner: Underwriting team.
