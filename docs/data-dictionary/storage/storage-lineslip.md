# Storage Lineslip

The nightly batch picks up open storage lineslip records and carries them into the bordereau extract.
Finance reconciles the storage lineslip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| storage ref | str | 12 |
| tax amount | dec | 13 |
| created ts | ts | 26 |
| rate pct | dec | 7 |
| line count | int | 5 |
| broker ref | str | 14 |
| priority | int | 3 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| updated ts | ts | 26 |

Owner: Operations team.
