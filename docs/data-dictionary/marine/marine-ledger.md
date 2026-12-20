# Marine Ledger

Underwriting authority limits apply to the marine ledger; amounts above the limit go to a referral queue.
Every change to a marine ledger is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| marine ref | str | 12 |
| broker ref | str | 14 |
| gross weight kg | dec | 11 |
| deductible amount | dec | 15 |
| created by | str | 12 |
| updated ts | ts | 26 |
| treaty ref | str | 12 |
| priority | int | 3 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| status code | code | 3 |
| port of loading | str | 5 |

Owner: Claims team.
