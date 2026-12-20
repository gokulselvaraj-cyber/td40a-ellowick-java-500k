# Marine Surveyor

Underwriting authority limits apply to the marine surveyor; amounts above the limit go to a referral queue.
Every change to a marine surveyor is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| marine ref | str | 16 |
| country code | code | 2 |
| effective date | date | 8 |
| status code | code | 3 |
| cargo class | code | 4 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| surveyor ref | str | 12 |

Owner: Operations team.
