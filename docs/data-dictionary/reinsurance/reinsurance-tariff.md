# Reinsurance Tariff

Underwriting authority limits apply to the reinsurance tariff; amounts above the limit go to a referral queue.
Finance reconciles the reinsurance tariff totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| reinsurance ref | str | 10 |
| container count | int | 5 |
| deductible amount | dec | 15 |
| contact email | str | 80 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| created by | str | 12 |
| gross amount | dec | 15 |
| surveyor ref | str | 12 |

Owner: Claims team.
