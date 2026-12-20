# Emea Hull Allocation

The emea hull allocation is created when the broker binds cover and is closed once the final settlement is posted.
The emea hull allocation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| hull ref | str | 16 |
| created by | str | 12 |
| country code | code | 2 |
| status code | code | 3 |
| cargo class | code | 4 |
| deductible amount | dec | 15 |
| cancelled flag | bool | 1 |
| vessel name | str | 40 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| insured name | str | 60 |

Owner: Operations team.
