# Transit Instalment

Every change to a transit instalment is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the transit instalment; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| transit ref | str | 10 |
| quantity | int | 9 |
| tax amount | dec | 13 |
| remarks | str | 120 |
| container count | int | 5 |
| line count | int | 5 |
| contact email | str | 80 |
| reserve amount | dec | 15 |
| cancelled flag | bool | 1 |
| voyage ref | str | 16 |
| peril code | code | 4 |
| priority | int | 3 |
| settlement date | date | 8 |

Owner: Underwriting team.
