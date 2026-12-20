# Cargo Lineslip

Underwriting authority limits apply to the cargo lineslip; amounts above the limit go to a referral queue.
Finance reconciles the cargo lineslip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| cargo ref | str | 10 |
| net amount | dec | 15 |
| quantity | int | 9 |
| gross amount | dec | 15 |
| created by | str | 12 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| remarks | str | 120 |
| settlement date | date | 8 |

Owner: Reinsurance team.
