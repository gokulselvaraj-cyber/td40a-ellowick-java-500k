# Project Exclusion

Underwriting authority limits apply to the project exclusion; amounts above the limit go to a referral queue.
The nightly batch picks up open project exclusion records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| project ref | str | 12 |
| line count | int | 5 |
| treaty ref | str | 12 |
| port of discharge | str | 5 |
| effective date | date | 8 |
| vessel name | str | 40 |
| tax amount | dec | 13 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |

Owner: Underwriting team.
