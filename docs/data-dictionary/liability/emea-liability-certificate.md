# Emea Liability Certificate

Underwriting authority limits apply to the emea liability certificate; amounts above the limit go to a referral queue.
Every change to a emea liability certificate is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| liability ref | str | 16 |
| approved flag | bool | 1 |
| status code | code | 3 |
| port of loading | str | 5 |
| currency code | code | 3 |
| expiry date | date | 8 |
| contact email | str | 80 |
| line count | int | 5 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| insured name | str | 60 |

Owner: Reinsurance team.
