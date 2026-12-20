# Liability Inspection

The nightly batch picks up open liability inspection records and carries them into the bordereau extract.
The liability inspection is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| liability ref | str | 10 |
| net amount | dec | 15 |
| country code | code | 2 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| surveyor ref | str | 12 |
| reserve amount | dec | 15 |

Owner: Claims team.
