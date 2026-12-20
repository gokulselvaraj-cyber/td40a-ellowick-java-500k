# Emea Hull Rate

The nightly batch picks up open emea hull rate records and carries them into the bordereau extract.
The emea hull rate is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| hull ref | str | 12 |
| port of discharge | str | 5 |
| expiry date | date | 8 |
| cargo class | code | 4 |
| contact email | str | 80 |
| vessel name | str | 40 |
| broker ref | str | 14 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| created by | str | 12 |

Owner: Operations team.
