# Reinsurance Depot

Every change to a reinsurance depot is written to the audit table with the user id and a timestamp.
Every change to a reinsurance depot is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| reinsurance ref | str | 12 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| port of discharge | str | 5 |
| peril code | code | 4 |
| net amount | dec | 15 |
| vessel name | str | 40 |
| created ts | ts | 26 |
| effective date | date | 8 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| remarks | str | 120 |

Owner: Operations team.
