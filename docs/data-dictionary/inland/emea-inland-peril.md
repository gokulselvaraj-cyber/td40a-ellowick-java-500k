# Emea Inland Peril

Every change to a emea inland peril is written to the audit table with the user id and a timestamp.
Finance reconciles the emea inland peril totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| inland ref | str | 12 |
| quantity | int | 9 |
| remarks | str | 120 |
| deductible amount | dec | 15 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| contact email | str | 80 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| peril code | code | 4 |
| expiry date | date | 8 |

Owner: Claims team.
