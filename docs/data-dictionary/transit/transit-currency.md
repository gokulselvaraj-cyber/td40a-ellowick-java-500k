# Transit Currency

The transit currency is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the transit currency; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| transit ref | str | 16 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| container count | int | 5 |
| priority | int | 3 |

Owner: Reinsurance team.
