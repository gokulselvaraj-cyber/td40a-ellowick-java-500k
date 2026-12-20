# Emea Fleet Coverage

Every change to a emea fleet coverage is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea fleet coverage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| fleet ref | str | 12 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| country code | code | 2 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |
| port of discharge | str | 5 |
| status code | code | 3 |

Owner: Operations team.
