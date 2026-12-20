# Liability Container

The liability container is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open liability container records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| liability ref | str | 16 |
| insured name | str | 60 |
| lien flag | bool | 1 |
| remarks | str | 120 |
| peril code | code | 4 |
| settlement date | date | 8 |
| currency code | code | 3 |
| voyage ref | str | 16 |
| effective date | date | 8 |
| status code | code | 3 |
| expiry date | date | 8 |
| approved flag | bool | 1 |

Owner: Reinsurance team.
