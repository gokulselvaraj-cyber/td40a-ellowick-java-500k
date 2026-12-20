# Transit Renewal

The transit renewal is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open transit renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| transit ref | str | 16 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| status code | code | 3 |
| updated ts | ts | 26 |
| tax amount | dec | 13 |
| line count | int | 5 |
| contact email | str | 80 |

Owner: Underwriting team.
