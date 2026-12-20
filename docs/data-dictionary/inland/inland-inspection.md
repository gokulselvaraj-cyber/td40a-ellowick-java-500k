# Inland Inspection

Finance reconciles the inland inspection totals against the ledger at the end of each period.
The nightly batch picks up open inland inspection records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| inland ref | str | 12 |
| country code | code | 2 |
| reserve amount | dec | 15 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| line count | int | 5 |
| container count | int | 5 |
| created ts | ts | 26 |
| status code | code | 3 |
| surveyor ref | str | 12 |

Owner: Reinsurance team.
