# Liability Certificate

Every change to a liability certificate is written to the audit table with the user id and a timestamp.
The liability certificate is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| liability ref | str | 12 |
| status code | code | 3 |
| deductible amount | dec | 15 |
| treaty ref | str | 12 |
| broker ref | str | 14 |
| priority | int | 3 |
| vessel name | str | 40 |
| effective date | date | 8 |
| created by | str | 12 |
| container count | int | 5 |

Owner: Claims team.
