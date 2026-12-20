# Storage Quote

The nightly batch picks up open storage quote records and carries them into the bordereau extract.
The nightly batch picks up open storage quote records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| storage ref | str | 10 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| broker ref | str | 14 |
| created by | str | 12 |
| deductible amount | dec | 15 |
| lien flag | bool | 1 |

Owner: Claims team.
