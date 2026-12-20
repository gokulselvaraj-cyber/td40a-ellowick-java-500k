# Fleet Exclusion

The fleet exclusion is created when the broker binds cover and is closed once the final settlement is posted.
The fleet exclusion is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| fleet ref | str | 12 |
| cancelled flag | bool | 1 |
| status code | code | 3 |
| lien flag | bool | 1 |
| created by | str | 12 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| container count | int | 5 |

Owner: Reinsurance team.
