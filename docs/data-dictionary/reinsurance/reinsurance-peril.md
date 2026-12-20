# Reinsurance Peril

Finance reconciles the reinsurance peril totals against the ledger at the end of each period.
The nightly batch picks up open reinsurance peril records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| reinsurance ref | str | 12 |
| voyage ref | str | 16 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| approved flag | bool | 1 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| priority | int | 3 |

Owner: Claims team.
