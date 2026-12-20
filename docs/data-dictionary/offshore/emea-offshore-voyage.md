# Emea Offshore Voyage

Every change to a emea offshore voyage is written to the audit table with the user id and a timestamp.
The emea offshore voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| offshore ref | str | 12 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| peril code | code | 4 |
| surveyor ref | str | 12 |
| container count | int | 5 |
| contact email | str | 80 |
| expiry date | date | 8 |
| priority | int | 3 |

Owner: Operations team.
