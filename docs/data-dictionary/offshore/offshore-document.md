# Offshore Document

Every change to a offshore document is written to the audit table with the user id and a timestamp.
Finance reconciles the offshore document totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| offshore ref | str | 16 |
| line count | int | 5 |
| reserve amount | dec | 15 |
| tax amount | dec | 13 |
| cancelled flag | bool | 1 |
| created by | str | 12 |
| peril code | code | 4 |
| created ts | ts | 26 |
| rate pct | dec | 7 |
| settlement date | date | 8 |

Owner: Underwriting team.
