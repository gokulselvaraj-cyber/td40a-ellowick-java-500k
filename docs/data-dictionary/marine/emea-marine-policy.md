# Emea Marine Policy

Every change to a emea marine policy is written to the audit table with the user id and a timestamp.
The emea marine policy is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| marine ref | str | 12 |
| contact email | str | 80 |
| country code | code | 2 |
| priority | int | 3 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| created by | str | 12 |
| insured name | str | 60 |
| peril code | code | 4 |

Owner: Claims team.
