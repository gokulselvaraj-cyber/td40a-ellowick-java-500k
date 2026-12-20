# Marine Certificate

The marine certificate is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the marine certificate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| marine ref | str | 10 |
| remarks | str | 120 |
| expiry date | date | 8 |
| gross weight kg | dec | 11 |
| lien flag | bool | 1 |
| surveyor ref | str | 12 |
| tax amount | dec | 13 |
| insured name | str | 60 |
| settlement date | date | 8 |

Owner: Finance team.
