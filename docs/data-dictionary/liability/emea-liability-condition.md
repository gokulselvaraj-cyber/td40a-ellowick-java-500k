# Emea Liability Condition

Every change to a emea liability condition is written to the audit table with the user id and a timestamp.
The emea liability condition is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| liability ref | str | 10 |
| created ts | ts | 26 |
| country code | code | 2 |
| reserve amount | dec | 15 |
| approved flag | bool | 1 |
| treaty ref | str | 12 |
| vessel name | str | 40 |
| currency code | code | 3 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |

Owner: Underwriting team.
