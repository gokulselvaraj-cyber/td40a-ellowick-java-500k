# Transit Reserve

Underwriting authority limits apply to the transit reserve; amounts above the limit go to a referral queue.
The transit reserve is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| transit ref | str | 16 |
| country code | code | 2 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| container count | int | 5 |
| peril code | code | 4 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| surveyor ref | str | 12 |
| broker ref | str | 14 |

Owner: Finance team.
