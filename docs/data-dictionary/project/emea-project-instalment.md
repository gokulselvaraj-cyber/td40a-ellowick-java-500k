# Emea Project Instalment

The emea project instalment is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea project instalment totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| project ref | str | 10 |
| line count | int | 5 |
| settlement date | date | 8 |
| surveyor ref | str | 12 |
| container count | int | 5 |
| created by | str | 12 |
| peril code | code | 4 |
| country code | code | 2 |
| quantity | int | 9 |
| cargo class | code | 4 |

Owner: Reinsurance team.
