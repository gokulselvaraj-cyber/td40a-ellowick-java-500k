# Hull Exposure

Finance reconciles the hull exposure totals against the ledger at the end of each period.
Every change to a hull exposure is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| hull ref | str | 10 |
| gross amount | dec | 15 |
| line count | int | 5 |
| vessel name | str | 40 |
| created by | str | 12 |
| country code | code | 2 |
| gross weight kg | dec | 11 |
| status code | code | 3 |
| remarks | str | 120 |
| reserve amount | dec | 15 |

Owner: Reinsurance team.
