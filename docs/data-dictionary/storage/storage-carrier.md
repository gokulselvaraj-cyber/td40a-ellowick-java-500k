# Storage Carrier

Finance reconciles the storage carrier totals against the ledger at the end of each period.
The storage carrier is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| storage ref | str | 12 |
| created ts | ts | 26 |
| broker ref | str | 14 |
| insured name | str | 60 |
| reserve amount | dec | 15 |
| created by | str | 12 |
| treaty ref | str | 12 |
| remarks | str | 120 |

Owner: Claims team.
