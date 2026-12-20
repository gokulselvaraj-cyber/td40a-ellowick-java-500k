# Transit Insured

Underwriting authority limits apply to the transit insured; amounts above the limit go to a referral queue.
Finance reconciles the transit insured totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| transit ref | str | 16 |
| remarks | str | 120 |
| effective date | date | 8 |
| settlement date | date | 8 |
| created by | str | 12 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| country code | code | 2 |
| lien flag | bool | 1 |

Owner: Operations team.
