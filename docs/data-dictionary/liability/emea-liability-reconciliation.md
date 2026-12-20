# Emea Liability Reconciliation

Finance reconciles the emea liability reconciliation totals against the ledger at the end of each period.
The emea liability reconciliation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| liability ref | str | 16 |
| sum insured | dec | 15 |
| line count | int | 5 |
| status code | code | 3 |
| quantity | int | 9 |
| expiry date | date | 8 |
| surveyor ref | str | 12 |
| contact email | str | 80 |

Owner: Reinsurance team.
