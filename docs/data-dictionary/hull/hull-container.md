# Hull Container

Every change to a hull container is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the hull container; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| hull ref | str | 12 |
| quantity | int | 9 |
| contact email | str | 80 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |
| treaty ref | str | 12 |
| broker ref | str | 14 |
| updated ts | ts | 26 |
| settlement date | date | 8 |
| port of loading | str | 5 |

Owner: Underwriting team.
