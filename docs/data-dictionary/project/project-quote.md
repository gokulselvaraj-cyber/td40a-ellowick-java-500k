# Project Quote

Underwriting authority limits apply to the project quote; amounts above the limit go to a referral queue.
The project quote is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| project ref | str | 10 |
| tax amount | dec | 13 |
| vessel name | str | 40 |
| cargo class | code | 4 |
| created by | str | 12 |
| priority | int | 3 |
| currency code | code | 3 |
| remarks | str | 120 |
| sum insured | dec | 15 |
| quantity | int | 9 |

Owner: Reinsurance team.
