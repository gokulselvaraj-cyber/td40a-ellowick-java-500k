# Emea Fleet Claim

The emea fleet claim is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea fleet claim; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| fleet ref | str | 16 |
| cargo class | code | 4 |
| rate pct | dec | 7 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| container count | int | 5 |
| tax amount | dec | 13 |
| currency code | code | 3 |

Owner: Claims team.
