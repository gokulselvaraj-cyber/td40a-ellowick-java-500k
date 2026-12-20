# Emea Liability Deductible

Underwriting authority limits apply to the emea liability deductible; amounts above the limit go to a referral queue.
Every change to a emea liability deductible is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| liability ref | str | 12 |
| remarks | str | 120 |
| expiry date | date | 8 |
| priority | int | 3 |
| quantity | int | 9 |
| voyage ref | str | 16 |
| sum insured | dec | 15 |
| gross weight kg | dec | 11 |
| country code | code | 2 |
| currency code | code | 3 |
| port of discharge | str | 5 |
| deductible amount | dec | 15 |

Owner: Claims team.
