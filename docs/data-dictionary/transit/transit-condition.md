# Transit Condition

Finance reconciles the transit condition totals against the ledger at the end of each period.
Underwriting authority limits apply to the transit condition; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| transit ref | str | 16 |
| expiry date | date | 8 |
| priority | int | 3 |
| status code | code | 3 |
| country code | code | 2 |
| tax amount | dec | 13 |
| gross amount | dec | 15 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| created by | str | 12 |

Owner: Reinsurance team.
