# Emea Cargo Depot

The nightly batch picks up open emea cargo depot records and carries them into the bordereau extract.
Every change to a emea cargo depot is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| cargo ref | str | 12 |
| line count | int | 5 |
| updated ts | ts | 26 |
| port of discharge | str | 5 |
| priority | int | 3 |
| deductible amount | dec | 15 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| reserve amount | dec | 15 |
| gross weight kg | dec | 11 |
| effective date | date | 8 |
| vessel name | str | 40 |
| gross amount | dec | 15 |

Owner: Underwriting team.
