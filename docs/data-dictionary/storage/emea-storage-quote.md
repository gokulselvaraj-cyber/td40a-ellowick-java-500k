# Emea Storage Quote

Underwriting authority limits apply to the emea storage quote; amounts above the limit go to a referral queue.
The emea storage quote is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| storage ref | str | 12 |
| line count | int | 5 |
| port of discharge | str | 5 |
| gross weight kg | dec | 11 |
| status code | code | 3 |
| gross amount | dec | 15 |
| country code | code | 2 |
| treaty ref | str | 12 |
| cargo class | code | 4 |

Owner: Finance team.
