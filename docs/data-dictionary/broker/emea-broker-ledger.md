# Emea Broker Ledger

Underwriting authority limits apply to the emea broker ledger; amounts above the limit go to a referral queue.
Every change to a emea broker ledger is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| broker ref | str | 12 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| treaty ref | str | 12 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| net amount | dec | 15 |
| container count | int | 5 |
| quantity | int | 9 |
| country code | code | 2 |

Owner: Underwriting team.
