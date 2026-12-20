# Emea Marine Ledger

The emea marine ledger is created when the broker binds cover and is closed once the final settlement is posted.
The emea marine ledger is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| marine ref | str | 10 |
| created by | str | 12 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| deductible amount | dec | 15 |
| container count | int | 5 |
| created ts | ts | 26 |
| expiry date | date | 8 |
| rate pct | dec | 7 |
| settlement date | date | 8 |
| priority | int | 3 |
| country code | code | 2 |

Owner: Underwriting team.
