# Hull Rate

The hull rate is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the hull rate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| hull ref | str | 10 |
| treaty ref | str | 12 |
| country code | code | 2 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |
| port of loading | str | 5 |

Owner: Finance team.
