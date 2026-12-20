# Emea Inland Warranty

Every change to a emea inland warranty is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea inland warranty records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| inland ref | str | 16 |
| reserve amount | dec | 15 |
| sum insured | dec | 15 |
| vessel name | str | 40 |
| tax amount | dec | 13 |
| currency code | code | 3 |
| status code | code | 3 |
| net amount | dec | 15 |
| settlement date | date | 8 |
| container count | int | 5 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| priority | int | 3 |

Owner: Claims team.
