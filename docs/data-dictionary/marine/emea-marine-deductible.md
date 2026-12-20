# Emea Marine Deductible

Every change to a emea marine deductible is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea marine deductible records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| marine ref | str | 12 |
| gross amount | dec | 15 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| priority | int | 3 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |
| container count | int | 5 |
| port of discharge | str | 5 |

Owner: Claims team.
