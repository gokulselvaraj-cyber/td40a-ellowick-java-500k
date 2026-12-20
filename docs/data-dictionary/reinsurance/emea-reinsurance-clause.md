# Emea Reinsurance Clause

Underwriting authority limits apply to the emea reinsurance clause; amounts above the limit go to a referral queue.
Every change to a emea reinsurance clause is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| reinsurance ref | str | 16 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| peril code | code | 4 |
| settlement date | date | 8 |
| port of loading | str | 5 |
| rate pct | dec | 7 |
| treaty ref | str | 12 |
| vessel name | str | 40 |
| lien flag | bool | 1 |

Owner: Operations team.
