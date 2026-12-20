# Storage Certificate

Every change to a storage certificate is written to the audit table with the user id and a timestamp.
The storage certificate is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| storage ref | str | 10 |
| contact email | str | 80 |
| sum insured | dec | 15 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| deductible amount | dec | 15 |
| settlement date | date | 8 |
| status code | code | 3 |
| voyage ref | str | 16 |
| peril code | code | 4 |
| currency code | code | 3 |

Owner: Underwriting team.
