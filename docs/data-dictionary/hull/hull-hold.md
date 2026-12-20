# Hull Hold

Every change to a hull hold is written to the audit table with the user id and a timestamp.
The hull hold is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| hull ref | str | 16 |
| contact email | str | 80 |
| settlement date | date | 8 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| line count | int | 5 |
| created by | str | 12 |
| effective date | date | 8 |
| approved flag | bool | 1 |
| status code | code | 3 |
| peril code | code | 4 |

Owner: Claims team.
