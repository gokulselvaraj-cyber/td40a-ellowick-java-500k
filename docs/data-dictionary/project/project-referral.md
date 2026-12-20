# Project Referral

The project referral is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open project referral records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| project ref | str | 16 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |
| port of loading | str | 5 |
| created by | str | 12 |
| lien flag | bool | 1 |
| broker ref | str | 14 |
| created ts | ts | 26 |

Owner: Operations team.
