# Reinsurance Vessel

The reinsurance vessel is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a reinsurance vessel is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| reinsurance ref | str | 12 |
| updated ts | ts | 26 |
| gross amount | dec | 15 |
| country code | code | 2 |
| broker ref | str | 14 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| created ts | ts | 26 |
| sum insured | dec | 15 |
| created by | str | 12 |
| net amount | dec | 15 |

Owner: Claims team.
