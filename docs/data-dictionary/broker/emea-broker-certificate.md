# Emea Broker Certificate

The emea broker certificate is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea broker certificate is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| broker ref | str | 12 |
| surveyor ref | str | 12 |
| rate pct | dec | 7 |
| insured name | str | 60 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| reserve amount | dec | 15 |
| created by | str | 12 |
| sum insured | dec | 15 |
| country code | code | 2 |

Owner: Reinsurance team.
