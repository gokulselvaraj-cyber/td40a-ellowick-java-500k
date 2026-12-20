# Emea Inland Allocation

Every change to a emea inland allocation is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea inland allocation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| inland ref | str | 10 |
| currency code | code | 3 |
| insured name | str | 60 |
| country code | code | 2 |
| created ts | ts | 26 |
| contact email | str | 80 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| priority | int | 3 |
| reserve amount | dec | 15 |
| tax amount | dec | 13 |
| gross amount | dec | 15 |

Owner: Operations team.
