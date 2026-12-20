# Transit Voyage

Every change to a transit voyage is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the transit voyage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| transit ref | str | 16 |
| approved flag | bool | 1 |
| contact email | str | 80 |
| port of loading | str | 5 |
| country code | code | 2 |
| insured name | str | 60 |
| lien flag | bool | 1 |
| line count | int | 5 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |

Owner: Operations team.
