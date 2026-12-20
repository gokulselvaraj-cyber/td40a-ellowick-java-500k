# Project Recovery

Every change to a project recovery is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the project recovery; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| project ref | str | 12 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| approved flag | bool | 1 |
| gross amount | dec | 15 |
| port of discharge | str | 5 |
| container count | int | 5 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| cargo class | code | 4 |
| effective date | date | 8 |
| net amount | dec | 15 |

Owner: Operations team.
