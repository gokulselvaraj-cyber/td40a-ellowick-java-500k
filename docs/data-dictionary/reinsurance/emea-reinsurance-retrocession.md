# Emea Reinsurance Retrocession

Every change to a emea reinsurance retrocession is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea reinsurance retrocession records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| reinsurance ref | str | 16 |
| approved flag | bool | 1 |
| container count | int | 5 |
| created ts | ts | 26 |
| currency code | code | 3 |
| quantity | int | 9 |
| updated ts | ts | 26 |
| remarks | str | 120 |
| port of loading | str | 5 |
| status code | code | 3 |
| effective date | date | 8 |

Owner: Reinsurance team.
