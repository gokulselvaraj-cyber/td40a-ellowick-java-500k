# Emea Fleet Allocation

The nightly batch picks up open emea fleet allocation records and carries them into the bordereau extract.
The emea fleet allocation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| fleet ref | str | 12 |
| created by | str | 12 |
| cargo class | code | 4 |
| voyage ref | str | 16 |
| updated ts | ts | 26 |
| priority | int | 3 |
| broker ref | str | 14 |
| created ts | ts | 26 |

Owner: Reinsurance team.
