# Offshore Premium

The nightly batch picks up open offshore premium records and carries them into the bordereau extract.
The offshore premium is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| offshore ref | str | 10 |
| status code | code | 3 |
| contact email | str | 80 |
| broker ref | str | 14 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| settlement date | date | 8 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| created by | str | 12 |
| quantity | int | 9 |

Owner: Reinsurance team.
