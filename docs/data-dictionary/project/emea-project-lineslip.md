# Emea Project Lineslip

Underwriting authority limits apply to the emea project lineslip; amounts above the limit go to a referral queue.
The emea project lineslip is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| project ref | str | 16 |
| broker ref | str | 14 |
| container count | int | 5 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| approved flag | bool | 1 |
| created by | str | 12 |
| country code | code | 2 |
| currency code | code | 3 |

Owner: Operations team.
