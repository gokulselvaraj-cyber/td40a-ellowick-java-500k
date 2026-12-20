# Emea Storage Accumulation

The emea storage accumulation is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea storage accumulation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| storage ref | str | 10 |
| priority | int | 3 |
| tax amount | dec | 13 |
| reserve amount | dec | 15 |
| currency code | code | 3 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |
| port of discharge | str | 5 |
| peril code | code | 4 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| created by | str | 12 |

Owner: Reinsurance team.
