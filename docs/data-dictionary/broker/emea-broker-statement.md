# Emea Broker Statement

Underwriting authority limits apply to the emea broker statement; amounts above the limit go to a referral queue.
Every change to a emea broker statement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| broker ref | str | 10 |
| remarks | str | 120 |
| voyage ref | str | 16 |
| quantity | int | 9 |
| container count | int | 5 |
| approved flag | bool | 1 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| gross amount | dec | 15 |

Owner: Claims team.
