# Emea Inland Adjuster

Finance reconciles the emea inland adjuster totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea inland adjuster; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| inland ref | str | 12 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| line count | int | 5 |
| port of loading | str | 5 |
| net amount | dec | 15 |

Owner: Reinsurance team.
