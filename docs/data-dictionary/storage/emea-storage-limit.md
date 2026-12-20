# Emea Storage Limit

Finance reconciles the emea storage limit totals against the ledger at the end of each period.
The nightly batch picks up open emea storage limit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| storage ref | str | 10 |
| expiry date | date | 8 |
| currency code | code | 3 |
| line count | int | 5 |
| remarks | str | 120 |
| contact email | str | 80 |
| broker ref | str | 14 |
| reserve amount | dec | 15 |
| container count | int | 5 |

Owner: Underwriting team.
