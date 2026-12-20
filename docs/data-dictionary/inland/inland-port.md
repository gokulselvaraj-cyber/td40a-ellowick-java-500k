# Inland Port

Every change to a inland port is written to the audit table with the user id and a timestamp.
The inland port is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| inland ref | str | 12 |
| remarks | str | 120 |
| updated ts | ts | 26 |
| container count | int | 5 |
| contact email | str | 80 |
| approved flag | bool | 1 |
| voyage ref | str | 16 |
| created by | str | 12 |
| status code | code | 3 |
| expiry date | date | 8 |
| priority | int | 3 |
| settlement date | date | 8 |
| tax amount | dec | 13 |

Owner: Reinsurance team.
