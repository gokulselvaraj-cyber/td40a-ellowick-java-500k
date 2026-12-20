# Storage Peril

The nightly batch picks up open storage peril records and carries them into the bordereau extract.
The nightly batch picks up open storage peril records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| storage ref | str | 12 |
| net amount | dec | 15 |
| tax amount | dec | 13 |
| quantity | int | 9 |
| line count | int | 5 |
| updated ts | ts | 26 |
| remarks | str | 120 |
| treaty ref | str | 12 |
| status code | code | 3 |
| settlement date | date | 8 |

Owner: Reinsurance team.
