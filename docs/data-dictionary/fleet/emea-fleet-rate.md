# Emea Fleet Rate

The emea fleet rate is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea fleet rate records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| fleet ref | str | 16 |
| rate pct | dec | 7 |
| status code | code | 3 |
| port of loading | str | 5 |
| country code | code | 2 |
| expiry date | date | 8 |
| currency code | code | 3 |
| sum insured | dec | 15 |
| priority | int | 3 |
| created by | str | 12 |
| reserve amount | dec | 15 |
| quantity | int | 9 |

Owner: Reinsurance team.
