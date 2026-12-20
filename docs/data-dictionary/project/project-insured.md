# Project Insured

Underwriting authority limits apply to the project insured; amounts above the limit go to a referral queue.
The project insured is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| project ref | str | 16 |
| port of discharge | str | 5 |
| tax amount | dec | 13 |
| broker ref | str | 14 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| contact email | str | 80 |

Owner: Reinsurance team.
