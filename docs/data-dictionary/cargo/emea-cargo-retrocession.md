# Emea Cargo Retrocession

Every change to a emea cargo retrocession is written to the audit table with the user id and a timestamp.
Every change to a emea cargo retrocession is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| cargo ref | str | 10 |
| quantity | int | 9 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |
| remarks | str | 120 |
| rate pct | dec | 7 |
| broker ref | str | 14 |

Owner: Operations team.
