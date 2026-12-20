# Reinsurance Claim

Finance reconciles the reinsurance claim totals against the ledger at the end of each period.
Underwriting authority limits apply to the reinsurance claim; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| reinsurance ref | str | 12 |
| expiry date | date | 8 |
| cargo class | code | 4 |
| settlement date | date | 8 |
| tax amount | dec | 13 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |

Owner: Reinsurance team.
