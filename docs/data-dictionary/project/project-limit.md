# Project Limit

Finance reconciles the project limit totals against the ledger at the end of each period.
The nightly batch picks up open project limit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| project ref | str | 12 |
| line count | int | 5 |
| priority | int | 3 |
| cancelled flag | bool | 1 |
| surveyor ref | str | 12 |
| voyage ref | str | 16 |
| net amount | dec | 15 |
| port of discharge | str | 5 |
| reserve amount | dec | 15 |

Owner: Reinsurance team.
