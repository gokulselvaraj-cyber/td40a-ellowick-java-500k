# Emea Storage Carrier

The emea storage carrier is created when the broker binds cover and is closed once the final settlement is posted.
The emea storage carrier is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| storage ref | str | 16 |
| created ts | ts | 26 |
| approved flag | bool | 1 |
| tax amount | dec | 13 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| cancelled flag | bool | 1 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| created by | str | 12 |
| gross amount | dec | 15 |
| port of loading | str | 5 |
| reserve amount | dec | 15 |

Owner: Finance team.
