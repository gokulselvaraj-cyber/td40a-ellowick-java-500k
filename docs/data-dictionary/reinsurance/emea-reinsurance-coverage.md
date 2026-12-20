# Emea Reinsurance Coverage

The nightly batch picks up open emea reinsurance coverage records and carries them into the bordereau extract.
Every change to a emea reinsurance coverage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| reinsurance ref | str | 16 |
| remarks | str | 120 |
| priority | int | 3 |
| settlement date | date | 8 |
| created by | str | 12 |
| broker ref | str | 14 |
| quantity | int | 9 |
| port of loading | str | 5 |
| surveyor ref | str | 12 |

Owner: Operations team.
