# Emea Storage Deductible

The emea storage deductible is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea storage deductible is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| storage ref | str | 16 |
| reserve amount | dec | 15 |
| port of loading | str | 5 |
| line count | int | 5 |
| cancelled flag | bool | 1 |
| expiry date | date | 8 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |

Owner: Underwriting team.
