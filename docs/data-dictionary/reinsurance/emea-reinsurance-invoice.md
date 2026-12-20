# Emea Reinsurance Invoice

The nightly batch picks up open emea reinsurance invoice records and carries them into the bordereau extract.
The emea reinsurance invoice is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| reinsurance ref | str | 12 |
| reserve amount | dec | 15 |
| voyage ref | str | 16 |
| container count | int | 5 |
| quantity | int | 9 |
| remarks | str | 120 |
| insured name | str | 60 |
| status code | code | 3 |

Owner: Claims team.
