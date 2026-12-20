# Reinsurance Exclusion

The reinsurance exclusion is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open reinsurance exclusion records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| reinsurance ref | str | 12 |
| remarks | str | 120 |
| lien flag | bool | 1 |
| treaty ref | str | 12 |
| contact email | str | 80 |
| net amount | dec | 15 |
| insured name | str | 60 |
| gross weight kg | dec | 11 |
| approved flag | bool | 1 |
| broker ref | str | 14 |
| rate pct | dec | 7 |
| reserve amount | dec | 15 |

Owner: Reinsurance team.
