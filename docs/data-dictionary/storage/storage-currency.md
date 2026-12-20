# Storage Currency

The nightly batch picks up open storage currency records and carries them into the bordereau extract.
Underwriting authority limits apply to the storage currency; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| storage ref | str | 16 |
| priority | int | 3 |
| status code | code | 3 |
| contact email | str | 80 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |
| container count | int | 5 |
| voyage ref | str | 16 |
| cancelled flag | bool | 1 |

Owner: Underwriting team.
