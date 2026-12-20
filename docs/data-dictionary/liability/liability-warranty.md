# Liability Warranty

Underwriting authority limits apply to the liability warranty; amounts above the limit go to a referral queue.
Every change to a liability warranty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| liability ref | str | 12 |
| created by | str | 12 |
| deductible amount | dec | 15 |
| port of loading | str | 5 |
| reserve amount | dec | 15 |
| cancelled flag | bool | 1 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| settlement date | date | 8 |

Owner: Finance team.
