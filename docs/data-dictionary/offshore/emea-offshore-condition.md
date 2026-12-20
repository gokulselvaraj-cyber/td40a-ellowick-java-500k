# Emea Offshore Condition

The emea offshore condition is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea offshore condition records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| offshore ref | str | 16 |
| created ts | ts | 26 |
| contact email | str | 80 |
| lien flag | bool | 1 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| voyage ref | str | 16 |
| gross weight kg | dec | 11 |
| peril code | code | 4 |

Owner: Operations team.
