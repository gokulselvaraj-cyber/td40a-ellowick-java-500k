# Offshore Quote

The offshore quote is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open offshore quote records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| offshore ref | str | 12 |
| deductible amount | dec | 15 |
| vessel name | str | 40 |
| insured name | str | 60 |
| approved flag | bool | 1 |
| sum insured | dec | 15 |
| quantity | int | 9 |
| created ts | ts | 26 |
| effective date | date | 8 |
| tax amount | dec | 13 |
| port of discharge | str | 5 |

Owner: Operations team.
