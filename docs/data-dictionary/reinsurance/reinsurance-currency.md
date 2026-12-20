# Reinsurance Currency

Underwriting authority limits apply to the reinsurance currency; amounts above the limit go to a referral queue.
The reinsurance currency is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| reinsurance ref | str | 10 |
| treaty ref | str | 12 |
| updated ts | ts | 26 |
| settlement date | date | 8 |
| priority | int | 3 |
| insured name | str | 60 |
| voyage ref | str | 16 |
| gross weight kg | dec | 11 |
| line count | int | 5 |
| currency code | code | 3 |

Owner: Reinsurance team.
