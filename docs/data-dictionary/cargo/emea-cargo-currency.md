# Emea Cargo Currency

Underwriting authority limits apply to the emea cargo currency; amounts above the limit go to a referral queue.
Finance reconciles the emea cargo currency totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| cargo ref | str | 10 |
| updated ts | ts | 26 |
| vessel name | str | 40 |
| contact email | str | 80 |
| country code | code | 2 |
| quantity | int | 9 |
| tax amount | dec | 13 |
| voyage ref | str | 16 |

Owner: Finance team.
