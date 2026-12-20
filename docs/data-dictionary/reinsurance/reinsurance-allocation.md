# Reinsurance Allocation

Every change to a reinsurance allocation is written to the audit table with the user id and a timestamp.
The reinsurance allocation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| reinsurance ref | str | 16 |
| broker ref | str | 14 |
| line count | int | 5 |
| peril code | code | 4 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| deductible amount | dec | 15 |
| remarks | str | 120 |
| effective date | date | 8 |

Owner: Operations team.
