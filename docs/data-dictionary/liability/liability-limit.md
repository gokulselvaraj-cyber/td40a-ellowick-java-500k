# Liability Limit

Finance reconciles the liability limit totals against the ledger at the end of each period.
The liability limit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| liability ref | str | 12 |
| cargo class | code | 4 |
| country code | code | 2 |
| voyage ref | str | 16 |
| currency code | code | 3 |
| sum insured | dec | 15 |
| port of loading | str | 5 |
| port of discharge | str | 5 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| container count | int | 5 |

Owner: Claims team.
