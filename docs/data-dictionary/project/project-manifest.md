# Project Manifest

Every change to a project manifest is written to the audit table with the user id and a timestamp.
The project manifest is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| project ref | str | 16 |
| insured name | str | 60 |
| surveyor ref | str | 12 |
| tax amount | dec | 13 |
| voyage ref | str | 16 |
| gross weight kg | dec | 11 |
| currency code | code | 3 |
| net amount | dec | 15 |
| line count | int | 5 |
| quantity | int | 9 |
| country code | code | 2 |
| sum insured | dec | 15 |
| port of loading | str | 5 |

Owner: Reinsurance team.
