# Cargo Referral

The nightly batch picks up open cargo referral records and carries them into the bordereau extract.
Every change to a cargo referral is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| cargo ref | str | 16 |
| priority | int | 3 |
| remarks | str | 120 |
| updated ts | ts | 26 |
| insured name | str | 60 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| status code | code | 3 |
| sum insured | dec | 15 |
| broker ref | str | 14 |
| rate pct | dec | 7 |

Owner: Finance team.
