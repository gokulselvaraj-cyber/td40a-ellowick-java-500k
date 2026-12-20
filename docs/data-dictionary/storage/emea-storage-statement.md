# Emea Storage Statement

The nightly batch picks up open emea storage statement records and carries them into the bordereau extract.
The emea storage statement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| storage ref | str | 16 |
| created by | str | 12 |
| priority | int | 3 |
| cancelled flag | bool | 1 |
| line count | int | 5 |
| reserve amount | dec | 15 |
| effective date | date | 8 |
| status code | code | 3 |
| updated ts | ts | 26 |

Owner: Operations team.
