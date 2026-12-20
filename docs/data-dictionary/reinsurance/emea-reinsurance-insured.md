# Emea Reinsurance Insured

Every change to a emea reinsurance insured is written to the audit table with the user id and a timestamp.
Finance reconciles the emea reinsurance insured totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| reinsurance ref | str | 10 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| created ts | ts | 26 |
| line count | int | 5 |
| quantity | int | 9 |
| cancelled flag | bool | 1 |
| tax amount | dec | 13 |

Owner: Underwriting team.
