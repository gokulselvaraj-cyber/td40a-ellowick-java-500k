# Project Cession

The project cession is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open project cession records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| project ref | str | 10 |
| insured name | str | 60 |
| effective date | date | 8 |
| priority | int | 3 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| remarks | str | 120 |
| reserve amount | dec | 15 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| surveyor ref | str | 12 |

Owner: Claims team.
