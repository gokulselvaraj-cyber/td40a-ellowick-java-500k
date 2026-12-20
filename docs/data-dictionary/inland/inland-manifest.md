# Inland Manifest

The inland manifest is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a inland manifest is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| inland ref | str | 16 |
| status code | code | 3 |
| port of loading | str | 5 |
| net amount | dec | 15 |
| currency code | code | 3 |
| container count | int | 5 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| effective date | date | 8 |
| country code | code | 2 |
| cargo class | code | 4 |
| vessel name | str | 40 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
