# Transit Route

Finance reconciles the transit route totals against the ledger at the end of each period.
Underwriting authority limits apply to the transit route; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| transit ref | str | 12 |
| rate pct | dec | 7 |
| broker ref | str | 14 |
| priority | int | 3 |
| line count | int | 5 |
| port of discharge | str | 5 |
| tax amount | dec | 13 |
| port of loading | str | 5 |

Owner: Finance team.
