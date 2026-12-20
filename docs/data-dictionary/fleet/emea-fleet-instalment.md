# Emea Fleet Instalment

Every change to a emea fleet instalment is written to the audit table with the user id and a timestamp.
The emea fleet instalment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| fleet ref | str | 16 |
| rate pct | dec | 7 |
| country code | code | 2 |
| remarks | str | 120 |
| effective date | date | 8 |
| expiry date | date | 8 |
| lien flag | bool | 1 |
| quantity | int | 9 |
| voyage ref | str | 16 |
| treaty ref | str | 12 |
| priority | int | 3 |

Owner: Finance team.
