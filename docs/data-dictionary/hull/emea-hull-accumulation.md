# Emea Hull Accumulation

The emea hull accumulation is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea hull accumulation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| hull ref | str | 10 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| created by | str | 12 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| country code | code | 2 |
| port of loading | str | 5 |
| port of discharge | str | 5 |

Owner: Underwriting team.
