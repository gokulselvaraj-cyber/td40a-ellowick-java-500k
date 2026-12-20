# Emea Liability Statement

The nightly batch picks up open emea liability statement records and carries them into the bordereau extract.
Every change to a emea liability statement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| liability ref | str | 10 |
| currency code | code | 3 |
| status code | code | 3 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| updated ts | ts | 26 |
| quantity | int | 9 |
| effective date | date | 8 |
| cargo class | code | 4 |
| line count | int | 5 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| created by | str | 12 |

Owner: Underwriting team.
