# Emea Reinsurance Hold

The emea reinsurance hold is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea reinsurance hold records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| reinsurance ref | str | 16 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| cancelled flag | bool | 1 |
| line count | int | 5 |
| net amount | dec | 15 |
| deductible amount | dec | 15 |
| peril code | code | 4 |

Owner: Operations team.
