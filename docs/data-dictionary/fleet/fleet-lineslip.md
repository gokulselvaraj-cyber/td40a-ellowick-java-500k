# Fleet Lineslip

The nightly batch picks up open fleet lineslip records and carries them into the bordereau extract.
Underwriting authority limits apply to the fleet lineslip; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| fleet ref | str | 12 |
| voyage ref | str | 16 |
| vessel name | str | 40 |
| updated ts | ts | 26 |
| created by | str | 12 |
| gross amount | dec | 15 |
| country code | code | 2 |
| approved flag | bool | 1 |
| status code | code | 3 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| deductible amount | dec | 15 |

Owner: Finance team.
