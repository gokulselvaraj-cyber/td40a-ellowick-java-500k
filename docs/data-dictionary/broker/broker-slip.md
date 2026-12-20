# Broker Slip

The broker slip is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the broker slip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| broker ref | str | 12 |
| port of loading | str | 5 |
| deductible amount | dec | 15 |
| reserve amount | dec | 15 |
| peril code | code | 4 |
| status code | code | 3 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| net amount | dec | 15 |
| rate pct | dec | 7 |

Owner: Operations team.
