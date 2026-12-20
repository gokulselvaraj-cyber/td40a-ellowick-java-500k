# Emea Storage Commission

Finance reconciles the emea storage commission totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea storage commission; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| storage ref | str | 12 |
| updated ts | ts | 26 |
| quantity | int | 9 |
| line count | int | 5 |
| remarks | str | 120 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |
| created by | str | 12 |
| rate pct | dec | 7 |

Owner: Finance team.
