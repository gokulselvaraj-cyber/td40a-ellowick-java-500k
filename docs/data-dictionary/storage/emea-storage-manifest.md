# Emea Storage Manifest

Finance reconciles the emea storage manifest totals against the ledger at the end of each period.
Every change to a emea storage manifest is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| storage ref | str | 12 |
| port of discharge | str | 5 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| effective date | date | 8 |
| created by | str | 12 |
| line count | int | 5 |
| expiry date | date | 8 |
| gross weight kg | dec | 11 |

Owner: Finance team.
