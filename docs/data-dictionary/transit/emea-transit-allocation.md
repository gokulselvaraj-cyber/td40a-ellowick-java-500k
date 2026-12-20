# Emea Transit Allocation

Underwriting authority limits apply to the emea transit allocation; amounts above the limit go to a referral queue.
Finance reconciles the emea transit allocation totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| transit ref | str | 16 |
| sum insured | dec | 15 |
| broker ref | str | 14 |
| status code | code | 3 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| cargo class | code | 4 |
| vessel name | str | 40 |

Owner: Underwriting team.
