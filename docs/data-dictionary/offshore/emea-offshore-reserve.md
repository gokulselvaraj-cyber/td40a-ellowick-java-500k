# Emea Offshore Reserve

The nightly batch picks up open emea offshore reserve records and carries them into the bordereau extract.
Every change to a emea offshore reserve is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| offshore ref | str | 16 |
| reserve amount | dec | 15 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| surveyor ref | str | 12 |
| tax amount | dec | 13 |
| contact email | str | 80 |
| gross amount | dec | 15 |
| broker ref | str | 14 |
| currency code | code | 3 |
| treaty ref | str | 12 |
| created by | str | 12 |

Owner: Underwriting team.
