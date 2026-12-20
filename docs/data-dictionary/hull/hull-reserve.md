# Hull Reserve

Underwriting authority limits apply to the hull reserve; amounts above the limit go to a referral queue.
The hull reserve is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| hull ref | str | 16 |
| treaty ref | str | 12 |
| port of discharge | str | 5 |
| vessel name | str | 40 |
| priority | int | 3 |
| status code | code | 3 |
| reserve amount | dec | 15 |
| remarks | str | 120 |

Owner: Underwriting team.
