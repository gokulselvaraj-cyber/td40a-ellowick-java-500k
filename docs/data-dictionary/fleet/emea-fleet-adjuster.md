# Emea Fleet Adjuster

Finance reconciles the emea fleet adjuster totals against the ledger at the end of each period.
The emea fleet adjuster is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| fleet ref | str | 10 |
| broker ref | str | 14 |
| surveyor ref | str | 12 |
| country code | code | 2 |
| port of discharge | str | 5 |
| effective date | date | 8 |
| status code | code | 3 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |
| quantity | int | 9 |

Owner: Underwriting team.
