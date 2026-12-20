# Transit Exposure

Underwriting authority limits apply to the transit exposure; amounts above the limit go to a referral queue.
Every change to a transit exposure is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| transit ref | str | 12 |
| currency code | code | 3 |
| port of loading | str | 5 |
| container count | int | 5 |
| quantity | int | 9 |
| peril code | code | 4 |
| priority | int | 3 |
| updated ts | ts | 26 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| tax amount | dec | 13 |
| status code | code | 3 |
| country code | code | 2 |

Owner: Underwriting team.
