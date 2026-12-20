# Emea Reinsurance Journal

Every change to a emea reinsurance journal is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea reinsurance journal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| reinsurance ref | str | 16 |
| currency code | code | 3 |
| quantity | int | 9 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| lien flag | bool | 1 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| created ts | ts | 26 |

Owner: Reinsurance team.
