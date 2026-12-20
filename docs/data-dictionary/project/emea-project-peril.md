# Emea Project Peril

Every change to a emea project peril is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea project peril records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| project ref | str | 10 |
| port of discharge | str | 5 |
| currency code | code | 3 |
| settlement date | date | 8 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| surveyor ref | str | 12 |
| created by | str | 12 |
| rate pct | dec | 7 |
| effective date | date | 8 |

Owner: Underwriting team.
