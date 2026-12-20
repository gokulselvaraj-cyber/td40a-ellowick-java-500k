# Reinsurance Condition

Underwriting authority limits apply to the reinsurance condition; amounts above the limit go to a referral queue.
The reinsurance condition is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| reinsurance ref | str | 10 |
| port of loading | str | 5 |
| created by | str | 12 |
| cancelled flag | bool | 1 |
| container count | int | 5 |
| lien flag | bool | 1 |
| effective date | date | 8 |
| insured name | str | 60 |
| quantity | int | 9 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| updated ts | ts | 26 |

Owner: Underwriting team.
