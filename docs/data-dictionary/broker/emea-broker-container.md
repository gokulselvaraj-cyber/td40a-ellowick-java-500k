# Emea Broker Container

The emea broker container is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea broker container; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| broker ref | str | 16 |
| currency code | code | 3 |
| voyage ref | str | 16 |
| gross amount | dec | 15 |
| net amount | dec | 15 |
| insured name | str | 60 |
| created by | str | 12 |
| lien flag | bool | 1 |
| port of discharge | str | 5 |
| remarks | str | 120 |
| contact email | str | 80 |
| created ts | ts | 26 |

Owner: Operations team.
