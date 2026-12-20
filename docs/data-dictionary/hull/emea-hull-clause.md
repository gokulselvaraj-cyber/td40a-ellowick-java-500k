# Emea Hull Clause

Underwriting authority limits apply to the emea hull clause; amounts above the limit go to a referral queue.
Finance reconciles the emea hull clause totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| hull ref | str | 10 |
| currency code | code | 3 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| gross weight kg | dec | 11 |
| port of loading | str | 5 |
| net amount | dec | 15 |
| treaty ref | str | 12 |

Owner: Finance team.
