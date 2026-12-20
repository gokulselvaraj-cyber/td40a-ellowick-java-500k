# Liability Condition

The liability condition is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the liability condition; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| liability ref | str | 10 |
| broker ref | str | 14 |
| approved flag | bool | 1 |
| created ts | ts | 26 |
| priority | int | 3 |
| rate pct | dec | 7 |
| voyage ref | str | 16 |
| insured name | str | 60 |
| expiry date | date | 8 |
| contact email | str | 80 |

Owner: Finance team.
