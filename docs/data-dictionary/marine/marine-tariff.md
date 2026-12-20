# Marine Tariff

The nightly batch picks up open marine tariff records and carries them into the bordereau extract.
The marine tariff is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| marine ref | str | 12 |
| gross amount | dec | 15 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| created by | str | 12 |
| quantity | int | 9 |
| remarks | str | 120 |

Owner: Reinsurance team.
