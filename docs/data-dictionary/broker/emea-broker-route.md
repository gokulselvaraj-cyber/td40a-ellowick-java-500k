# Emea Broker Route

The nightly batch picks up open emea broker route records and carries them into the bordereau extract.
The nightly batch picks up open emea broker route records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| broker ref | str | 16 |
| container count | int | 5 |
| contact email | str | 80 |
| status code | code | 3 |
| effective date | date | 8 |
| quantity | int | 9 |
| created by | str | 12 |
| gross amount | dec | 15 |
| port of discharge | str | 5 |

Owner: Claims team.
