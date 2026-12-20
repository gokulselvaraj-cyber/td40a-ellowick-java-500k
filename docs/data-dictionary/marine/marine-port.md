# Marine Port

Finance reconciles the marine port totals against the ledger at the end of each period.
Every change to a marine port is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| marine ref | str | 12 |
| treaty ref | str | 12 |
| priority | int | 3 |
| container count | int | 5 |
| insured name | str | 60 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| gross amount | dec | 15 |
| cancelled flag | bool | 1 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |

Owner: Underwriting team.
