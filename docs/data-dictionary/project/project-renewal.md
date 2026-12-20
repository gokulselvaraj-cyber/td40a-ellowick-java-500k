# Project Renewal

Underwriting authority limits apply to the project renewal; amounts above the limit go to a referral queue.
The project renewal is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| project ref | str | 10 |
| approved flag | bool | 1 |
| gross weight kg | dec | 11 |
| container count | int | 5 |
| status code | code | 3 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| created ts | ts | 26 |

Owner: Finance team.
