# Storage Document

Finance reconciles the storage document totals against the ledger at the end of each period.
The storage document is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| storage ref | str | 16 |
| port of loading | str | 5 |
| status code | code | 3 |
| port of discharge | str | 5 |
| quantity | int | 9 |
| remarks | str | 120 |
| country code | code | 2 |
| vessel name | str | 40 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| lien flag | bool | 1 |

Owner: Claims team.
