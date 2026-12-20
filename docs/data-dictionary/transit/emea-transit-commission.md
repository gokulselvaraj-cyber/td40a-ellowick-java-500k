# Emea Transit Commission

The emea transit commission is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea transit commission; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| transit ref | str | 10 |
| contact email | str | 80 |
| updated ts | ts | 26 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| lien flag | bool | 1 |
| currency code | code | 3 |
| container count | int | 5 |
| tax amount | dec | 13 |
| gross amount | dec | 15 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |

Owner: Reinsurance team.
