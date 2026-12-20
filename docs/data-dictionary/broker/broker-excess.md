# Broker Excess

The nightly batch picks up open broker excess records and carries them into the bordereau extract.
The broker excess is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| broker ref | str | 16 |
| deductible amount | dec | 15 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| contact email | str | 80 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| reserve amount | dec | 15 |
| port of discharge | str | 5 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| vessel name | str | 40 |
| updated ts | ts | 26 |

Owner: Finance team.
