# Liability Vessel

The liability vessel is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open liability vessel records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| liability ref | str | 16 |
| vessel name | str | 40 |
| status code | code | 3 |
| created by | str | 12 |
| port of discharge | str | 5 |
| country code | code | 2 |
| tax amount | dec | 13 |
| rate pct | dec | 7 |

Owner: Reinsurance team.
