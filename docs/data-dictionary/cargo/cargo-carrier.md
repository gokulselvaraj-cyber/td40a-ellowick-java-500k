# Cargo Carrier

The cargo carrier is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the cargo carrier; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| cargo ref | str | 16 |
| cargo class | code | 4 |
| deductible amount | dec | 15 |
| tax amount | dec | 13 |
| sum insured | dec | 15 |
| currency code | code | 3 |
| port of loading | str | 5 |
| approved flag | bool | 1 |
| insured name | str | 60 |
| priority | int | 3 |
| remarks | str | 120 |
| settlement date | date | 8 |

Owner: Claims team.
