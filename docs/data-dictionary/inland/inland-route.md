# Inland Route

Finance reconciles the inland route totals against the ledger at the end of each period.
The nightly batch picks up open inland route records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| inland ref | str | 12 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| settlement date | date | 8 |
| country code | code | 2 |
| broker ref | str | 14 |
| effective date | date | 8 |
| container count | int | 5 |
| cancelled flag | bool | 1 |
| cargo class | code | 4 |
| quantity | int | 9 |
| status code | code | 3 |

Owner: Claims team.
