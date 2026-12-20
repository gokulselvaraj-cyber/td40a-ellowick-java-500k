# Fleet Shipment

Every change to a fleet shipment is written to the audit table with the user id and a timestamp.
The fleet shipment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| fleet ref | str | 12 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| status code | code | 3 |
| tax amount | dec | 13 |
| port of loading | str | 5 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| line count | int | 5 |

Owner: Operations team.
