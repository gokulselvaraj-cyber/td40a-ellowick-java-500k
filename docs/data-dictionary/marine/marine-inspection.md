# Marine Inspection

The nightly batch picks up open marine inspection records and carries them into the bordereau extract.
Every change to a marine inspection is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| marine ref | str | 12 |
| line count | int | 5 |
| priority | int | 3 |
| contact email | str | 80 |
| currency code | code | 3 |
| effective date | date | 8 |
| net amount | dec | 15 |
| port of loading | str | 5 |
| updated ts | ts | 26 |

Owner: Reinsurance team.
