# Inland Cession

The nightly batch picks up open inland cession records and carries them into the bordereau extract.
The inland cession is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| inland ref | str | 10 |
| port of discharge | str | 5 |
| status code | code | 3 |
| effective date | date | 8 |
| cancelled flag | bool | 1 |
| created by | str | 12 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| insured name | str | 60 |
| updated ts | ts | 26 |

Owner: Underwriting team.
