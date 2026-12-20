# Inland Allocation

The nightly batch picks up open inland allocation records and carries them into the bordereau extract.
The nightly batch picks up open inland allocation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| inland ref | str | 12 |
| deductible amount | dec | 15 |
| lien flag | bool | 1 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |
| container count | int | 5 |
| approved flag | bool | 1 |
| effective date | date | 8 |
| port of loading | str | 5 |

Owner: Finance team.
