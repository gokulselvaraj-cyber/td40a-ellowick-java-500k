# Emea Reinsurance Depot

The nightly batch picks up open emea reinsurance depot records and carries them into the bordereau extract.
Every change to a emea reinsurance depot is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| reinsurance ref | str | 10 |
| lien flag | bool | 1 |
| tax amount | dec | 13 |
| deductible amount | dec | 15 |
| quantity | int | 9 |
| status code | code | 3 |
| cargo class | code | 4 |
| broker ref | str | 14 |
| created by | str | 12 |
| insured name | str | 60 |
| vessel name | str | 40 |

Owner: Operations team.
