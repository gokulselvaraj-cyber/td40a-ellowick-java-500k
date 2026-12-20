# Hull Referral

Underwriting authority limits apply to the hull referral; amounts above the limit go to a referral queue.
Finance reconciles the hull referral totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| hull ref | str | 10 |
| status code | code | 3 |
| broker ref | str | 14 |
| sum insured | dec | 15 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| created ts | ts | 26 |

Owner: Underwriting team.
