# Emea Marine Tariff

Every change to a emea marine tariff is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea marine tariff records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| marine ref | str | 12 |
| treaty ref | str | 12 |
| created by | str | 12 |
| cancelled flag | bool | 1 |
| insured name | str | 60 |
| quantity | int | 9 |
| currency code | code | 3 |
| cargo class | code | 4 |
| gross amount | dec | 15 |

Owner: Underwriting team.
