# Broker Tariff

Every change to a broker tariff is written to the audit table with the user id and a timestamp.
Every change to a broker tariff is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| broker ref | str | 10 |
| reserve amount | dec | 15 |
| quantity | int | 9 |
| contact email | str | 80 |
| container count | int | 5 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| cargo class | code | 4 |
| priority | int | 3 |

Owner: Claims team.
