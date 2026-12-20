# Fleet Premium

Finance reconciles the fleet premium totals against the ledger at the end of each period.
The fleet premium is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| fleet ref | str | 12 |
| updated ts | ts | 26 |
| remarks | str | 120 |
| treaty ref | str | 12 |
| peril code | code | 4 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| vessel name | str | 40 |
| sum insured | dec | 15 |
| created by | str | 12 |
| cargo class | code | 4 |
| currency code | code | 3 |
| rate pct | dec | 7 |

Owner: Operations team.
