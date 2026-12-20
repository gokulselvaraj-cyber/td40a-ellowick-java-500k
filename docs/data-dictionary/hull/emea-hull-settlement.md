# Emea Hull Settlement

Every change to a emea hull settlement is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea hull settlement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| hull ref | str | 10 |
| settlement date | date | 8 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| contact email | str | 80 |
| deductible amount | dec | 15 |
| priority | int | 3 |
| voyage ref | str | 16 |
| status code | code | 3 |

Owner: Finance team.
