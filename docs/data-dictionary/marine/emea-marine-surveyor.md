# Emea Marine Surveyor

Finance reconciles the emea marine surveyor totals against the ledger at the end of each period.
Every change to a emea marine surveyor is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| marine ref | str | 10 |
| currency code | code | 3 |
| vessel name | str | 40 |
| net amount | dec | 15 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| deductible amount | dec | 15 |
| reserve amount | dec | 15 |
| settlement date | date | 8 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |

Owner: Finance team.
