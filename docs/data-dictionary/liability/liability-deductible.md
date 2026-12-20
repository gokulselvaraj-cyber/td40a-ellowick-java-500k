# Liability Deductible

The liability deductible is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open liability deductible records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| liability ref | str | 16 |
| sum insured | dec | 15 |
| settlement date | date | 8 |
| container count | int | 5 |
| reserve amount | dec | 15 |
| remarks | str | 120 |
| created by | str | 12 |
| port of discharge | str | 5 |
| status code | code | 3 |
| created ts | ts | 26 |
| country code | code | 2 |
| approved flag | bool | 1 |
| peril code | code | 4 |

Owner: Underwriting team.
