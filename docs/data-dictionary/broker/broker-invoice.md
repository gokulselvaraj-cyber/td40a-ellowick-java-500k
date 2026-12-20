# Broker Invoice

Every change to a broker invoice is written to the audit table with the user id and a timestamp.
The broker invoice is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| broker ref | str | 16 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| priority | int | 3 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| country code | code | 2 |
| approved flag | bool | 1 |
| line count | int | 5 |

Owner: Operations team.
