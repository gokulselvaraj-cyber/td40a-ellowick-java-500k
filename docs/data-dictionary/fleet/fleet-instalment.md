# Fleet Instalment

The fleet instalment is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a fleet instalment is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| fleet ref | str | 16 |
| cancelled flag | bool | 1 |
| reserve amount | dec | 15 |
| updated ts | ts | 26 |
| vessel name | str | 40 |
| container count | int | 5 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| quantity | int | 9 |

Owner: Underwriting team.
