# Emea Fleet Premium

The emea fleet premium is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea fleet premium records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| fleet ref | str | 16 |
| lien flag | bool | 1 |
| voyage ref | str | 16 |
| broker ref | str | 14 |
| contact email | str | 80 |
| status code | code | 3 |
| cargo class | code | 4 |
| created ts | ts | 26 |
| priority | int | 3 |
| surveyor ref | str | 12 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
