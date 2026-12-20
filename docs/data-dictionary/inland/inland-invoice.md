# Inland Invoice

Every change to a inland invoice is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the inland invoice; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| inland ref | str | 12 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| gross amount | dec | 15 |
| quantity | int | 9 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| updated ts | ts | 26 |

Owner: Underwriting team.
