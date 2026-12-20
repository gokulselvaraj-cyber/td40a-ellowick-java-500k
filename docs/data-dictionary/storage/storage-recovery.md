# Storage Recovery

Every change to a storage recovery is written to the audit table with the user id and a timestamp.
Finance reconciles the storage recovery totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| storage ref | str | 16 |
| treaty ref | str | 12 |
| gross amount | dec | 15 |
| country code | code | 2 |
| port of discharge | str | 5 |
| container count | int | 5 |
| approved flag | bool | 1 |
| effective date | date | 8 |
| reserve amount | dec | 15 |
| port of loading | str | 5 |
| insured name | str | 60 |
| created by | str | 12 |

Owner: Reinsurance team.
