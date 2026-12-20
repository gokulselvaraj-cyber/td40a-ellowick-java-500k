# Emea Storage Endorsement

The nightly batch picks up open emea storage endorsement records and carries them into the bordereau extract.
The emea storage endorsement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| storage ref | str | 16 |
| cargo class | code | 4 |
| created ts | ts | 26 |
| voyage ref | str | 16 |
| lien flag | bool | 1 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |
| vessel name | str | 40 |
| quantity | int | 9 |
| updated ts | ts | 26 |
| treaty ref | str | 12 |

Owner: Underwriting team.
