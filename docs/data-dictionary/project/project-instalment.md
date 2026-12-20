# Project Instalment

Every change to a project instalment is written to the audit table with the user id and a timestamp.
The project instalment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| project ref | str | 16 |
| expiry date | date | 8 |
| treaty ref | str | 12 |
| country code | code | 2 |
| surveyor ref | str | 12 |
| port of discharge | str | 5 |
| created by | str | 12 |
| settlement date | date | 8 |

Owner: Underwriting team.
