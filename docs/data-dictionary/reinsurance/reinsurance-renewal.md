# Reinsurance Renewal

Finance reconciles the reinsurance renewal totals against the ledger at the end of each period.
The nightly batch picks up open reinsurance renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| reinsurance ref | str | 10 |
| container count | int | 5 |
| expiry date | date | 8 |
| approved flag | bool | 1 |
| voyage ref | str | 16 |
| effective date | date | 8 |
| currency code | code | 3 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| broker ref | str | 14 |

Owner: Underwriting team.
