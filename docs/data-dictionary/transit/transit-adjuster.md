# Transit Adjuster

Every change to a transit adjuster is written to the audit table with the user id and a timestamp.
Finance reconciles the transit adjuster totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| transit ref | str | 16 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| cargo class | code | 4 |
| updated ts | ts | 26 |
| deductible amount | dec | 15 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| expiry date | date | 8 |

Owner: Underwriting team.
