# Fleet Reserve

The fleet reserve is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a fleet reserve is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| fleet ref | str | 16 |
| created by | str | 12 |
| cancelled flag | bool | 1 |
| vessel name | str | 40 |
| remarks | str | 120 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| lien flag | bool | 1 |
| updated ts | ts | 26 |

Owner: Finance team.
