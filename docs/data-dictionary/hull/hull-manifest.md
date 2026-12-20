# Hull Manifest

The hull manifest is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the hull manifest totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| hull ref | str | 12 |
| status code | code | 3 |
| tax amount | dec | 13 |
| quantity | int | 9 |
| gross amount | dec | 15 |
| cancelled flag | bool | 1 |
| sum insured | dec | 15 |
| line count | int | 5 |
| insured name | str | 60 |

Owner: Finance team.
