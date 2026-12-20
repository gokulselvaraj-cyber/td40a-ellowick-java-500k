# Emea Cargo Container

Every change to a emea cargo container is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea cargo container records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| cargo ref | str | 10 |
| remarks | str | 120 |
| voyage ref | str | 16 |
| broker ref | str | 14 |
| expiry date | date | 8 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| vessel name | str | 40 |
| quantity | int | 9 |

Owner: Finance team.
