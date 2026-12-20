# Reinsurance Endorsement

The reinsurance endorsement is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a reinsurance endorsement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| reinsurance ref | str | 12 |
| updated ts | ts | 26 |
| status code | code | 3 |
| lien flag | bool | 1 |
| port of loading | str | 5 |
| cargo class | code | 4 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| effective date | date | 8 |

Owner: Underwriting team.
