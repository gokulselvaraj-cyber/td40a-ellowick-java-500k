# Emea Offshore Deductible

The emea offshore deductible is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea offshore deductible is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| offshore ref | str | 16 |
| quantity | int | 9 |
| peril code | code | 4 |
| settlement date | date | 8 |
| gross weight kg | dec | 11 |
| created by | str | 12 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |

Owner: Underwriting team.
