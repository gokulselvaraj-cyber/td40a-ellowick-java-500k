# Emea Inland Slip

The emea inland slip is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea inland slip is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| inland ref | str | 16 |
| settlement date | date | 8 |
| gross amount | dec | 15 |
| reserve amount | dec | 15 |
| lien flag | bool | 1 |
| container count | int | 5 |
| effective date | date | 8 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| port of loading | str | 5 |

Owner: Reinsurance team.
