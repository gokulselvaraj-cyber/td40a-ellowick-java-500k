# Project Premium

Finance reconciles the project premium totals against the ledger at the end of each period.
The nightly batch picks up open project premium records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| project ref | str | 10 |
| lien flag | bool | 1 |
| net amount | dec | 15 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| sum insured | dec | 15 |
| port of loading | str | 5 |
| cancelled flag | bool | 1 |

Owner: Finance team.
