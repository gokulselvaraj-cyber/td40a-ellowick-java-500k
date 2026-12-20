# Offshore Allocation

Every change to a offshore allocation is written to the audit table with the user id and a timestamp.
The nightly batch picks up open offshore allocation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| offshore ref | str | 12 |
| remarks | str | 120 |
| lien flag | bool | 1 |
| broker ref | str | 14 |
| gross amount | dec | 15 |
| rate pct | dec | 7 |
| approved flag | bool | 1 |
| net amount | dec | 15 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| status code | code | 3 |

Owner: Finance team.
