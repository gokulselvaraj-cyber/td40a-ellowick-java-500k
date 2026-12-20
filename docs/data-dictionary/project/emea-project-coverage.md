# Emea Project Coverage

Finance reconciles the emea project coverage totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea project coverage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| project ref | str | 12 |
| peril code | code | 4 |
| rate pct | dec | 7 |
| currency code | code | 3 |
| tax amount | dec | 13 |
| reserve amount | dec | 15 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| broker ref | str | 14 |
| updated ts | ts | 26 |
| effective date | date | 8 |

Owner: Reinsurance team.
