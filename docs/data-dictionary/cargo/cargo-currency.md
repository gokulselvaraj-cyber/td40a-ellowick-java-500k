# Cargo Currency

Every change to a cargo currency is written to the audit table with the user id and a timestamp.
The nightly batch picks up open cargo currency records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| cargo ref | str | 12 |
| deductible amount | dec | 15 |
| gross weight kg | dec | 11 |
| sum insured | dec | 15 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| container count | int | 5 |
| contact email | str | 80 |
| tax amount | dec | 13 |
| cancelled flag | bool | 1 |
| broker ref | str | 14 |
| port of discharge | str | 5 |

Owner: Finance team.
