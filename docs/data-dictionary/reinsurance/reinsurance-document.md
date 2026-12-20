# Reinsurance Document

The reinsurance document is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a reinsurance document is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| reinsurance ref | str | 10 |
| broker ref | str | 14 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| port of discharge | str | 5 |
| contact email | str | 80 |
| gross weight kg | dec | 11 |
| status code | code | 3 |
| peril code | code | 4 |
| expiry date | date | 8 |

Owner: Operations team.
