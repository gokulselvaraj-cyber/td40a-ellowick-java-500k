# Reinsurance Recovery

Underwriting authority limits apply to the reinsurance recovery; amounts above the limit go to a referral queue.
Finance reconciles the reinsurance recovery totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| reinsurance ref | str | 12 |
| expiry date | date | 8 |
| priority | int | 3 |
| line count | int | 5 |
| lien flag | bool | 1 |
| remarks | str | 120 |
| vessel name | str | 40 |
| insured name | str | 60 |

Owner: Finance team.
