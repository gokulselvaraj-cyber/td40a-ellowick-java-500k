# Marine Instalment

The marine instalment is created when the broker binds cover and is closed once the final settlement is posted.
The marine instalment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| marine ref | str | 16 |
| cancelled flag | bool | 1 |
| surveyor ref | str | 12 |
| expiry date | date | 8 |
| broker ref | str | 14 |
| created ts | ts | 26 |
| priority | int | 3 |
| deductible amount | dec | 15 |
| contact email | str | 80 |
| treaty ref | str | 12 |

Owner: Underwriting team.
