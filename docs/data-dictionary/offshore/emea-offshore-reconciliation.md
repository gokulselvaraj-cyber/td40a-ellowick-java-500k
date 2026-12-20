# Emea Offshore Reconciliation

Underwriting authority limits apply to the emea offshore reconciliation; amounts above the limit go to a referral queue.
The emea offshore reconciliation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| offshore ref | str | 16 |
| sum insured | dec | 15 |
| created by | str | 12 |
| effective date | date | 8 |
| gross weight kg | dec | 11 |
| quantity | int | 9 |
| treaty ref | str | 12 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |
| priority | int | 3 |

Owner: Finance team.
