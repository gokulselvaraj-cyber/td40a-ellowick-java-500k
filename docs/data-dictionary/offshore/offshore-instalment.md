# Offshore Instalment

Every change to a offshore instalment is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the offshore instalment; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| offshore ref | str | 10 |
| insured name | str | 60 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| reserve amount | dec | 15 |
| quantity | int | 9 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| contact email | str | 80 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |

Owner: Operations team.
