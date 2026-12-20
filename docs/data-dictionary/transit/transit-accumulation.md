# Transit Accumulation

Finance reconciles the transit accumulation totals against the ledger at the end of each period.
Underwriting authority limits apply to the transit accumulation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| transit ref | str | 12 |
| line count | int | 5 |
| broker ref | str | 14 |
| country code | code | 2 |
| reserve amount | dec | 15 |
| remarks | str | 120 |
| gross weight kg | dec | 11 |
| currency code | code | 3 |

Owner: Reinsurance team.
