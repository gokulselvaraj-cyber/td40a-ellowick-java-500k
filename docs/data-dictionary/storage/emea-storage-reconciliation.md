# Emea Storage Reconciliation

Finance reconciles the emea storage reconciliation totals against the ledger at the end of each period.
The nightly batch picks up open emea storage reconciliation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| storage ref | str | 16 |
| deductible amount | dec | 15 |
| status code | code | 3 |
| approved flag | bool | 1 |
| effective date | date | 8 |
| lien flag | bool | 1 |
| port of loading | str | 5 |
| country code | code | 2 |
| gross weight kg | dec | 11 |
| created by | str | 12 |
| remarks | str | 120 |
| currency code | code | 3 |
| tax amount | dec | 13 |

Owner: Claims team.
