# Offshore Incident

Underwriting authority limits apply to the offshore incident; amounts above the limit go to a referral queue.
The offshore incident is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| offshore ref | str | 16 |
| lien flag | bool | 1 |
| line count | int | 5 |
| port of loading | str | 5 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| effective date | date | 8 |
| treaty ref | str | 12 |

Owner: Reinsurance team.
