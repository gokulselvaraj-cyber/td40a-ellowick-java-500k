# Emea Cargo Instalment

The nightly batch picks up open emea cargo instalment records and carries them into the bordereau extract.
The nightly batch picks up open emea cargo instalment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| cargo ref | str | 10 |
| lien flag | bool | 1 |
| treaty ref | str | 12 |
| net amount | dec | 15 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| line count | int | 5 |
| container count | int | 5 |
| priority | int | 3 |
| rate pct | dec | 7 |

Owner: Underwriting team.
