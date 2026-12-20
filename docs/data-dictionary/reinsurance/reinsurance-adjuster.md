# Reinsurance Adjuster

The reinsurance adjuster is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the reinsurance adjuster; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| reinsurance ref | str | 16 |
| created by | str | 12 |
| broker ref | str | 14 |
| line count | int | 5 |
| tax amount | dec | 13 |
| rate pct | dec | 7 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| gross weight kg | dec | 11 |

Owner: Operations team.
