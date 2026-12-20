# Emea Marine Insured

The emea marine insured is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea marine insured records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| marine ref | str | 16 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| created by | str | 12 |
| voyage ref | str | 16 |
| quantity | int | 9 |
| status code | code | 3 |
| priority | int | 3 |
| surveyor ref | str | 12 |

Owner: Underwriting team.
