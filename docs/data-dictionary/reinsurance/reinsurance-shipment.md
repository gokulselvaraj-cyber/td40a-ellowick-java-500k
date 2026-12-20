# Reinsurance Shipment

The reinsurance shipment is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the reinsurance shipment totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| reinsurance ref | str | 16 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| effective date | date | 8 |
| priority | int | 3 |
| contact email | str | 80 |
| cancelled flag | bool | 1 |
| surveyor ref | str | 12 |
| peril code | code | 4 |

Owner: Operations team.
