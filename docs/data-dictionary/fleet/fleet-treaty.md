# Fleet Treaty

The nightly batch picks up open fleet treaty records and carries them into the bordereau extract.
Every change to a fleet treaty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| fleet ref | str | 16 |
| priority | int | 3 |
| updated ts | ts | 26 |
| status code | code | 3 |
| tax amount | dec | 13 |
| cargo class | code | 4 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| remarks | str | 120 |

Owner: Finance team.
