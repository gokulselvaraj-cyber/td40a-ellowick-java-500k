# Project Journal

Underwriting authority limits apply to the project journal; amounts above the limit go to a referral queue.
Every change to a project journal is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| project ref | str | 12 |
| created by | str | 12 |
| net amount | dec | 15 |
| remarks | str | 120 |
| expiry date | date | 8 |
| cargo class | code | 4 |
| port of loading | str | 5 |
| contact email | str | 80 |
| rate pct | dec | 7 |
| country code | code | 2 |
| sum insured | dec | 15 |
| cancelled flag | bool | 1 |
| broker ref | str | 14 |

Owner: Underwriting team.
