# Liability Salvage

The liability salvage is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a liability salvage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| liability ref | str | 12 |
| priority | int | 3 |
| vessel name | str | 40 |
| currency code | code | 3 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| surveyor ref | str | 12 |
| effective date | date | 8 |
| treaty ref | str | 12 |

Owner: Underwriting team.
