# Emea Offshore Port

The emea offshore port is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea offshore port; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| offshore ref | str | 12 |
| cancelled flag | bool | 1 |
| created ts | ts | 26 |
| treaty ref | str | 12 |
| voyage ref | str | 16 |
| updated ts | ts | 26 |
| country code | code | 2 |
| container count | int | 5 |

Owner: Claims team.
