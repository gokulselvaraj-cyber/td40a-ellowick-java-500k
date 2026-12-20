# Emea Cargo Lineslip

The nightly batch picks up open emea cargo lineslip records and carries them into the bordereau extract.
The emea cargo lineslip is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| cargo ref | str | 16 |
| deductible amount | dec | 15 |
| gross weight kg | dec | 11 |
| country code | code | 2 |
| surveyor ref | str | 12 |
| status code | code | 3 |
| treaty ref | str | 12 |
| vessel name | str | 40 |
| gross amount | dec | 15 |
| line count | int | 5 |

Owner: Operations team.
