# Fleet Claim

The fleet claim is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open fleet claim records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| fleet ref | str | 12 |
| line count | int | 5 |
| voyage ref | str | 16 |
| container count | int | 5 |
| reserve amount | dec | 15 |
| remarks | str | 120 |
| gross weight kg | dec | 11 |
| settlement date | date | 8 |

Owner: Claims team.
