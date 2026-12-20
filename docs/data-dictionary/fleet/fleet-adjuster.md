# Fleet Adjuster

Every change to a fleet adjuster is written to the audit table with the user id and a timestamp.
The fleet adjuster is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| fleet ref | str | 10 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| contact email | str | 80 |
| created ts | ts | 26 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |

Owner: Underwriting team.
