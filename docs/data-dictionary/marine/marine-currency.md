# Marine Currency

Every change to a marine currency is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the marine currency; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| marine ref | str | 10 |
| lien flag | bool | 1 |
| rate pct | dec | 7 |
| broker ref | str | 14 |
| line count | int | 5 |
| vessel name | str | 40 |
| quantity | int | 9 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| insured name | str | 60 |
| status code | code | 3 |

Owner: Reinsurance team.
