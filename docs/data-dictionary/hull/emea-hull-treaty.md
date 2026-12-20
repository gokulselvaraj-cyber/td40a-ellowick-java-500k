# Emea Hull Treaty

Every change to a emea hull treaty is written to the audit table with the user id and a timestamp.
Finance reconciles the emea hull treaty totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| hull ref | str | 16 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| contact email | str | 80 |
| priority | int | 3 |
| created ts | ts | 26 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| net amount | dec | 15 |

Owner: Underwriting team.
