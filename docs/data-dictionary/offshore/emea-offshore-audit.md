# Emea Offshore Audit

The emea offshore audit is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea offshore audit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| offshore ref | str | 12 |
| sum insured | dec | 15 |
| rate pct | dec | 7 |
| broker ref | str | 14 |
| settlement date | date | 8 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| remarks | str | 120 |
| updated ts | ts | 26 |
| currency code | code | 3 |
| quantity | int | 9 |
| voyage ref | str | 16 |

Owner: Operations team.
