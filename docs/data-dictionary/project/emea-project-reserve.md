# Emea Project Reserve

The nightly batch picks up open emea project reserve records and carries them into the bordereau extract.
Every change to a emea project reserve is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| project ref | str | 10 |
| contact email | str | 80 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| insured name | str | 60 |
| remarks | str | 120 |
| tax amount | dec | 13 |
| peril code | code | 4 |
| surveyor ref | str | 12 |
| expiry date | date | 8 |

Owner: Finance team.
