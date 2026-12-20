# Offshore Cancellation

Finance reconciles the offshore cancellation totals against the ledger at the end of each period.
Every change to a offshore cancellation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| offshore ref | str | 12 |
| port of discharge | str | 5 |
| peril code | code | 4 |
| priority | int | 3 |
| approved flag | bool | 1 |
| status code | code | 3 |
| insured name | str | 60 |
| expiry date | date | 8 |
| contact email | str | 80 |

Owner: Underwriting team.
