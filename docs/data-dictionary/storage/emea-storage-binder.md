# Emea Storage Binder

Finance reconciles the emea storage binder totals against the ledger at the end of each period.
The emea storage binder is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| storage ref | str | 16 |
| voyage ref | str | 16 |
| sum insured | dec | 15 |
| treaty ref | str | 12 |
| approved flag | bool | 1 |
| contact email | str | 80 |
| vessel name | str | 40 |
| insured name | str | 60 |
| gross weight kg | dec | 11 |

Owner: Reinsurance team.
