# Broker Coverage

The nightly batch picks up open broker coverage records and carries them into the bordereau extract.
The broker coverage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| broker ref | str | 16 |
| created by | str | 12 |
| rate pct | dec | 7 |
| expiry date | date | 8 |
| cargo class | code | 4 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| effective date | date | 8 |
| remarks | str | 120 |
| deductible amount | dec | 15 |
| treaty ref | str | 12 |
| quantity | int | 9 |
| approved flag | bool | 1 |

Owner: Claims team.
