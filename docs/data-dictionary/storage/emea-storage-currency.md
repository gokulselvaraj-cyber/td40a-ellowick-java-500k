# Emea Storage Currency

Every change to a emea storage currency is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea storage currency records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| storage ref | str | 12 |
| remarks | str | 120 |
| net amount | dec | 15 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| currency code | code | 3 |
| country code | code | 2 |
| treaty ref | str | 12 |
| quantity | int | 9 |
| priority | int | 3 |

Owner: Reinsurance team.
