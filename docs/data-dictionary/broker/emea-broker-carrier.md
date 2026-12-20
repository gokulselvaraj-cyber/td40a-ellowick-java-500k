# Emea Broker Carrier

The emea broker carrier is created when the broker binds cover and is closed once the final settlement is posted.
The emea broker carrier is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| broker ref | str | 16 |
| country code | code | 2 |
| contact email | str | 80 |
| tax amount | dec | 13 |
| approved flag | bool | 1 |
| port of loading | str | 5 |
| settlement date | date | 8 |
| gross amount | dec | 15 |
| surveyor ref | str | 12 |
| effective date | date | 8 |
| insured name | str | 60 |

Owner: Reinsurance team.
