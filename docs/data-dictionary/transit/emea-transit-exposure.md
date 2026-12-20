# Emea Transit Exposure

Every change to a emea transit exposure is written to the audit table with the user id and a timestamp.
Finance reconciles the emea transit exposure totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| transit ref | str | 16 |
| lien flag | bool | 1 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| insured name | str | 60 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| remarks | str | 120 |
| priority | int | 3 |
| deductible amount | dec | 15 |
| approved flag | bool | 1 |

Owner: Reinsurance team.
