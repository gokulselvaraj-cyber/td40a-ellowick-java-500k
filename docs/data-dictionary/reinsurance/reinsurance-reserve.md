# Reinsurance Reserve

Underwriting authority limits apply to the reinsurance reserve; amounts above the limit go to a referral queue.
Finance reconciles the reinsurance reserve totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| reinsurance ref | str | 16 |
| gross weight kg | dec | 11 |
| cargo class | code | 4 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| effective date | date | 8 |
| net amount | dec | 15 |
| line count | int | 5 |
| contact email | str | 80 |
| container count | int | 5 |
| created by | str | 12 |
| approved flag | bool | 1 |
| insured name | str | 60 |

Owner: Claims team.
