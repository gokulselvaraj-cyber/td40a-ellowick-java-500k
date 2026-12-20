# Emea Offshore Settlement

Every change to a emea offshore settlement is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea offshore settlement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| offshore ref | str | 10 |
| container count | int | 5 |
| remarks | str | 120 |
| port of loading | str | 5 |
| tax amount | dec | 13 |
| status code | code | 3 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |

Owner: Operations team.
