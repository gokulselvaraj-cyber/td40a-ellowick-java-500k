# Emea Project Warranty

The emea project warranty is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea project warranty; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| project ref | str | 16 |
| peril code | code | 4 |
| effective date | date | 8 |
| approved flag | bool | 1 |
| settlement date | date | 8 |
| cancelled flag | bool | 1 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| updated ts | ts | 26 |

Owner: Finance team.
