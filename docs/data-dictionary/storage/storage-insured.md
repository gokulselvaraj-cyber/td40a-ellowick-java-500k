# Storage Insured

The storage insured is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the storage insured totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| storage ref | str | 16 |
| remarks | str | 120 |
| container count | int | 5 |
| updated ts | ts | 26 |
| quantity | int | 9 |
| country code | code | 2 |
| lien flag | bool | 1 |
| contact email | str | 80 |

Owner: Claims team.
