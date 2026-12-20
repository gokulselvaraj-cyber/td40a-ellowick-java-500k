# Project Shipment

The project shipment is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the project shipment totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| project ref | str | 16 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| line count | int | 5 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| cargo class | code | 4 |
| reserve amount | dec | 15 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| gross amount | dec | 15 |

Owner: Operations team.
