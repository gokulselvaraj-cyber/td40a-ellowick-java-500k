# Project Reconciliation

Underwriting authority limits apply to the project reconciliation; amounts above the limit go to a referral queue.
Underwriting authority limits apply to the project reconciliation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| project ref | str | 10 |
| status code | code | 3 |
| container count | int | 5 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| remarks | str | 120 |
| approved flag | bool | 1 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |
| settlement date | date | 8 |
| created ts | ts | 26 |
| gross amount | dec | 15 |
| country code | code | 2 |

Owner: Operations team.
