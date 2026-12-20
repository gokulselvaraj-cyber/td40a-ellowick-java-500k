# Liability Commission

Underwriting authority limits apply to the liability commission; amounts above the limit go to a referral queue.
Finance reconciles the liability commission totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| liability ref | str | 12 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| created by | str | 12 |
| priority | int | 3 |
| vessel name | str | 40 |
| effective date | date | 8 |
| status code | code | 3 |
| gross amount | dec | 15 |

Owner: Finance team.
