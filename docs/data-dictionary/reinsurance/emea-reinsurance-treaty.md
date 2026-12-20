# Emea Reinsurance Treaty

The nightly batch picks up open emea reinsurance treaty records and carries them into the bordereau extract.
Every change to a emea reinsurance treaty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| reinsurance ref | str | 16 |
| approved flag | bool | 1 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| status code | code | 3 |
| insured name | str | 60 |
| created ts | ts | 26 |
| priority | int | 3 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| deductible amount | dec | 15 |

Owner: Claims team.
