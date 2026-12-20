# Transit Referral

Underwriting authority limits apply to the transit referral; amounts above the limit go to a referral queue.
The transit referral is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| transit ref | str | 16 |
| broker ref | str | 14 |
| insured name | str | 60 |
| line count | int | 5 |
| settlement date | date | 8 |
| currency code | code | 3 |
| lien flag | bool | 1 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| voyage ref | str | 16 |
| priority | int | 3 |
| country code | code | 2 |

Owner: Underwriting team.
