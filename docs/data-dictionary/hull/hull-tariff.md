# Hull Tariff

The hull tariff is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the hull tariff; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| hull ref | str | 16 |
| country code | code | 2 |
| currency code | code | 3 |
| created ts | ts | 26 |
| container count | int | 5 |
| vessel name | str | 40 |
| created by | str | 12 |
| treaty ref | str | 12 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |
| cancelled flag | bool | 1 |
| reserve amount | dec | 15 |
| deductible amount | dec | 15 |

Owner: Finance team.
