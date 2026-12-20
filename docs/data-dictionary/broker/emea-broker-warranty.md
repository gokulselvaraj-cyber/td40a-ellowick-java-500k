# Emea Broker Warranty

Every change to a emea broker warranty is written to the audit table with the user id and a timestamp.
The emea broker warranty is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| broker ref | str | 12 |
| quantity | int | 9 |
| line count | int | 5 |
| remarks | str | 120 |
| tax amount | dec | 13 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| deductible amount | dec | 15 |
| surveyor ref | str | 12 |
| voyage ref | str | 16 |
| sum insured | dec | 15 |
| created by | str | 12 |
| cancelled flag | bool | 1 |

Owner: Reinsurance team.
