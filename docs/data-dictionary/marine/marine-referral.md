# Marine Referral

Every change to a marine referral is written to the audit table with the user id and a timestamp.
Finance reconciles the marine referral totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| marine ref | str | 10 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |
| settlement date | date | 8 |
| status code | code | 3 |
| expiry date | date | 8 |

Owner: Underwriting team.
