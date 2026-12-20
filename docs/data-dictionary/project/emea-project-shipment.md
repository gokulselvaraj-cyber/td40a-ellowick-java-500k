# Emea Project Shipment

Finance reconciles the emea project shipment totals against the ledger at the end of each period.
The nightly batch picks up open emea project shipment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| project ref | str | 10 |
| line count | int | 5 |
| approved flag | bool | 1 |
| quantity | int | 9 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |
| created by | str | 12 |
| effective date | date | 8 |

Owner: Operations team.
