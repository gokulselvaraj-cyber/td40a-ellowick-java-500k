# Emea Cargo Journal

The emea cargo journal is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea cargo journal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| cargo ref | str | 10 |
| reserve amount | dec | 15 |
| priority | int | 3 |
| lien flag | bool | 1 |
| expiry date | date | 8 |
| approved flag | bool | 1 |
| status code | code | 3 |
| remarks | str | 120 |
| peril code | code | 4 |
| port of loading | str | 5 |
| port of discharge | str | 5 |

Owner: Operations team.
