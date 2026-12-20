# Marine Coverage

Underwriting authority limits apply to the marine coverage; amounts above the limit go to a referral queue.
Every change to a marine coverage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| marine ref | str | 10 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| priority | int | 3 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| port of loading | str | 5 |
| rate pct | dec | 7 |
| net amount | dec | 15 |

Owner: Underwriting team.
