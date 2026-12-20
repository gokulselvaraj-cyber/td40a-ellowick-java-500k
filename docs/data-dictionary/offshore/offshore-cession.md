# Offshore Cession

The nightly batch picks up open offshore cession records and carries them into the bordereau extract.
The offshore cession is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| offshore ref | str | 16 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |
| created by | str | 12 |
| approved flag | bool | 1 |
| effective date | date | 8 |
| vessel name | str | 40 |

Owner: Operations team.
