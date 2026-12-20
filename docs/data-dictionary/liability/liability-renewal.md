# Liability Renewal

Underwriting authority limits apply to the liability renewal; amounts above the limit go to a referral queue.
Every change to a liability renewal is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| liability ref | str | 12 |
| broker ref | str | 14 |
| country code | code | 2 |
| container count | int | 5 |
| priority | int | 3 |
| deductible amount | dec | 15 |
| port of loading | str | 5 |
| rate pct | dec | 7 |
| status code | code | 3 |
| currency code | code | 3 |

Owner: Claims team.
