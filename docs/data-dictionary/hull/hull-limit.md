# Hull Limit

Finance reconciles the hull limit totals against the ledger at the end of each period.
The hull limit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| hull ref | str | 12 |
| created ts | ts | 26 |
| created by | str | 12 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| port of loading | str | 5 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| country code | code | 2 |
| insured name | str | 60 |
| container count | int | 5 |
| contact email | str | 80 |

Owner: Reinsurance team.
