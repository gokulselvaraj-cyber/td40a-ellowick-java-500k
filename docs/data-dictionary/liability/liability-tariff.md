# Liability Tariff

The nightly batch picks up open liability tariff records and carries them into the bordereau extract.
Every change to a liability tariff is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| liability ref | str | 12 |
| lien flag | bool | 1 |
| port of discharge | str | 5 |
| container count | int | 5 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| port of loading | str | 5 |

Owner: Operations team.
