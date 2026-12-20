# Emea Marine Instalment

The emea marine instalment is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea marine instalment is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| marine ref | str | 16 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| line count | int | 5 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| tax amount | dec | 13 |
| expiry date | date | 8 |
| effective date | date | 8 |
| port of loading | str | 5 |
| vessel name | str | 40 |

Owner: Finance team.
