# Emea Liability Shipment

Finance reconciles the emea liability shipment totals against the ledger at the end of each period.
Every change to a emea liability shipment is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| liability ref | str | 10 |
| voyage ref | str | 16 |
| gross amount | dec | 15 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| port of loading | str | 5 |

Owner: Operations team.
