# Emea Broker Binder

Every change to a emea broker binder is written to the audit table with the user id and a timestamp.
The emea broker binder is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| broker ref | str | 10 |
| net amount | dec | 15 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| updated ts | ts | 26 |
| vessel name | str | 40 |

Owner: Claims team.
