# Inland Depot

The inland depot is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open inland depot records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| inland ref | str | 16 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |
| country code | code | 2 |
| tax amount | dec | 13 |
| surveyor ref | str | 12 |
| created by | str | 12 |
| quantity | int | 9 |
| container count | int | 5 |
| insured name | str | 60 |
| updated ts | ts | 26 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |

Owner: Underwriting team.
