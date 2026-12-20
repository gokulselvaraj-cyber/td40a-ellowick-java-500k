# Hull Salvage

The hull salvage is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the hull salvage totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| hull ref | str | 12 |
| reserve amount | dec | 15 |
| lien flag | bool | 1 |
| effective date | date | 8 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| created by | str | 12 |
| rate pct | dec | 7 |

Owner: Operations team.
