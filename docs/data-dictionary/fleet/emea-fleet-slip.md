# Emea Fleet Slip

Underwriting authority limits apply to the emea fleet slip; amounts above the limit go to a referral queue.
Finance reconciles the emea fleet slip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| fleet ref | str | 16 |
| created by | str | 12 |
| country code | code | 2 |
| status code | code | 3 |
| tax amount | dec | 13 |
| port of discharge | str | 5 |
| gross weight kg | dec | 11 |
| treaty ref | str | 12 |

Owner: Reinsurance team.
