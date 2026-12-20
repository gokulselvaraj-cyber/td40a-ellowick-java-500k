# Emea Inland Cancellation

Finance reconciles the emea inland cancellation totals against the ledger at the end of each period.
Every change to a emea inland cancellation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| inland ref | str | 12 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| updated ts | ts | 26 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| line count | int | 5 |
| sum insured | dec | 15 |
| created ts | ts | 26 |
| remarks | str | 120 |
| peril code | code | 4 |
| priority | int | 3 |
| insured name | str | 60 |

Owner: Operations team.
