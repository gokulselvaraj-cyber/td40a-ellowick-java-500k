# Emea Fleet Peril

Finance reconciles the emea fleet peril totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea fleet peril; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| fleet ref | str | 12 |
| effective date | date | 8 |
| reserve amount | dec | 15 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| port of discharge | str | 5 |
| cancelled flag | bool | 1 |
| port of loading | str | 5 |
| created by | str | 12 |
| quantity | int | 9 |
| rate pct | dec | 7 |

Owner: Claims team.
