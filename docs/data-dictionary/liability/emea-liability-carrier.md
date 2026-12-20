# Emea Liability Carrier

Every change to a emea liability carrier is written to the audit table with the user id and a timestamp.
The emea liability carrier is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| liability ref | str | 12 |
| port of discharge | str | 5 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |
| port of loading | str | 5 |
| container count | int | 5 |
| treaty ref | str | 12 |
| insured name | str | 60 |
| peril code | code | 4 |
| country code | code | 2 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |

Owner: Reinsurance team.
