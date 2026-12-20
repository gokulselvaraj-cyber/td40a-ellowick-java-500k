# Emea Hull Shipment

Underwriting authority limits apply to the emea hull shipment; amounts above the limit go to a referral queue.
Finance reconciles the emea hull shipment totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| hull ref | str | 16 |
| line count | int | 5 |
| gross amount | dec | 15 |
| currency code | code | 3 |
| reserve amount | dec | 15 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| contact email | str | 80 |
| container count | int | 5 |

Owner: Operations team.
