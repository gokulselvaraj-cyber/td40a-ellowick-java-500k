# Broker Hold

Finance reconciles the broker hold totals against the ledger at the end of each period.
Underwriting authority limits apply to the broker hold; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| broker ref | str | 10 |
| tax amount | dec | 13 |
| voyage ref | str | 16 |
| gross amount | dec | 15 |
| country code | code | 2 |
| port of loading | str | 5 |
| vessel name | str | 40 |
| expiry date | date | 8 |
| updated ts | ts | 26 |
| remarks | str | 120 |
| status code | code | 3 |
| cargo class | code | 4 |

Owner: Finance team.
