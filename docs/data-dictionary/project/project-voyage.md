# Project Voyage

Underwriting authority limits apply to the project voyage; amounts above the limit go to a referral queue.
The project voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| project ref | str | 16 |
| created ts | ts | 26 |
| line count | int | 5 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| approved flag | bool | 1 |
| vessel name | str | 40 |
| insured name | str | 60 |

Owner: Finance team.
