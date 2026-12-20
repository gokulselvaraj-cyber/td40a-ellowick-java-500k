# Emea Fleet Excess

Finance reconciles the emea fleet excess totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea fleet excess; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| fleet ref | str | 16 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| net amount | dec | 15 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| country code | code | 2 |
| insured name | str | 60 |
| surveyor ref | str | 12 |
| gross weight kg | dec | 11 |

Owner: Finance team.
