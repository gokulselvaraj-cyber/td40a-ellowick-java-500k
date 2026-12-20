# Hull Recovery

Finance reconciles the hull recovery totals against the ledger at the end of each period.
The hull recovery is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| hull ref | str | 12 |
| status code | code | 3 |
| peril code | code | 4 |
| rate pct | dec | 7 |
| country code | code | 2 |
| broker ref | str | 14 |
| currency code | code | 3 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| sum insured | dec | 15 |
| lien flag | bool | 1 |

Owner: Claims team.
