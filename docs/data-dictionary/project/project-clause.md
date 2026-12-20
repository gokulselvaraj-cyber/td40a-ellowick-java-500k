# Project Clause

Underwriting authority limits apply to the project clause; amounts above the limit go to a referral queue.
The nightly batch picks up open project clause records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| project ref | str | 16 |
| gross weight kg | dec | 11 |
| expiry date | date | 8 |
| currency code | code | 3 |
| reserve amount | dec | 15 |
| settlement date | date | 8 |
| created by | str | 12 |
| priority | int | 3 |

Owner: Reinsurance team.
