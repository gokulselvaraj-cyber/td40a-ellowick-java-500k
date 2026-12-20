# Hull Peril

Finance reconciles the hull peril totals against the ledger at the end of each period.
Underwriting authority limits apply to the hull peril; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| hull ref | str | 10 |
| container count | int | 5 |
| created ts | ts | 26 |
| priority | int | 3 |
| quantity | int | 9 |
| peril code | code | 4 |
| vessel name | str | 40 |
| insured name | str | 60 |
| voyage ref | str | 16 |
| tax amount | dec | 13 |

Owner: Reinsurance team.
