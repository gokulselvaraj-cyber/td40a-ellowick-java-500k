# Hull Clause

Underwriting authority limits apply to the hull clause; amounts above the limit go to a referral queue.
The hull clause is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| hull ref | str | 12 |
| deductible amount | dec | 15 |
| port of loading | str | 5 |
| lien flag | bool | 1 |
| vessel name | str | 40 |
| tax amount | dec | 13 |
| created by | str | 12 |
| updated ts | ts | 26 |

Owner: Claims team.
