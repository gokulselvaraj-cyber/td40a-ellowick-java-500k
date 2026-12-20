# Fleet Container

Underwriting authority limits apply to the fleet container; amounts above the limit go to a referral queue.
Every change to a fleet container is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| fleet ref | str | 16 |
| container count | int | 5 |
| vessel name | str | 40 |
| currency code | code | 3 |
| port of loading | str | 5 |
| cargo class | code | 4 |
| country code | code | 2 |
| peril code | code | 4 |
| port of discharge | str | 5 |

Owner: Operations team.
