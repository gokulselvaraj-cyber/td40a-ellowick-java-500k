# Emea Fleet Cancellation

The nightly batch picks up open emea fleet cancellation records and carries them into the bordereau extract.
Every change to a emea fleet cancellation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| fleet ref | str | 16 |
| treaty ref | str | 12 |
| deductible amount | dec | 15 |
| gross amount | dec | 15 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| expiry date | date | 8 |
| country code | code | 2 |

Owner: Finance team.
