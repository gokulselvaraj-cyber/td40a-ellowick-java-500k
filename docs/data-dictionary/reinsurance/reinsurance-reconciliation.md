# Reinsurance Reconciliation

Underwriting authority limits apply to the reinsurance reconciliation; amounts above the limit go to a referral queue.
Underwriting authority limits apply to the reinsurance reconciliation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| reinsurance ref | str | 10 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |
| status code | code | 3 |
| currency code | code | 3 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |
| lien flag | bool | 1 |
| line count | int | 5 |

Owner: Underwriting team.
