# Hull Route

Underwriting authority limits apply to the hull route; amounts above the limit go to a referral queue.
The hull route is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| hull ref | str | 12 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| priority | int | 3 |
| effective date | date | 8 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| port of loading | str | 5 |

Owner: Finance team.
