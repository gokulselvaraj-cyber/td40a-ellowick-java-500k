# Emea Marine Coverage

The emea marine coverage is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea marine coverage records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| marine ref | str | 12 |
| updated ts | ts | 26 |
| sum insured | dec | 15 |
| priority | int | 3 |
| cancelled flag | bool | 1 |
| rate pct | dec | 7 |
| deductible amount | dec | 15 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| status code | code | 3 |
| container count | int | 5 |

Owner: Claims team.
