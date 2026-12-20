# Emea Cargo Payment

The emea cargo payment is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea cargo payment; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| cargo ref | str | 16 |
| insured name | str | 60 |
| currency code | code | 3 |
| expiry date | date | 8 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| created by | str | 12 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |

Owner: Reinsurance team.
