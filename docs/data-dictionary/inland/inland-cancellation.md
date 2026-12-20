# Inland Cancellation

The nightly batch picks up open inland cancellation records and carries them into the bordereau extract.
The nightly batch picks up open inland cancellation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| inland ref | str | 12 |
| created ts | ts | 26 |
| insured name | str | 60 |
| line count | int | 5 |
| rate pct | dec | 7 |
| contact email | str | 80 |
| port of discharge | str | 5 |
| gross weight kg | dec | 11 |
| expiry date | date | 8 |
| effective date | date | 8 |
| currency code | code | 3 |
| tax amount | dec | 13 |
| cancelled flag | bool | 1 |

Owner: Underwriting team.
