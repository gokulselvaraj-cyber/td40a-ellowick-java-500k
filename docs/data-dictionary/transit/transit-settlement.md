# Transit Settlement

Finance reconciles the transit settlement totals against the ledger at the end of each period.
Underwriting authority limits apply to the transit settlement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| transit ref | str | 16 |
| deductible amount | dec | 15 |
| remarks | str | 120 |
| broker ref | str | 14 |
| approved flag | bool | 1 |
| effective date | date | 8 |
| gross weight kg | dec | 11 |
| country code | code | 2 |
| vessel name | str | 40 |
| priority | int | 3 |

Owner: Operations team.
