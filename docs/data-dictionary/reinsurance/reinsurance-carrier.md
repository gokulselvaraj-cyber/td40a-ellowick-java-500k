# Reinsurance Carrier

Every change to a reinsurance carrier is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the reinsurance carrier; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| reinsurance ref | str | 12 |
| treaty ref | str | 12 |
| remarks | str | 120 |
| cargo class | code | 4 |
| container count | int | 5 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| status code | code | 3 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| created by | str | 12 |

Owner: Underwriting team.
