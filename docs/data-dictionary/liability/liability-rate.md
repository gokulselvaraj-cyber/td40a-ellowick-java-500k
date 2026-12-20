# Liability Rate

Finance reconciles the liability rate totals against the ledger at the end of each period.
Underwriting authority limits apply to the liability rate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| liability ref | str | 10 |
| vessel name | str | 40 |
| port of loading | str | 5 |
| currency code | code | 3 |
| contact email | str | 80 |
| container count | int | 5 |
| updated ts | ts | 26 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| net amount | dec | 15 |

Owner: Reinsurance team.
