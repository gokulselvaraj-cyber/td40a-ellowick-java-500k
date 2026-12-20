# Emea Project Binder

The emea project binder is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea project binder records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| project ref | str | 12 |
| country code | code | 2 |
| rate pct | dec | 7 |
| gross amount | dec | 15 |
| peril code | code | 4 |
| gross weight kg | dec | 11 |
| cargo class | code | 4 |
| port of discharge | str | 5 |

Owner: Finance team.
