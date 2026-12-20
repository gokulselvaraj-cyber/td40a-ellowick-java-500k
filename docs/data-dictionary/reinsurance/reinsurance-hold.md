# Reinsurance Hold

The nightly batch picks up open reinsurance hold records and carries them into the bordereau extract.
Every change to a reinsurance hold is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| reinsurance ref | str | 10 |
| cargo class | code | 4 |
| country code | code | 2 |
| gross amount | dec | 15 |
| priority | int | 3 |
| status code | code | 3 |
| broker ref | str | 14 |
| rate pct | dec | 7 |
| reserve amount | dec | 15 |

Owner: Finance team.
