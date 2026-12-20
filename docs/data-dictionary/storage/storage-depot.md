# Storage Depot

The nightly batch picks up open storage depot records and carries them into the bordereau extract.
Every change to a storage depot is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| storage ref | str | 12 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| tax amount | dec | 13 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| expiry date | date | 8 |
| broker ref | str | 14 |
| updated ts | ts | 26 |
| vessel name | str | 40 |

Owner: Finance team.
