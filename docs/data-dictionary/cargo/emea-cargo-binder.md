# Emea Cargo Binder

The emea cargo binder is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea cargo binder totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| cargo ref | str | 12 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| quantity | int | 9 |
| insured name | str | 60 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |
| line count | int | 5 |
| cancelled flag | bool | 1 |
| vessel name | str | 40 |
| created by | str | 12 |

Owner: Claims team.
