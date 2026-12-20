# Broker Exclusion

Every change to a broker exclusion is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the broker exclusion; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| broker ref | str | 12 |
| contact email | str | 80 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| peril code | code | 4 |
| port of loading | str | 5 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| treaty ref | str | 12 |

Owner: Underwriting team.
