# Emea Offshore Accumulation

The emea offshore accumulation is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea offshore accumulation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| offshore ref | str | 12 |
| lien flag | bool | 1 |
| quantity | int | 9 |
| approved flag | bool | 1 |
| insured name | str | 60 |
| net amount | dec | 15 |
| effective date | date | 8 |
| settlement date | date | 8 |
| port of loading | str | 5 |
| cancelled flag | bool | 1 |

Owner: Claims team.
