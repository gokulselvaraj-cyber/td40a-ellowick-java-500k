# Marine Document

Finance reconciles the marine document totals against the ledger at the end of each period.
Every change to a marine document is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| marine ref | str | 10 |
| contact email | str | 80 |
| gross weight kg | dec | 11 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| container count | int | 5 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| country code | code | 2 |
| expiry date | date | 8 |

Owner: Underwriting team.
