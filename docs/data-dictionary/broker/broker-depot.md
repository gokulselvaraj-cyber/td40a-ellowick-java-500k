# Broker Depot

The nightly batch picks up open broker depot records and carries them into the bordereau extract.
Every change to a broker depot is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| broker ref | str | 16 |
| port of loading | str | 5 |
| approved flag | bool | 1 |
| line count | int | 5 |
| remarks | str | 120 |
| cancelled flag | bool | 1 |
| gross amount | dec | 15 |
| net amount | dec | 15 |
| treaty ref | str | 12 |
| effective date | date | 8 |

Owner: Operations team.
