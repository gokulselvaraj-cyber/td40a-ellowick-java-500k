# Emea Storage Bordereau

Finance reconciles the emea storage bordereau totals against the ledger at the end of each period.
The nightly batch picks up open emea storage bordereau records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| storage ref | str | 16 |
| settlement date | date | 8 |
| created by | str | 12 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| lien flag | bool | 1 |
| rate pct | dec | 7 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| status code | code | 3 |

Owner: Claims team.
