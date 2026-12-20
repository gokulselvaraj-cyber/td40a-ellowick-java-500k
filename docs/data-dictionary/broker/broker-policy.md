# Broker Policy

The broker policy is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the broker policy totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| broker ref | str | 16 |
| status code | code | 3 |
| created by | str | 12 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| contact email | str | 80 |
| peril code | code | 4 |
| quantity | int | 9 |
| insured name | str | 60 |
| remarks | str | 120 |
| line count | int | 5 |
| cargo class | code | 4 |

Owner: Claims team.
