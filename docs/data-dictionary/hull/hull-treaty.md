# Hull Treaty

The hull treaty is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the hull treaty totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| hull ref | str | 10 |
| sum insured | dec | 15 |
| settlement date | date | 8 |
| peril code | code | 4 |
| port of loading | str | 5 |
| insured name | str | 60 |
| reserve amount | dec | 15 |
| container count | int | 5 |
| approved flag | bool | 1 |

Owner: Finance team.
