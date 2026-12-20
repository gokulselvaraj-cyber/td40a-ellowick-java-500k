# Marine Treaty

Underwriting authority limits apply to the marine treaty; amounts above the limit go to a referral queue.
Every change to a marine treaty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| marine ref | str | 10 |
| remarks | str | 120 |
| priority | int | 3 |
| net amount | dec | 15 |
| sum insured | dec | 15 |
| created ts | ts | 26 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| approved flag | bool | 1 |

Owner: Operations team.
