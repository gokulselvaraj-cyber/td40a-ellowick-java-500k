# Emea Hull Audit

The nightly batch picks up open emea hull audit records and carries them into the bordereau extract.
Every change to a emea hull audit is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| hull ref | str | 16 |
| cancelled flag | bool | 1 |
| approved flag | bool | 1 |
| created by | str | 12 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| line count | int | 5 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |

Owner: Reinsurance team.
