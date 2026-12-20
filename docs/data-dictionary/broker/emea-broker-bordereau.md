# Emea Broker Bordereau

Finance reconciles the emea broker bordereau totals against the ledger at the end of each period.
Finance reconciles the emea broker bordereau totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| broker ref | str | 10 |
| peril code | code | 4 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| line count | int | 5 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| port of loading | str | 5 |
| expiry date | date | 8 |
| settlement date | date | 8 |
| updated ts | ts | 26 |

Owner: Claims team.
