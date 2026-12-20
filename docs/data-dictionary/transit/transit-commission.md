# Transit Commission

The transit commission is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open transit commission records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| transit ref | str | 10 |
| gross weight kg | dec | 11 |
| surveyor ref | str | 12 |
| cancelled flag | bool | 1 |
| created by | str | 12 |
| updated ts | ts | 26 |
| rate pct | dec | 7 |
| lien flag | bool | 1 |
| port of loading | str | 5 |

Owner: Operations team.
