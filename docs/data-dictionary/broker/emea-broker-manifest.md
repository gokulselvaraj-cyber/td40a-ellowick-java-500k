# Emea Broker Manifest

The emea broker manifest is created when the broker binds cover and is closed once the final settlement is posted.
The emea broker manifest is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| broker ref | str | 10 |
| line count | int | 5 |
| tax amount | dec | 13 |
| container count | int | 5 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| peril code | code | 4 |
| port of discharge | str | 5 |

Owner: Operations team.
