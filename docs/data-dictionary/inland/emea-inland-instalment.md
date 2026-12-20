# Emea Inland Instalment

The nightly batch picks up open emea inland instalment records and carries them into the bordereau extract.
Every change to a emea inland instalment is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| inland ref | str | 10 |
| port of loading | str | 5 |
| voyage ref | str | 16 |
| vessel name | str | 40 |
| peril code | code | 4 |
| status code | code | 3 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| container count | int | 5 |
| settlement date | date | 8 |
| contact email | str | 80 |
| surveyor ref | str | 12 |

Owner: Claims team.
