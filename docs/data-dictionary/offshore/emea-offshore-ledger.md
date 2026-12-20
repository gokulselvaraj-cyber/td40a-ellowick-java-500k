# Emea Offshore Ledger

The nightly batch picks up open emea offshore ledger records and carries them into the bordereau extract.
Every change to a emea offshore ledger is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| offshore ref | str | 10 |
| cargo class | code | 4 |
| gross weight kg | dec | 11 |
| sum insured | dec | 15 |
| treaty ref | str | 12 |
| insured name | str | 60 |
| line count | int | 5 |
| priority | int | 3 |
| container count | int | 5 |

Owner: Claims team.
